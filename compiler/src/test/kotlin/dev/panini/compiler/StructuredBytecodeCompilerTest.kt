package dev.panini.compiler

import dev.panini.execution.SanskritValue
import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import org.objectweb.asm.ClassReader
import org.objectweb.asm.ClassVisitor
import org.objectweb.asm.Label
import org.objectweb.asm.MethodVisitor
import org.objectweb.asm.Opcodes.ASM9
import org.objectweb.asm.Opcodes.GOTO
import org.objectweb.asm.Opcodes.IFEQ
import org.objectweb.asm.Opcodes.ALOAD
import java.io.File
import java.lang.reflect.InvocationTargetException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith
import kotlin.test.assertIs

class StructuredBytecodeCompilerTest {
    @Test fun `compiled procedure rejects script level virama with source diagnostics`() {
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वि + रमुँ + लोट् + सिप् ॥
            परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val failure = assertFailsWith<CompilerUnsupportedException> {
            BytecodeCompiler.compile(source, "ProcedureCannotHaltScript")
        }
        val diagnostic = assertNotNull(failure.diagnostic)
        assertEquals("SCRIPT_STOP_IN_PROCEDURE", diagnostic.code)
        assertNotNull(diagnostic.span)
    }

    @Test fun `explicit display object is not duplicated by a preceding sequence result`() {
        val source = "एक + अम् द्वि + औट् च युज् + लोट् + सिप् ततः नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals("नवन्", (interpreted.last() as ExecutionResult.Success).value)
        assertEquals("नवन्", compileAndInspect(source, "CompiledExplicitSequenceDisplay")
            .values.getValue("LastResult").toDisplayText())
    }

    @Test fun `pronoun assignment remains live across action connectors`() {
        for ((index, assignment) in listOf("दा + क्त्वा", "दा + लोट् + सिप् ततः").withIndex()) {
            val source = """
                परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
                द्वि + औट् तद् + ङे $assignment तद् + अम् मुद्र् + णिच् + लोट् + सिप् ॥
                नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
            """.trimIndent()
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
            assertEquals("द्वि", (interpreted.last() as ExecutionResult.Success).value)
            assertEquals("द्वि", compileAndInspect(source, "CompiledLivePronounChain$index")
                .values.getValue("LastResult").toDisplayText())
        }
    }

    @Test fun `prior action pronouns preserve explicit objects and omitted result display`() {
        for ((index, objectPhrase) in listOf("", "तद् + अम्").withIndex()) {
            val source = """
                परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                मान + सुँ सूची + सुँ असँ + लट् + तिप् ।
                तद् + ङस् सङ्ख्या + शस् युज् + णिच् + क्त्वा $objectPhrase मुद्र् + णिच् + लोट् + सिप् ॥
                एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
                सूची + अम् परीक्षण + टा कृ + लोट् + सिप् ।
            """.trimIndent()
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
            val expected = (interpreted.last() as ExecutionResult.Success).value
            if (index == 0) assertTrue(interpreted.filterIsInstance<ExecutionResult.Success>().any {
                (it.typedValue as? SanskritValue.Sankhya)?.value == 6L
            }, interpreted.toString())
            else assertEquals("[एक, द्वि, त्रि]", expected)
            assertEquals(expected, compileAndInspect(source, "CompiledPriorPronouns$index")
                .values.getValue("LastResult").toDisplayText())
        }
    }

    @Test fun `genitive pronoun preserves ordinal and final member selection`() {
        for ((index, selector) in listOf("द्वि + तीय + अम्", "अन्तिम + अम्").withIndex()) {
            val source = """
                परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                मान + सुँ सूची + सुँ असँ + लट् + तिप् ।
                तद् + ङस् $selector उद् + हृ + लोट् + सिप् ॥
                एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
                सूची + अम् परीक्षण + टा कृ + लोट् + सिप् ।
            """.trimIndent()
            val expected = if (index == 0) 2L else 3L
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
            assertEquals(expected, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Sankhya).value)
            assertEquals(expected, (compileAndInspect(source, "CompiledPronounMember$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test fun `coordinated pronouns remain two participants referencing one antecedent`() {
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            तद् + अम् तद् + अम् च युज् + लोट् + सिप् ॥
            नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals(18L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Sankhya).value)
        assertEquals(18L, (compileAndInspect(source, "CompiledCoordinatedPronouns")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test fun `pronoun values bind through named procedure slots`() {
        val source = """
            दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मूल्य + अम् एक + अम् च युज् + लोट् + सिप् ॥
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मूल्य + ङि तद् + अम् दर्शन + टा कृ + लोट् + सिप् ॥
            नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals(10L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Sankhya).value)
        assertEquals(10L, (compileAndInspect(source, "CompiledNamedPronoun")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test fun `callee pronouns do not capture dynamic caller participants`() {
        val source = """
            दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            तद् + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            द्वि + औट् दर्शन + टा कृ + लोट् + सिप् ॥
            नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals("द्वि", (interpreted.last() as ExecutionResult.Success).value)
        assertEquals("द्वि", compileAndInspect(source, "CompiledPronounBoundary")
            .values.getValue("LastResult").toDisplayText())
    }

    @Test fun `implicit branch pronoun returns its participant rather than literal text`() {
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि तद् + सुँ असँ + लट् + तिप् अन्यथा द्वि + औ असँ + लट् + तस् ॥
            नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals(9L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Sankhya).value)
        assertEquals(9L, (compileAndInspect(source, "CompiledImplicitPronoun")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test fun `compiled pronouns reject missing and ambiguous participants`() {
        val missing = assertFailsWith<CompilerUnsupportedException> {
            CompilerFrontend.lower("तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "MissingPronoun")
        }
        val missingDiagnostic = assertNotNull(missing.diagnostic)
        assertEquals("MISSING_ANTECEDENT", missingDiagnostic.code)
        assertEquals(dev.panini.vyakaranam.ast.DocumentSourceSpan(0, 9), missingDiagnostic.span)
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            तद् + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            नवन् + शस् द्वि + औट् च परीक्षण + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val failure = assertFailsWith<CompilerUnsupportedException> {
            CompilerFrontend.lower(source, "AmbiguousPronoun")
        }
        assertTrue(failure.message.orEmpty().contains("Ambiguous तद् antecedent"), failure.toString())
        val ambiguousDiagnostic = assertNotNull(failure.diagnostic)
        assertEquals("AMBIGUOUS_ANTECEDENT", ambiguousDiagnostic.code)
        assertNotNull(ambiguousDiagnostic.span)
    }

    @Test fun `local pronouns preserve participant identity through assignment and predicates`() {
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            यावत् तद् + सुँ नवन् + भिस् सम + सुँ असँ + लट् + तिप् तावत् द्वि + औट् तद् + ङे दा + लोट् + सिप् ।
            यदि तद् + सुँ द्वि + भ्याम् सम + सुँ असँ + लट् + तिप् तर्हि तद् + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा एक + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals("द्वि", compileAndInspect(source, "CompiledLocalPronouns")
            .values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `procedure arguments read derived named values instead of their base bindings`() {
        val source = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            निवेश + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            निवेश + अम् एक + अम् च युज् + लोट् + सिप् ॥
            पञ्चन् + शस् मान + ङि स्था + णिच् + लोट् + सिप् ।
            नवन् + शस् मान + त्व + ङि स्था + णिच् + लोट् + सिप् ।
            मान + त्व + अम् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        assertEquals(10L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue
            as SanskritValue.Sankhya).value)
        assertEquals(10L, (compileAndInspect(source, "CompiledDerivedNamedArgument")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `derived parameter names remain distinct through positional and named calls`() {
        val procedure = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मान + त्व + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मान + अम् मान + त्व + अम् च वि + युज् + लोट् + सिप् ॥
        """.trimIndent()
        val calls = listOf("नवन् + शस् द्वि + औट् च परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।",
            "मान + त्व + ङि द्वि + औट् मान + ङि नवन् + शस् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।")
        for ((index, call) in calls.withIndex()) {
            val source = procedure + "\n" + call
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it !is ExecutionResult.Success }, interpreted.toString())
            assertEquals(7L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue
                as SanskritValue.Sankhya).value)
            assertEquals(7L, (compileAndInspect(source, "CompiledDerivedParameter$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `truth field predicates do not read a same named outer state`() {
        for ((index, case) in listOf("सत्य" to 5L, "असत्य" to 0L).withIndex()) {
            val source = """
                सत्य + अम् अवस्था + ङि स्था + णिच् + लोट् + सिप् ।
                गुण + मतुप् + ङस् अवस्था + सुँ ${case.first} + सुँ असँ + लट् + तिप् ।
                यदि गुण + मतुप् + ङस् अवस्था + सुँ असँ + लट् + तिप्
                तर्हि द्वि + औट् त्रि + शस् च युज् + लोट् + सिप्
                अन्यथा शून्य + अम् शून्य + अम् च युज् + लोट् + सिप् ।
            """.trimIndent()
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertTrue(interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue is SanskritValue.Sankhya,
                interpreted.toString())
            assertEquals(case.second, (interpreted.filterIsInstance<ExecutionResult.Success>()
                .last().typedValue as SanskritValue.Sankhya).value)
            assertEquals(case.second, (compileAndInspect(source, "CompiledTruthField$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
            val negated = source.replace("अवस्था + सुँ असँ", "अवस्था + सुँ न असँ")
            val expectedNegated = if (case.second == 5L) 0L else 5L
            assertEquals(expectedNegated, (PaniniVM().evalScript(negated)
                .filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Sankhya).value)
            assertEquals(expectedNegated, (compileAndInspect(negated, "CompiledNegatedTruthField$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
            val loop = source.substringBefore("यदि") + "द्वि + कृत्वसुच् यावत् गुण + मतुप् + ङस् अवस्था + सुँ असँ + लट् + तिप् " +
                "तावत् द्वि + औट् त्रि + शस् च युज् + लोट् + सिप् ।"
            val outcome = PaniniVM().evalScript(loop).filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Rupa
            assertEquals(if (case.second == 5L) 2L else 0L,
                (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
            assertEquals(outcome, compileAndInspect(loop, "CompiledTruthFieldLoop$index").values.getValue(CompilerIrLowering.LOOP_RECORD))
            val invalid = source.replace("अवस्था + सुँ ${case.first} + सुँ", "अवस्था + सुँ द्वि + औ")
            assertTrue(PaniniVM().evalScript(invalid).last() is ExecutionResult.Failure)
            assertFailsWith<InvocationTargetException> {
                compileAndInspect(invalid, "CompiledInvalidTruthField$index")
            }
        }
    }

    @Test
    fun `bounded field conditions preserve loop counts and reject missing references`() {
        val declarations = """
            शब्द + त्व + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।
            गुण + मतुप् + ङस् मान + सुँ शब्द + त्व + सुँ असँ + लट् + तिप् ।
        """.trimIndent()
        fun program(standard: String) = declarations + "\nद्वि + कृत्वसुच् यावत् " +
            "गुण + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + सुँ $standard सम + सुँ असँ + लट् + तिप् " +
            "तावत् द्वि + औट् त्रि + शस् च युज् + लोट् + सिप् ।"
        for ((index, case) in listOf("नवन् + भिस्" to 2L, "अष्टन् + भिस्" to 0L).withIndex()) {
            val source = program(case.first)
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            val outcome = interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue as SanskritValue.Rupa
            assertEquals(case.second, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
            assertEquals(outcome, compileAndInspect(source, "CompiledFieldLoop$index").values.getValue(CompilerIrLowering.LOOP_RECORD))
        }
        val missing = program("नवन् + भिस्").replace("मान + मतुप्", "अन्य + मतुप्")
        assertTrue(PaniniVM().evalScript(missing).last() is ExecutionResult.Failure)
        assertFailsWith<InvocationTargetException> { compileAndInspect(missing, "CompiledMissingLoopField") }
    }

    @Test
    fun `embedded nested field comparisons select the same branch in both backends`() {
        val declarations = """
            शब्द + त्व + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।
            गुण + मतुप् + ङस् मान + सुँ शब्द + त्व + सुँ असँ + लट् + तिप् ।
        """.trimIndent()
        for ((index, case) in listOf("नवन् + भिस्" to 5L, "अष्टन् + भिस्" to 0L).withIndex()) {
            val source = declarations + "\nयदि गुण + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + सुँ ${case.first} सम + सुँ असँ + लट् + तिप् " +
                "तर्हि द्वि + औट् त्रि + शस् च युज् + लोट् + सिप् अन्यथा शून्य + अम् शून्य + अम् च युज् + लोट् + सिप् ।"
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(case.second, (interpreted.filterIsInstance<ExecutionResult.Success>()
                .last().typedValue as SanskritValue.Sankhya).value)
            assertEquals(case.second, (compileAndInspect(source, "CompiledFieldCondition$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
        val lazyAlternate = declarations + "\nयदि गुण + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + सुँ नवन् + भिस् सम + सुँ असँ + लट् + तिप् " +
            "तर्हि द्वि + औट् त्रि + शस् च युज् + लोट् + सिप् " +
            "अन्यथा यदि अनुपस्थित + मतुप् + ङस् मूल्य + सुँ नवन् + भिस् सम + सुँ असँ + लट् + तिप् " +
            "तर्हि शून्य + अम् शून्य + अम् च युज् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(lazyAlternate)
        assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
        assertEquals(5L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue
            as SanskritValue.Sankhya).value)
        assertEquals(5L, (compileAndInspect(lazyAlternate, "CompiledLazyFieldAlternate")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `disconnected embedded fields cannot become literal arithmetic operands`() {
        val source = "गुण + मतुप् + ङस् न मूल्य + अम् एक + अम् च युज् + लोट् + सिप् ।"
        val interpreted = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).single())
        assertEquals("ATTRIBUTE_REFERENCE_DISCONNECTED", assertNotNull(interpreted.diagnostic).code)

        val compiled = assertFailsWith<CompilerUnsupportedException> {
            BytecodeCompiler.compile(source, "RejectedDisconnectedField")
        }
        assertEquals(interpreted.diagnostic, compiled.diagnostic)
    }

    @Test
    fun `multiple and nested field operands resolve independently`() {
        val declarations = """
            गुण + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।
            शब्द + त्व + मतुप् + ङस् मूल्य + सुँ द्वि + औ असँ + लट् + तिप् ।
            गुण + मतुप् + ङस् मान + सुँ शब्द + त्व + सुँ असँ + लट् + तिप् ।
        """.trimIndent()
        val operations = listOf(
            "गुण + मतुप् + ङस् मूल्य + अम् शब्द + त्व + मतुप् + ङस् मूल्य + अम् च युज् + लोट् + सिप्" to 11L,
            "गुण + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + अम् एक + अम् च युज् + लोट् + सिप्" to 3L,
        )
        for ((index, operation) in operations.withIndex()) {
            val source = declarations + "\n${operation.first} ।"
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(operation.second, (interpreted.filterIsInstance<ExecutionResult.Success>()
                .last().typedValue as SanskritValue.Sankhya).value)
            assertEquals(operation.second, (compileAndInspect(source, "CompiledMultipleFieldOperands$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
        val missing = declarations + "\nगुण + मतुप् + ङस् अन्य + अम् एक + अम् च युज् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(missing).last() is ExecutionResult.Failure)
        assertFailsWith<InvocationTargetException> {
            compileAndInspect(missing, "CompiledMissingFieldOperand")
        }
    }

    @Test
    fun `embedded genitive fields supply typed arithmetic and procedure operands`() {
        val declarations = "गुण + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।"
        val arithmetic = "गुण + मतुप् + ङस् मूल्य + अम् एक + अम् च युज् + लोट् + सिप् ।"
        val procedure = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मान + अम् एक + अम् च युज् + लोट् + सिप् ॥
        """.trimIndent()
        val programs = listOf(declarations + "\n" + arithmetic,
            declarations + "\n" + procedure + "\nगुण + मतुप् + ङस् मूल्य + अम् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।")
        for ((index, source) in programs.withIndex()) {
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(10L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue
                as SanskritValue.Sankhya).value)
            assertEquals(10L, (compileAndInspect(source, "CompiledEmbeddedFieldOperand$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `nested retrieval works inside procedures branches and repetitions`() {
        val declarations = """
            शब्द + त्व + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।
            गुण + मतुप् + ङस् मान + सुँ शब्द + त्व + सुँ असँ + लट् + तिप् ।
        """.trimIndent()
        val query = "गुण + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप्"
        val procedure = """
            परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            $query ॥
        """.trimIndent()
        val programs = listOf(
            declarations + "\n" + procedure + "\nपरीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।",
            declarations + "\nयदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि $query अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।",
            declarations + "\nद्वि + कृत्वसुच् $query ।",
        )
        for ((index, source) in programs.withIndex()) {
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(9L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue
                as SanskritValue.Sankhya).value)
            assertEquals(9L, (compileAndInspect(source, "CompiledScopedGenitiveQuery$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `field retrieval does not discard negation participants or verb morphology`() {
        val query = "गुण + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
        for ((index, invalid) in listOf(
            query.replace("ग्रहँ", "न ग्रहँ"),
            query.replace("ग्रहँ", "द्वि + औट् ग्रहँ"),
            query.replace("लोट् + सिप्", "लट् + तिप्"),
            query.replace("मूल्य + अम्", "मूल्य + सुँ"),
        ).withIndex()) {
            val interpreted = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(invalid).single())
            val interpretedDiagnostic = assertNotNull(interpreted.diagnostic)
            assertTrue(interpretedDiagnostic.code.startsWith("ATTRIBUTE_ACCESS_"))
            val failure = assertFailsWith<IllegalArgumentException> {
                BytecodeCompiler.compile(invalid, "RejectedIncompleteFieldQuery$index")
            }
            assertTrue(failure.message.orEmpty().contains("retrieval"), failure.message)
            val compiledDiagnostic = assertNotNull((failure as? CompilerUnsupportedException)?.diagnostic)
            assertEquals(interpretedDiagnostic.code, compiledDiagnostic.code)
            assertEquals(interpretedDiagnostic.span, compiledDiagnostic.span)
        }
    }

    @Test
    fun `nested genitive retrieval follows derived references through compiler IR`() {
        val declarations = """
            शब्द + मतुप् + ङस् मूल्य + सुँ पञ्चन् + जस् असँ + लट् + तिप् ।
            शब्द + त्व + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।
            गुण + मतुप् + ङस् मान + सुँ शब्द + त्व + सुँ असँ + लट् + तिप् ।
        """.trimIndent()
        val source = declarations + "\nगुण + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledNestedDerivedReference")
        assertEquals(9L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        val longer = declarations + "\nक्रम + मतुप् + ङस् मान + सुँ गुण + सुँ असँ + लट् + तिप् ।\n" +
            "क्रम + मतुप् + ङस् मान + मतुप् + ङस् मान + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
        assertEquals(PaniniVM().evalScript(longer).filterIsInstance<ExecutionResult.Success>().last().typedValue,
            compileAndInspect(longer, "CompiledLongGenitiveChain").values.getValue("LastResult"))
        val absentFinal = source.replace("मूल्य + अम्", "अन्य + अम्")
        assertEquals(SanskritValue.Lopa, compileAndInspect(absentFinal, "CompiledNestedAbsentField")
            .values.getValue("LastResult"))
        val absentIntermediate = source.replace("मान + मतुप्", "अन्य + मतुप्")
        assertTrue(PaniniVM().evalScript(absentIntermediate).last() is ExecutionResult.Failure)
        assertFailsWith<InvocationTargetException> {
            compileAndInspect(absentIntermediate, "CompiledNestedAbsentReference")
        }
        val scalarIntermediate = source.replace("मान + सुँ शब्द + त्व + सुँ", "मान + सुँ द्वि + औ")
        assertTrue(PaniniVM().evalScript(scalarIntermediate).last() is ExecutionResult.Failure)
        assertFailsWith<InvocationTargetException> {
            compileAndInspect(scalarIntermediate, "CompiledNestedScalarReference")
        }
    }

    @Test
    fun `asserted derived nominal values retain their reference identity`() {
        val source = """
            गुण + मतुप् + ङस् मान + सुँ शब्द + त्व + सुँ असँ + लट् + तिप् ।
            गुण + मतुप् + ङस् मान + अम् ग्रहँ + श्ना + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
        val expected = SanskritValue.Shabda("शब्द + त्व")
        assertEquals(expected, interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue)
        assertEquals(expected, compileAndInspect(source, "CompiledDerivedRecordValue")
            .values.getValue("LastResult"))
    }

    @Test
    fun `derived record owners and field names do not alias their base stems`() {
        val declarations = """
            गुण + मतुप् + ङस् मूल्य + सुँ पञ्चन् + जस् असँ + लट् + तिप् ।
            गुण + त्व + मतुप् + ङस् मूल्य + सुँ सप्तन् + जस् असँ + लट् + तिप् ।
            गुण + त्व + मतुप् + ङस् मूल्य + त्व + सुँ नवन् + जस् असँ + लट् + तिप् ।
        """.trimIndent()
        for ((index, case) in listOf(
            "गुण + मतुप् + ङस् मूल्य + अम्" to 5L,
            "गुण + त्व + मतुप् + ङस् मूल्य + अम्" to 7L,
            "गुण + त्व + मतुप् + ङस् मूल्य + त्व + अम्" to 9L,
        ).withIndex()) {
            val source = declarations + "\n${case.first} ग्रहँ + श्ना + लोट् + सिप् ।"
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(case.second, (interpreted.filterIsInstance<ExecutionResult.Success>()
                .last().typedValue as SanskritValue.Sankhya).value)
            assertEquals(case.second, (compileAndInspect(source, "CompiledDerivedRecordIdentity$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `field assertions preserve the preceding action result until explicit retrieval`() {
        val source = """
            द्वि + औट् त्रि + शस् च युज् + लोट् + सिप् ।
            गुण + मतुप् + ङस् मूल्य + सुँ नवन् + जस् असँ + लट् + तिप् ।
            फल + अम् एक + अम् च युज् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
        assertEquals(6L, (interpreted.filterIsInstance<ExecutionResult.Success>().last().typedValue
            as SanskritValue.Sankhya).value)
        val compiled = compileAndInspect(source, "CompiledAssertionPreservesResult")
        assertEquals(6L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(9L, ((compiled.values.getValue("गुण") as SanskritValue.Rupa)
            .fields.getValue("मूल्य") as SanskritValue.Sankhya).value)
        val retrieval = source + "\nगुण + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
        assertEquals(9L, (compileAndInspect(retrieval, "CompiledAssertionRetrievedResult")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(9L, (PaniniVM().evalScript(retrieval).filterIsInstance<ExecutionResult.Success>()
            .last().typedValue as SanskritValue.Sankhya).value)
    }

    @Test
    fun `ambiguous upapada attachment is rejected identically`() {
        // Two instrumentals and one सह: grammar does not say which one सह governs.
        val source = "राम + टा दण्ड + टा सह एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source).last() as ExecutionResult.Failure
        assertEquals("AMBIGUOUS_ATTACHMENT", assertNotNull(interpreted.diagnostic).code)
        val compiled = assertFailsWith<CompilerUnsupportedException> {
            BytecodeCompiler.compile(source, "RejectedAmbiguousAttachment")
        }
        assertEquals("AMBIGUOUS_ATTACHMENT", assertNotNull(compiled.diagnostic).code)
    }

    @Test
    fun `a named slot without an adjacent value takes the one value left, and two leftovers are ambiguous`() {
        val definition = "भेदन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप् ॥\n"
        // वाम + ङि has its value beside it; दक्षिण + ङि takes the single unpaired त्रि + शस्.
        val paired = definition + "त्रि + शस् वाम + ङि द्वि + औट् दक्षिण + ङि भेदन + टा कृ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(paired)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        assertEquals(5L, ((results.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
        assertEquals(5L, (compileAndInspect(paired, "CompiledLeftoverNamedValue")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        // Neither slot has a value beside it and two values are left: distance would be a guess.
        val ambiguous = definition + "द्वि + औट् त्रि + शस् वाम + ङि दक्षिण + ङि भेदन + टा कृ + लोट् + सिप् ।"
        val failure = PaniniVM().evalScript(ambiguous).last() as ExecutionResult.Failure
        assertTrue(failure.message.contains("सम्बन्धसन्देहः"), failure.message)
        assertFailsWith<Exception> { BytecodeCompiler.compile(ambiguous, "RejectedAmbiguousNamedValues") }
    }

    @Test
    fun `two unassigned genitives are an ambiguous procedure domain in both backends`() {
        val source = "गणित + सुँ इति अधिकार + सुँ असँ + लट् + तिप् ।\n" +
            "परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥\n" +
            "गणित + ङस् भाषा + ङस् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source).last() as ExecutionResult.Failure
        assertEquals("AMBIGUOUS_ATTACHMENT", assertNotNull(interpreted.diagnostic, interpreted.message).code)
        val compiled = assertFailsWith<CompilerUnsupportedException> {
            BytecodeCompiler.compile(source, "RejectedAmbiguousDomain")
        }
        assertEquals("AMBIGUOUS_ATTACHMENT", assertNotNull(compiled.diagnostic, compiled.message).code)
    }

    @Test
    fun `unsupported prohibition is rejected rather than silently ignored`() {
        val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "शून्य + अम् राम + अम् शून्य + अम् न भू + लिङ् + तिप् ।\n" +
            "एक + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "वाचन + टा डुकृञ् + उ + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source).last() as ExecutionResult.Failure
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, interpreted.error)
        assertEquals("UNSUPPORTED_PROCEDURE_PROHIBITION", assertNotNull(interpreted.diagnostic).code)
        val compiled = assertFailsWith<CompilerUnsupportedException> {
            BytecodeCompiler.compile(source, "RejectedUnsupportedProhibition")
        }
        assertTrue(compiled.message.orEmpty().contains("Unsupported procedure prohibition"))
        assertEquals("UNSUPPORTED_PROCEDURE_PROHIBITION", assertNotNull(compiled.diagnostic).code)
        assertNotNull(compiled.diagnostic.span)
    }

    @Test
    fun `assignment and lookup keep derived referents separate from base names`() {
        for ((index, suffix) in listOf("मतुप्", "तरप्", "टाप्").withIndex()) {
            val source = "नवन् + शस् मान + ङे दा + लोट् + सिप् ।\n" +
                "एक + अम् मान + $suffix + ङे दा + लोट् + सिप् ।\n" +
                "द्वि + औट् मान + $suffix + ङे दा + लोट् + सिप् ।\n" +
                "मान + $suffix + अम् मुद्र् + णिच् + लोट् + सिप् ।\n" +
                "मान + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            assertEquals("द्वि", (results[3] as ExecutionResult.Success).value)
            assertEquals("नवन्", (results.last() as ExecutionResult.Success).value)
            val compiled = compileAndInspect(source, "CompiledDerivedReferent$index")
            assertEquals(9L, (compiled.values.getValue("मान") as SanskritValue.Sankhya).value)
            assertEquals(2L, (compiled.values.getValue("मान + $suffix") as SanskritValue.Sankhya).value)
            assertEquals((results.last() as ExecutionResult.Success).value,
                compiled.values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `nested procedure prohibition compares resolved parameter values`() {
        for ((index, second) in listOf("एक + अम्", "द्वि + औट्").withIndex()) {
            val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "पूर्व + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "उत्तर + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "पूर्व + सुँ उत्तर + सुँ न भू + लिङ् + तिप् ।\n" +
                "पूर्व + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
                "प्रेषण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "आदि + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "अन्त + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "आदि + अम् अन्त + अम् च वाचन + टा डुकृञ् + उ + लोट् + सिप् ॥\n" +
                "एक + अम् निवेश + ङे दा + लोट् + सिप् ।\n" +
                "$second मान + ङे दा + लोट् + सिप् ।\n" +
                "निवेश + अम् मान + अम् च प्रेषण + टा डुकृञ् + उ + लोट् + सिप् ।"
            val result = PaniniVM().evalScript(source).last()
            if (index == 0) {
                assertEquals(dev.panini.execution.ExecutionError.ACTION_FAILED, (result as ExecutionResult.Failure).error)
                val failure = assertFailsWith<InvocationTargetException> {
                    compileAndInspect(source, "CompiledNestedProhibition$index")
                }
                assertEquals(dev.panini.execution.ExecutionError.ACTION_FAILED,
                    (failure.cause as CompiledPaniniExecutionException).error)
            } else assertEquals((result as ExecutionResult.Success).value,
                compileAndInspect(source, "CompiledNestedProhibition$index").values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `numeric prohibition checks named runtime values before procedure body`() {
        for ((index, number) in listOf("शून्य", "एक").withIndex()) {
            val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "मान + सुँ शून्य + सुँ न भू + लिङ् + तिप् ।\n" +
                "मान + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
                "$number + अम् निवेश + ङे दा + लोट् + सिप् ।\n" +
                "निवेश + अम् वाचन + टा डुकृञ् + उ + लोट् + सिप् ।"
            val interpreted = PaniniVM().evalScript(source).last()
            if (index == 0) {
                assertEquals(dev.panini.execution.ExecutionError.ACTION_FAILED,
                    (interpreted as ExecutionResult.Failure).error)
                val failure = assertFailsWith<InvocationTargetException> {
                    compileAndInspect(source, "CompiledDynamicProhibition$index")
                }
                assertEquals(dev.panini.execution.ExecutionError.ACTION_FAILED,
                    (failure.cause as CompiledPaniniExecutionException).error)
            } else {
                assertEquals((interpreted as ExecutionResult.Success).value,
                    compileAndInspect(source, "CompiledDynamicProhibition$index")
                        .values.getValue("LastResult").toDisplayText())
            }
        }
    }

    @Test
    fun `procedure prior action member role and same named display argument have parity`() {
        for ((index, specification) in listOf(
            "अन्तिम" to "मान + ङस् अन्तिम + अम् उद् + हृ + ल्यप्",
            "सङ्ख्या" to "मान + ङस् सङ्ख्या + शस् युज् + णिच् + क्त्वा",
        ).withIndex()) {
            val (name, prior) = specification
            val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "मान + सुँ सूची + सुँ असँ + लट् + तिप् ।\n" +
                "$name + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "$prior $name + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
                "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n" +
                "सूची + अम् नवन् + शस् च वाचन + टा डुकृञ् + उ + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            assertEquals("नवन्", (results.last() as ExecutionResult.Success).value)
            assertEquals("नवन्", compileAndInspect(source, "CompiledMemberRoleParameter$index")
                .values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `single scalar cannot masquerade as a declared list parameter`() {
        val source = "योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सूची + सुँ असँ + लट् + तिप् ।\n" +
            "मान + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् योजन + टा डुकृञ् + उ + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        assertFailsWith<IllegalArgumentException> {
            compileAndInspect(source, "CompiledInvalidScalarListParameter")
        }
    }

    @Test
    fun `typed procedure list parameter uses natural member sum rather than reserved slot`() {
        val source = "योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सूची + सुँ असँ + लट् + तिप् ।\n" +
            "परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "मान + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप् ॥\n" +
            "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n" +
            "सूची + अम् योजन + टा डुकृञ् + उ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals(6L, (compileAndInspect(source, "CompiledListParameterMemberSum")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `nonfinite member sum prints through shared typed collection lowering`() {
        val source = "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n" +
            "सूची + ङस् सङ्ख्या + शस् युज् + णिच् + क्त्वा मुद्र् + णिच् + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals((results.last() as ExecutionResult.Success).value,
            compileAndInspect(source, "CompiledNonfiniteMemberSum").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `genitive list number members sum through typed collection IR`() {
        for ((index, phrase) in listOf("सूची + ङस् सङ्ख्या + शस्", "सङ्ख्या + शस् सूची + ङस्").withIndex()) {
            val source = "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n" +
                "$phrase युज् + णिच् + लोट् + सिप् ।"
            assertEquals(6L, (compileAndInspect(source, "CompiledMemberSum$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `compiled derived truth subject cannot read plain base state`() {
        val source = "सत्य + अम् विजय + ङे दा + लोट् + सिप् ।\n" +
            "यदि विजय + मतुप् + सुँ भू + लट् + तिप् तर्हि " +
            "एक + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा " +
            "द्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।"
        val failure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(source, "CompiledDistinctDerivedTruthSubject")
        }
        assertTrue(failure.cause?.message.orEmpty().contains("विजय"), failure.cause.toString())
    }

    @Test
    fun `derived truth branch remains a nominal rather than a boolean`() {
        for ((index, affix) in listOf("मतुप्", "तरप्").withIndex()) {
            val source = "यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि " +
                "सत्य + $affix + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा " +
                "असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            val compiled = compileAndInspect(source, "CompiledDerivedTruth$index").values.getValue("LastResult")
            assertTrue(compiled is SanskritValue.Shabda, compiled.toString())
            assertEquals((results.last() as ExecutionResult.Success).value, compiled.toDisplayText())
        }
    }

    @Test
    fun `named list example with nonfinite extraction has backend parity`() {
        val source = File("examples/collections/named_list_declaration.pvm").readText()
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals((results.last() as ExecutionResult.Success).value,
            compileAndInspect(source, "CompiledNamedListExample").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `typed empty list declaration has backend parity`() {
        val source = "रिक्तक्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।"
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        val interpretedList = assertIs<SanskritValue.Suchi>(
            assertIs<ExecutionResult.Success>(interpreted.last()).typedValue)
        val compiledList = assertIs<SanskritValue.Suchi>(
            compileAndInspect(source, "CompiledTypedEmptyList").values.getValue("LastResult"))
        assertEquals(interpretedList, compiledList)
        assertTrue(compiledList.items.isEmpty())
        assertEquals(dev.panini.execution.ListMemberType.NUMBER, compiledList.memberType)
    }

    @Test
    fun `indexed replacement has backend parity`() {
        val source = """
            एक + सुँ द्वि + औ त्रि + जस् इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
            क्रम + ङस् द्वि + तीय + ङि नवन् + शस् स्था + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        val expected = assertIs<SanskritValue.Suchi>(assertIs<ExecutionResult.Success>(interpreted.last()).typedValue)
        val actual = assertIs<SanskritValue.Suchi>(
            compileAndInspect(source, "CompiledIndexedReplacement").values.getValue("LastResult"))
        assertEquals(expected, actual)
    }

    @Test
    fun `indexed insertion removal and final pair have backend parity`() {
        val declaration = "एक + सुँ द्वि + औ त्रि + जस् इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।"
        val programs = listOf(
            declaration + "\nक्रम + ङस् द्वि + तीय + ङि नवन् + शस् नि + क्षिप् + लोट् + सिप् ।",
            declaration + "\nक्रम + ङस् द्वि + तीय + ङि सदस्य + अम् निस् + हृ + लोट् + सिप् ।",
            declaration + "\nक्रम + अम् निस् + हृ + लोट् + सिप् ।",
        )
        programs.forEachIndexed { index, source ->
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
            val expected = assertIs<ExecutionResult.Success>(interpreted.last()).typedValue
            val actual = compileAndInspect(source, "CompiledPersistentCollection$index")
                .values.getValue("LastResult")
            assertEquals(expected, actual)
        }
    }

    @Test
    fun `final removal record fields have backend parity`() {
        val source = """
            एक + सुँ द्वि + औ इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
            क्रम + अम् निस् + हृ + लोट् + सिप्
                ततः फल + अम् निष्कासन + ङि स्था + णिच् + लोट् + सिप् ।
            निष्कासन + मतुप् + ङस् निष्कासितमूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.all { it is ExecutionResult.Success }, interpreted.toString())
        val expected = assertIs<ExecutionResult.Success>(interpreted.last()).typedValue
        val actual = compileAndInspect(source, "CompiledPersistentUpdatesExample")
            .values.getValue("LastResult")
        assertEquals(expected, actual)
    }

    @Test
    fun `compiled nonfinite extraction preserves selector morphology`() {
        for (selector in listOf("अन्तिम + मतुप् + अम्", "अन्तिम + तरप् + अम्", "अन्तिम + शस्")) {
            assertFailsWith<IllegalArgumentException>(selector) {
                CompilerFrontend.lower(
                    "सूची + ङस् $selector उद् + हृ + ल्यप् मुद्र् + णिच् + लोट् + सिप् ।",
                    "InvalidNonfiniteFinalMember")
            }
        }
        val source = "एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\n" +
            "सूची + ङस् अन्तिम + अम् उद् + हृ + ल्यप् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("द्वि", compileAndInspect(source, "CompiledNonfiniteFinalMember")
            .values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `compiler preserves final member selector morphology`() {
        for (selector in listOf("अन्तिम + मतुप् + अम्", "अन्तिम + तरप् + अम्",
            "अन्तिम + टाप् + अम्", "अन्तिम + शस्", "अन्तिम + अम् अन्तिम + अम्")) {
            assertFailsWith<IllegalArgumentException>(selector) {
                CompilerFrontend.lower("सूची + ङस् $selector उद् + हृ + लोट् + सिप् ।",
                    "InvalidFinalMemberMorphology")
            }
        }
        for ((index, phrase) in listOf("सूची + ङस् अन्तिम + अम्", "अन्तिम + अम् सूची + ङस्").withIndex()) {
            val source = "एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\n" +
                "$phrase उद् + हृ + लोट् + सिप् ।"
            assertEquals(2L, (compileAndInspect(source, "CompiledFinalMemberOrder$index")
                .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `compiler rejects derived purva rather than selecting previous history`() {
        for (affix in listOf("तरप्", "मतुप्")) {
            val source = "एक + अम् द्वि + औट् च युज् + लोट् + सिप् ।\n" +
                "त्रि + शस् चतुर् + शस् च युज् + लोट् + सिप् ।\n" +
                "युज् + ल्युट् + ङस् पूर्व + $affix + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            assertFailsWith<IllegalArgumentException>(affix) {
                CompilerFrontend.lower(source, "InvalidDerivedPreviousSelector")
            }
        }
    }

    @Test
    fun `compiler cannot erase affixes from an ordinal value object`() {
        for (affix in listOf("मतुप्", "तरप्", "टाप्")) {
            val source = "एक + सुँ इति सूची + सुँ असँ + लट् + तिप् ।\n" +
                "सूची + ङस् प्रथम + अम् मूल्य + $affix + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
            assertFailsWith<IllegalArgumentException>(affix) {
                CompilerFrontend.lower(source, "InvalidDerivedOrdinalObject")
            }
        }
    }

    @Test
    fun `nama procedure declaration executes in both backends`() {
        run {
            val index = 0
            val source = "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "मान + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
                "नवन् + शस् गणन + टा डुकृञ् + उ + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            val compiled = compileAndInspect(source, "CompiledNamaProcedure$index")
            assertEquals((results.last() as ExecutionResult.Success).value,
                compiled.values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `compiler cannot reinterpret derived list nouns as plain declarations`() {
        for (source in listOf(
            "एक + ङस् सूची + मतुप् + सुँ असँ + लट् + तिप् ।",
            "एक + ङस् सङ्ख्या + मतुप् + आम् सूची + सुँ असँ + लट् + तिप् ।",
            "राम + ङस् शब्द + मतुप् + आम् सूची + सुँ असँ + लट् + तिप् ।",
        )) assertFailsWith<IllegalArgumentException>(source) {
            CompilerFrontend.lower(source, "InvalidDerivedListDeclaration")
        }
    }

    @Test
    fun `compiled procedure rejects competing history selectors before rebinding`() {
        val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् प्रथम + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् वाचन + टा कृ + लोट् + सिप् ।"
        assertFailsWith<IllegalArgumentException> {
            CompilerFrontend.lower(source, "InvalidProcedureHistorySelectors")
        }
    }

    @Test
    fun `procedure bodies preserve reordered history selectors across backends`() {
        for ((index, phrase) in listOf(
            "प्रथम + अम् युज् + ल्युट् + ङस् फल + अम्",
            "युज् + ल्युट् + ङस् फल + अम् प्रथम + अम्",
            "फल + अम् युज् + ल्युट् + ङस् प्रथम + अम्",
        ).withIndex()) {
            val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "$phrase मुद्र् + णिच् + लोट् + सिप् ॥\n" +
                "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
                "नवन् + शस् वाचन + टा कृ + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            assertEquals("त्रीणि", (results.last() as ExecutionResult.Success).value)
            assertEquals("त्रीणि", compileAndInspect(source, "CompiledProcedureHistoryOrder$index")
                .values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `compiled single result relation selects first history without adjacency`() {
        for ((index, phrase) in listOf(
            "प्रथम + अम् युज् + ल्युट् + ङस् फल + अम्",
            "युज् + ल्युट् + ङस् फल + अम् प्रथम + अम्",
            "फल + अम् युज् + ल्युट् + ङस् प्रथम + अम्",
        ).withIndex()) {
            val source = "एक + अम् द्वि + औट् च युज् + लोट् + सिप् ।\n" +
                "त्रि + शस् चतुर् + शस् च युज् + लोट् + सिप् ।\n" +
                "$phrase मुद्र् + णिच् + लोट् + सिप् ।"
            val result = compileAndInspect(source, "CompiledHistoryWordOrder$index")
            assertEquals("त्रीणि", result.values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `compiled history rejects feminine modifier of neuter result`() {
        val source = "एक + अम् द्वि + औट् च युज् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथमा + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertFailsWith<IllegalArgumentException> {
            CompilerFrontend.lower(source, "InvalidHistoryGender")
        }
    }

    @Test
    fun `compiled history reference rejects unresolved derived ordinal`() {
        val source = "एक + अम् द्वि + औट् च युज् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + तरप् + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertFailsWith<IllegalArgumentException> {
            CompilerFrontend.lower(source, "InvalidDerivedHistoryOrdinal")
        }
    }

    @Test
    fun `compiler rejects feminine ordinal attached to neuter value object`() {
        for (ordinal in listOf("प्रथमा", "द्वितीया", "तृतीया", "प्रथम + टाप्")) {
            val source = "एक + सुँ इति सूची + सुँ असँ + लट् + तिप् ।\n" +
                "सूची + ङस् $ordinal + अम् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
            assertFailsWith<IllegalArgumentException>(ordinal) {
                CompilerFrontend.lower(source, "InvalidOrdinalGender")
            }
        }
    }

    @Test
    fun `compiled ordinal object relation does not depend on adjacency`() {
        for ((index, phrase) in listOf(
            "मूल्य + अम् सूची + ङस् द्वितीय + अम्",
            "द्वि + तीय + अम् सूची + ङस् मूल्य + अम्",
        ).withIndex()) {
            val source = "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n" +
                "$phrase ग्रहँ + श्ना + लोट् + सिप् ।"
            val result = compileAndInspect(source, "CompiledOrdinalWordOrder$index")
            assertEquals(2L, (result.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `compiled nama declaration and bare list reference follow the requested discourse`() {
        val source = "एक + सुँ द्वि + औ त्रि + जस् इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "क्रम + ङस् प्रथम + अम् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "सूची + ङस् अन्तिम + अम् उद् + हृ + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।"
        val result = compileAndInspect(source, "CompiledNamaListDiscourse")
        assertEquals("त्रि", result.values.getValue("LastResult").toDisplayText())
        assertEquals(result.values.getValue("क्रम"), result.values.getValue("सूची"))
        assertEquals(listOf(1L, 2L, 3L), (result.values.getValue("क्रम") as SanskritValue.Suchi).items
            .map { (it as SanskritValue.Sankhya).value })
    }
    @Test
    fun `compiled named list retains list identity across cases`() {
        val source = "एक + सुँ द्वि + औ इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "क्रम + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
        val result = compileAndInspect(source, "CompiledNamedNaturalList")
        assertEquals(2L, (result.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(dev.panini.execution.ListMemberType.NUMBER,
            (result.values.getValue("क्रम") as SanskritValue.Suchi).memberType)
        assertEquals(result.values.getValue("क्रम"), result.values.getValue("सूची"))
    }
    @Test
    fun `migrated natural list examples retain typed values and backend parity`() {
        for ((index, name) in listOf("membership", "ordinal_index").withIndex()) {
            val source = File("examples/collections/$name.pvm").readText()
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.all { it is ExecutionResult.Success }, "$name: $interpreted")
            val compiled = compileAndInspect(source, "CompiledNaturalListExample$index")
            assertEquals((interpreted.last() as ExecutionResult.Success).value,
                compiled.values.getValue("LastResult").toDisplayText(), name)
            val list = compiled.values.getValue("सूची") as SanskritValue.Suchi
            assertEquals(dev.panini.execution.ListMemberType.NUMBER, list.memberType, name)
            val expected = if (name == "membership") listOf(1L, 3L) else listOf(1L, 2L, 3L)
            assertEquals(expected, list.items.map { (it as SanskritValue.Sankhya).value }, name)
            val expectedOutput = if (name == "membership") "असत्यम्" else list.items[1].toDisplayText()
            assertEquals(expectedOutput, compiled.values.getValue("LastResult").toDisplayText(), name)
        }
    }
    @Test
    fun `compiled word qualifier creates a typed word list`() {
        val source = "राम + सुँ सीता + सुँ इति शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।"
        val value = compileAndInspect(source, "CompiledWordList").values.getValue("सूची") as SanskritValue.Suchi
        assertEquals(dev.panini.execution.ListMemberType.TEXT, value.memberType)
        assertEquals(listOf("राम", "सीता"), value.items.map { (it as SanskritValue.Shabda).text })
    }
    @Test
    fun `compiled number qualifier constrains list members`() {
        val source = "एक + सुँ द्वि + औ त्रि + जस् चतुर् + जस् इति " +
            "सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।"
        val value = compileAndInspect(source, "CompiledTypedNaturalList").values.getValue("सूची") as SanskritValue.Suchi
        assertEquals(dev.panini.execution.ListMemberType.NUMBER, value.memberType)
        assertEquals(listOf(1L, 2L, 3L, 4L), value.items.map { (it as SanskritValue.Sankhya).value })
    }
    @Test
    fun `compiled genitive declaration creates an ordered list`() {
        val source = "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।"
        val value = compileAndInspect(source, "CompiledNaturalList").values.getValue("सूची") as SanskritValue.Suchi
        assertEquals(listOf(1L, 2L, 3L), value.items.map { (it as SanskritValue.Sankhya).value })
    }
    @Test
    fun `skipped compiled history display does not evaluate missing participants`() {
        val source = "यदि एक + सुँ द्वि + भ्याम् सम + सुँ असँ + लट् + तिप् तर्हि " +
            "युज् + ल्युट् + ङस् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("नवन्", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("नवन्", compileAndInspect(source, "CompiledSkippedParticipantHistory")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `compiled procedure body selects participant history instead of argument one`() {
        val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् वाचन + टा कृ + लोट् + सिप् ।"
        assertEquals("एक द्वि", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("एक द्वि", compileAndInspect(source, "CompiledParticipantHistoryProcedure")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `compiled history display validates ordering modifier agreement`() {
        for (sup in listOf("सुँ", "शस्")) {
            assertFailsWith<IllegalArgumentException> {
                CompilerFrontend.lower("युज् + ल्युट् + ङस् पूर्व + $sup कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।",
                    "InvalidKarakaDisplayAgreement")
            }
        }
    }
    @Test
    fun `mixed history display retains coordinated ordinary operands`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् दशन् + शस् च युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpreted = (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value
        assertEquals("नवन् दशन् एक द्वि", interpreted)
        assertEquals(interpreted, compileAndInspect(source, "CompiledCoordinatedHistoryDisplay")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `coordinated history heads match interpreter values in compiled procedures`() {
        for ((head, expected) in listOf("कर्मन्" to "एक द्वि नवन्", "फल" to "त्रीणि नवन्")) {
            val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
                "युज् + ल्युट् + ङस् $head + अम् च नवन् + शस् च मुद्र् + णिच् + लोट् + सिप् ॥\n" +
                "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                "नवन् + शस् वाचन + टा कृ + लोट् + सिप् ।"
            assertEquals(expected, (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
            assertEquals(expected, compileAndInspect(source, "CompiledGroupedHistory")
                .values.getValue("LastResult").toDisplayText())
        }
    }
    @Test
    fun `compiled coordinated history heads reject missing antecedents`() {
        for (head in listOf("कर्मन्", "फल")) {
            val source = "युज् + ल्युट् + ङस् $head + अम् च नवन् + शस् च मुद्र् + णिच् + लोट् + सिप् ।"
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
                (PaniniVM().evalScript(source).last() as ExecutionResult.Failure).error)
            val failure = assertFailsWith<InvocationTargetException> {
                compileAndInspect(source, "CompiledMissingGroupedHistory")
            }
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
                (failure.cause as CompiledPaniniExecutionException).error)
        }
    }
    @Test
    fun `conditions compare two independently ordered action results`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "यदि युज् + ल्युट् + ङस् प्रथम + सुँ फल + सुँ " +
            "युज् + ल्युट् + ङस् द्वि + तीय + ङसिँ फल + ङसिँ न्यून + सुँ असँ + लट् + तिप् " +
            "तर्हि एक + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        for ((program, expected) in listOf(source to "एक", source.replace("न्यून + सुँ", "अधिक + सुँ") to "नवन्")) {
            assertEquals(expected, (PaniniVM().evalScript(program).last() as ExecutionResult.Success).value)
            assertEquals(expected, compileAndInspect(program, "CompiledTwoHistoryCondition")
                .values.getValue("LastResult").toDisplayText())
        }
    }
    @Test
    fun `arithmetic consumes independently ordered action result operands`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् फल + अम् " +
            "युज् + ल्युट् + ङस् द्वि + तीय + अम् फल + अम् च युज् + णिच् + लोट् + सिप् ।"
        for (program in listOf(source, source.replace("लोट् + सिप् ।\nयुज् + ल्युट्", "लोट् + सिप् ततः युज् + ल्युट्"))) {
            assertEquals(8L, ((PaniniVM().evalScript(program).last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
            val compiled = compileAndInspect(program, "CompiledTwoHistoryArithmetic")
            assertEquals(8L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
            assertTrue(compiled.values.keys.none { it.startsWith("__pvm_history_operand_") }, compiled.values.toString())
        }
    }
    @Test
    fun `procedure arguments preserve independent historical operands`() {
        val source = "परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "मूल्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "मान + अम् मूल्य + अम् च युज् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् फल + अम् " +
            "युज् + ल्युट् + ङस् द्वि + तीय + अम् फल + अम् परीक्षण + टा कृ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        assertEquals(8L, ((results.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
        assertEquals(8L, (compileAndInspect(source, "CompiledHistoryArguments")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
        val ordered = source.replace("मान + अम् मूल्य + अम् च युज् + णिच् + लोट् + सिप् ॥",
            "मान + अम् मूल्य + अम् च मुद्र् + णिच् + लोट् + सिप् ॥")
        assertEquals("त्रीणि पञ्च", (PaniniVM().evalScript(ordered).last() as ExecutionResult.Success).value)
        assertEquals("त्रीणि पञ्च", compileAndInspect(ordered, "CompiledOrderedHistoryArguments")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `invalid history arguments fail before procedure body effects`() {
        val prefix = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "मान + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n"
        val missing = prefix + "युज् + ल्युट् + ङस् द्वि + तीय + अम् फल + अम् वाचन + टा कृ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(missing)
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, (results.last() as ExecutionResult.Failure).error)
        assertTrue(results.none { it is ExecutionResult.Success && it.outputKind == dev.panini.execution.OutputKind.CONSOLE })
        val failure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(missing, "CompiledMissingHistoryArgument")
        }
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
            (failure.cause as CompiledPaniniExecutionException).error)
        val disagreement = prefix + "युज् + ल्युट् + ङस् प्रथम + सुँ फल + अम् वाचन + टा कृ + लोट् + सिप् ।"
        val invalid = PaniniVM().evalScript(disagreement)
        val invalidResult = invalid.last() as ExecutionResult.Failure
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, invalidResult.error)
        val interpretedDiagnostic = assertNotNull(invalidResult.diagnostic)
        assertEquals("RESULT_ORDERING_AGREEMENT", interpretedDiagnostic.code)
        assertNotNull(interpretedDiagnostic.span)
        assertTrue(invalid.none { it is ExecutionResult.Success && it.outputKind == dev.panini.execution.OutputKind.CONSOLE })
        val compiledInvalid = assertFailsWith<CompilerUnsupportedException> {
            CompilerFrontend.lower(disagreement, "InvalidHistoryArgumentAgreement")
        }
        val compiledDiagnostic = assertNotNull(compiledInvalid.diagnostic)
        assertEquals("RESULT_ORDERING_AGREEMENT", compiledDiagnostic.code)
        assertNotNull(compiledDiagnostic.span)
    }
    @Test
    fun `history assignment updates owning procedure cell without leaking operand frames`() {
        val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् फल + अम् मान + ङे दा + लोट् + सिप् ।\n" +
            "मान + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "सप्तन् + शस् मान + ङे दा + लोट् + सिप् ।\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् वाचन + टा कृ + लोट् + सिप् ।"
        val vm = PaniniVM()
        val results = vm.evalScript(source, sessionKey = "history-owner")
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        assertEquals("त्रीणि", (results.last() as ExecutionResult.Success).value)
        assertEquals("सप्तन्", (vm.eval("मान + अम् मुद्र् + णिच् + लोट् + सिप् ।",
            sessionKey = "history-owner") as ExecutionResult.Success).value)
        val compiled = compileAndInspect(source, "CompiledHistoryAssignmentOwner")
        assertEquals("त्रीणि", compiled.values.getValue("LastResult").toDisplayText())
        assertEquals(7L, (compiled.values.getValue("मान") as SanskritValue.Sankhya).value)
        assertTrue(compiled.values.keys.none { it.startsWith("__pvm_history_operand_") })
    }
    @Test
    fun `remembered participant keeps action time value after reassignment`() {
        val source = "एक + अम् मान + ङे दा + लोट् + सिप् ।\n" +
            "मान + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् मान + ङे दा + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val compiled = compileAndInspect(source, "CompiledHistoricalParticipantSnapshot")
        assertEquals("एक द्वि", compiled.values.getValue("LastResult").toDisplayText())
        assertEquals("एक द्वि", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
    }
    @Test
    fun `participant assignment requires expansion rather than treating history as one group value`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् कर्मन् + अम् सूची + ङे दा + लोट् + सिप् ।\n" +
            "सूची + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("[एक, द्वि]", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("[एक, द्वि]", compileAndInspect(source, "CompiledParticipantAssignment")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `unselected else if does not load unavailable ordered action results`() {
        val source = "यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् " +
            "तर्हि एक + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा यदि " +
            "युज् + ल्युट् + ङस् प्रथम + सुँ फल + सुँ " +
            "युज् + ल्युट् + ङस् द्वि + तीय + ङसिँ फल + ङसिँ न्यून + सुँ असँ + लट् + तिप् " +
            "तर्हि द्वि + औट् मुद्र् + णिच् + लोट् + सिप् अन्यथा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("एक", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("एक", compileAndInspect(source, "CompiledLazyMultipleHistory")
            .values.getValue("LastResult").toDisplayText())
        val selected = source.replace("एक + सुँ एक + टा", "एक + सुँ द्वि + भ्याम्")
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
            (PaniniVM().evalScript(selected).last() as ExecutionResult.Failure).error)
        val failure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(selected, "CompiledSelectedMissingHistory")
        }
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
            (failure.cause as CompiledPaniniExecutionException).error)
    }
    @Test
    fun `missing second condition antecedent cannot reuse the first result`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "यदि युज् + ल्युट् + ङस् प्रथम + सुँ फल + सुँ " +
            "युज् + ल्युट् + ङस् द्वि + तीय + टा फल + टा सम + सुँ असँ + लट् + तिप् " +
            "तर्हि एक + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
            (PaniniVM().evalScript(source).last() as ExecutionResult.Failure).error)
        val failure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(source, "CompiledMissingSecondHistory")
        }
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
            (failure.cause as CompiledPaniniExecutionException).error)
    }
    @Test
    fun `compiled history display rejects unavailable action or participant relation`() {
        for (query in listOf(
            "युज् + ल्युट् + ङस् पूर्व + अम् कर्मन् + अम्",
            "युज् + ल्युट् + ङस् तृतीय + अम् कर्मन् + अम्",
            "युज् + ल्युट् + ङस् करण + अम्",
        )) {
            val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                query + " मुद्र् + णिच् + लोट् + सिप् ।"
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
                (PaniniVM().evalScript(source).last() as ExecutionResult.Failure).error)
            val failure = assertFailsWith<InvocationTargetException> {
                compileAndInspect(source, "CompiledMissingParticipantDisplay")
            }
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
                (failure.cause as CompiledPaniniExecutionException).error)
        }
    }
    @Test
    fun `compiled mixed ordinary and history display retains written operand order`() {
        val setup = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n"
        for ((operands, expected) in listOf(
            "नवन् + शस् युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम्" to "नवन् एक द्वि",
            "युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम् नवन् + शस्" to "एक द्वि नवन्",
        )) {
            val source = setup + operands + " मुद्र् + णिच् + लोट् + सिप् ।"
            assertEquals(expected, (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
            assertEquals(expected, compileAndInspect(source, "CompiledMixedKarakaDisplay")
                .values.getValue("LastResult").toDisplayText())
        }
    }
    @Test
    fun `compiled display keeps distinct ordered karaka occurrences`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम् " +
            "युज् + ल्युट् + ङस् द्वि + तीय + अम् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("एक द्वि द्वि त्रि", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("एक द्वि द्वि त्रि", compileAndInspect(source, "CompiledOrderedKarakaDisplay")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `each ordering word qualifies the head of its own phrase in both backends`() {
        val history = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n"
        val source = history + "युज् + ल्युट् + ङस् द्वि + तीय + अम् कर्मन् + अम् " +
            "युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("द्वि त्रि एक द्वि", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("द्वि त्रि एक द्वि", compileAndInspect(source, "CompiledPhraseOrdinals")
            .values.getValue("LastResult").toDisplayText())
        val stray = history + "युज् + ल्युट् + ङस् कर्मन् + अम् प्रथम + अम् " +
            "युज् + ल्युट् + ङस् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(stray).last() as ExecutionResult.Failure
        assertEquals("AMBIGUOUS_ATTACHMENT", assertNotNull(interpreted.diagnostic, interpreted.message).code)
        val compiled = assertFailsWith<CompilerUnsupportedException> { BytecodeCompiler.compile(stray, "RejectedStrayOrdinal") }
        assertEquals("AMBIGUOUS_ATTACHMENT", assertNotNull(compiled.diagnostic, compiled.message).code)
    }
    @Test
    fun `an ordering word before a plain phala selects among all earlier results in both backends`() {
        val history = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n"
        for ((ordinal, expected) in listOf("प्रथम + अम्" to "त्रीणि", "द्वि + तीय + अम्" to "पञ्च")) {
            val source = history + "$ordinal फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            val name = "CompiledPlainPhalaOrdinal" + ordinal.length
            assertEquals(expected, (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value, source)
            assertEquals(expected, compileAndInspect(source, name).values.getValue("LastResult").toDisplayText(), source)
        }
        val beyond = history + "त्रि + तीय + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, (PaniniVM().evalScript(beyond).last() as ExecutionResult.Failure).error)
        val failure = assertFailsWith<InvocationTargetException> { compileAndInspect(beyond, "CompiledPlainPhalaBeyond") }
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, (failure.cause as CompiledPaniniExecutionException).error)
    }
    @Test
    fun `an ordinal agreeing with फल qualifies it from any position in both backends`() {
        val history = "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "चतुर् + शस् पञ्चन् + शस् च युज् + णिच् + लोट् + सिप् ।\n"
        for ((index, print) in listOf("प्रथम + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।",
                "फल + अम् प्रथम + अम् मुद्र् + णिच् + लोट् + सिप् ।", "मुद्र् + णिच् + लोट् + सिप् फल + अम् प्रथम + अम् ।").withIndex()) {
            val source = history + print
            assertEquals("पञ्च", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value, source)
            assertEquals("पञ्च", compileAndInspect(source, "CompiledOrdinalAnyOrder$index")
                .values.getValue("LastResult").toDisplayText(), source)
        }
    }

    @Test
    fun `an action with अन्यथा runs the alternate only when it fails in both backends`() {
        val number = "राम + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
        val attempt = "जन + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप्"
        // The list has one member, so there is no second: the attempt fails, the alternate runs and the program goes on.
        val failing = number + "$attempt अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("शून्य", (PaniniVM().evalScript(failing).last() as ExecutionResult.Success).value)
        assertEquals("शून्य", compileAndInspect(failing, "CompiledFallbackTaken").values.getValue("LastResult").toDisplayText())
        // दोष, the fault, holds why it failed.
        val fault = number + "$attempt अन्यथा दोष + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpretedFault = (PaniniVM().evalScript(fault).last() as ExecutionResult.Success).value
        assertTrue(interpretedFault.isNotBlank() && interpretedFault != "दोष", interpretedFault)
        val compiledFault = compileAndInspect(fault, "CompiledFallbackFault").values.getValue("LastResult").toDisplayText()
        assertEquals(interpretedFault, compiledFault)
        // A word has varṇas: the attempt succeeds and the alternate does not run.
        val succeeding = "सीता + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("[स्, ई, त्, आ]", (PaniniVM().evalScript(succeeding).last() as ExecutionResult.Success).value)
        assertEquals("[स्, ई, त्, आ]", compileAndInspect(succeeding, "CompiledFallbackSkipped").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `several actions may stand before अन्यथा and a loop body may be a fallback in both backends`() {
        val list = "राम + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
        val second = "जन + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप्"
        // Print, then fail: the print stands, the failure is dropped, and the alternate runs.
        val chain = list + "सीता + अम् मुद्र् + णिच् + लोट् + सिप् च $second अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val printed = PaniniVM().evalScript(chain).filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == dev.panini.execution.OutputKind.CONSOLE }.map { it.value }
        assertEquals(listOf("सीता", "शून्य"), printed)
        assertEquals("शून्य", compileAndInspect(chain, "CompiledFallbackChain").values.getValue("LastResult").toDisplayText())
        // Each name: its value in the kośa, or शून्य for a name that is not a key. The loop goes on past the failure.
        val loop = "कोश + ङस् राम + ङि दशन् + शस् स्था + णिच् + क्त्वा मूल्य-कोश + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "राम + सुँ लता + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "जन + ङस् सदस्य + अम् प्रति मूल्य-कोश + ङसिँ सदस्य + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् " +
            "अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(loop)
        assertTrue(results.none { it is ExecutionResult.Failure }, "$results")
        assertEquals(compileAndInspect(loop, "CompiledFallbackLoop").values.getValue("LastResult").toDisplayText(),
            (results.last() as ExecutionResult.Success).value)
    }

    @Test
    fun `न चेत् guards an action inside a यदि branch in both backends`() {
        fun interpreted(text: String) = PaniniVM().evalScript(text).last().let { assertIs<ExecutionResult.Success>(it, "$it").value }
        val list = "राम + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
        val second = "जन + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप्"
        // The true branch tries the second member, न चेत् prints शून्य; अन्यथा is still the यदि's else.
        val source = list + "यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि $second न चेत् शून्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("शून्य", interpreted(source))
        assertEquals("शून्य", compileAndInspect(source, "CompiledGuardedBranch").values.getValue("LastResult").toDisplayText())
        val otherwise = source.replace("यदि एक + सुँ एक + टा", "यदि एक + सुँ द्वि + भ्याम्")
        assertEquals("नवन्", interpreted(otherwise))
        assertEquals("नवन्", compileAndInspect(otherwise, "CompiledGuardedElse").values.getValue("LastResult").toDisplayText())
        // At sentence level न चेत् is the same as अन्यथा.
        val plain = list + "$second न चेत् शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("शून्य", interpreted(plain))
        assertEquals("शून्य", compileAndInspect(plain, "CompiledGuardedPlain").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `a stored-into name read before anything is put in it fails in both backends`() {
        val store = "पञ्चन् + शस् प्रथम-शब्द + ङि स्था + णिच् + लोट् + सिप् ।"
        // Read first, stored later: the name is a variable that holds nothing yet, not the text प्रथम-शब्द.
        for ((index, read) in listOf("प्रथम-शब्द + अम् मुद्र् + णिच् + लोट् + सिप् ।",
                "प्रथम-शब्द + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।").withIndex()) {
            val source = read + "\n" + store
            val result = PaniniVM().evalScript(source).first()
            assertTrue(result is ExecutionResult.Failure && result.error == dev.panini.execution.ExecutionError.INVALID_VALUE &&
                "प्रथम-शब्द" in result.message, "$result")
            val failure = assertFailsWith<InvocationTargetException>(source) { compileAndInspect(source, "CompiledUnsetName$index") }
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, (failure.cause as CompiledPaniniExecutionException).error)
        }
        // Stored first, it gives its value; a word never stored into (a bracket token) stays a word.
        val stored = store + "\nप्रथम-शब्द + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("पञ्चन्", (PaniniVM().evalScript(stored).last() as ExecutionResult.Success).value)
        assertEquals("पञ्चन्", compileAndInspect(stored, "CompiledSetName").values.getValue("LastResult").toDisplayText())
        val token = "कोण-अन्त + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("कोण-अन्त", (PaniniVM().evalScript(token).last() as ExecutionResult.Success).value)
        assertEquals("कोण-अन्त", compileAndInspect(token, "CompiledToken").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `a part found inside a word and an adesha in place of a sthanin in both backends`() {
        val cases = listOf(
            // यण् रामायणे अस्ति: compared as varṇas, so राम् is in रामायण but राम is not.
            "यदि यण + सुँ रामायण + ङि असँ + लट् + तिप् तर्हि प्राप्त + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा अप्राप्त + अम् मुद्र् + णिच् + लोट् + सिप् ।" to "प्राप्त",
            "यदि सीता + सुँ रामायण + ङि असँ + लट् + तिप् तर्हि प्राप्त + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा अप्राप्त + अम् मुद्र् + णिच् + लोट् + सिप् ।" to "अप्राप्त",
            // रामायणे य्-वर्णस्य व्-वर्णम् आदिश (1.1.49 षष्ठी स्थानेयोगा).
            "रामायण + ङि य् + ङस् व् + अम् आङ् + दिशँ + लोट् + सिप् ।" to "रामावण",
            "रामराम + ङि राम + ङस् सीता + अम् आङ् + दिशँ + लोट् + सिप् ।" to "सीतासीता",
            "राम + ङि य् + ङस् व् + अम् आङ् + दिशँ + लोट् + सिप् ।" to "राम",
        )
        for ((index, case) in cases.withIndex()) {
            val (source, expected) = case
            assertEquals(expected, PaniniVM().evalScript(source).last().let { assertIs<ExecutionResult.Success>(it, "$it").value }, source)
            assertEquals(expected, compileAndInspect(source, "CompiledWordPart$index").values.getValue("LastResult").toDisplayText(), source)
        }
    }

    @Test
    fun `documents are written, added to and read in the program's folder in both backends`() {
        val write = "राम + सुँ सीता + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "जन + अम् दत्त-लेख + ङि लिखँ + लोट् + सिप् ।\n" +
            "लक्ष्मण + अम् दत्त-लेख + ङि अनु + लिखँ + लोट् + सिप् ।\n" +
            "दत्त-लेख + अम् पठँ + लोट् + सिप् ।"
        for ((index, backend) in listOf("interpreter", "compiler").withIndex()) {
            val folder = kotlin.io.path.createTempDirectory("pvm-documents").toFile()
            try {
                val lines = dev.panini.execution.Documents.within(folder) {
                    if (index == 0) PaniniVM().evalScript(write).last().let { assertIs<ExecutionResult.Success>(it, "$it").typedValue!! }
                    else compileAndInspect(write, "CompiledDocuments").values.getValue("LastResult")
                }
                assertEquals("राम\nसीता\nलक्ष्मण\n", File(folder, "दत्त.txt").readText(), backend)
                assertEquals(listOf("राम", "सीता", "लक्ष्मण"), (lines as SanskritValue.Suchi).items.map { it.toDisplayText() }, backend)
                // A name is one word: no folder, so a program cannot reach outside its own.
                val escape = dev.panini.execution.Documents.within(folder) {
                    PaniniVM().evalScript("../बाह्य + अम् पठँ + लोट् + सिप् ।").last()
                }
                assertTrue(escape is ExecutionResult.Failure, "$escape")
            } finally { folder.deleteRecursively() }
        }
    }

    @Test
    fun `a compiled program's main writes its documents beside its source file`() {
        val folder = kotlin.io.path.createTempDirectory("pvm-program").toFile()
        try {
            val source = File(folder, "लेखक.pvm").apply { writeText("राम + अम् दत्त-लेख + ङि लिखँ + लोट् + सिप् ।") }
            val bytes = BytecodeCompiler.compileFile(source, "CompiledBesideSource")
            val loader = object : ClassLoader(javaClass.classLoader) {
                fun load(): Class<*> = defineClass("CompiledBesideSource", bytes, 0, bytes.size)
            }
            loader.load().getMethod("main", Array<String>::class.java).invoke(null, arrayOf<String>())
            assertEquals("राम\n", File(folder, "दत्त.txt").readText())
        } finally {
            dev.panini.execution.Documents.useProgramFolder(System.getProperty("user.dir"))
            folder.deleteRecursively()
        }
    }

    @Test
    fun `ग्रह् reads the user's answer in both backends`() {
        val source = "एक + ङसिँ षष् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n" +
            "निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप् ।\n" +
            "सप्तन् + शस् ग्रह् + ल्युट् + ङस् फल + अम् च वि + युज् + णिच् + ल्यप् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val vm = PaniniVM().apply {
            registerExternalCapability(dev.panini.execution.ExecutionEffect.READ_RESOURCE) { _, _ -> "३" }
        }
        val interpreted = vm.evalScript(source).last().let { assertIs<ExecutionResult.Success>(it, "$it").value }
        val compiled = PaniniRuntime.supplyInput(listOf("३")) {
            compileAndInspect(source, "CompiledInput").values.getValue("LastResult").toDisplayText()
        }
        assertEquals("चत्वारि", interpreted)
        assertEquals(interpreted, compiled)
        // An answer outside सीमा is refused, as in the interpreter.
        assertFailsWith<Exception> { PaniniRuntime.supplyInput(listOf("९")) { compileAndInspect(source, "CompiledInputBad") } }
    }

    @Test
    fun `a line read from a document is divided into its padas in both backends`() {
        val source = "दत्त-लेख + अम् पठँ + लोट् + सिप् ।\n" +
            "पठ् + ल्युट् + ङस् फल + अम् पङ्क्ति + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "पङ्क्ति + ङस् प्रथम + अम् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।\n" +
            "ग्रह् + ल्युट् + ङस् फल + अम् पद + सुप् वि + भजँ + लोट् + सिप् ।"
        for ((index, backend) in listOf("interpreter", "compiler").withIndex()) {
            val folder = kotlin.io.path.createTempDirectory("pvm-fields").toFile()
            try {
                File(folder, "दत्त.txt").writeText("राम  सीता लक्ष्मण\nभरत\n")
                val parts = dev.panini.execution.Documents.within(folder) {
                    if (index == 0) PaniniVM().evalScript(source).last().let { assertIs<ExecutionResult.Success>(it, "$it").typedValue!! }
                    else compileAndInspect(source, "CompiledFields").values.getValue("LastResult")
                }
                assertEquals(listOf("राम", "सीता", "लक्ष्मण"), (parts as SanskritValue.Suchi).items.map { it.toDisplayText() }, backend)
            } finally { folder.deleteRecursively() }
        }
    }

    @Test
    fun `अन्यथा catches a sentence no operation fits in both backends`() {
        // युज् + णिच् joins numbers; रामेण has no role it accepts, so the sentence fails where it stands.
        val source = "एक + अम् राम + टा युज् + णिच् + लोट् + सिप् अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("शून्य", PaniniVM().evalScript(source).last().let { assertIs<ExecutionResult.Success>(it, "$it").value })
        assertEquals("शून्य", compileAndInspect(source, "CompiledUnfitFallback").values.getValue("LastResult").toDisplayText())
        // Without अन्यथा the compiler still rejects it before it runs.
        assertFailsWith<Exception> { BytecodeCompiler.compile("एक + अम् राम + टा युज् + णिच् + लोट् + सिप् ।", "CompiledUnfit") }
    }

    @Test
    fun `तिष्ठ leaves a यावत् loop in both backends`() {
        val source = "पद + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "गणना + अम् एक + अम् च युज् + णिच् + क्त्वा गणना + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "यदि गणना + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तर्हि स्था + लोट् + सिप् ॥\n\n" +
            "शून्य + अम् गणना + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "यावत् गणना + सुँ दशन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् पद + टा डुकृञ् + उ + लोट् + सिप् ।\n" +
            "गणना + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("त्रीणि", PaniniVM().evalScript(source).last().let { assertIs<ExecutionResult.Success>(it, "$it").value })
        assertEquals("त्रीणि", compileAndInspect(source, "CompiledWhileStop").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `a name read before its store in a library file is a variable to the compiler`() {
        val library = "प्रथम-शब्द + अम् मुद्र् + णिच् + लोट् + सिप् ।\nपञ्चन् + शस् प्रथम-शब्द + ङि स्था + णिच् + लोट् + सिप् ।"
        val program = CompilerFrontend.lowerModule(listOf(
            CompilerFrontend.SourceUnit("lib.pvm", library, isEntryPoint = false),
            CompilerFrontend.SourceUnit("main.pvm", "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"),
        ), "CompiledLibraryStoredNames")
        assertTrue("प्रथम-शब्द" in program.storedNames, "${program.storedNames}")
    }

    @Test
    fun `a past-tense statement recalls the matching earlier action in both backends`() {
        val history = "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "चतुर् + शस् पञ्चन् + शस् च युज् + णिच् + लोट् + सिप् ।\n"
        // लिट्, लङ्, लुङ्: the earlier 2 + 3, not the latest action, and nothing is computed again.
        for (lakara in listOf("लिट्", "लङ्", "लुङ्")) {
            val source = history + "द्वि + औट् त्रि + शस् च युज् + णिच् + $lakara + तिप् ।"
            assertEquals("पञ्च", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value, source)
            assertEquals("पञ्च", compileAndInspect(source, "CompiledPastRecall" + lakara.length + lakara.last().code)
                .values.getValue("LastResult").toDisplayText(), source)
        }
        // A recall is not a new action: the second result is still 4 + 5.
        val after = history + "द्वि + औट् त्रि + शस् च युज् + णिच् + लिट् + तिप् ।\n" +
            "द्वि + तीय + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("नव", (PaniniVM().evalScript(after).last() as ExecutionResult.Success).value)
        assertEquals("नव", compileAndInspect(after, "CompiledPastRecallNotRemembered").values.getValue("LastResult").toDisplayText())
        // Never done with these operands (or at all): the statement is not true, in both backends.
        for ((index, source) in listOf(history + "द्वि + औट् सप्तन् + शस् च युज् + णिच् + लिट् + तिप् ।",
                "द्वि + औट् त्रि + शस् च युज् + णिच् + लिट् + तिप् ।").withIndex()) {
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
                (PaniniVM().evalScript(source).last() as ExecutionResult.Failure).error, source)
            val failure = assertFailsWith<InvocationTargetException>(source) { compileAndInspect(source, "CompiledPastRecallMissing$index") }
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, (failure.cause as CompiledPaniniExecutionException).error)
        }
    }
    @Test
    fun `two ordering words in one phala phrase are rejected in both backends`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "प्रथम + अम् द्वि + तीय + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source).last() as ExecutionResult.Failure
        assertEquals("INVALID_CONSTRUCTION", assertNotNull(interpreted.diagnostic, interpreted.message).code)
        val compiled = assertFailsWith<CompilerUnsupportedException> { BytecodeCompiler.compile(source, "RejectedTwoPhalaOrdinals") }
        assertEquals("INVALID_CONSTRUCTION", assertNotNull(compiled.diagnostic, compiled.message).code)
    }
    @Test
    fun `karaka history display compiles with participant semantics`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("एक द्वि", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("एक द्वि", compileAndInspect(source, "CompiledKarakaHistory").values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `procedure body preserves history ordinal rather than rebinding it as argument one`() {
        val source = "वाचन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "युज् + ल्युट् + ङस् प्रथम + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् वाचन + टा कृ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        assertEquals("त्रीणि", (results.last() as ExecutionResult.Success).value)
        assertEquals("त्रीणि", compileAndInspect(source, "CompiledHistoryInsideProcedure")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `lexical third result selects the third completed matching action`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "त्रि + शस् चतुर् + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् तृतीय + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("सप्त", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("सप्त", compileAndInspect(source, "CompiledLexicalThirdHistory")
            .values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `compiler rejects result ordering with mismatched case or number`() {
        for (sup in listOf("सुँ", "शस्")) {
            val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
                "युज् + ल्युट् + ङस् पूर्व + $sup फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            assertFailsWith<IllegalArgumentException> { CompilerFrontend.lower(source, "InvalidResultAgreement") }
        }
    }
    @Test
    fun `two procedure operands retain distinct named result occurrences`() {
        val source = "संयोजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप् ॥\n" +
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "वाम + ङि युज् + ल्युट् + ङस् पूर्व + अम् फल + अम् " +
            "दक्षिण + ङि युज् + ल्युट् + ङस् फल + अम् संयोजन + टा कृ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        assertEquals(8L, ((results.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
        assertEquals(8L, (compileAndInspect(source, "CompiledTwoHistoryArguments")
            .values.getValue("LastResult") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `procedure arguments select named action history in both backends`() {
        val definition = "वर्धन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "मान + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥\n"
        for ((index, fixture) in listOf("" to 6L, "पूर्व + अम् " to 4L, "प्रथम + अम् " to 4L).withIndex()) {
            val (qualifier, expected) = fixture
            for ((namedIndex, slot) in listOf("", "मान + ङि ").withIndex()) {
                val source = definition +
                    "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                    "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
                    "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
                    "${slot}युज् + ल्युट् + ङस् ${qualifier}फल + अम् वर्धन + टा कृ + लोट् + सिप् ।"
                val results = PaniniVM().evalScript(source)
                assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
                assertEquals(expected, ((results.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
                assertEquals(expected, (compileAndInspect(source, "CompiledHistoryArgument${index}_$namedIndex")
                    .values.getValue("LastResult") as SanskritValue.Sankhya).value)
            }
        }
    }

    @Test
    fun `missing named procedure argument fails before executing its body`() {
        val source = "वर्धन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "मान + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥\n" +
            "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् फल + अम् वर्धन + टा कृ + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.last() is ExecutionResult.Failure, results.toString())
        val failure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(source, "CompiledMissingHistoryArgument")
        }
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
            (failure.cause as CompiledPaniniExecutionException).error)
    }

    @Test
    fun `missing named history fails at execution in both backends`() {
        for ((index, qualifier) in listOf("", "पूर्व + अम् ", "द्वि + तीय + अम् ").withIndex()) {
            val source = "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
                "युज् + ल्युट् + ङस् ${qualifier}फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
            val failure = assertFailsWith<InvocationTargetException> {
                compileAndInspect(source, "CompiledMissingHistory$index")
            }
            assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE,
                (failure.cause as CompiledPaniniExecutionException).error)
        }
    }

    @Test
    fun `named history loads select the latest matching completed action`() {
        val prefix = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n"
        val source = prefix + "युज् + ल्युट् + ङस् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("पञ्च", (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
        assertEquals("पञ्च", compileAndInspect(source, "CompiledLatestHistory").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `previous named result ignores intervening actions in both backends`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् पूर्व + अम् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val vm = PaniniVM()
        val results = vm.evalScript(source)
        assertEquals("त्रीणि", (results.last() as ExecutionResult.Success).value, results.toString())
        assertEquals("त्रीणि", compileAndInspect(source, "CompiledPreviousHistory").values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `condition can compare a previous named result`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
            "यदि युज् + ल्युट् + ङस् पूर्व + सुँ फल + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तर्हि " +
            "एक + अम् मुद्र् + णिच् + लोट् + सिप् अन्यथा द्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        val interpreted = kotlin.test.assertIs<ExecutionResult.Success>(results.last(), results.toString()).value
        assertEquals("एक", interpreted, results.toString())
        assertEquals(interpreted, compileAndInspect(source, "CompiledPreviousHistoryCondition")
            .values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `loop reevaluates named action history rather than body truth`() {
        for ((index, qualifier) in listOf("", "पूर्व + सुँ ").withIndex()) {
            val initial = if (qualifier.isEmpty()) "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n"
                else "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                    "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n"
            val source = initial +
                "पञ्चन् + कृत्वसुच् यावत् युज् + ल्युट् + ङस् ${qualifier}फल + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तावत् " +
                "द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
            val completion = results.filterIsInstance<ExecutionResult.Success>().last { it.operation == "pvm.while" }
            val expectedIterations = if (qualifier.isEmpty()) 1L else 2L
            assertEquals(expectedIterations, completion.iterationCount)
            val compiled = compileAndInspect(source, "CompiledNamedLoop$index")
            val outcome = compiled.values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa
            assertEquals(expectedIterations, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `ordinal named results preserve chronological order in both backends`() {
        for ((index, fixture) in listOf("प्रथम + अम्" to "त्रीणि", "द्वि + तीय + अम्" to "पञ्च").withIndex()) {
            val (qualifier, expected) = fixture
            val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
                "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
                "युज् + ल्युट् + ङस् $qualifier फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            assertEquals(expected, (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value)
            assertEquals(expected, compileAndInspect(source, "CompiledOrdinalHistory$index")
                .values.getValue("LastResult").toDisplayText())
        }
    }

    @Test
    fun `ordinal references work in conditions and bounded loops`() {
        val prefix = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
            "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n"
        val condition = "युज् + ल्युट् + ङस् प्रथम + सुँ फल + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप्"
        val branch = prefix + "यदि $condition तर्हि एक + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा द्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("एक", (PaniniVM().evalScript(branch).last() as ExecutionResult.Success).value)
        assertEquals("एक", compileAndInspect(branch, "CompiledOrdinalCondition").values.getValue("LastResult").toDisplayText())
        val loop = prefix + "द्वि + कृत्वसुच् यावत् $condition तावत् नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(loop)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        val completion = results.filterIsInstance<ExecutionResult.Success>().last { it.operation == "pvm.while" }
        assertEquals(2L, completion.iterationCount)
        val outcome = compileAndInspect(loop, "CompiledOrdinalLoop").values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa
        assertEquals(2L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
    }
    @Test
    fun `multiple history operands reload inside bounded and unbounded loops`() {
        for ((index, bound) in listOf("", "पञ्चन् + कृत्वसुच् ").withIndex()) {
            val source = "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।\n" +
                "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n" +
                bound + "यावत् युज् + ल्युट् + ङस् फल + सुँ " +
                "युज् + ल्युट् + ङस् प्रथम + ङसिँ फल + ङसिँ अधिक + सुँ असँ + लट् + तिप् " +
                "तावत् एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
            val completion = results.filterIsInstance<ExecutionResult.Success>().last { it.operation == "pvm.while" }
            assertEquals(1L, completion.iterationCount)
            val outcome = compileAndInspect(source, "CompiledReloadedHistory$index")
                .values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa
            assertEquals(1L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
        }
    }

    @Test
    fun `dice named choice result retains its number after printing`() {
        val source = File("examples/algorithms/dice_opposite_face.pvm").readText()
        val program = CompilerFrontend.lower(source, "DiceNamedHistory")
        assertTrue(program.entryPoint.any { it is CompilerInstruction.LoadActionResult && it.dhatuUpadesha == "चिञ्" })
        compileAndInspect(source, "CompiledDiceNamedHistory")
    }
    @Test
    fun `historical action results never silently alias the latest print result`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "युज् + ल्युट् + ङस् फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertEquals("त्रीणि", (results.last() as ExecutionResult.Success).value)
        val compiled = compileAndInspect(source, "CompiledHistoricalActionResult")
        assertEquals("त्रीणि", compiled.values.getValue("LastResult").toDisplayText())
    }
    @Test
    fun `objectless prior action display resolves context in both backends`() {
        for ((index, target) in listOf("" to "त्रीणि", "नवन् + शस् " to "नवन्").withIndex()) {
            val (objectSource, expected) = target
            val source = "एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा " +
                objectSource + "मुद्र् + णिच् + लोट् + सिप् ।"
            val interpreted = PaniniVM().evalScript(source)
            assertEquals(expected,
                (interpreted.last() as ExecutionResult.Success).value)
            val compiled = compileAndInspect(source, "CompiledEllipticalPriorDisplay$index")
            assertEquals(expected, compiled.values.getValue("LastResult").toDisplayText())
        }
    }
    @Test
    fun `conditional prior actions execute only the selected branch in both backends`() {
        for ((index, condition) in listOf("एक + टा" to 3L, "द्वि + भ्याम्" to 7L).withIndex()) {
            val (operand, expected) = condition
            val source = "यदि एक + सुँ $operand सम + सुँ असँ + लट् + तिप् तर्हि " +
                "एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा " +
                "फल + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् अन्यथा " +
                "त्रि + शस् चतुर् + शस् च युज् + णिच् + क्त्वा " +
                "फल + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् ।"
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(expected, ((interpreted.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
            val compiled = compileAndInspect(source, "CompiledConditionalPrior$index")
            assertEquals(expected, (compiled.values.getValue("परिणाम") as SanskritValue.Sankhya).value)
            assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
        }
        val unselectedFailure = "यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि " +
            "एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा " +
            "फल + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् अन्यथा " +
            "एक + अम् द्वि + औट् च वि + युज् + णिच् + ल्यप् " +
            "फल + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(unselectedFailure)
        assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
        val compiled = compileAndInspect(unselectedFailure, "CompiledUnselectedPriorFailure")
        assertEquals(3L, (compiled.values.getValue("परिणाम") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `failed compiled prior action stops before the reusable main command`() {
        val source = """
            प्रदर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥
            एक + अम् शून्य + अम् च वि + भज् + णिच् + ल्यप्
            प्रदर्शन + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val failure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(source, "CompiledFailedPriorProcedure")
        }
        assertTrue(failure.cause?.message.orEmpty().contains("शून्य"), failure.cause.toString())
    }

    @Test
    fun `prior action executes before a compiled reusable procedure call`() {
        val source = """
            प्रदर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            फल + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा
            प्रदर्शन + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val compiled = compileAndInspect(source, "CompiledPriorProcedure")
        assertEquals("त्रीणि", compiled.values.getValue("LastResult").toDisplayText())
    }

    @Test
    fun `multiple prior actions preserve explicit result flow in compiler IR`() {
        val source = "एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा " +
            "फल + अम् त्रि + शस् च युज् + णिच् + क्त्वा " +
            "फल + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् ।"
        val compiled = compileAndInspect(source, "CompiledMultiplePriorActions")
        assertEquals(6L, (compiled.values.getValue("परिणाम") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `prior action morphology shares primitive lowering with tatah`() {
        for ((index, item) in listOf("युज् + णिच् + क्त्वा" to 3L,
            "वि + युज् + णिच् + ल्यप्" to 1L,
            "युज् + णिच् + लोट् + सिप् ततः" to 3L).withIndex()) {
            val (addition, expected) = item
            val source = "द्वि + औट् एक + अम् च $addition फल + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् " +
                "ततः फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"
            val compiled = compileAndInspect(source, "CompiledPriorAction$index")
            assertEquals(expected, (compiled.values.getValue("परिणाम") as SanskritValue.Sankhya).value)
            assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
        }
    }

    @Test
    fun `una and adhika numeral constructions preserve values in both backends`() {
        for ((construction, expected) in listOf(
            "एक + ऊन + विंशति" to 19L,
            "द्वि + विंशति + अधिक + शत" to 122L,
        )) {
            val source = "$construction + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् ।"
            val compiled = compileAndInspect(source, "CompiledConstructedNumeral$expected")
            assertEquals(expected, (compiled.values.getValue("परिणाम") as SanskritValue.Sankhya).value)
            val interpreted = PaniniVM().evalScript(source)
            assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
            assertEquals(expected, ((interpreted.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
            assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
        }
    }
    @Test
    fun `natural membership uses locative collection in compiled and interpreted execution`() {
        val source = """
            एक + अम् त्रि + शस् च सम् + ग्रहँ + श्ना + लोट् + सिप्
                ततः फल + अम् सूची + ङि स्था + णिच् + लोट् + सिप् ।
            यदि एक + सुँ सूची + ङि असँ + लट् + तिप् तर्हि सत्य + सुँ असँ + लट् + तिप् अन्यथा असत्य + सुँ असँ + लट् + तिप्
                ततः फल + अम् उपस्थित + ङि स्था + णिच् + लोट् + सिप् ।
            यदि शून्य + सुँ सूची + ङि असँ + लट् + तिप् तर्हि सत्य + सुँ असँ + लट् + तिप् अन्यथा असत्य + सुँ असँ + लट् + तिप् ।
        """.trimIndent()
        val compiled = compileAndInspect(source, "CompiledNaturalMembership")
        assertEquals(SanskritValue.Satya(true), compiled.values.getValue("उपस्थित"))
        assertEquals(SanskritValue.Satya(false), compiled.values.getValue("LastResult"))
        val interpreted = PaniniVM().evalScript(source)
        assertTrue(interpreted.none { it is ExecutionResult.Failure }, interpreted.toString())
        assertEquals(SanskritValue.Satya(false), (interpreted.last() as ExecutionResult.Success).typedValue)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `locative ordinal lowers to a direct one based collection index`() {
        val source = """
            एक + अम् द्वि + औट् त्रि + शस् च सम् + ग्रहँ + श्ना + लोट् + सिप्
                ततः फल + अम् सूची + ङि स्था + णिच् + लोट् + सिप् ।
            सूची + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
        """.trimIndent()
        val compiled = compileAndInspect(source, "CompiledOrdinalCollectionIndex")
        assertEquals(2L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `bare numeric conditional values remain typed compiler constants`() {
        val source =
            "यदि एक + अम् एक + अम् च विद् + लोट् + थास् " +
                "तर्हि द्वि + औ असँ + लट् + तस् अन्यथा त्रि + जस् असँ + लट् + झि ।"

        val compiled = compileAndInspect(source, "CompiledBareNumericConditional")

        assertEquals(3L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `natural indexed retrieval lowers source and position to index IR`() {
        val source = """
            एक + अम् क्षिप् + णिच् + लोट् + सिप् ततः क्षिप् + घञ् + ङस् फल + अम् क्रम + ङि स्था + णिच् + लोट् + सिप् ।
            द्वि + औट् क्रम + ङि नि + क्षिप् + लोट् + सिप् ततः क्षिप् + घञ् + ङस् फल + अम् क्रम + ङि स्था + णिच् + लोट् + सिप् ।
            द्वि + औट् क्रमाङ्क + ङि स्था + णिच् + लोट् + सिप् ।
            क्रम + ङसिँ क्रमाङ्क + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
        """.trimIndent()

        val compiled = compileAndInspect(source, "CompiledNaturalIndexedRetrieval")

        assertEquals(2L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `collection position search has interpreted and compiled parity`() {
        val source = """
            एक + अम् द्वि + औट् द्वि + औट् च सम् + ग्रहँ + श्ना + लोट् + सिप्
                ततः फल + अम् सूची + ङि स्था + णिच् + लोट् + सिप् ।
            सूची + ङि द्वि + ओस् स्थान + अम् अनु + इष् + लोट् + सिप् ।
        """.trimIndent()

        val interpreted = PaniniVM().evalScript(source)
        assertEquals(2L, ((interpreted.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
        val compiled = compileAndInspect(source, "CompiledCollectionPosition")
        assertEquals(2L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `existential clause branches directly on a named truth state`() {
        val source = """
            सत्य + अम् अवस्था + ङि स्था + णिच् + लोट् + सिप् ।
            यदि अवस्था + सुँ असँ + लट् + तिप्
                तर्हि सत्य + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप्
                अन्यथा असत्य + अम् परिणाम + ङि स्था + णिच् + लोट् + सिप् ।
        """.trimIndent()

        val compiled = compileAndInspect(source, "CompiledExistentialTruthClause")

        assertEquals(true, (compiled.values.getValue("परिणाम") as SanskritValue.Satya).boolean)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `natural locative insertion appends through explicit compiler IR`() {
        val source = """
            एक + अम् क्षिप् + णिच् + लोट् + सिप् ततः क्षिप् + घञ् + ङस् फल + अम् क्रम + ङि स्था + णिच् + लोट् + सिप् ।
            द्वि + औट् क्रम + ङि नि + क्षिप् + लोट् + सिप् ततः क्षिप् + घञ् + ङस् फल + अम् नवीनक्रम + ङि स्था + णिच् + लोट् + सिप् ।
        """.trimIndent()

        val compiled = compileAndInspect(source, "CompiledNaturalLocativeInsertion")
        val result = requireNotNull(compiled.values["नवीनक्रम"]) { compiled.values.toString() } as SanskritValue.Suchi

        assertEquals(listOf(1L, 2L), result.items.map { (it as SanskritValue.Sankhya).value })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `natural range choice excludes values in ablative collection`() {
        val source = """
            एक + ङसिँ द्वि + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            एक + अम् क्षिप् + णिच् + लोट् + सिप् ततः दा + लोट् + सिप् क्षिप् + घञ् + ङस् फल + अम् क्रम + ङे ।
            क्रम + अम् वृज् + णिच् + क्त्वा चिञ् + श्नु + लोट् + सिप् ततः चयन + ङे दा + लोट् + सिप् ।
        """.trimIndent()

        val compiled = compileAndInspect(source, "CompiledNaturalExcludedChoice")

        assertEquals(2L, (compiled.values.getValue("चयन") as SanskritValue.Sankhya).value)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `compiled execution preserves interpreter failure details`() {
        val source = collectionProgram("मूल्य + अम् सूची + ङसिँ चतुर् + सुप् ग्रहँ + श्ना + लोट् + सिप्")
        val interpreted = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Failure>().last()
        val bytes = BytecodeCompiler.compile(source, "CompiledInvalidListIndex")
        val runtimeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? = object : MethodVisitor(ASM9) {
                    override fun visitMethodInsn(
                        opcode: Int,
                        owner: String?,
                        name: String?,
                        descriptor: String?,
                        isInterface: Boolean,
                    ) {
                        if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                            name?.let(runtimeCalls::add)
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledInvalidListIndex", bytes)

        val invocation = assertFailsWith<InvocationTargetException> {
            generated.getMethod("execute").invoke(null)
        }
        val compiled = invocation.targetException as CompiledPaniniExecutionException

        assertTrue("storeValue" in runtimeCalls, runtimeCalls.toString())
        assertTrue(runtimeCalls.none { it.startsWith("evaluate") }, runtimeCalls.toString())
        assertEquals(interpreted.error, compiled.error)
        assertEquals(interpreted.message, compiled.message)
        assertEquals(interpreted.trace, compiled.trace)
    }

    @Test
    fun `state backed for each accumulation executes directly`() {
        val source = collectionProgram("सूची + अम् यु + टा दशन् + भ्यस् अनु + वृत् + लोट् + थास्")
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListForEach")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(16L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(3, compiled.runtimeCalls.count { it == "storeValue" })
        assertEquals(1, compiled.runtimeCalls.count { it == "executeDirectValue" })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `higher order list operations execute directly`() {
        val cases = listOf(
            CollectionResultCase(
                name = "Map",
                operation = "सूची + अम् एधँ + टा सम् + यु + लोट् + सिप्",
                expected = SanskritValue.Suchi(
                    listOf(
                        SanskritValue.Sankhya(2L, "द्वे"),
                        SanskritValue.Sankhya(4L, "चत्वारि"),
                        SanskritValue.Sankhya(6L, "षट्"),
                    ),
                    dev.panini.execution.ListMemberType.NUMBER,
                ),
            ),
            CollectionResultCase(
                name = "Filter",
                operation = "सूची + अम् यु + टा वि + वृज् + लोट् + थास्",
                expected = SanskritValue.Suchi(listOf(SanskritValue.Sankhya(2L, "द्वि"))),
            ),
            CollectionResultCase(
                name = "Fold",
                operation = "सूची + अम् यु + टा शून्य + ङे सम् + क्षिप् + लोट् + सिप्",
                expected = SanskritValue.Sankhya(6L, "षट्"),
            ),
        )

        cases.forEach { case ->
            val source = collectionProgram(case.operation)
            val interpretedResults = PaniniVM().evalScript(source)
            assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
            val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
            val compiled = compileAndInspect(source, "CompiledDirectList${case.name}")

            assertEquals(interpreted, compiled.values.getValue("LastResult"), case.name)
            assertEquals(case.expected, compiled.values.getValue("LastResult"), case.name)
            assertTrue("evaluate" !in compiled.runtimeCalls, "$case: ${compiled.runtimeCalls}")
        }
    }

    @Test
    fun `nested stored lists flatten directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            एक + अम् द्वि + औट् च प्रथमा + ङे दा + लोट् + सिप् ।
            त्रि + शस् चतुर् + शस् च द्वितीया + ङे दा + लोट् + सिप् ।
            प्रथमा + अम् द्वितीया + अम् च संयुक्ता + ङे दा + लोट् + सिप् ।
            संयुक्ता + अम् तन् + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListFlatten")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        val nested = compiled.values.getValue("संयुक्ता") as SanskritValue.Suchi
        assertTrue(nested.items.all { it is SanskritValue.Suchi }, nested.toString())
        val flattened = compiled.values.getValue("LastResult") as SanskritValue.Suchi
        assertEquals(listOf(1L, 2L, 3L, 4L), flattened.items.map { (it as SanskritValue.Sankhya).value })
        assertEquals(7, compiled.runtimeCalls.count { it == "storeValue" })
        assertEquals(0, compiled.runtimeCalls.count { it == "executeDirectValue" })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `state backed list transformations execute directly`() {
        val cases = listOf(
            CollectionCase(
                name = "Reverse",
                operation = "सूची + अम् प्रति + वृत् + लोट् + थास्",
                expected = listOf(3L, 2L, 1L),
            ),
            CollectionCase(
                name = "Append",
                operation = "सूची + अम् चतुर् + शस् च क्षिप् + लोट् + सिप्",
                expected = listOf(1L, 2L, 3L, 4L),
            ),
            CollectionCase(
                name = "Slice",
                operation = "सूची + ङस् द्वि + तीय + ङसिँ त्रि + तीय + शस् परि + अन्त + अम् अंश + अम् ग्रहँ + श्ना + लोट् + सिप्",
                expected = listOf(2L, 3L),
            ),
        )

        cases.forEach { case ->
            val source = collectionProgram(case.operation)
            val interpretedResults = PaniniVM().evalScript(source)
            assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
            val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
            val compiled = compileAndInspect(source, "CompiledDirectList${case.name}")

            assertEquals(interpreted, compiled.values.getValue("LastResult"), case.name)
            val result = compiled.values.getValue("LastResult") as SanskritValue.Suchi
            assertEquals(case.expected, result.items.map { (it as SanskritValue.Sankhya).value }, case.name)
            assertEquals(0, compiled.runtimeCalls.count { it == "executeDirectValue" }, case.name)
            assertTrue("evaluate" !in compiled.runtimeCalls, "$case: ${compiled.runtimeCalls}")
        }
    }

    @Test
    fun `state backed list pop executes directly`() {
        val source = collectionProgram("सूची + ङस् अन्तिम + अम् उद् + हृ + लोट् + सिप्")
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListPop")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(3L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(listOf(1L, 2L, 3L), (compiled.values.getValue("सूची") as SanskritValue.Suchi).items.map { (it as SanskritValue.Sankhya).value })
        assertEquals(0, compiled.runtimeCalls.count { it == "executeDirectValue" })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `two stored lists concatenate directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            एक + अम् द्वि + औट् च सम् + ग्रहँ + श्ना + लोट् + सिप्
                ततः फल + अम् पूर्वसूची + ङि स्था + णिच् + लोट् + सिप् ।
            त्रि + शस् चतुर् + शस् च सम् + ग्रहँ + श्ना + लोट् + सिप्
                ततः फल + अम् उत्तरसूची + ङि स्था + णिच् + लोट् + सिप् ।
            पूर्वसूची + अम् उत्तरसूची + अम् च सम् + युज् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListConcat")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        val result = compiled.values.getValue("LastResult") as SanskritValue.Suchi
        assertEquals(listOf(1L, 2L, 3L, 4L), result.items.map { (it as SanskritValue.Sankhya).value })
        assertTrue("executeDirectValue" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `constructed list and length execute directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            एक + अम् द्वि + औट् त्रि + शस् च सूची + ङे दा + लोट् + सिप् ।
            सूची + अम् गण् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListLength")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(3L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        val list = compiled.values.getValue("सूची") as SanskritValue.Suchi
        assertEquals(listOf(1L, 2L, 3L), list.items.map { (it as SanskritValue.Sankhya).value })
        assertEquals(3, compiled.runtimeCalls.count { it == "storeValue" })
        assertEquals(0, compiled.runtimeCalls.count { it == "executeDirectValue" })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `state backed list indexing executes directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            दशन् + शस् विंशति + अम् त्रिंशत् + अम् च सूची + ङे दा + लोट् + सिप् ।
            मूल्य + अम् सूची + ङसिँ द्वितीय + ङि ग्रहँ + श्ना + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListIndex")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(20L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(0, compiled.runtimeCalls.count { it == "executeDirectValue" })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `state backed list indexing accepts a numeric index stored under a symbolic name`() {
        val source = """
            दशन् + शस् विंशति + अम् त्रिंशत् + अम् च सूची + ङे दा + लोट् + सिप् ।
            द्वि + औट् क्रमाङ्क + ङे दा + लोट् + सिप् ।
            मूल्य + अम् सूची + ङसिँ क्रमाङ्क + ङि ग्रहँ + श्ना + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectNamedListIndex")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(20L, (compiled.values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(0, compiled.runtimeCalls.count { it == "executeDirectValue" })
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `state backed list containment executes directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            एक + अम् द्वि + औट् त्रि + शस् च सम् + ग्रहँ + श्ना + लोट् + सिप्
                ततः फल + अम् सूची + ङि स्था + णिच् + लोट् + सिप् ।
            यदि द्वि + औ सूची + ङि असँ + लट् + तस्
                तर्हि सत्य + अम् सदस्यता + ङि स्था + णिच् + लोट् + सिप्
                अन्यथा असत्य + अम् सदस्यता + ङि स्था + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledDirectListContains")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(true, (compiled.values.getValue("LastResult") as SanskritValue.Satya).boolean)
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `implicit tatah print consumes the direct numeric result`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥

            द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectTatahPrint")
        val runtimeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(runtimeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectTatahPrint", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals("पञ्च", values.getValue("LastResult").toDisplayText())
        assertEquals(0, runtimeCalls.count { it == "executeDirectValue" }, runtimeCalls.toString())
        assertTrue("evaluate" !in runtimeCalls, runtimeCalls.toString())
    }

    @Test
    fun `print leaf loads previously compiled state directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥

            सप्तन् + शस् अवस्था + ङे दा + लोट् + सिप् ।
            अवस्था + अम् मुद्र् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectStatePrint")
        val runtimeCalls = mutableListOf<String>()
        var referencesState = false
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitLdcInsn(value: Any?) {
                            if (value == "अवस्था") referencesState = true
                        }

                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(runtimeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectStatePrint", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(7L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        assertEquals("सप्तन्", values.getValue("LastResult").toDisplayText())
        assertTrue("storeValue" in runtimeCalls, runtimeCalls.toString())
        assertTrue("executeDirectValue" !in runtimeCalls, runtimeCalls.toString())
        assertTrue("evaluate" !in runtimeCalls, runtimeCalls.toString())
        assertTrue(referencesState)
    }

    @Test
    fun `simple print leaf executes directly without the interpreter bridge`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥

            पञ्चन् + शस् मुद्र् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectPrint")
        val runtimeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(runtimeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectPrint", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertTrue("executeDirectValue" !in runtimeCalls, runtimeCalls.toString())
        assertTrue("evaluate" !in runtimeCalls, runtimeCalls.toString())
    }

    @Test
    fun `tatah numeric pipeline stores its result without the interpreter bridge`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ततः दा + लोट् + सिप् फल + अम् अवस्था + ङे ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectTatahPipeline")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectTatahPipeline", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(interpreted, values.getValue("अवस्था"))
        assertEquals(5L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        assertTrue("executeDirectValue" !in executeCalls, executeCalls.toString())
        assertTrue("storeValue" in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `explicit phala stores the previous direct result without the interpreter bridge`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
            फल + अम् अवस्था + ङे दा + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectPhalaStore")
        val executeCalls = mutableListOf<String>()
        var referencesLastResult = false
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitLdcInsn(value: Any?) {
                            if (value == "LastResult") referencesLastResult = true
                        }

                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectPhalaStore", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(interpreted, values.getValue("अवस्था"))
        assertEquals(5L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        assertTrue("executeDirectValue" !in executeCalls, executeCalls.toString())
        assertTrue("storeValue" in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateAndStore" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `fixed repetition loads compiled state directly on every iteration`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् अवस्था + ङे दा + लोट् + सिप् ।
            त्रि + कृत्वसुच् अवस्था + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectStateRepeat")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectStateRepeat", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(3L, (values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(2L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        assertTrue(executeCalls.count { it == "storeValue" } == 3, executeCalls.toString())
        assertTrue(executeCalls.count { it == "executeDirectValue" } == 0, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `simple loop result target executes without the interpreter bridge`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् अवस्था + ङे दा + लोट् + सिप् ।
            त्रि + कृत्वसुच् यावत् अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् शून्य + अम् अवस्था + ङे दा + लोट् + सिप् ततः परिणाम + ङे दा + लोट् + सिप् ।
        """.trimIndent()
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectLoopTarget")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectLoopTarget", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>
        val outcome = values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa

        assertEquals(outcome, values.getValue("LastResult"))
        assertEquals("विजय", outcome.fields.getValue("अवस्था").toDisplayText())
        assertEquals(1L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
        assertTrue("executeDirectLoopTarget" !in executeCalls, executeCalls.toString())
        assertTrue("executeDirectValue" in executeCalls, executeCalls.toString())
        assertTrue("evaluateLoopTarget" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `bounded direct state loop lowers its exhaustion leaf directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् अवस्था + ङे दा + लोट् + सिप् ।
            एक + कृत्वसुच् यावत् अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् एक + अम् अवस्था + ङे दा + लोट् + सिप् अन्यथा द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectExhaustion")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectExhaustion", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(1L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        val outcome = values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa
        assertEquals("समाप्ति", outcome.fields.getValue("अवस्था").toDisplayText())
        assertEquals(1L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
        assertTrue(executeCalls.count { it == "storeValue" } == 11, executeCalls.toString())
        assertTrue(executeCalls.count { it == "executeDirectValue" } == 0, executeCalls.toString())
        assertTrue("executeDirectBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `bounded loop reads a negated named truth state directly`() {
        val source = """
            शून्य + अम् एक + अम् च विद् + लोट् + थास् ।
            फल + अम् अवस्था + ङे दा + लोट् + सिप् ।
            त्रि + कृत्वसुच् यावत् अवस्था + सुँ न भू + लट् + तिप् तावत् एक + अम् मुद्र् + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val compiled = compileAndInspect(source, "CompiledNegatedNamedTruthLoop")

        assertEquals(interpreted, compiled.values.getValue("LastResult"))
        assertEquals(false, (compiled.values.getValue("अवस्था") as SanskritValue.Satya).boolean)
        val outcome = compiled.values.getValue("LastResult") as SanskritValue.Rupa
        assertEquals("समाप्ति", outcome.fields.getValue("अवस्था").toDisplayText())
        assertEquals(3L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
        assertTrue("evaluateBoolean" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
        assertTrue("evaluate" !in compiled.runtimeCalls, compiled.runtimeCalls.toString())
    }

    @Test
    fun `bounded state loop loads and stores directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् अवस्था + ङे दा + लोट् + सिप् ।
            त्रि + कृत्वसुच् यावत् अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् शून्य + अम् अवस्था + ङे दा + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectStateLoop")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectStateLoop", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(0L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        val outcome = values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa
        assertEquals("विजय", outcome.fields.getValue("अवस्था").toDisplayText())
        assertEquals(1L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
        assertTrue(executeCalls.count { it == "storeValue" } == 10, executeCalls.toString())
        assertTrue("executeDirectBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `assigned state feeds a directly compiled final conditional`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            द्वि + औट् अवस्था + ङे दा + लोट् + सिप् ।
            यदि अवस्था + अम् एक + अम् च विद् + लोट् + थास् तर्हि द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् अन्यथा शून्य + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledStateConditional")
        val executeCalls = mutableListOf<String>()
        var createsReference = false
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                            if (owner == "dev/panini/compiler/PaniniRuntime" &&
                                name == "createReferenceExpression"
                            ) {
                                createsReference = true
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledStateConditional", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(5L, (values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertEquals(2L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        assertTrue("storeValue" in executeCalls, executeCalls.toString())
        assertTrue("executeDirectBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
        assertTrue(!createsReference)
    }

    @Test
    fun `straight line assignment is loaded directly by a later numeric leaf`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            त्रि + शस् अवस्था + ङे दा + लोट् + सिप् ।
            अवस्था + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledDirectLoad")
        val executeCalls = mutableListOf<String>()
        var createsReference = false
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                            if (owner == "dev/panini/compiler/PaniniRuntime" &&
                                name == "createReferenceExpression"
                            ) {
                                createsReference = true
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledDirectLoad", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(3L, (values.getValue("अवस्था") as SanskritValue.Sankhya).value)
        assertEquals(5L, (values.getValue("LastResult") as SanskritValue.Sankhya).value)
        assertTrue("storeValue" in executeCalls, executeCalls.toString())
        assertTrue(executeCalls.count { it == "executeDirectValue" } == 0, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateAndStore" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `terminal literal assignment stores compiled state directly`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            त्रि + शस् अवस्था + ङे दा + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledTerminalStore")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledTerminalStore", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals(interpreted, values.getValue("अवस्था"))
        assertTrue("storeValue" in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `literal numeric condition branches without the interpreter bridge`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            यदि द्वि + औट् एक + अम् च विद् + लोट् + थास् तर्हि द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् अन्यथा शून्य + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledLiteralCondition")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledLiteralCondition", bytes)
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertEquals(5L, (compiled as SanskritValue.Sankhya).value)
        assertTrue("executeDirectBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluateBoolean" !in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `pure numeric leaves execute directly without the interpreter bridge`() {
        val source = """
            परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् मुद्र् + लोट् + सिप् ॥

            एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।
            दशन् + शस् त्रि + शस् च वि + युज् + णिच् + लोट् + सिप् ।
            त्रि + शस् द्वि + औट् च गण् + णिच् + लोट् + सिप् ।
            दशन् + शस् द्वि + औट् च हृ + लोट् + सिप् ।
            दशन् + शस् त्रि + शस् च शिष् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(interpretedResults.none { it is ExecutionResult.Failure }, interpretedResults.toString())
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledNumericLeaves")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledNumericLeaves", bytes)
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertEquals(1L, (compiled as SanskritValue.Sankhya).value)
        assertEquals(0, executeCalls.count { it == "executeDirectValue" }, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `compiled parameter frames preserve structured values`() {
        val runtime = CompiledProgramRuntime()
        val structuredOutcome = SanskritValue.Rupa(
            "परिणाम",
            mapOf(
                "अवस्था" to SanskritValue.Shabda("विजय"),
                "प्रयत्न-सङ्ख्या" to SanskritValue.Sankhya(3L, "त्रीणि"),
            ),
        )
        runtime.storeValue("LastResult", structuredOutcome)
        runtime.enterFrame(arrayOf("मान"), arrayOf(structuredOutcome))

        val returned = runtime.resolveValue("मान")

        runtime.exitFrame()
        val structured = returned as SanskritValue.Rupa
        assertEquals("परिणाम", structured.schema)
        assertEquals("विजय", structured.fields.getValue("अवस्था").toDisplayText())
        assertEquals(3L, (structured.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `compiled runtime exposes only the unified action value entry point`() {
        val methods = CompiledProgramRuntime::class.java.declaredMethods.map { it.name }.toSet()

        assertTrue("executeDirectValue" in methods)
        assertTrue("executeDirect" !in methods)
        assertTrue("executeDirectBoolean" !in methods)
        assertTrue("executeDirectStore" !in methods)
        assertTrue("executeDirectLoopTarget" !in methods)
        assertTrue("publishLoopOutcome" !in methods)
    }

    @Test
    fun `large grammatical loop bounds use explicit numeric value comparison`() {
        val source = """
            शून्य + अम् अवस्था + ङे दा + लोट् + सिप् ।
            कोटि + कृत्वसुच् यावत् अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् एक + अम् अवस्था + ङे दा + लोट् + सिप् ।
        """.trimIndent()
        val bytes = BytecodeCompiler.compile(source, "CompiledLargeLoopBound")
        val instructions = mutableListOf<Int>()
        val valueCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor = object : MethodVisitor(ASM9) {
                    override fun visitInsn(opcode: Int) {
                        instructions += opcode
                    }

                    override fun visitVarInsn(opcode: Int, varIndex: Int) {
                        instructions += opcode
                    }

                    override fun visitMethodInsn(
                        opcode: Int,
                        owner: String?,
                        name: String?,
                        descriptor: String?,
                        isInterface: Boolean,
                    ) {
                        if (owner == "dev/panini/compiler/CompilerValueOperations") {
                            name?.let(valueCalls::add)
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledLargeLoopBound", bytes)
        @Suppress("UNCHECKED_CAST")
        val result = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>
        val outcome = result.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa

        assertTrue(ALOAD in instructions)
        assertTrue("lessThan" in valueCalls, valueCalls.toString())
        assertEquals(0L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `nested compiled loops preserve interpreter state parity`() {
        val source = """
            हृ + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            अन्तरावस्था + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप् ततः दा + लोट् + सिप् फल + अम् अन्तरावस्था + ङे ॥

            क्षि + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            बाह्यावस्था + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप् ततः दा + लोट् + सिप् फल + अम् बाह्यावस्था + ङे ॥

            अन्तरचक्र + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            द्वि + औट् अन्तरावस्था + ङे दा + लोट् + सिप् ।
            यावत् अन्तरावस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् हृ + ल्युट् + टा कृ + लोट् + सिप् ॥

            बाह्यचक्र + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            अन्तरचक्र + टा कृ + लोट् + सिप् ।
            क्षि + ल्युट् + टा कृ + लोट् + सिप् ॥

            शून्य + अम् अन्तरावस्था + ङे दा + लोट् + सिप् ।
            द्वि + औट् बाह्यावस्था + ङे दा + लोट् + सिप् ।
            यावत् बाह्यावस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् बाह्यचक्र + टा कृ + लोट् + सिप् ।
            मुद्र् + णिच् + लोट् + सिप् बाह्यावस्था + अम् ।
        """.trimIndent()
        // Both counters are program state, set at top level, so the procedures that count them down share them.
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val generated = BytecodeCompiler.compileAndLoad(source, "CompiledNestedLoops")
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertEquals("शून्यम्", compiled.toDisplayText())
    }

    @Test
    fun `recursive generated samjna calls unwind and resume top-level execution`() {
        val source = """
            हृ + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            अवस्था + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप् ततः दा + लोट् + सिप् फल + अम् अवस्था + ङे ।
            गण् + ल्युट् + टा कृ + लोट् + सिप् ॥

            गण् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            यदि अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तर्हि हृ + ल्युट् + टा कृ + लोट् + सिप् अन्यथा स्था + लोट् + सिप् ॥

            त्रि + शस् अवस्था + ङे दा + लोट् + सिप् ।
            गण् + ल्युट् + टा कृ + लोट् + सिप् ।
            मुद्र् + णिच् + लोट् + सिप् अवस्था + अम् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val generated = BytecodeCompiler.compileAndLoad(source, "CompiledRecursiveCountdown")
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertEquals("शून्यम्", compiled.toDisplayText())
    }

    @Test
    fun `compiled named calls enforce signatures and prohibitions`() {
        val wrongType = """
            गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मान + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            राम + अम् गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val prohibited = """
            वि + भज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            द्वितीय + सुँ शून्य + सुँ न भू + लिङ् + तिप् ।
            प्रथम + अम् द्वितीय + अम् च वि + भज् + णिच् + लोट् + सिप् ॥
            दशन् + शस् शून्य + अम् च वि + भज् + णिच् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()

        val typeFailure = assertFailsWith<InvocationTargetException> {
            compileAndInspect(wrongType, "RejectedCompiledType")
        }
        val prohibitionFailure = assertFailsWith<CompilerUnsupportedException> {
            BytecodeCompiler.compile(prohibited, "RejectedCompiledProhibition")
        }

        val typedCause = typeFailure.cause as CompiledPaniniExecutionException
        assertEquals(dev.panini.execution.ExecutionError.INVALID_VALUE, typedCause.error)
        assertEquals("PROCEDURE_ARGUMENT_TYPE_MISMATCH", assertNotNull(typedCause.diagnostic).code)
        assertTrue(prohibitionFailure.message.orEmpty().contains("निषेध-प्रतिषेध"))
        assertEquals("PROCEDURE_PROHIBITION_TRIGGERED",
            assertNotNull(prohibitionFailure.diagnostic).code)
    }

    @Test
    fun `phala controlled loops have interpreter compiler parity`() {
        fun execute(source: String, className: String): Pair<SanskritValue, SanskritValue> {
            val interpreted = PaniniVM().evalScript(source)
                .filterIsInstance<ExecutionResult.Success>().last().typedValue!!
            val generated = BytecodeCompiler.compileAndLoad(source, className)
            @Suppress("UNCHECKED_CAST")
            val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
                .getValue("LastResult")
            return interpreted to compiled
        }

        val exhausted = """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            द्वि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val victory = """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            द्वि + औट् एक + अम् च विद् + लोट् + थास् ॥
            पञ्चन् + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
        """.trimIndent()

        val exhaustedResults = execute(exhausted, "CompiledPhalaExhaustion")
        val victoryResults = execute(victory, "CompiledPhalaVictory")
        assertEquals(exhaustedResults.first, exhaustedResults.second)
        assertEquals(victoryResults.first, victoryResults.second)
        assertEquals(
            "समाप्ति",
            (exhaustedResults.second as SanskritValue.Rupa).fields.getValue("अवस्था").toDisplayText(),
        )
        assertEquals(
            "विजय",
            (victoryResults.second as SanskritValue.Rupa).fields.getValue("अवस्था").toDisplayText(),
        )
    }

    @Test
    fun `bounded compiled loop publishes and pipes its exhaustion outcome`() {
        val source = """
            हृ + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            अवस्था + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप् ततः दा + लोट् + सिप् फल + अम् अवस्था + ङे ॥

            त्रि + शस् अवस्था + ङे दा + लोट् + सिप् ।
            द्वि + कृत्वसुच् यावत् अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् हृ + ल्युट् + टा कृ + लोट् + सिप् अन्यथा समाप्तम् + अम् मुद्र् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val generated = BytecodeCompiler.compileAndLoad(source, "CompiledLoopOutcome")
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>
        val outcome = values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa

        assertEquals(interpreted, values.getValue("LastResult"))
        assertEquals("समाप्ति", outcome.fields.getValue("अवस्था").toDisplayText())
        assertEquals(2L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
    }

    @Test
    fun `break signal exits the nearest compiled repetition`() {
        val source = """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            स्था + लोट् + सिप् ॥

            पञ्चन् + कृत्वसुच् प्रयत्न + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>()
            .single()
            .typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledBreakRepetition")
        val runtimeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor = object : MethodVisitor(ASM9) {
                    override fun visitMethodInsn(
                        opcode: Int,
                        owner: String?,
                        name: String?,
                        descriptor: String?,
                        isInterface: Boolean,
                    ) {
                        if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                            name?.let(runtimeCalls::add)
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledBreakRepetition", bytes)
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertTrue("requestBreak" in runtimeCalls, runtimeCalls.toString())
        assertTrue("evaluate" !in runtimeCalls, runtimeCalls.toString())
    }

    @Test
    fun `compiled non-halting loop obeys an explicit host budget`() {
        val source = """
            एक + अम् अवस्था + ङे दा + लोट् + सिप् ।
            यावत् अवस्था + अम् शून्य + अम् च विद् + लोट् + थास् तावत् एक + अम् अवस्था + ङे दा + लोट् + सिप् ।
        """.trimIndent()
        val generated = BytecodeCompiler.compileAndLoad(source, "CompiledBudgetedLoop")

        val thrown = assertFailsWith<InvocationTargetException> {
            generated.getMethod("execute", java.lang.Long.TYPE).invoke(null, 3L)
        }

        val limit = thrown.targetException as CompiledExecutionLimitExceededException
        assertTrue(limit.message.orEmpty().contains("3 iterations"))
    }

    @Test
    fun `parameterized named operation has interpreter compiler parity`() {
        val source = """
            व्यवकलन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            वाम + अम् दक्षिण + अम् च वि + युज् + णिच् + लोट् + सिप् ॥

            दक्षिण + ङस् द्वि + औट् वाम + ङस् पञ्चन् + शस् व्यवकलन + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpreted = PaniniVM().evalScript(source)
            .filterIsInstance<ExecutionResult.Success>().last().typedValue
        val generated = BytecodeCompiler.compileAndLoad(source, "CompiledParameterizedSamjna")
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertEquals(3L, (compiled as SanskritValue.Sankhya).value)
    }

    @Test
    fun `pipeline result enters a typed generated samjna operation`() {
        val source = """
            वर्धन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मान + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥

            एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ततः वर्धन + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val interpretedResults = PaniniVM().evalScript(source)
        assertTrue(
            interpretedResults.none { it is ExecutionResult.Failure },
            interpretedResults.joinToString(),
        )
        val interpreted = interpretedResults.filterIsInstance<ExecutionResult.Success>().last().typedValue
        val bytes = BytecodeCompiler.compile(source, "CompiledPipedSamjna")
        val executeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(executeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledPipedSamjna", bytes)
        @Suppress("UNCHECKED_CAST")
        val compiled = (generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>)
            .getValue("LastResult")

        assertEquals(interpreted, compiled)
        assertEquals(4L, (compiled as SanskritValue.Sankhya).value)
        assertTrue("executeDirectValue" !in executeCalls, executeCalls.toString())
        assertTrue("evaluate" !in executeCalls, executeCalls.toString())
    }

    @Test
    fun `two-counter proof compiles to JVM branches and executes`() {
        val source = File("examples/control_flow/two_counter_machine.pvm").readText()
        val bytes = BytecodeCompiler.compile(source, "CompiledTwoCounterMachine")
        val jumps = mutableListOf<Int>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor = object : MethodVisitor(ASM9) {
                    override fun visitJumpInsn(opcode: Int, label: Label?) {
                        jumps += opcode
                    }
                }
            },
            0,
        )

        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes("CompiledTwoCounterMachine", bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>

        assertTrue(IFEQ in jumps, "Conditional and loop exits must use JVM conditional branches.")
        assertTrue(GOTO in jumps, "The unbounded loop must contain a JVM backward branch.")
        assertEquals("त्रीणि", values.getValue("LastResult").toDisplayText())
        val outcome = values.getValue(CompilerIrLowering.LOOP_RECORD) as SanskritValue.Rupa
        assertEquals("विजय", outcome.fields.getValue("अवस्था").toDisplayText())
        assertEquals(7L, (outcome.fields.getValue("प्रयत्न-सङ्ख्या") as SanskritValue.Sankhya).value)
    }

    private fun compileAndInspect(source: String, className: String): CompiledExecution {
        val bytes = BytecodeCompiler.compile(source, className)
        val runtimeCalls = mutableListOf<String>()
        ClassReader(bytes).accept(
            object : ClassVisitor(ASM9) {
                override fun visitMethod(
                    access: Int,
                    name: String?,
                    descriptor: String?,
                    signature: String?,
                    exceptions: Array<out String>?,
                ): MethodVisitor? {
                    if (name != "execute" || descriptor != "()Ljava/util/Map;") return null
                    return object : MethodVisitor(ASM9) {
                        override fun visitMethodInsn(
                            opcode: Int,
                            owner: String?,
                            name: String?,
                            descriptor: String?,
                            isInterface: Boolean,
                        ) {
                            if (owner == "dev/panini/compiler/CompiledProgramRuntime") {
                                name?.let(runtimeCalls::add)
                            }
                        }
                    }
                }
            },
            0,
        )
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader)
            .loadFromBytes(className, bytes)
        @Suppress("UNCHECKED_CAST")
        val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return CompiledExecution(values, runtimeCalls)
    }

    private data class CompiledExecution(
        val values: Map<String, SanskritValue>,
        val runtimeCalls: List<String>,
    )

    private fun collectionProgram(operation: String): String = """
        परिचय + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        एक + अम् मुद्र् + लोट् + सिप् ॥

        एक + अम् द्वि + औट् त्रि + शस् च सूची + ङे दा + लोट् + सिप् ।
        $operation ।
    """.trimIndent()

    private data class CollectionCase(
        val name: String,
        val operation: String,
        val expected: List<Long>,
    )

    private data class CollectionResultCase(
        val name: String,
        val operation: String,
        val expected: SanskritValue,
    )
}
