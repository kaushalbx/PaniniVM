package dev.panini.execution

import dev.panini.dhatupatha.DhatuPathaRegistration
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class ExecutionArchitectureTest {
    @Test
    fun `parsed invocation executes without reparsing its source text`() {
        val parsed = dev.panini.vyakaranam.parser.PaniniParser()
            .parse("एक + अम् मुद्र् + णिच् + लोट् + सिप् ।")
            .copy(sourceText = "this text is deliberately not parseable Sanskrit")

        val result = PaniniVM().evalParsed(parsed)

        assertIs<ExecutionResult.Success>(result, result.toString())
        assertEquals("एक", result.value)
    }

    @Test
    fun `piped karman is injected semantically without rewriting Sanskrit source`() {
        val parsed = dev.panini.vyakaranam.parser.PaniniParser()
            .parse("मुद्र् + णिच् + लोट् + सिप् ।")
            .copy(sourceText = "no synthetic operand is present in this text")
        val operand = SanskritValue.Sankhya(3, "त्रि")
        val scope = PaniniVM().defaultScope.copy(
            environment = ValueEnvironment(mapOf("विशेषणफल" to operand)),
        )

        val result = PaniniVM(defaultScope = scope).evalParsed(
            parsed,
            injectedBindings = mapOf(
                dev.panini.core.Karaka.KARMAN to ExecutionExpression.Reference("विशेषणफल"),
            ),
        )

        assertIs<ExecutionResult.Success>(result, result.toString())
        assertEquals("त्रि", result.value)
    }

    @Test
    fun `parsed quotation executes without reparsing its source text`() {
        val parsed = dev.panini.vyakaranam.parser.PaniniParser()
            .parse("सङ्ख्या + अम् ऊहँ + लोट् + थास् इति मुद्र् + णिच् + लोट् + सिप् ।")
            .copy(sourceText = "this quotation source is deliberately invalid")

        val result = PaniniVM().evalParsed(parsed)

        assertIs<ExecutionResult.Success>(result, result.toString())
        assertEquals("सङ्ख्याम् ऊहस्व", result.value)
    }

    @Test
    fun `operation catalog resolves exact upadesha only`() {
        DhatuPathaRegistration.ensureRegistered()
        val catalog = DhatuPathaRegistration.operationCatalog

        assertTrue(DhatuPathaRegistration.resolve("यु").size > 1)
        assertEquals(
            DhatuPathaRegistration.resolve("यु").flatMap { it.operations }.distinct(),
            DhatuPathaRegistration.resolveOperations("यु"),
        )
        assertTrue(catalog.resolveAll("यु").size > 1)
        assertEquals(null, catalog.resolve("यु"), "Ambiguous root lookup must not choose an arbitrary overload")
        assertTrue(catalog.resolveAll("युत").isEmpty(), "Surface aliases must not resolve")
        assertTrue(catalog.resolveAll("सङ्ख्यायोजनम्").isEmpty(), "Action names must not resolve as dhātus")
    }

    @Test
    fun `default VM scope does not preauthorize dangerous effects`() {
        val capabilities = PaniniVM().defaultScope.capabilities

        assertFalse(ExecutionEffect.NETWORK in capabilities)
        assertFalse(ExecutionEffect.EXECUTE_PROCESS in capabilities)
        assertFalse(ExecutionEffect.SEND_MESSAGE in capabilities)
        assertTrue(ExecutionEffect.PURE in capabilities)
    }

    @Test
    fun `every pvm example has a reproducible readable Sanskrit rendering`() {
        val root = File("examples")
        val sources = root.walkTopDown().filter { it.isFile && it.extension == "pvm" }.toList()
        assertTrue(sources.isNotEmpty())

        // Each example renders on its own, so they are rendered in parallel; one after another they come near the time limit.
        sources.parallelStream().forEach { source ->
            assertTrue(PvmScript.parse(source.readText()).isNotEmpty(), "No statements parsed from ${source.path}")
            val generated = File(source.parentFile, "${source.nameWithoutExtension}.txt")
            assertTrue(generated.isFile, "Missing generated artifact for ${source.path}")
            val rendered = PvmUktiSadhaka().sadhayaScript(source.readText()).trimEnd()
            assertEquals(
                generated.readText().trimEnd(),
                rendered,
                "Generated artifact is stale for ${source.path}",
            )
        }
    }

    @Test
    fun `checked in programs use explicit natural range choice constructions`() {
        val sources = sequenceOf(File("examples"), File("projects"))
            .flatMap { root -> root.walkTopDown().filter { it.isFile && it.extension == "pvm" } }
            .toList()

        sources.forEach { source ->
            val executableLines = source.readLines().filterNot { it.trimStart().startsWith("#") }
            val program = executableLines.joinToString("\n")
            assertFalse("दिव् + णिच्" in program, "${source.path} uses causative दिव् for selection.")
            assertFalse(
                Regex("ङसिँ\\s+दिव्").containsMatchIn(program),
                "${source.path} uses implicit ablative exclusion.",
            )
        }
    }

    @Test
    fun `readable Sanskrit derives segmented state names and PVM imperatives`() {
        val source = """
            एक + अम् धृ + ल्युट् + ङे दा + लोट् + सिप् ।
            स्था + ल्युट् + अम् धृ + ल्युट् + अम् च युज् + णिच् + लोट् + सिप् ।
            दा + लोट् + सिप् युज् + ल्युट् + ङस् फल + अम् जन् + ल्युट् + ङे ।
            मुद्र् + णिच् + लोट् + सिप् जन् + ल्युट् + अम् ।
        """.trimIndent()

        assertEquals(
            """
                एकं धरणाय देहि ।
                स्थानं धरणं च योजय ।
                देहि योजनस्य फलं जननाय ।
                मुद्रय जननम् ।
            """.trimIndent(),
            PvmUktiSadhaka().sadhayaScript(source),
        )
    }

    @Test
    fun `every pvm example executes without an invalid or failed statement`() {
        val vm = PaniniVM()
        val sources = File("examples").walkTopDown()
            .filter { it.isFile && it.extension == "pvm" }
            .sortedBy(File::getPath)
            .toList()

        sources.forEach { source ->
            val results = vm.evalFile(source, sessionKey = "example:${source.path}")
            val invalid = results.filter {
                it is ExecutionResult.Failure || it is ExecutionResult.Ambiguous || it is ExecutionResult.NeedsInput
            }
            assertTrue(invalid.isEmpty(), "${source.path} produced invalid results: $invalid")
        }
    }

    @Test
    fun `corrected algorithm examples produce their documented values`() {
        val expected = linkedMapOf(
            "examples/algorithms/circle_area.pvm" to "सप्तविंशतिः",
            "examples/algorithms/fibonacci.pvm" to "एकविंशतिः",
            "examples/algorithms/fibonacci_array.pvm" to "[एक, एक, द्वे, त्रीणि, पञ्च, अष्ट, त्रयोदश, एकविंशतिः]",
            "examples/algorithms/pythagorean_triplet.pvm" to "पञ्च",
            "examples/algorithms/vector_dot_product.pvm" to "त्रयोविंशतिः",
            "examples/arithmetic/cumulative_sum.pvm" to "पञ्चदश",
            "examples/arithmetic/factorial.pvm" to "विंशत्यधिकशतम्",
            "examples/arithmetic/gcd.pvm" to "षट्",
            "examples/arithmetic/sum_iterative.pvm" to "पञ्चदश",
            "examples/control_flow/two_counter_machine.pvm" to "त्रीणि",
        )
        val vm = PaniniVM()

        expected.forEach { (path, value) ->
            val results = vm.evalFile(File(path), sessionKey = "golden:$path")
            val final = assertIs<ExecutionResult.Success>(results.last())
            assertEquals(value, final.value, path)
        }
    }

    @Test
    fun `lotto example produces six distinct main values and a distinct bonus`() {
        val results = PaniniVM().evalFile(
            File("examples/arithmetic/lotto_guesser.pvm"),
            sessionKey = "golden:lotto",
        )
        val printed = results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }
        assertEquals(2, printed.size)

        val successful = results.filterIsInstance<ExecutionResult.Success>()
        val main = assertIs<SanskritValue.Suchi>(
            successful.mapNotNull(ExecutionResult.Success::typedValue).filterIsInstance<SanskritValue.Suchi>().last(),
        ).items
            .map { assertIs<SanskritValue.Sankhya>(it).value }
        val bonus = successful.mapNotNull(ExecutionResult.Success::typedValue)
            .filterIsInstance<SanskritValue.Sankhya>()
            .last()
            .value

        assertEquals(6, main.size)
        assertEquals(6, main.distinct().size)
        assertTrue(main.all { it in 1L..48L })
        assertTrue(bonus in 1L..48L)
        assertTrue(bonus !in main)
    }
}
