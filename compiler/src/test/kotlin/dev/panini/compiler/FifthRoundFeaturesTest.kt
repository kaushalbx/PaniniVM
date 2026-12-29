package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals

/** The fifth round of the enhancement plan (items 25–33) and the faults its research found, in both backends. */
class FifthRoundFeaturesTest {
    private val five = "अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप् ।\n"
    private val list = "एक + सुँ द्वि + औ त्रि + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
    private val print = "मुद्र् + णिच् + लोट् + सिप्"
    private val addThree = "अङ्क + अम् त्रि + भिस् वृधुँ + णिच् + लोट् + सिप्"
    private val name = "राम + सुँ सीता + सुँ इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"

    private fun compiled(source: String): Result<String> = runCatching {
        @Suppress("UNCHECKED_CAST")
        (BytecodeCompiler.compileAndLoad(source, "FifthRound" + counter++).getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult").toDisplayText()
    }

    private fun gives(expected: String, source: String) {
        val result = PaniniVM().evalScript(source).last()
        assertEquals(expected, (result as? ExecutionResult.Success)?.value, "$source -> $result")
        assertEquals(expected, compiled(source).getOrThrow(), source)
    }

    private fun fails(code: String, source: String) {
        val result = PaniniVM().evalScript(source).last()
        assertEquals(code, (result as? ExecutionResult.Failure)?.diagnostic?.code, "$source -> $result")
        val problem = compiled(source).exceptionOrNull()
        val found = generateSequence(problem) { it.cause }.firstNotNullOfOrNull { (it as? CompiledPaniniExecutionException)?.diagnostic?.code }
            ?: code.takeIf { "$it:" in generateSequence(problem) { cause -> cause.cause }.last().message.orEmpty() }
        assertEquals(code, found, "$source -> $problem")
    }

    private fun either(first: String, second: String) = five + "यदि अङ्क + सुँ $first + सुँ असँ + लट् + तिप् वा अङ्क + सुँ $second + सुँ असँ + लट् + तिप् " +
        "तर्हि एक + अम् $print अन्यथा शून्य + अम् $print ।\n"

    @Test fun `वा holds where either condition holds`() {
        gives("एक", either("त्रि + भ्यस् न्यून", "चतुर् + भ्यस् अधिक"))
        gives("एक", either("चतुर् + भ्यस् अधिक", "त्रि + भ्यस् न्यून"))
        gives("शून्य", either("त्रि + भ्यस् न्यून", "द्वि + भ्याम् न्यून"))
    }

    @Test fun `च and वा in one condition have two readings and are refused`() {
        val more = "अङ्क + सुँ चतुर् + भ्यस् अधिक + सुँ असँ + लट् + तिप्"
        fails("GRAMMAR_CONSTRAINT", five + "यदि $more वा $more च $more तर्हि एक + अम् $print ।\n")
    }

    @Test fun `यदा यदा acts after each change that leaves its condition true`() {
        val rule = five + "यदा यदा अङ्क + सुँ सप्तन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तदा तदा शून्य + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"
        gives("शून्य", rule + "$addThree ।\nअङ्क + अम् $print ।\n")
        gives("षट्", rule + "$addThree ।\n".repeat(3) + "अङ्क + अम् $print ।\n")
        // Zero, then three, six, nine: the rule acts a second time.
        gives("शून्य", rule + "$addThree ।\n".repeat(4) + "अङ्क + अम् $print ।\n")
        fails("WHENEVER_PLACE", "योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nयदा यदा अङ्क + सुँ दशन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तदा तदा अङ्क + अम् $print ॥\n")
    }

    @Test fun `a reversed range is a coded failure`() =
        fails("REVERSED_RANGE", "दशन् + ङसिँ एक + अम् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n")

    @Test fun `each stage of a chain updates its own object`() =
        gives("नव", five + "$addThree ततः अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\n")

    @Test fun `साति turns a whole list into another kind`() {
        val numbers = "पञ्चन् + जस् दशन् + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
        gives("पञ्चदश", numbers + "राशि + सुँ शब्द + साति भू + लोट् + तिप् ।\nराशि + सुँ सङ्ख्या + साति भू + लोट् + तिप् ।\nराशि + ङस् योग + अम् $print ।\n")
        gives("पञ्चदश", numbers + "राशि + अम् सङ्ख्या + साति डुकृञ् + उ + लोट् + सिप् ।\nराशि + ङस् योग + अम् $print ।\n")
        fails("NOT_A_NUMBER", name + "राशि + सुँ सङ्ख्या + साति भू + लोट् + तिप् ।\n")
        fails("WHOLE_KIND", list + "राशि + सुँ उदक + साति भू + लोट् + तिप् ।\n")
    }

    @Test fun `चरट् names the value before the last change`() {
        gives("पञ्चन्", "$five$addThree ।\nअङ्क + चरट् + अम् $print ।\n")
        gives("अष्ट", "$five$addThree ततः $addThree ।\nअङ्क + चरट् + अम् $print ।\n")
        gives("सप्तदश", five + "यावत् अङ्क + सुँ विंशति + ङसिँ न्यून + सुँ असँ + लट् + तिप् तावत् $addThree ।\nअङ्क + चरट् + अम् $print ।\n")
        fails("NO_FORMER_VALUE", five + "अङ्क + चरट् + अम् $print ।\n")
    }

    private fun raising(test: String) = "उन्नयन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "मूल्य + अम् त्रि + भिस् वृधुँ + णिच् + लोट् + सिप् ।\n".repeat(2) +
        "मूल्य + सुँ मूल्य + चरट् + ङसिँ $test + सुँ भू + लिङ् + तिप् ॥\nपञ्चन् + शस् उन्नयन + टा डुकृञ् + उ + लोट् + सिप् ।\n"

    @Test fun `in a postcondition चरट् is the value at the call`() {
        gives("एकादश", raising("अधिक"))
        fails("POSTCONDITION", raising("न्यून"))
        val message = PaniniVM().evalScript(raising("न्यून")).last() as ExecutionResult.Failure
        assertEquals(false, "__pvm" in message.message, message.message)
    }

    @Test fun `कुतः tells which sentence set a name`() {
        val why = "अङ्क + सुँ किम् + तसिल् असँ + लट् + तिप् ।\n"
        gives("अङ्कं त्रिभिः वर्धय", "$five$addThree ।\n$why")
        gives("अङ्कं त्रिभिः वर्धय", five + "यदि अङ्क + सुँ पञ्चन् + भिस् सम + सुँ असँ + लट् + तिप् तर्हि $addThree ।\n$why")
        fails("NO_FORMER_VALUE", why)
    }

    private fun sized(count: String) = list + "राशि + सुँ $count + तयप् + सुँ भू + लिङ् + तिप् ।\nराशि + अम् $print ।\n"

    @Test fun `तयप् states a list's size`() {
        gives("[एक, द्वि, त्रि]", sized("त्रि"))
        fails("SHOULD_HOLD", sized("द्वि").substringBeforeLast("राशि + अम्"))
        gives("एक", list + "यदि राशि + सुँ त्रि + तयप् + सुँ असँ + लट् + तिप् तर्हि एक + अम् $print अन्यथा शून्य + अम् $print ।\n")
        fails("WHOLE_SIZE", "एक + सुँ द्वि + औ इति राशि + सुँ नाम त्रि + तयप् + ङीप् + सुँ सूची + सुँ असँ + लट् + तिप् ।\n")
    }

    @Test fun `the grammar answers for a word's forms and syllables`() {
        gives("रामेण", "राम + ङस् तृतीया + अम् $print ।\n")
        gives("रामाणाम्", "राम + ङस् षष्ठी + ङस् बहुवचन + अम् $print ।\n")
        gives("[रा, मा, य, ण]", "रामायण + ङस् अक्षर + शस् $print ।\n")
        gives("[भि, क्षा]", "भिक्षा + ङस् गुरु + शस् अक्षर + शस् $print ।\n")
        gives("द्वे", "रामायण + ङस् लघु + शस् अक्षर + शस् गण + णिच् + लोट् + सिप् ।\n")
        gives("त्रीणि", "राम + ङस् मात्रा + शस् गण + णिच् + लोट् + सिप् ।\n")
        gives("द्वे", "रामायण + ङस् द्वितीय + ङस् अक्षर + ङस् मात्रा + शस् गण + णिच् + लोट् + सिप् ।\n")
        fails("NOT_A_WORD", five + "अङ्क + ङस् तृतीया + अम् $print ।\n")
        fails("POSITION_OUT_OF_RANGE", "राम + ङस् चतुर् + थ + ङस् अक्षर + ङस् मात्रा + शस् गण + णिच् + लोट् + सिप् ।\n")
    }

    @Test fun `च्वि is a change and must be one`() {
        val close = "द्वार + अम् पिहित + च्वि डुकृञ् + उ + लोट् + सिप्"
        gives("पिहित", "$close ।\nद्वार + अम् $print ।\n")
        fails("ALREADY_SO", "$close ।\nद्वार + सुँ पिहित + च्वि भू + लोट् + तिप् ।\n")
        gives("शून्य", "$close ।\n$close अन्यथा शून्य + अम् $print ।\n")
    }

    @Test fun `a purpose that is a comparison is checked after the action`() {
        val aim = "अङ्क + अम् अष्टन् + भिस् सम + अम् डुकृञ् + तुमुँन्"
        gives("अष्ट", five + "$aim $addThree ।\nअङ्क + अम् $print ।\n")
        fails("PURPOSE_UNMET", five + "अङ्क + अम् दशन् + भिस् सम + अम् डुकृञ् + तुमुँन् $addThree ।\n")
        gives("शून्य", five + "अङ्क + अम् दशन् + भ्यस् अधिक + अम् डुकृञ् + तुमुँन् $addThree अन्यथा शून्य + अम् $print ।\n")
        gives("अष्ट", five + "अङ्क + अम् दशन् + भ्यस् न्यून + अम् डुकृञ् + तुमुँन् $addThree ।\nअङ्क + अम् $print ।\n")
        gives("अष्ट", five + "$aim $addThree ततः अङ्क + अम् $print ।\n")
        gives("पञ्चन्", "द्वि + औट् त्रि + शस् च युज् + णिच् + तुमुँन् पञ्चन् + शस् $print ।\n")
        assertEquals("अङ्कम् अष्टाभिः समं कर्तुम् अङ्कं त्रिभिः वर्धय", PvmUktiSadhaka().sadhayaLine("$aim $addThree ।").trimEnd('।', ' ', '\n'))
    }

    @Test fun `a purpose may be a state, a size or a member`() {
        val put = "राशि + ङि चतुर् + शस् नि + क्षिपँ + ल्यप् राशि + ङि स्था + णिच् + लोट् + सिप्"
        val close = "द्वार + अम् पिहित + च्वि डुकृञ् + उ + लोट् + सिप्"
        val otherwise = "अन्यथा शून्य + अम् $print ।\n"
        gives("पिहित", "द्वार + अम् पिहित + अम् डुकृञ् + तुमुँन् $close ।\nद्वार + अम् $print ।\n")
        gives("शून्य", "द्वार + अम् विवृत + अम् डुकृञ् + तुमुँन् $close $otherwise")
        fails("PURPOSE_UNMET", "द्वार + अम् विवृत + अम् डुकृञ् + तुमुँन् $close ।\n")
        gives("[एक, द्वि, त्रि, चतुर्]", list + "राशि + अम् चतुर् + तयप् + अम् डुकृञ् + तुमुँन् $put ।\nराशि + अम् $print ।\n")
        gives("शून्य", list + "राशि + अम् पञ्चन् + तयप् + अम् डुकृञ् + तुमुँन् $put $otherwise")
        gives("[एक, द्वि, त्रि, चतुर्]", list + "राशि + ङि चतुर् + शस् डुकृञ् + तुमुँन् $put ।\nराशि + अम् $print ।\n")
        fails("PURPOSE_UNMET", list + "राशि + ङि अष्टन् + शस् डुकृञ् + तुमुँन् $put ।\n")
        assertEquals("द्वारं पिहितं कर्तुं द्वारं पिहितीकुरु", PvmUktiSadhaka().sadhayaLine("द्वार + अम् पिहित + अम् डुकृञ् + तुमुँन् $close ।").trimEnd('।', ' ', '\n'))
        assertEquals("राशौ त्रीणि कर्तुं राशौ त्रीणि निक्षिप", PvmUktiSadhaka().sadhayaLine("राशि + ङि त्रि + शस् डुकृञ् + तुमुँन् राशि + ङि त्रि + शस् नि + क्षिपँ + लोट् + सिप् ।").trimEnd('।', ' ', '\n'))
    }

    @Test fun `भवेत् tests what a list holds`() {
        gives("एक", list + "राशि + ङि त्रि + जस् भू + लिङ् + झि ।\nन राशि + ङि पञ्चन् + जस् भू + लिङ् + झि ।\nएक + अम् $print ।\n")
        fails("SHOULD_HOLD", list + "राशि + ङि पञ्चन् + जस् भू + लिङ् + झि ।\n")
    }

    @Test fun `a list that is no kośa's lines is refused`() = fails("NOT_AN_ENTRY", name + "राशि + सुँ कोश + क्यङ् + लोट् + त ।\n")

    @Test fun `the new forms read as Sanskrit`() {
        val speak = PvmUktiSadhaka()
        assertEquals("द्वारं पिहितीकुरु", speak.sadhayaLine("द्वार + अम् पिहित + च्वि डुकृञ् + उ + लोट् + सिप् ।").trimEnd('।', ' ', '\n'))
        assertEquals("राशिः सङ्ख्यासाद् भवतु", speak.sadhayaLine("राशि + सुँ सङ्ख्या + साति भू + लोट् + तिप् ।").trimEnd('।', ' ', '\n'))
        assertEquals("राशिः कुतः अस्ति", speak.sadhayaLine("राशि + सुँ किम् + तसिल् असँ + लट् + तिप् ।").trimEnd('।', ' ', '\n'))
        assertEquals("अङ्कचरं मुद्रय", speak.sadhayaLine("अङ्क + चरट् + अम् $print ।").trimEnd('।', ' ', '\n'))
        assertEquals("राशिः त्रितयः भवेत्", speak.sadhayaLine("राशि + सुँ त्रि + तयप् + सुँ भू + लिङ् + तिप् ।").trimEnd('।', ' ', '\n'))
        assertEquals("त्रितयी सूची अस्ति", speak.sadhayaLine("त्रि + तयप् + ङीप् + सुँ सूची + सुँ असँ + लट् + तिप् ।").trimEnd('।', ' ', '\n'))
    }

    private companion object { var counter = 0 }
}
