package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PrakriyaParameter
import dev.panini.execution.PrakriyaValueType
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals

/** The sixth round of the enhancement plan (items 34–36) and the faults its research found, in both backends. */
class SixthRoundFeaturesTest {
    private val print = "मुद्र् + णिच् + लोट् + सिप्"
    private val place = "स्था + णिच् + लोट् + सिप्"
    private val take = "ग्रहँ + श्ना + लोट् + सिप्"
    private val grow = "वृधुँ + णिच् + लोट् + सिप्"
    private val do_ = "डुकृञ् + उ + लोट् + सिप्"
    private val house = "कोश + ङस् अर्घ + ङि दशन् + शस् $place ततः फल + अम् आम्र + ङि $place ।\n" +
        "कोश + ङस् राम + ङि आम्र + अम् $place ततः फल + अम् गृह-कोश + ङि $place ।\n"
    private val table = "एक + सुँ द्वि + औ इति क्रम + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
        "त्रि + जस् चतुर् + जस् इति पर + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
        "क्रम + सुँ पर + सुँ इति सारणी + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
    private val goods = house + "आम्र + सुँ आम्र + सुँ इति वस्तु + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"

    private fun compiled(source: String): Result<String> = runCatching {
        @Suppress("UNCHECKED_CAST")
        (BytecodeCompiler.compileAndLoad(source, "SixthRound" + counter++).getMethod("execute").invoke(null) as Map<String, SanskritValue>)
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

    private fun procedure(name: String, type: String, body: String) = "$name + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "घटक + सुँ नाम मान + सुँ $type + सुँ असँ + लट् + तिप् ।\n$body ॥\n"

    private companion object { var counter = 0 }

    @Test fun `a chain of genitives reads a value at any depth`() {
        gives("दशन्", house + "आम्र + ङस् अर्घ + अम् $print ।\n")
        gives("दशन्", house + "आम्र + ङस् अर्घ + अम् $take ।\n")
        gives("दशन्", house + "अर्घ + अम् आम्र + ङस् $print ।\n")
        gives("दशन्", house + "गृह-कोश + ङस् राम + ङस् अर्घ + अम् $take ।\n")
        gives("एकादश", house + "आम्र + ङस् अर्घ + ङस् एक + ङस् च योग + अम् $print ।\n")
        gives("एक", house + "यदि गृह-कोश + ङस् राम + ङस् अर्घ + सुँ दशन् + भिस् सम + सुँ असँ + लट् + तिप् तर्हि एक + अम् $print अन्यथा द्वि + औट् $print ।\n")
        fails("KEY_NOT_FOUND", house + "गृह-कोश + ङस् लता + ङस् अर्घ + अम् $print ।\n")
    }

    @Test fun `a genitive that holds no keys is left as it was`() {
        gives("नामन्", "मित्र + ङस् नामन् + अम् $print ।\n")
    }

    @Test fun `placing at depth gives the whole outer value`() {
        gives("कोश(राम: कोश(अर्घ: नवन्))", house + "गृह-कोश + ङस् राम + ङस् अर्घ + ङि नवन् + शस् $place ।\n")
        gives("कोश(राम: कोश(अर्घ: एकादश))", house + "गृह-कोश + ङस् राम + ङस् अर्घ + ङि आम्र + ङस् अर्घ + ङस् एक + ङस् च योग + अम् $place ।\n")
        gives("कोश(राम: कोश(अर्घ: दशन्))", house + "गृह-कोश + ङस् राम + ङस् अर्घ + ङि नवन् + शस् $place ।\nगृह-कोश + अम् $print ।\n")
        gives("[[एक, द्वि], [नवन्, चतुर्]]", table + "सारणी + ङस् द्वि + तीय + ङस् सदस्य + ङस् प्रथम + ङि नवन् + शस् $place ।\n")
        fails("KEY_NOT_FOUND", house + "गृह-कोश + ङस् लता + ङस् अर्घ + ङि नवन् + शस् $place ।\n")
    }

    @Test fun `a verb of change changes a place inside a name`() {
        gives("कोश(राम: कोश(अर्घ: एकादश))", house + "गृह-कोश + ङस् राम + ङस् अर्घ + अम् एक + टा $grow ।\nगृह-कोश + अम् $print ।\n")
        gives("कोश(अर्घ: नवन्)", house + "आम्र + ङस् अर्घ + सुँ नवन् + जस् भू + लोट् + तिप् ।\nआम्र + अम् $print ।\n")
        gives("कोश(अर्घ: सप्त)", house + "आम्र + ङस् अर्घ + ङसिँ त्रि + शस् अप + णीञ् + लोट् + सिप् ।\nआम्र + अम् $print ।\n")
        gives("[नवन्, द्वि]", table + "क्रम + ङस् प्रथम + सुँ सदस्य + सुँ नवन् + जस् भू + लोट् + तिप् ।\nक्रम + अम् $print ।\n")
        gives("कोश(अर्घ: द्वादश)", house + "यावत् आम्र + ङस् अर्घ + सुँ द्वि + दशन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् " +
            "आम्र + ङस् अर्घ + अम् एक + टा $grow ।\nआम्र + अम् $print ।\n")
        gives("कोश(अर्घ: एकादश)", house + "एक + अम् $print ततः आम्र + ङस् अर्घ + अम् एक + टा $grow ततः आम्र + अम् $print ।\n")
    }

    @Test fun `a list of kośas gives the plural of a key`() {
        gives("[दशन्, दशन्]", goods + "वस्तु + ङस् अर्घ + शस् $print ।\n")
        gives("विंशतिः", goods + "वस्तु + ङस् अर्घ + आम् योग + अम् $print ।\n")
        gives("दशन्", goods + "वस्तु + ङस् द्वि + तीय + ङस् सदस्य + ङस् अर्घ + अम् $print ।\n")
        fails("MEMBER_NOT_CHOSEN", goods + "वस्तु + ङस् अर्घ + अम् $print ।\n")
    }

    @Test fun `a later stage may read inside फल or hand it to a procedure`() {
        gives("त्रि", table + "सारणी + ङसिँ द्वि + तीय + ङि मूल्य + अम् $take ततः फल + ङसिँ प्रथम + ङि मूल्य + अम् $take ।\n")
        gives("पञ्च", procedure("अवरोह", "सङ्ख्या", "घटक + ङसिँ एक + अम् अप + णीञ् + लोट् + सिप्") +
            "सप्तन् + शस् अवरोह + टा $do_ ततः फल + अम् अवरोह + टा $do_ ततः फल + अम् $print ।\n")
    }

    private val schema = "अर्घ + सुँ भार + सुँ च विवरण + ङस् क्षेत्र + जस् असँ + लट् + झि ।\n"
    private val price = "विवरण + मतुप् + ङस् अर्घ + सुँ दशन् + जस् असँ + लट् + तिप् ।\n"
    private val weight = "विवरण + मतुप् + ङस् भार + सुँ त्रि + जस् असँ + लट् + तिप् ।\n"
    private fun show(type: String) = procedure("दर्शन", type, "घटक + ङस् अर्घ + अम् $print")

    @Test fun `a procedure takes a kośa or a record of a schema`() {
        gives("दशन्", show("कोश") + house + "आम्र + अम् दर्शन + टा $do_ ।\n")
        gives("कोश(राम: कोश(अर्घ: नवन्))", procedure("दर्शन", "कोश", "घटक + ङस् राम + ङस् अर्घ + ङि नवन् + शस् $place") +
            house + "गृह-कोश + अम् दर्शन + टा $do_ ।\n")
        gives("दशन्", schema + show("विवरण") + price + weight + "विवरण + मतुप् + अम् दर्शन + टा $do_ ।\n")
        gives("दशन्", schema + show("कोश") + price + weight + "विवरण + मतुप् + अम् दर्शन + टा $do_ ।\n")
        // What the procedure sets is its own: the caller's kośa stays.
        gives("कोश(अर्घ: दशन्)", procedure("दर्शन", "कोश", "घटक + ङस् अर्घ + सुँ नवन् + जस् भू + लोट् + तिप्") +
            house + "आम्र + अम् दर्शन + टा $do_ ततः आम्र + अम् $print ।\n")
    }

    @Test fun `another value, a missing field and an unknown schema are refused`() {
        fails("PROCEDURE_ARGUMENT_TYPE_MISMATCH", show("कोश") + "पञ्चन् + शस् दर्शन + टा $do_ ।\n")
        fails("PROCEDURE_ARGUMENT_TYPE_MISMATCH", schema + show("विवरण") + house + "आम्र + अम् दर्शन + टा $do_ ।\n")
        fails("PROCEDURE_ARGUMENT_TYPE_MISMATCH", schema + show("विवरण") + price + "विवरण + मतुप् + अम् दर्शन + टा $do_ ।\n")
        fails("UNKNOWN_SCHEMA", show("अबकड") + house + "आम्र + अम् दर्शन + टा $do_ ।\n")
    }

    @Test fun `a module keeps the schema of an input`() {
        val metadata = PaniniModuleMetadata(moduleName = "m", className = "M", procedures = listOf(PaniniExportedProcedure("दर्शन", "p", null,
            listOf(PrakriyaParameter("घटक", PrakriyaValueType.RUPA, schema = "विवरण"), PrakriyaParameter("अङ्क", PrakriyaValueType.SANKHYA)), null, null)))
        assertEquals(metadata, PaniniModuleMetadataCodec.decode(PaniniModuleMetadataCodec.encode(metadata)))
    }

    /** Each call once saw every temporary name of all its callers, so a deep call took minutes. */
    @Test fun `a deep recursion ends with the right value`() {
        val down = procedure("अवरोह", "सङ्ख्या", "यदि घटक + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि " +
            "घटक + ङसिँ एक + अम् अप + णीञ् + लोट् + सिप् ततः फल + अम् अवरोह + टा $do_ अन्यथा घटक + अम् $print")
        gives("शून्यम्", down + "त्रि + शत + अम् अवरोह + टा $do_ ।\n")
    }
}
