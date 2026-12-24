package dev.panini.compiler

import dev.panini.execution.Documents
import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.PrintStream
import kotlin.io.path.createTempDirectory
import kotlin.test.Test
import kotlin.test.assertEquals

/** projects/aya-vyaya, a program of several files that reads and writes documents, and what writing it showed to be missing. */
class AccountBookTest {
    private fun project(): File = createTempDirectory("aya-vyaya").toFile().also { File("projects/aya-vyaya").copyRecursively(it) }

    @Test
    fun `the account book gives one report in both backends`() {
        val read = project()
        val results = PaniniVM().evalFile(File(read, "mukhya.pvm"))
        assertEquals(emptyList(), results.filterIsInstance<ExecutionResult.Failure>().map { it.message })
        val printed = results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }

        val made = project()
        val sources = made.listFiles()!!.filter { it.extension == "pvm" }.sortedBy { it.name }
            .map { PaniniModuleSource(it.name, it.readText(), it.name == "mukhya.pvm") }
        val artifact = BytecodeCompiler.compileModule(PaniniModuleDescriptor("account_book", sources), "CompiledAccountBook")
        val program = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes(artifact.metadata.className, artifact.bytecode)
        val out = ByteArrayOutputStream()
        val before = System.out
        System.setOut(PrintStream(out, true, "UTF-8"))
        try { Documents.within(made) { program.getMethod("execute").invoke(null) } } finally { System.setOut(before) }
        // Other tests may print meanwhile.
        assertEquals(printed, out.toString("UTF-8").trim().lines().map(String::trim).filter(printed::contains))

        assertEquals("राम चतुःशताधिकद्विसहस्रम् पञ्चसप्तत्यधिकसप्तशतम् पञ्चविंशत्यधिकषट्शताधिकसहस्रम्", printed.single { it.startsWith("राम ") })
        val report = File(read, "विवरण.txt").readText()
        assertEquals(listOf("सीता", "राम", "लक्ष्मण"), report.trim().lines().map { it.substringBefore(':') })
        assertEquals(report, File(made, "विवरण.txt").readText())
    }

    private var counter = 0

    private fun gives(expected: String, source: String) {
        val result = PaniniVM().evalScript(source).last()
        assertEquals(expected, (result as? ExecutionResult.Success)?.value, "$source -> $result")
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, "AccountBookPart" + counter++).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        assertEquals(expected, values.getValue("LastResult").toDisplayText(), source)
    }

    private val print = "मुद्र् + णिच् + लोट् + सिप्"
    private val place = "स्था + णिच् + लोट् + सिप्"
    private val words = "राम + सुँ वन + सुँ पुष्प + सुँ वन + सुँ च इति पद-सूची + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    @Test
    fun `a member is taken out of a list as a key is out of a kosha`() {
        gives("[राम, पुष्प]", words + "पद-सूची + ङसिँ वन + अम् निस् + हृ + लोट् + सिप् ।")
        gives("[वन, वन]", words + "पद-सूची + ङसिँ राम + अम् पुष्प + अम् च निस् + हृ + लोट् + सिप् ।")
        gives("[राम, वन, पुष्प, वन]", words + "पद-सूची + ङसिँ सीता + अम् निस् + हृ + लोट् + सिप् अन्यथा पद-सूची + अम् $print ।")
        gives("[एक, पञ्चन्]", "एक + सुँ त्रि + जस् पञ्चन् + जस् च इति अङ्क-सूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "अङ्क-सूची + ङसिँ त्रि + शस् निस् + हृ + लोट् + सिप् ।")
    }

    @Test
    fun `several placings may be a prior action`() = gives("कोश(लाभ: त्रि, व्यय: एक)",
        "कोश + ङस् लाभ + ङि त्रि + शस् व्यय + ङि एक + अम् च स्था + णिच् + क्त्वा मूल्य-कोश + ङि $place ।\nमूल्य-कोश + अम् $print ।")

    @Test
    fun `a fallback may follow a chain`() = gives("सीता",
        "पद-सूची + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "पद-सूची + ङसिँ प्रथम + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ततः $print अन्यथा सीता + अम् $print ।")

    @Test
    fun `a cause may be written with its tva apart`() = gives("सीता",
        "ऊन + त्व + ङसिँ न सिध् + श्यन् + लट् + तिप् अन्यथा ऊनत्व + ङसिँ सीता + अम् $print ।")

    @Test
    fun `an empty list may be declared to be of koshas`() = gives("शून्यम्",
        "वस्तु + सुँ नाम कोश + आम् सूची + सुँ असँ + लट् + तिप् ।\nवस्तु + ङस् राशि + आम् योग + अम् $print ।")

    @Test
    fun `a procedure returns a value worked out in the sentence`() = gives("द्वे",
        "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nगण-सूची + सुँ नाम मान + सुँ सूची + सुँ असँ + लट् + तिप् ।\n" +
            "फल + सुँ गण-सूची + ङस् योग + सुँ असँ + लट् + तिप् ॥\n" +
            "एक + सुँ एक + सुँ च इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "क्रम + अम् गणन + टा डुकृञ् + उ + लोट् + सिप् ततः $print ।")

    @Test
    fun `a member of a list is placed in a kosha and a sum under a compound name`() {
        gives("कोश(जन: राम)", words + "कोश + ङस् जन + ङि पद-सूची + ङस् प्रथम + अम् सदस्य + अम् $place ।")
        gives("चत्वारि", "कोश + ङस् राशि + ङि त्रि + शस् स्था + णिच् + क्त्वा रत्न + ङि $place ।\n" +
            "रत्न + सुँ इति वस्तु + सुँ नाम कोश + आम् सूची + सुँ असँ + लट् + तिप् ।\nवस्तु + ङस् राशि + आम् योग + अम् सर्व-राशि + ङि $place ।\nसर्व-राशि + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।")
    }
}
