package dev.panini.plugin.edit

import com.intellij.openapi.util.TextRange
import dev.panini.core.Karaka
import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.vyakaranam.ast.TingantaPada
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class PvmEditsTest {
    private fun document(text: String) = requireNotNull(parsed(text)) { text }
    private fun forms(text: String, at: String) = document(text).let { PvmWordForms.of(text, it.wordAt(text.indexOf(at))!!) }
    private fun voice(text: String, procedures: Set<String> = emptySet()) = PvmVoice.change(text, document(text), 0, procedures).applyTo(text)
    private fun run(text: String) = PaniniVM().evalScript(text).also { results -> assertTrue(results.none { it is ExecutionResult.Failure }, "$text\n$results") }
        .filterIsInstance<ExecutionResult.Success>().map { it.value }

    @Test fun `a noun takes any case and keeps its stem`() {
        val text = "राम + सुँ फल + अम् दा + लट् + तिप् ।"
        val forms = forms(text, "फल")
        val plural = forms.single { it.label == "तृतीया बहुवचनम्" }
        assertEquals("फलैः", plural.surface)
        assertEquals("राम + सुँ फल + भिस् दा + लट् + तिप् ।", listOf(plural.edit).applyTo(text))
        assertTrue(forms.none { it.edit.text == "अम्" })
    }

    @Test fun `a command is offered purposes that read and are checked`() {
        val add = "अङ्क + अम् पञ्चन् + भिस् वृधुँ + णिच् + लोट् + सिप् ।"
        val (at, purposes) = PvmPurpose.of(document(add), 2)!!
        assertEquals(0, at)
        purposes.forEach { document(it.text + add) }
        run("पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n" + purposes.first().text + add)
        assertEquals(null, PvmPurpose.of(document(purposes.first().text + add), 2))
        assertEquals(null, PvmPurpose.of(document("राम + सुँ फल + अम् दा + लट् + तिप् ।"), 2))
    }

    @Test fun `a number word keeps its own number`() {
        assertEquals(setOf("द्विवचनम्"), forms("द्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।", "द्वि").map { it.label.substringAfter(' ') }.toSet())
    }

    @Test fun `a verb takes another person or tense and drops a vikarana the tense has no place for`() {
        val text = "राम + सुँ फल + अम् डुकृञ् + उ + लट् + तिप् ।"
        val forms = forms(text, "डुकृञ्")
        assertEquals("डुकृञ् + उ + लट् + झि", forms.single { it.label == "प्रथमपुरुषः बहुवचनम्" }.edit.text)
        assertEquals("कुर्वन्ति", forms.single { it.label == "प्रथमपुरुषः बहुवचनम्" }.surface)
        assertEquals("डुकृञ् + लिट् + तिप्", forms.single { it.label == "लिट्" }.edit.text)
        assertTrue(forms.none { it.label == "लृङ्" })
        assertEquals("चकार", forms.single { it.label == "लिट्" }.surface)
    }

    @Test fun `an active sentence becomes passive and comes back`() {
        val active = "राम + सुँ फल + अम् दा + लट् + तिप् ।"
        val passive = "राम + टा फल + सुँ दा + यक् + लट् + त ।"
        assertEquals(passive, voice(active))
        assertEquals(active, voice(passive))
    }

    @Test fun `the verb agrees with what it expresses`() {
        assertEquals("द्वि + औ त्रि + जस् च युज् + णिच् + यक् + लोट् + झ ।", voice("द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।"))
        assertEquals("एक + सुँ द्वि + औ च युज् + णिच् + यक् + लिङ् + आताम् ।", voice("एक + अम् द्वि + औट् च युज् + णिच् + लिङ् + तिप् ।"))
        assertEquals("द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।", voice("द्वि + औ त्रि + जस् च युज् + णिच् + यक् + लोट् + झ ।"))
    }

    @Test fun `a called procedure stays the means of the action`() {
        assertEquals("द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।", voice("द्वि + औट् गणन + टा डुकृञ् + उ + लोट् + सिप् ।", setOf("गणन")))
    }

    @Test fun `an earlier action keeps its own object`() {
        assertEquals("एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा मुद्र् + यक् + लोट् + त ।",
            voice("एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा मुद्र् + लोट् + सिप् ।"))
    }

    @Test fun `what an instruction works by stays its means`() {
        val active = "अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।"
        val passive = "अङ्क + सुँ एक + टा वृधुँ + णिच् + यक् + लोट् + त ।"
        assertEquals(passive, voice(active))
        assertEquals(active, voice(passive))
        assertEquals("सूची + सुँ क्रम + टा अनु + क्रमुँ + णिच् + यक् + लोट् + त ।", voice("सूची + अम् क्रम + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `joined agents become passive and come back`() {
        val active = "राम + सुँ सीता + सुँ च फल + अम् खाद् + लट् + तस् ।"
        val passive = "राम + टा सीता + टा च फल + सुँ खाद् + यक् + लट् + त ।"
        assertEquals(passive, voice(active))
        assertEquals(active, voice(passive))
    }

    @Test fun `the means is said where the passive would not tell it from the agent`() {
        for ((active, passive) in listOf(
            "राम + सुँ फल + अम् यन्त्र + टा खाद् + लट् + तिप् ।" to "राम + टा फल + सुँ यन्त्र + टा करण + टा खाद् + यक् + लट् + त ।",
            "राम + सुँ सीता + सुँ च फल + अम् यन्त्र + भ्याम् खाद् + लट् + तस् ।" to "राम + टा सीता + टा च फल + सुँ यन्त्र + भ्याम् करण + भ्याम् खाद् + यक् + लट् + त ।",
            "अस्मद् + सुँ फल + अम् यन्त्र + टा खाद् + लट् + मिप् ।" to "अस्मद् + टा फल + सुँ यन्त्र + टा खाद् + यक् + लट् + त ।")) {
            assertEquals(passive, voice(active))
            assertEquals(active, voice(passive))
        }
    }

    @Test fun `a sentence whose words would change their part is refused`() {
        val refused = assertFailsWith<CannotEdit> { voice("राम + सुँ फल + अम् परशु + सुँ खाद् + लट् + तिप् ।") }
        assertTrue(refused.message!!.isNotEmpty())
    }

    private fun needs(text: String) = document(text).let { PvmVerbNeeds.of(it, PvmVoice.verbAt(it, 0)!!) }.map { it.karaka to it.ending }
    private val prompter = Karaka.KARTR to "सुँ"
    private val accusative = Karaka.KARMAN to "अम्"

    @Test fun `a causative takes the one made to act as its sutra says`() {
        assertEquals(listOf(prompter, accusative), needs("शीङ् + णिच् + लट् + तिप् ।"))
        assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ लक्ष्मण + अम् शीङ् + णिच् + लट् + तिप् ।"))
        assertEquals(listOf(accusative, accusative), needs("राम + सुँ गम् + णिच् + लट् + तिप् ।"))
        assertEquals(listOf(accusative), needs("राम + सुँ माणवक + अम् गम् + णिच् + लट् + तिप् ।"))
        assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ माणवक + अम् ग्राम + अम् गम् + णिच् + लट् + तिप् ।"))
        val cooking = listOf(accusative, Karaka.KARTR to "टा")
        assertEquals(cooking, needs("राम + सुँ डुपचँष् + णिच् + लट् + तिप् ।"))
        assertEquals(cooking, needs("राम + सुँ खाद् + णिच् + लट् + तिप् ।"))
        assertEquals(cooking, needs("राम + सुँ वहँ + णिच् + लट् + तिप् ।"))
        assertEquals(listOf(Karaka.KARTR to "टा"), needs("राम + सुँ ओदन + अम् डुपचँष् + णिच् + लट् + तिप् ।"))
        assertEquals(listOf(accusative), needs("राम + सुँ देवदत्त + टा डुपचँष् + णिच् + लट् + तिप् ।"))
        assertEquals(listOf(accusative), needs("राम + सुँ चुरँ + णिच् + लट् + तिप् ।"))
    }

    @Test fun `the one made to take or do is in either case`() {
        val instrumental = Karaka.KARTR to "टा"
        for (root in listOf("हृञ्", "डुकृञ्")) {
            assertEquals(listOf(accusative, instrumental, accusative), needs("राम + सुँ $root + णिच् + लट् + तिप् ।"), root)
            assertEquals(listOf(instrumental, accusative), needs("राम + सुँ भार + अम् $root + णिच् + लट् + तिप् ।"), root)
            assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ माणवक + टा भार + अम् $root + णिच् + लट् + तिप् ।"), root)
            assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ माणवक + अम् भार + अम् $root + णिच् + लट् + तिप् ।"), root)
        }
        assertEquals(listOf(instrumental, accusative), needs("राजन् + सुँ चन्द्र + अम् दृशिँर् + णिच् + लट् + त ।"))
    }

    @Test fun `an upasarga gives an object where a sutra says so`() {
        assertEquals(listOf(accusative), needs("राम + सुँ अधि + शीङ् + लट् + त ।"))
        assertEquals(listOf(accusative), needs("राम + सुँ उप + वस् + शप् + लट् + तिप् ।"))
        assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ उप + वस् + लट् + तिप् ।"), "वस् may be to dwell or to wear.")
        assertEquals(listOf(accusative), needs("राम + सुँ अभि + क्रुधँ + लट् + तिप् ।"))
        assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ ग्राम + अम् अधि + शीङ् + लट् + त ।"))
        assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ सम् + शीङ् + लट् + त ।"))
    }

    @Test fun `a root without an operation takes what the Dhatupatha marks`() {
        fun needs(text: String) = document(text).let { PvmVerbNeeds.of(it, PvmVoice.verbAt(it, 0)!!) }.map { it.karaka to it.ending }
        assertEquals(listOf(Karaka.KARTR to "सुँ", Karaka.KARMAN to "अम्"), needs("खाद् + लट् + तिप् ।"))
        assertEquals(listOf(Karaka.KARTR to "टा", Karaka.KARMAN to "सुँ"), needs("खाद् + यक् + लट् + त ।"))
        assertEquals(listOf(Karaka.KARMAN to "अम्"), needs("राम + सुँ गम् + लट् + तिप् ।"))
        assertEquals(emptyList<Pair<Karaka, String>>(), needs("राम + सुँ हस् + लट् + तिप् ।"))
    }

    @Test fun `a verb says what it still takes`() {
        val text = "राम + सुँ दा + लट् + तिप् ।"
        val needs = document(text).let { PvmVerbNeeds.of(it, PvmVoice.verbAt(it, 0) as TingantaPada) }
        assertTrue(needs.any { it.karaka == Karaka.KARMAN && it.ending == "अम्" }, "$needs")
        assertTrue(needs.none { it.karaka == Karaka.KARTR }, "$needs")
        val full = "फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertTrue(document(full).let { PvmVerbNeeds.of(it, PvmVoice.verbAt(it, 0)!!) }.none { it.karaka == Karaka.KARMAN })
    }

    private val program = """
        # sums
        पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        # grow
        अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।
        एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।
        सूची + ङस् एकैक + अम् सदस्य + अम् ग्रह् + क्त्वा अथ
            अङ्क + अम् सदस्य + टा वृधुँ + णिच् + लोट् + सिप् ।
            अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
        इति ।
        अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
    """.trimIndent()

    private fun extract(text: String, from: String, to: String, name: String = "वर्धन", inputs: Map<String, String> = emptyMap()): String {
        val start = text.indexOf(from)
        val range = requireNotNull(PvmRefactor.sentences(text, document(text), TextRange(start, text.indexOf(to, start) + to.length)))
        return PvmRefactor.extract(text, document(text), range, name, inputs).applyTo(text)
    }

    @Test fun `extracted sentences do what they did and inlining brings them back`() {
        val extracted = extract(program, "अङ्क + अम् एक", "लट् + तिप् ।")
        assertTrue("वर्धन + टा कृ + लोट् + सिप् ।" in extracted, extracted)
        assertEquals(run(program).last(), run(extracted).last())
        assertEquals(run("$program\nसूची + अम् मुद्र् + णिच् + लोट् + सिप् ।").last(), run("$extracted\nसूची + अम् मुद्र् + णिच् + लोट् + सिप् ।").last())
        assertEquals(program, PvmRefactor.inline(extracted, document(extracted), "वर्धन", null, false).applyTo(extracted))
    }

    @Test fun `extracted sentences can take the values they use`() {
        val text = "$program\nसूची + अम् मुद्र् + णिच् + लोट् + सिप् ।\nअङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val from = "सूची + अम् मुद्र्"
        val range = TextRange(text.indexOf(from), text.length)
        assertEquals<Map<String, String?>>(mapOf("अङ्क" to "सङ्ख्या", "सूची" to "सूची"), PvmRefactor.inputs(text, document(text), range))
        val extracted = extract(text, from, "अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।", inputs = linkedMapOf("सूची" to "सूची", "अङ्क" to "सङ्ख्या"))
        assertTrue("सूची + अम् अङ्क + अम् च वर्धन + टा कृ + लोट् + सिप् ।" in extracted, extracted)
        assertEquals(run(text).last(), run(extracted).last())
        assertEquals("सप्तन्", run(extracted + "\nद्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\nसूची + अम् सप्तन् + शस् च वर्धन + टा कृ + लोट् + सिप् ।").last())
        assertFailsWith<CannotEdit> { PvmRefactor.readInputs("अङ्क") }
        assertFailsWith<CannotEdit> { extract(program, "अङ्क + अम् एक", "सिप् ।", inputs = mapOf("अङ्क" to "सङ्ख्या")) }
        val setting = "$program\nअङ्क + ङस् एक + ङस् च योग + अम् शेष + ङि स्था + णिच् + लोट् + सिप् ।\nशेष + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertFailsWith<CannotEdit> { extract(setting, "अङ्क + ङस् एक", "सिप् ।", inputs = mapOf("अङ्क" to "सङ्ख्या")) }
    }

    private fun inline(text: String, name: String = "वर्धन", call: Int? = null) = PvmRefactor.inline(text, document(text), name, call, false).applyTo(text)
    private val shown = "मुद्र् + णिच् + लोट् + सिप्"
    private val stored = "स्था + णिच् + लोट् + सिप्"
    private val called = "वर्धन + टा कृ + लोट् + सिप् ।"
    private fun declared(vararg inputs: Pair<String, String>, body: String) = "वर्धन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        inputs.joinToString("") { (name, kind) -> "    $name + सुँ नाम मान + सुँ $kind + सुँ असँ + लट् + तिप् ।\n" } + "    $body ॥\n\n"

    @Test fun `a procedure with inputs is inlined with what each call gives`() {
        val text = "$program\nसूची + अम् $shown ।\nअङ्क + अम् $shown ।"
        val extracted = extract(text, "सूची + अम् मुद्र्", "अङ्क + अम् $shown ।", inputs = linkedMapOf("सूची" to "सूची", "अङ्क" to "सङ्ख्या"))
        assertEquals(text, inline(extracted))

        val two = declared("वाम" to "सङ्ख्या", "दक्षिण" to "सङ्ख्या", body = "वाम + अम् $shown ।\n    दक्षिण + अम् $shown")
        val stores = "द्वि + औट् राशि + ङि $stored ।\nपञ्चन् + शस् दक्षिण + ङि $stored ।\n"
        // The program's दक्षिण goes to वाम, and the other way about: both change at once.
        val crossed = "$two${stores}दक्षिण + अम् राशि + अम् च $called"
        assertEquals("${stores}दक्षिण + अम् $shown ।\nराशि + अम् $shown ।", inline(crossed))
        assertEquals(run(crossed).takeLast(1), run(inline(crossed)).takeLast(1))

        val named = "${two}दक्षिण + ङि त्रि + शस् वाम + ङि द्वि + औट् $called"
        assertEquals("द्वि + औट् वाम + ङि $stored ।\nत्रि + शस् दक्षिण + ङि $stored ।\nवाम + अम् $shown ।\nदक्षिण + अम् $shown ।", inline(named))
        assertEquals(run(named).last(), run(inline(named)).last())
    }

    @Test fun `an input the sentences change is a copy`() {
        val grow = declared("मान्य" to "सङ्ख्या", body = "मान्य + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\n    मान्य + अम् $shown")
        val text = "${grow}पञ्चन् + शस् अङ्क + ङि $stored ।\nअङ्क + अम् $called\nअङ्क + अम् $shown ।"
        val inlined = inline(text)
        assertTrue("अङ्क + अम् मान्य + ङि $stored ।" in inlined, inlined)
        assertEquals("पञ्चन्", run(text).last())
        assertEquals(run(text).last(), run(inlined).last())
    }

    @Test fun `lists and procedures given to a procedure are inlined too`() {
        val list = "एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\n"
        val each = declared("गण" to "सूची", body = "गण + ङस् एकैक + अम् सदस्य + अम् ग्रह् + क्त्वा अथ\n        सदस्य + अम् $shown ।\n    इति")
        val text = "$each${list}सूची + अम् $called"
        assertTrue("सूची + ङस् एकैक + अम्" in inline(text), inline(text))
        assertEquals(run(text).last(), run(inline(text)).last())

        val double = "द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    मूल + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n    मूल + अम् $shown ॥\n\n"
        val apply = declared("विधि" to "शब्द", body = "पञ्चन् + शस् विधि + टा कृ + लोट् + सिप्")
        val given = "$double${apply}द्विगुण + अम् $called"
        assertTrue(inline(given).endsWith("पञ्चन् + शस् द्विगुण + टा कृ + लोट् + सिप् ।"), inline(given))
        assertEquals(run(given).last(), run(inline(given)).last())

        val loop = declared("अङ्क" to "सङ्ख्या", body = "अङ्क + अम् $shown") + list +
            "सूची + ङस् एकैक + अम् सदस्य + अम् ग्रह् + क्त्वा अथ\n    सदस्य + अम् $called\nइति ।"
        assertTrue("अथ\n    सदस्य + अम् $shown ।\nइति ।" in inline(loop), inline(loop))
        assertEquals(run(loop).last(), run(inline(loop)).last())
    }

    private val sum = "वर्धन + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।\n    अङ्क + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "    अङ्क + ङस् एक + ङस् च योग + अम् शेष + ङि $stored ।\n    फल + सुँ शेष + सुँ असँ + लट् + तिप् ॥\n\n"

    @Test fun `what reads a declared result reads the value it was`() {
        val text = "${sum}पञ्चन् + शस् $called\nफल + अम् $shown ।\nफल + अम् राशि + ङि $stored ।\nराशि + अम् $shown ।"
        assertEquals("पञ्चन् + शस् अङ्क + ङि $stored ।\nअङ्क + ङस् एक + ङस् च योग + अम् शेष + ङि $stored ।\n" +
            "शेष + अम् $shown ।\nशेष + अम् राशि + ङि $stored ।\nराशि + अम् $shown ।", inline(text))
        assertEquals(run(text).takeLast(2), run(inline(text)).takeLast(2))

        val twice = "${sum}पञ्चन् + शस् $called\nफल + अम् $shown ।\nद्वि + औट् $called\nफल + अम् $shown ।"
        assertEquals(run(twice).takeLast(2), run(inline(twice)).takeLast(2))

        // The last value of the body is the result where no sentence says one, and stays it.
        val unsaid = sum.replace(" ।\n    फल + सुँ शेष + सुँ असँ + लट् + तिप्", "").replace("अङ्क + ङस् एक + ङस् च योग + अम् शेष + ङि $stored", "अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप्")
        val last = "${unsaid}पञ्चन् + शस् $called\nफल + अम् $shown ।"
        assertEquals(run(last).last(), run(inline(last)).last())

        // A numeral takes its own number where फल was singular.
        val three = "वर्धन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    फल + सुँ त्रि + जस् असँ + लट् + तिप् ॥\n\nवर्धन + टा कृ + लोट् + सिप् ।\nफल + अम् $shown ।"
        assertEquals("त्रि + शस् $shown ।", inline(three))
        assertEquals(run(three).last(), run(inline(three)).last())
    }

    @Test fun `a call that ends a procedure gives its result on`() {
        val outer = "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    मूल + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n    मूल + अम् वर्धन + टा कृ + लोट् + सिप् ॥\n\n"
        val text = "$sum${outer}पञ्चन् + शस् गणन + टा कृ + लोट् + सिप् ।\nफल + अम् $shown ।"
        assertTrue("फल + सुँ शेष + सुँ असँ + लट् + तिप् ॥" in inline(text), inline(text))
        assertEquals(run(text).last(), run(inline(text)).last())
    }

    @Test fun `a result that is not known to be this one's is refused`() {
        val add = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।"
        for (rest in listOf("", "$add\nफल + अम् $shown ।", "फल + अम् $called\nफल + अम् $shown ।",
            "त्रि + शस् शेष + ङि $stored ।\nफल + अम् $shown ।"))
            assertFailsWith<CannotEdit>(rest) { inline("${sum}पञ्चन् + शस् $called\n$rest") }
        assertFailsWith<CannotEdit> { inline("${sum}एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\nसूची + ङस् एकैक + अम् सदस्य + अम् ग्रह् + क्त्वा अथ\n" +
            "    सदस्य + अम् $called\n    फल + अम् $shown ।\nइति ।") }
    }

    @Test fun `an input left to its default is given it`() {
        val prices = declared("वाम" to "सङ्ख्या", "दक्षिण" to "सङ्ख्या", body = "वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप्")
            .replace("    वाम + अम्", "    दक्षिण + ङि अनुक्त + ङि दक्षिण + सुँ दशन् + जस् असँ + लट् + तिप् ।\n    वाम + अम्")
        val text = "${prices}पञ्चन् + शस् $called\nफल + अम् $shown ।"
        assertTrue("दशन् + शस् दक्षिण + ङि $stored ।" in inline(text), inline(text))
        assertEquals("पञ्चदश", run(text).last())
        assertEquals(run(text).last(), run(inline(text)).last())
        val named = "${prices}दक्षिण + ङि एक + अम् वाम + ङि पञ्चन् + शस् $called\nफल + अम् $shown ।"
        assertTrue("दशन्" !in inline(named), inline(named))
        assertEquals(run(named).last(), run(inline(named)).last())
    }

    @Test fun `inlining that would change a name of the program is refused`() {
        val body = "अङ्क + ङस् एक + ङस् च योग + अम् शेष + ङि $stored ।\n    शेष + अम् $shown"
        val local = declared("अङ्क" to "सङ्ख्या", body = body)
        inline("${local}पञ्चन् + शस् $called")
        assertFailsWith<CannotEdit> { inline("${local}पञ्चन् + शस् $called\nशेष + अम् $shown ।") }
        assertFailsWith<CannotEdit> { inline("${local}द्वि + औट् अङ्क + ङि $stored ।\nपञ्चन् + शस् $called\nअङ्क + अम् $shown ।") }
        assertFailsWith<CannotEdit> { inline(declared("अङ्क" to "सङ्ख्या", body = "अङ्क + अम् $called".dropLast(2)) + "पञ्चन् + शस् $called") }
        assertFailsWith<CannotEdit> { inline("${local}यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि पञ्चन् + शस् $called") }
    }

    @Test fun `the body of a loop can be extracted with its member`() {
        val extracted = extract(program, "अङ्क + अम् सदस्य", "अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।")
        assertTrue("अथ\n    वर्धन + टा कृ + लोट् + सिप् ।\nइति ।" in extracted, extracted)
        assertEquals(run(program).last(), run(extracted).last())
        assertEquals(program, PvmRefactor.inline(extracted, document(extracted), "वर्धन", extracted.lastIndexOf("वर्धन"), false).applyTo(extracted))
    }

    @Test fun `what would mean something else in a procedure is refused`() {
        for (sentence in listOf("वि + रमुँ + लोट् + सिप् ।", "अङ्क + सुँ पञ्चन् + भिस् सम + सुँ भू + लिङ् + तिप् ।",
            "फल + सुँ एक + सुँ असँ + लट् + तिप् ।", "प्रथम + टाप् + अम् सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ।")) {
            val text = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n$sentence\n"
            assertFailsWith<CannotEdit>(sentence) { extract(text, sentence, "।") }
        }
        val half = PvmRefactor.sentences(program, document(program), TextRange(program.indexOf("एक + टा"), program.indexOf("एक + टा") + 5))
        assertEquals(null, half)
    }

    @Test fun `a value is renamed everywhere but in comments`() {
        val text = "# अङ्क is the sum\n$program"
        assertTrue(PvmRefactor.valueNames(text, document(text)).containsAll(setOf("अङ्क", "सूची", "सदस्य")), "${PvmRefactor.valueNames(text, document(text))}")
        val renamed = PvmRefactor.rename(text, "अङ्क", "राशि").applyTo(text)
        assertTrue(renamed.startsWith("# अङ्क is the sum"))
        assertEquals(1, Regex("अङ्क").findAll(renamed).count())
        assertEquals(run(program).last(), run(renamed).last())
        assertFailsWith<CannotEdit> { PvmRefactor.rename(text, "अङ्क", "सूची") }
        assertFailsWith<CannotEdit> { PvmRefactor.rename(text, "अङ्क", "राशि + अम्") }
    }

    @Test fun `an import goes below the opening comments`() {
        val edit = PvmRefactor.import(program, "गणित", "योजन")
        assertTrue(listOf(edit).applyTo(program).startsWith("# sums\nगणित + ङसिँ योजन + अम् आङ् + णीञ् + लोट् + सिप् ।\nपञ्चन्"))
    }
}
