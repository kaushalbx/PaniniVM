package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class PvmRangeDefinitionTest {
    @Test
    fun `procedure choice uses the range active at each call`() {
        val source = """
            चयन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            सङ्ख्या + अम् चिञ् + श्नु + लोट् + सिप् ॥
            एक + ङसिँ एक + अम् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            चयन + टा डुकृञ् + उ + लोट् + सिप् ।
            द्वि + भ्याम् द्वि + औट् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            चयन + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals(listOf(1L, 2L), results.filterIsInstance<ExecutionResult.Success>()
            .map { (it.typedValue as SanskritValue.Sankhya).value })
    }

    @Test
    fun `lotto example uses natural choice and exclusion morphology`() {
        val results = PaniniVM().evalFile(File("examples/arithmetic/lotto_guesser.pvm"))

        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        val successes = results.filterIsInstance<ExecutionResult.Success>()
        val main = successes.mapNotNull { it.typedValue as? SanskritValue.Suchi }.last()
        val bonus = successes.mapNotNull { it.typedValue as? SanskritValue.Sankhya }.last()
        val mainNumbers = main.items.map { assertIs<SanskritValue.Sankhya>(it).value }
        assertEquals(6, mainNumbers.distinct().size)
        assertTrue(bonus.value !in mainNumbers)
        assertTrue((mainNumbers + bonus.value).all { it in 1L..48L })
    }

    @Test
    fun `parses one scoped inclusive range`() {
        val statement = PvmScript.parse("एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।").single()
        val definition = assertIs<PvmScriptStatement.RangeDefinition>(statement, statement.toString())

        assertEquals(1L, definition.range.minimum.value)
        assertEquals(10L, definition.range.maximum.value)
    }

    @Test
    fun `range references follow declaration order rather than the last declaration in the script`() {
        val results = PaniniVM().evalScript("""
            एक + ङसिँ एक + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            सङ्ख्या + अम् चिञ् + श्नु + लोट् + सिप् ।
            द्वि + भ्याम् द्वि + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            सङ्ख्या + अम् चिञ् + श्नु + लोट् + सिप् ।
        """.trimIndent())
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        assertEquals(listOf(1L, 2L), results.filterIsInstance<ExecutionResult.Success>()
            .mapNotNull { (it.typedValue as? SanskritValue.Sankhya)?.value })
    }

    @Test
    fun `locative upper bound is rejected as a range declaration`() {
        val source = "एक + ङसिँ दशन् + सुप् इति सीमा + सुँ असँ + लट् + तिप् ।"

        assertFailsWith<IllegalArgumentException> { PvmScript.parse(source) }
        assertTrue(PrakriyaScriptValidator.validate(source).any { "पर्यन्त" in it.message })
    }

    @Test
    fun `scoped range drives choice and quoted output but not ordinary printing`() {
        val results = PaniniVM().evalScript(
            """
            एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            सङ्ख्या + अम् चिञ् + श्नु + लोट् + सिप् ततः रहस्य + ङे दा + लोट् + सिप् ।
            सङ्ख्या + अम् स्था + णिच् + लोट् + सिप् इति मुद्र् + णिच् + लोट् + सिप् ।
            समाप्ताः + अम् मुद्र् + णिच् + लोट् + सिप् ।
            """.trimIndent(),
        )
        val successes = results.filterIsInstance<ExecutionResult.Success>()

        assertTrue(assertIs<SanskritValue.Sankhya>(successes.first().typedValue).value in 1L..10L)
        assertEquals(
            listOf("एकतः दशपर्यन्तं सङ्ख्याम् स्थापय", "समाप्ताः"),
            successes.filter { it.outputKind == OutputKind.CONSOLE }.map { it.value },
        )
    }

    @Test
    fun `exclusion absolutive removes collection values from range choice`() {
        val results = PaniniVM().evalScript(
            """
            एक + ङसिँ द्वि + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            एक + अम् क्षिप् + णिच् + लोट् + सिप् ततः क्षिप् + घञ् + ङस् फल + अम् क्रम + ङि स्था + णिच् + लोट् + सिप् ।
            क्रम + अम् वृज् + णिच् + क्त्वा चिञ् + श्नु + लोट् + सिप् ।
            """.trimIndent(),
        )

        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        val choice = results.filterIsInstance<ExecutionResult.Success>().last()
        assertEquals(2L, assertIs<SanskritValue.Sankhya>(choice.typedValue).value)
    }
}
