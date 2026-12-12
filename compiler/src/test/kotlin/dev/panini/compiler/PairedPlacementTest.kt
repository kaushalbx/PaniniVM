package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.PrakriyaScriptValidator
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertIs
import kotlin.test.assertTrue

class PairedPlacementTest {
    private val show = { name: String -> "$name + अम् मुद्र् + णिच् + लोट् + सिप् ।" }

    @Test fun `one verb places each object in its own place`() {
        for ((index, sentence) in listOf("एक + अम् वाम + ङि द्वि + औट् दक्षिण + ङि च स्था + णिच् + लोट् + सिप् ।",
            "वाम + ङि एक + अम् दक्षिण + ङि द्वि + औट् च स्था + णिच् + लोट् + सिप् ।").withIndex()) {
            val source = "$sentence\n${show("वाम")}\n${show("दक्षिण")}"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, "$results")
            val printed = results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
            val compiled = PaniniRuntime.captureConsole<Any?> {
                BytecodeCompiler.compileAndLoad(source, "PairedPlacement$index").getMethod("execute").invoke(null) }.second
            assertEquals(2, printed.distinct().size, "$printed")
            assertEquals(printed, compiled)
        }
    }

    private fun assertRefused(code: String, source: String) {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        assertEquals(code, failure.diagnostic?.code, failure.message)
    }

    @Test fun `a later object may not be an earlier place`() {
        val source = "एक + अम् वाम + ङि वाम + अम् दक्षिण + ङि च स्था + णिच् + लोट् + सिप् ।"
        assertRefused("PLACEMENT_ORDER", source)
        assertFails { BytecodeCompiler.compileAndLoad(source, "PlacementOrder").getMethod("execute").invoke(null) }
    }

    @Test fun `a locative printing cannot use is refused`() {
        val source = "दत्त + ङि रिक्त + ङि एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertRefused("UNUSED_LOCATIVE", source)
        assertFails { BytecodeCompiler.compileAndLoad(source, "UnusedLocative").getMethod("execute").invoke(null) }
    }

    @Test fun `a bare statement fails with a message of its own`() = assertRefused("STATEMENT_ONLY",
        "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nअङ्क + सुँ षष् + भिस् सम + सुँ असँ + लट् + तिप् ।")

    @Test fun `a tada that belongs to no yadi is a warning`() {
        val source = "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।\nतदा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertTrue(PrakriyaScriptValidator.validate(source).any { it.code == "TADA_WITHOUT_YADI" })
    }
}

/** यथासङ्ख्यमनुदेशः समानाम् (1.3.10). */
class CorrespondenceTest {
    private var next = 0
    private val show = { name: String -> "$name + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
    private val list = "त्रि + जस् पञ्चन् + जस् इति दत्तसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
    private val both = "${"वाम + ङि दक्षिण + ङि च"} यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।\n"

    private fun compiled(source: String) = PaniniRuntime.captureConsole<Any?> {
        BytecodeCompiler.compileAndLoad(source, "Correspondence${next++}").getMethod("execute").invoke(null) }.second

    private fun assertPrintsTwo(source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, "$results")
        val printed = results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
        assertEquals(2, printed.distinct().size, "$printed")
        assertEquals(printed, compiled(source))
    }

    @Test fun `objects go to places in order`() =
        assertPrintsTwo("एक + अम् द्वि + औट् च $both${show("वाम")}\n${show("दक्षिण")}")

    @Test fun `a list is taken apart`() = assertPrintsTwo("${list}दत्तसूची + अम् $both${show("वाम")}\n${show("दक्षिण")}")

    @Test fun `a record is taken apart`() = assertPrintsTwo(
        "पात्र + मतुप् + ङस् मूल्य + सुँ दशन् + जस् असँ + लट् + तिप् ।\nपात्र + मतुप् + ङस् परिमाण + सुँ पञ्चन् + जस् असँ + लट् + तिप् ।\n" +
            "पात्र + मतुप् + अम् $both${show("वाम")}\n${show("दक्षिण")}")

    @Test fun `lists are visited together`() {
        val lists = { second: String -> "एक + सुँ द्वि + औ इति वामसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "$second इति दक्षिणसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "वामसूची + ङस् दक्षिणसूची + ङस् च वाम + अम् दक्षिण + अम् च यथासङ्ख्यम् प्रति वाम + ङस् दक्षिण + ङस् च घात + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        assertPrintsTwo(lists("त्रि + जस् चतुर् + जस्"))
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(lists("त्रि + जस् चतुर् + जस् एक + सुँ")).last())
        assertEquals("UNEQUAL_CORRESPONDENCE", failure.diagnostic?.code, failure.message)
        assertFails { compiled(lists("त्रि + जस् चतुर् + जस् एक + सुँ")) }
    }

    @Test fun `a procedure may visit lists it is given`() = assertPrintsTwo(
        "एक + सुँ द्वि + औ इति क्रमसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n${list}" +
            "गुणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nआदि + सुँ नाम मान + सुँ सूची + सुँ असँ + लट् + तिप् ।\n" +
            "अन्त + सुँ नाम मान + सुँ सूची + सुँ असँ + लट् + तिप् ।\nआदि + ङस् अन्त + ङस् च वाम + अम् दक्षिण + अम् च यथासङ्ख्यम् प्रति अथ " +
            "वाम + ङस् दक्षिण + ङस् च योग + अम् मुद्र् + णिच् + लोट् + सिप् । इति ॥\nक्रमसूची + अम् दत्तसूची + अम् च गुणन + टा डुकृञ् + उ + लोट् + सिप् ।")

    @Test fun `unequal numbers do not correspond`() {
        for (source in listOf("एक + अम् द्वि + औट् त्रि + शस् च $both",
            list.replace("त्रि + जस् ", "त्रि + जस् एक + सुँ ") + "दत्तसूची + अम् $both")) {
            val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
            assertEquals("UNEQUAL_CORRESPONDENCE", failure.diagnostic?.code, failure.message)
            assertFails { compiled(source) }
        }
    }
}
