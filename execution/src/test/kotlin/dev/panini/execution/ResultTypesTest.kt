package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class ResultTypesTest {
    private val declares = "परीक्षण + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।\n" +
        "अङ्क + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n"
    private val call = "द्वि + औट् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।"
    private val test = "यदि अङ्क + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तर्हि"
    private fun gives(value: String) = "फल + सुँ $value + सुँ असँ + लट् + तिप्"

    private val choice = "यदि एक + सुँ द्वि + भ्याम् न्यून + सुँ असँ + लट् + तिप्"
    private val addTwo = "ततः द्वि + औट् च युज् + णिच् + लोट् + सिप् ।"

    private fun codes(source: String) = PrakriyaScriptValidator.validate(source).map { it.code }
        .filter { it == "RESULT_TYPE_MISMATCH" || it == "PIPELINE_TYPE_MISMATCH" }

    @Test fun `a branch that returns another type than declared is reported, and its call fails`() {
        val source = "$declares$test ${gives("सत्य")} अन्यथा ${gives("एक")} ॥\n"
        assertEquals(listOf("RESULT_TYPE_MISMATCH"), codes(source))
        assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source + call).last())
    }

    @Test fun `declared types, unknown words and conditions are sound`() {
        assertEquals(emptyList(), codes("$declares$test ${gives("द्वि")} अन्यथा ${gives("अङ्क")} ॥\n"))
        assertEquals(emptyList(), codes("${declares}यदि ${gives("सत्य")} तर्हि ${gives("एक")} अन्यथा ${gives("द्वि")} ॥\n"))
    }

    private val list = "एक + सुँ द्वि + औ च इति अङ्कसूची + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
    private val sort = "अङ्कसूची + अम् अनु + क्रमुँ + णिच् + लोट् + सिप्"
    private val sum = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप्"

    @Test fun `a list cannot enter a sum, and running it fails`() {
        val source = "$list$sort $addTwo"
        assertEquals(listOf("PIPELINE_TYPE_MISMATCH"), codes(source))
        assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
    }

    @Test fun `one branch that does not fit is enough`() {
        assertEquals(listOf("PIPELINE_TYPE_MISMATCH"), codes("$list$choice तर्हि $sum अन्यथा $sort $addTwo"))
        assertEquals(emptyList(), codes("$list$choice तर्हि $sum अन्यथा $sum $addTwo"))
    }

    @Test fun `a number enters a sum`() {
        val source = "त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् $addTwo"
        assertEquals(emptyList(), codes(source))
        assertIs<ExecutionResult.Success>(PaniniVM().evalScript(source).last())
    }

    @Test fun `no example has a mismatch`() {
        val root = generateSequence(File("").absoluteFile) { it.parentFile }.first { File(it, "examples").isDirectory }
        assertEquals(emptyList(), listOf("examples", "projects").flatMap { File(root, it).walkTopDown().filter { f -> f.extension == "pvm" }.toList() }
            .flatMap { file -> codes(file.readText()).map { "${file.name}: $it" } })
    }
}
