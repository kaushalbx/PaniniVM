package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** कर्मणि and भावे sentences do what their active counterparts do, in both backends. */
class PassiveSentenceTest {
    private fun printed(source: String) = PaniniVM().evalScript(source).also { results ->
        results.firstOrNull { it !is ExecutionResult.Success }?.let { error(it.toString()) }
    }.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }

    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<*, *>

    @Test fun `coordinated patients are the objects`() {
        for ((index, case) in listOf("एक + सुँ द्वि + औ च युज् + णिच् + यक् + लोट् + आताम् ।" to 3L,
            "द्वि + औ त्रि + जस् च गुण + णिच् + यक् + लोट् + झ ।" to 6L,
            "पञ्चन् + जस् त्रि + जस् च वि + युज् + णिच् + यक् + लोट् + झ ।" to 2L).withIndex()) {
            val (source, value) = case
            val result = assertIs<ExecutionResult.Success>(PaniniVM().evalScript(source).last(), source)
            assertEquals(value, assertIs<SanskritValue.Sankhya>(result.typedValue).value, source)
            assertEquals(value, assertIs<SanskritValue.Sankhya>(compiled(source, "PassivePatients$index")["LastResult"]).value, source)
        }
    }

    private val procedure = "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "प्रथम + टाप् + अम् सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n"

    @Test fun `a procedure is called in the passive`() {
        for ((index, call) in listOf("द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।", "द्वि + ओस् गणन + सुँ डुकृञ् + यक् + लोट् + त ।").withIndex()) {
            assertEquals(listOf("द्वि"), printed(procedure + call), call)
            assertEquals("द्वि", assertIs<SanskritValue.Shabda>(compiled(procedure + call, "PassiveCall$index")["LastResult"]).text, call)
        }
    }

    @Test fun `a name grows and shrinks in the passive`() {
        val five = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"
        for ((index, case) in listOf("अङ्क + सुँ एक + टा वृधुँ + णिच् + यक् + लोट् + त ।" to 6L, "अङ्क + सुँ त्रि + भिस् वृधुँ + णिच् + यक् + लिङ् + त ।" to 8L,
            "अङ्क + ङसिँ एक + सुँ अप + णीञ् + यक् + लोट् + त ।" to 4L).withIndex()) {
            val source = five + case.first
            assertEquals(case.second, assertIs<SanskritValue.Sankhya>(compiled(source, "PassiveChange$index")["अङ्क"]).value, case.first)
            assertEquals(case.second, assertIs<SanskritValue.Sankhya>(assertIs<ExecutionResult.Success>(PaniniVM().evalScript("$source\nअङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।").last { it is ExecutionResult.Success }, case.first).typedValue).value - 1, case.first)
        }
    }

    @Test fun `an instruction keeps its means in the passive`() {
        val list = "पञ्चन् + जस् एक + सुँ चतुर् + जस् इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
        val before = "बृहत्तर + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nप्रथम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "द्वितीय + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\nयदि प्रथम + सुँ द्वितीय + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि फल + सुँ सत्य + सुँ असँ + लट् + तिप्\n" +
            "अन्यथा फल + सुँ असत्य + सुँ असँ + लट् + तिप् ॥\n"
        val active = "दत्त + अम् बृहत्तर + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।"
        val passive = "दत्त + सुँ बृहत्तर + टा अनु + क्रमुँ + णिच् + यक् + लोट् + त ।"
        fun last(sentence: String) = assertIs<ExecutionResult.Success>(PaniniVM().evalScript(before + list + sentence).last(), sentence).typedValue
        assertEquals(last(active), last(passive))
        for ((index, sentence) in listOf(active, passive).withIndex()) {
            val stated = sentence.replace("बृहत्तर + टा", "बृहत्तर + टा करण + टा")
            assertEquals(last(active), last(stated), stated)
            assertEquals(compiled(before + list + active, "StatedOrder$index")["LastResult"], compiled(before + list + stated, "StatedOrderSaid$index")["LastResult"], stated)
        }
        assertEquals(compiled(before + list + active, "PassiveMeansActive")["LastResult"], compiled(before + list + passive, "PassiveMeans")["LastResult"])
    }

    @Test fun `an instruction may be told which word is its means`() {
        val five = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"
        for ((index, case) in listOf("एक + टा करण + टा अङ्क + अम् वृधुँ + णिच् + लोट् + सिप् ।" to 6L, "अङ्क + अम् द्वि + भ्याम् करण + भ्याम् वृधुँ + णिच् + लोट् + सिप् ।" to 7L,
            "अङ्क + सुँ त्रि + भिस् कृ + ल्युट् + भिस् वृधुँ + णिच् + यक् + लोट् + त ।" to 8L).withIndex()) {
            val source = five + case.first
            assertEquals(case.second, assertIs<SanskritValue.Sankhya>(compiled(source, "StatedMeans$index")["अङ्क"]).value, case.first)
            assertEquals(listOf(listOf("षट्", "सप्त", "अष्ट")[index]), printed("$source\nअङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।"), case.first)
        }
        // A value of that name is still a value.
        val named = "त्रि + शस् करण + ङि स्था + णिच् + लोट् + सिप् ।\n${five}अङ्क + अम् करण + टा वृधुँ + णिच् + लोट् + सिप् ।"
        assertEquals(8L, assertIs<SanskritValue.Sankhya>(compiled(named, "NamedKarana")["अङ्क"]).value)
        assertEquals(listOf("अष्ट"), printed("$named\nअङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `viramyatam stops the script`() {
        val source = "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।\nवि + रमुँ + यक् + लोट् + त ।\nद्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(listOf("एक"), printed(source))
        assertEquals("एक", assertIs<SanskritValue.Shabda>(compiled(source, "PassiveStop")["LastResult"]).text)
    }

    @Test fun `sthiyatam leaves the loop`() {
        val source = "यावत् एक + सुँ द्वि + भ्याम् न्यून + सुँ असँ + लट् + तिप् तावत् स्था + यक् + लोट् + त । एक + सुँ मुद्र् + यक् + लोट् + त ।"
        assertEquals(listOf("एक"), printed(source))
        compiled(source, "PassiveLoopStop")
    }

    @Test fun `passives render by their sutras`() {
        val rendered = PvmUktiSadhaka().sadhayaScript(procedure + "द्वि + औ त्रि + जस् च युज् + णिच् + यक् + लोट् + झ ।\n" +
            "द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।\nवि + रमुँ + यक् + लोट् + त ।\nस्था + यक् + लोट् + त ।")
        assertEquals(listOf("द्वे त्रीणि च योज्यन्ताम् ।", "द्वे गणनेन क्रियेताम् ।", "विरम्यताम् ।", "स्थीयताम् ।"), rendered.trim().lines().takeLast(4))
    }
}
