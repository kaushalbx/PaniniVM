package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** A wrong declaration is a coded failure in Sanskrit and English, never a host exception. */
class DeclarationDiagnosticsTest {
    private val call = "द्वि + औट् योग + टा डुकृञ् + उ + लोट् + सिप् ।"
    private val number = "सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n"

    private fun code(source: String): String? {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last(), source)
        assertTrue(failure.message.any { it in '\u0900'..'\u097F' }, failure.message)
        return failure.diagnostic?.code
    }

    @Test fun `a parameter declared twice`() = assertEquals("DUPLICATE_PARAMETER", code(
        "योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + सुँ नाम मान + $number" + "वाम + सुँ नाम मान + $number" +
            "वाम + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n$call"))

    @Test fun `a schema that names one field twice`() = assertEquals("RESULT_SCHEMA_DUPLICATE_FIELDS", code(
        "विभाग + ङस् क्षेत्र + जस् भाग + सुँ भाग + सुँ च असँ + लट् + झि ।\n" + "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"))

    @Test fun `two schemas of one name`() {
        assertEquals("CONFLICTING_SCHEMA", runCatching {
            PrakriyaRegistry().apply {
                registerSchema(TaddhitaStructSchema("विभाग", listOf("भाग")))
                registerSchema(TaddhitaStructSchema("विभाग", listOf("शेष")))
            }
        }.exceptionOrNull().let { assertIs<PvmSemanticException>(it).diagnostic.code })
    }

    @Test fun `domains that inherit from each other`() {
        assertEquals("CYCLIC_DOMAIN", runCatching {
            PrakriyaRegistry().apply {
                registerInheritance(InheritanceRelation("अ", "आ"))
                registerInheritance(InheritanceRelation("आ", "अ"))
            }
        }.exceptionOrNull().let { assertIs<PvmSemanticException>(it).diagnostic.code })
    }
}
