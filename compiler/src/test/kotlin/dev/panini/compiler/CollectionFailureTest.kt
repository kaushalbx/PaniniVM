package dev.panini.compiler

import dev.panini.execution.CollectionDiagnostics
import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import java.lang.reflect.InvocationTargetException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotNull

/** A collection that lacks what is asked of it fails with one code and message, in both backends. */
class CollectionFailureTest {
    private val empty = "सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
    private val one = "षष् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"
    private val words = "राम + सुँ सीता + सुँ इति शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
    private val mixed = "एक + सुँ राम + सुँ इति सूची + सुँ असँ + लट् + तिप् ।\n"

    private val first = "सूची + ङसिँ प्रथम + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
    private val third = "सूची + ङसिँ तृतीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।".replace("तृतीय", "त्रि + तीय")
    private val last = "सूची + ङस् अन्तिम + अम् उद् + हृ + लोट् + सिप् ।"
    private val place = "सूची + ङि सप्तन् + आम् स्थान + अम् अनु + इष् + लोट् + सिप् ।"
    private val insertNumber = "सूची + ङस् प्रथम + ङि नवन् + शस् नि + क्षिप् + लोट् + सिप् ।"
    private val insertWord = "सूची + ङस् प्रथम + ङि लता + अम् नि + क्षिप् + लोट् + सिप् ।"

    @Test fun `both backends report the same failure`() {
        for ((index, case) in listOf(
            empty + first to CollectionDiagnostics.EMPTY_LIST,
            empty + last to CollectionDiagnostics.EMPTY_LIST,
            empty + "सूची + अम् निस् + हृ + लोट् + सिप् ।" to CollectionDiagnostics.EMPTY_LIST,
            empty + "सूची + ङस् प्रथम + अम् आरभ्य सञ्चित + अम् सदस्य + अम् प्रति सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ।" to
                CollectionDiagnostics.EMPTY_LIST,
            one + third to CollectionDiagnostics.POSITION_OUT_OF_RANGE,
            one + "सूची + ङस् त्रि + तीय + ङि सदस्य + अम् निस् + हृ + लोट् + सिप् ।" to CollectionDiagnostics.POSITION_OUT_OF_RANGE,
            one + "सूची + ङस् प्रथम + ङि द्वि + तीय + ङि च वि + नि + मे + लोट् + थास् ।" to CollectionDiagnostics.POSITION_OUT_OF_RANGE,
            one + place to CollectionDiagnostics.ITEM_NOT_FOUND,
            words + insertNumber to CollectionDiagnostics.MEMBER_TYPE,
            empty + insertWord to CollectionDiagnostics.MEMBER_TYPE,
            mixed + "सूची + अम् अनु + क्रमुँ + णिच् + लोट् + सिप् ।" to CollectionDiagnostics.MIXED_MEMBERS,
            "कोश + ङसिँ लता + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।" to CollectionDiagnostics.KEY_NOT_FOUND,
            empty + "सूची + ङि यद् + सुँ पञ्चन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।" to
                CollectionDiagnostics.SELECTION_COUNT).withIndex()) {
            val (source, code) = case
            val interpreted = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last(), source)
            assertEquals(code, interpreted.diagnostic?.code, "$source ${interpreted.message}")
            assertNotNull(interpreted.diagnostic?.span, source)
            val compiled = assertIs<CompiledPaniniExecutionException>(assertFailsWith<InvocationTargetException> {
                BytecodeCompiler.compileAndLoad(source, "CollectionFailure$index").getMethod("execute").invoke(null)
            }.targetException)
            assertEquals(code, compiled.diagnostic?.code, source)
            assertEquals(interpreted.message, compiled.message, source)
        }
    }

    @Test fun `a word that names no value is itself the member`() {
        val replace = "सूची + ङस् प्रथम + ङि लता + अम् स्था + णिच् + लोट् + सिप् ।"
        val placeOfWord = "सूची + ङि सीता + ङस् स्थान + अम् अनु + इष् + लोट् + सिप् ।"
        for ((index, source) in listOf(words + insertWord, words + replace, mixed + insertWord, words + placeOfWord).withIndex()) {
            val interpreted = assertIs<ExecutionResult.Success>(PaniniVM().evalScript(source).last(), source).typedValue
            val compiled = (BytecodeCompiler.compileAndLoad(source, "WordMember$index").getMethod("execute").invoke(null) as Map<*, *>)["LastResult"]
            assertEquals(interpreted, compiled, source)
        }
    }
}
