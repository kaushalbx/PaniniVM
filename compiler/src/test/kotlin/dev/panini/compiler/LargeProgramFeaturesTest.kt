package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmSemanticException
import dev.panini.execution.SanskritValue
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Items 37, 38 and 41–44 of the enhancement plan, in both backends. */
class LargeProgramFeaturesTest {
    private val print = "मुद्र् + णिच् + लोट् + सिप्"
    private val place = "स्था + णिच् + लोट् + सिप्"
    private val do_ = "डुकृञ् + उ + लोट् + सिप्"
    private val remove = "निस् + हृ + लोट् + सिप्"
    private fun kosha(name: String, price: String) = "कोश + ङस् अर्घ + ङि $price $place ततः फल + अम् $name + ङि $place ।\n"
    private val goods = kosha("आम्र", "दशन् + शस्") + kosha("पनस", "पञ्चन् + शस्") +
        "आम्र + सुँ पनस + सुँ इति वस्तु + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"

    private fun run(className: String, bytes: ByteArray): String {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes(className, bytes)
            .getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult").toDisplayText()
    }

    private fun compiled(source: String): Result<String> = runCatching {
        @Suppress("UNCHECKED_CAST")
        (BytecodeCompiler.compileAndLoad(source, "LargeProgram" + counter++).getMethod("execute").invoke(null) as Map<String, SanskritValue>)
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

    private fun procedure(name: String, body: String, result: String = "") = "$name + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "घटक + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n$result$body ॥\n"

    private companion object { var counter = 0 }

    @Test fun `the largest and smallest of one field`() {
        gives("दशन्", goods + "वस्तु + ङस् अर्घ + सुप् अधिक + तमप् + अम् $print ।\n")
        gives("पञ्चन्", goods + "वस्तु + ङस् अर्घ + सुप् न्यून + तमप् + अम् $print ।\n")
        // षष्ठीसप्तम्यौ (2.3.41): the group may be genitive.
        gives("दशन्", goods + "वस्तु + ङस् अर्घ + आम् अधिक + तमप् + अम् $print ।\n")
        // Beside the place something is put in, the group is the word next to the superlative.
        gives("दशन्", goods + "वस्तु + ङस् अर्घ + सुप् अधिक + तमप् + अम् सीमाङ्क + ङि $place ।\nसीमाङ्क + अम् $print ।\n")
        gives("एक", goods + "यदि वस्तु + ङस् अर्घ + सुप् अधिक + तमप् + सुँ दशन् + भिस् सम + सुँ असँ + लट् + तिप् तर्हि एक + अम् $print ।\n")
        fails("MISSING_NIRDHARANA_GROUP", "अधिक + तमप् + अम् $print ।\n")
    }

    @Test fun `a key is taken out of a kośa`() {
        val two = goods + "आम्र + ङस् भार + ङि त्रि + शस् $place ततः फल + अम् फलवत् + ङि $place ।\n".replace("फलवत्", "विवरण")
        gives("कोश(भार: त्रि)", two + "विवरण + ङसिँ अर्घ + अम् $remove ।\n")
        gives("कोश", two + "विवरण + ङसिँ भार + अम् अर्घ + अम् च $remove ।\n")
        // The source stays.
        gives("कोश(अर्घ: दशन्, भार: त्रि)", two + "विवरण + ङसिँ अर्घ + अम् $remove ।\nविवरण + अम् $print ।\n")
        // What is left has keys, not words.
        gives("त्रि", two + "विवरण + ङसिँ अर्घ + अम् $remove ततः फल + ङस् भार + अम् $print ।\n")
        fails("KEY_NOT_FOUND", goods + "आम्र + ङसिँ भार + अम् $remove ।\n")
    }

    @Test fun `a key is taken out of a kośa inside another`() {
        val nested = goods + "कोश + ङस् राम + ङि आम्र + अम् $place ततः फल + अम् गृह-कोश + ङि $place ।\n"
        gives("कोश(राम: कोश)", nested + "गृह-कोश + ङस् राम + ङसिँ अर्घ + अम् $remove ।\n")
        gives("कोश(राम: कोश(अर्घ: दशन्))", nested + "गृह-कोश + ङस् राम + ङसिँ अर्घ + अम् $remove ।\nगृह-कोश + अम् $print ।\n")
        // From a member of a list, the whole list.
        gives("[कोश(अर्घ: दशन्), कोश]", goods + "वस्तु + ङस् द्वि + तीय + ङसिँ सदस्य + ङसिँ अर्घ + अम् $remove ।\n")
        // Two levels down.
        gives("कोश(ग्राम: कोश(राम: कोश))", nested + "कोश + ङस् ग्राम + ङि गृह-कोश + अम् $place ततः फल + अम् देश-कोश + ङि $place ।\n" +
            "देश-कोश + ङस् ग्राम + ङस् राम + ङसिँ अर्घ + अम् $remove ।\n")
        fails("KEY_NOT_FOUND", nested + "गृह-कोश + ङस् राम + ङसिँ भार + अम् $remove ।\n")
    }

    private val large = "अङ्क + सुँ कोटि + सुँ भू + लोट् + तिप् ।\nअङ्क + ङस् अङ्क + ङस् च घात + अम् घन + ङि $place ।\n" +
        "घन + ङस् घन + ङस् च घात + अम् विशाल + ङि $place ।\n"

    @Test fun `whole numbers go past the machine's range`() {
        gives("कोटिकोटिकोटिकोटिः", large + "विशाल + अम् $print ।\n")
        gives("एकाधिककोटिकोटिकोटिकोटिः", large + "विशाल + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।\n")
        gives("कोटिकोटिः", large + "विशाल + ङस् घन + ङस् च लब्धि + अम् $print ।\n")
        gives("एकम्", large + "विशाल + ङस् त्रि + आम् च शेष + अम् $print ।\n")
        gives("एक", large + "यदि विशाल + सुँ घन + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि एक + अम् $print ।\n")
        // त्र्यधिक + एकाधिक joins by 6.1.88 वृद्धिरेचि.
        gives("त्र्यधिकैकाधिककोटिकोटिकोटिकोटिः", large + "विशाल + सुँ त्रि + जस् घन + सुँ इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\nराशि + ङस् योग + अम् $print ।\n")
        // A difference back in the ordinary range is an ordinary number.
        gives("एकम्", large + "विशाल + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ततः फल + अम् अनन्तर + ङि $place ।\nअनन्तर + ङसिँ विशाल + अम् अप + णीञ् + लोट् + सिप् ।\n")
    }

    @Test fun `a number past a thousand digits is a failure a program can catch`() {
        val square = "विशाल + ङस् विशाल + ङस् च घात + अम् विशाल + ङि $place ।\n"
        gives("सङ्ख्या अतिमहती। (The number is too large.)", large + square.repeat(5) +
            "विशाल + ङस् विशाल + ङस् च घात + अम् $print अन्यथा दोष + अम् $print ।\n")
        fails("NUMERAL_TOO_LARGE", "कोटि + ".repeat(144) + "अम् $print ।\n")
    }

    @Test fun `one written numeral and the parts of a fraction may be as large as any number`() {
        val written = "दशन् + शत + कोटि + कोटि + कोटि + "
        gives("सहस्रकोटिकोटिकोटिः", "$written अम् $print ।\n")
        gives("एकाधिकसहस्रकोटिकोटिकोटिः", "$written अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।\n")
        val part = "एक + ङस् $written ङस् च भिन्न + अम् लव + ङि $place ।\n"
        gives("अंशाः एकम् हरः सहस्रकोटिकोटिकोटिः", part + "लव + अम् $print ।\n")
        gives("एकम्", part + "लव + अम् $written अम् च गुण + णिच् + लोट् + सिप् ।\n")
        gives("राम", part + "लव + अम् अङ्क + ङि $place ।\nयदि अङ्क + सुँ एक + ङसिँ न्यून + सुँ असँ + लट् + तिप् तर्हि राम + अम् $print ।\n")
    }

    private val low = "ऊनत्व + ङसिँ न सिध् + श्यन् + लट् + तिप्"
    private val check = procedure("मापन", "यदि घटक + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तर्हि $low अन्यथा घटक + अम् $print")

    @Test fun `a program fails with a cause of its own`() {
        fails("DOES_NOT_SUCCEED", "$low ।\n")
        fails("DOES_NOT_SUCCEED", check + "त्रि + शस् मापन + टा $do_ ।\n")
        gives("सप्तन्", check + "सप्तन् + शस् मापन + टा $do_ अन्यथा ऊनत्व + ङसिँ शून्य + अम् $print ।\n")
        gives("शून्य", check + "त्रि + शस् मापन + टा $do_ अन्यथा ऊनत्व + ङसिँ शून्य + अम् $print ।\n")
        fails("DOES_NOT_SUCCEED", check + "त्रि + शस् मापन + टा $do_ अन्यथा गुरुत्व + ङसिँ शून्य + अम् $print ।\n")
        gives("ऊनत्वात् न सिध्यति। (This does not succeed, because of ऊनत्व.)", check + "त्रि + शस् मापन + टा $do_ अन्यथा दोष + अम् $print ।\n")
    }

    @Test fun `a runaway recursion is a failure a program can catch`() {
        val endless = procedure("अवरोह", "घटक + अम् अवरोह + टा $do_")
        gives("शून्य", endless + "एक + अम् अवरोह + टा $do_ अन्यथा शून्य + अम् $print ।\n")
        // It has no cause the program named, so a handler for one lets it go on.
        assertTrue("host stack" in generateSequence(compiled(endless + "एक + अम् अवरोह + टा $do_ अन्यथा ऊनत्व + ङसिँ शून्य + अम् $print ।\n")
            .exceptionOrNull()) { it.cause }.last().message.orEmpty())
    }

    private val account = procedure("गणन", "कोश + ङस् लाभ + ङि घटक + अम् व्यय + ङि एक + अम् च $place",
        "परिणाम + सुँ कोश + सुँ असँ + लट् + तिप् ।\n")

    @Test fun `one sentence places several values in one owner`() {
        gives("कोश(लाभ: त्रि, व्यय: एक)", "कोश + ङस् लाभ + ङि त्रि + शस् व्यय + ङि एक + अम् च $place ।\n")
        gives("[एक, नवन्]", "त्रि + जस् चतुर् + जस् इति क्रम + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
            "क्रम + ङस् प्रथम + ङि एक + अम् द्वि + तीय + ङि नवन् + शस् च $place ।\n")
    }

    @Test fun `a procedure gives several results by name`() {
        gives("सप्तन्", account + "सप्तन् + शस् गणन + टा $do_ ततः फल + ङस् लाभ + अम् $print ।\n")
        gives("एक", account + "सप्तन् + शस् गणन + टा $do_ ततः फल + अम् विवरण + ङि $place ।\nविवरण + ङस् व्यय + अम् $print ।\n")
    }

    private val tools = "अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप् ।\nअङ्क + ङस् द्वि + ओस् च योग + अम् सीमाङ्क + ङि $place ।\n" +
        "एक + सुँ द्वि + औ इति क्रम + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\nचलक + सुँ एक + सुँ भू + लोट् + तिप् ।\n" +
        "चलक + अम् द्वि + भ्याम् वृधुँ + णिच् + लोट् + सिप् ।\nनवन् + शस् $print ।\n"

    private fun bring(name: String) = "उपकरण + ङसिँ $name + अम् आङ् + णीञ् + लोट् + सिप् ।\n"
    private fun module(main: String) = PaniniModuleDescriptor("Brought", listOf(
        PaniniModuleSource("upakarana.pvm", tools, isEntryPoint = false), PaniniModuleSource("mukhya.pvm", main)))

    @Test fun `an import brings a value with what it is worked out from`() {
        val folder = kotlin.io.path.createTempDirectory("pvm-values").toFile()
        try {
            File(folder, "upakarana.pvm").writeText(tools)
            fun interpreted(source: String) = PaniniVM().evalFile(File(folder, "mukhya.pvm").apply { writeText(source) })
            for ((name, expected) in listOf("सीमाङ्क" to "सप्त", "क्रम" to "[एक, द्वि]")) {
                val source = bring(name) + "$name + अम् $print ।\n"
                val results = interpreted(source)
                assertEquals(expected, (results.last() as? ExecutionResult.Success)?.value, results.toString())
                assertTrue(results.none { (it as? ExecutionResult.Success)?.value == "नवन्" }, "only the setting sentences run")
                assertEquals(expected, run("Brought", BytecodeCompiler.compileModule(module(source), "Brought").bytecode))
            }
            // Set twice, or not at all.
            for (name in listOf("चलक", "लता")) {
                val source = bring(name) + "एक + अम् $print ।\n"
                assertEquals("IMPORT_NOT_FOUND", (interpreted(source).first() as ExecutionResult.Failure).diagnostic?.code)
                val refused = runCatching { BytecodeCompiler.compileModule(module(source), "Brought") }.exceptionOrNull()
                assertTrue("IMPORT_NOT_FOUND" in refused.toString() || (refused as? PvmSemanticException)?.diagnostic?.code == "IMPORT_NOT_FOUND", refused.toString())
            }
        } finally { folder.deleteRecursively() }
    }

    @Test fun `the forms render as readable Sanskrit`() {
        fun readable(source: String) = dev.panini.execution.PvmUktiSadhaka().sadhayaScript(source).trim()
        assertEquals("शून्यं मुद्रय अन्यथा ऊनत्वाद् दोषं मुद्रय ।", readable("शून्य + अम् $print अन्यथा ऊनत्व + ङसिँ दोष + अम् $print ।"))
        assertEquals("उपकरणात् सीमाङ्कम् आनय ।", readable(bring("सीमाङ्क")))
        assertEquals("आम्राद् अर्घं निर्हर ।", readable("आम्र + ङसिँ अर्घ + अम् $remove ।"))
    }
}
