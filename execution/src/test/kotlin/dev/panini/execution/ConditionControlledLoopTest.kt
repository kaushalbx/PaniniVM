package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertIs

class ConditionControlledLoopTest {
    @Test fun `negated numeric loop predicate inverts truth exactly once`() {
        for ((left, right, expectedIterations) in listOf(Triple("एक + अम्", "द्वि + औट्", 1L), Triple("द्वि + औट्", "एक + अम्", 0L))) {
            val source = "एक + कृत्वसुच् यावत् $left $right च विद् + लोट् + थास् न " +
                "तावत् जय + अम् मुद्र् + लोट् + सिप् ।"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            val completed = results.filterIsInstance<ExecutionResult.Success>().single { it.loopOutcome != null }
            assertEquals(expectedIterations, completed.iterationCount, results.toString())
            assertEquals(expectedIterations.toInt(), results.filterIsInstance<ExecutionResult.Success>()
                .count { it.outputKind == OutputKind.CONSOLE }, results.toString())
        }
    }

    @Test fun `numeric loop condition is invalid rather than successful termination`() {
        val results = PaniniVM().evalScript(
            "यावत् एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् तावत् राम + अम् मुद्र् + णिच् + लोट् + सिप् ।")
        val failure = assertIs<ExecutionResult.Failure>(results.last(), results.toString())
        assertEquals(ExecutionError.INVALID_VALUE, failure.error)
        assertTrue(results.none { it is ExecutionResult.Success && it.loopOutcome != null })
    }

    @Test
    fun `sanskrit truth literals retain typed values through assignment`() {
        val results = PaniniVM().evalScript(
            """
            सत्य + अम् ध्वज + ङे दा + लोट् + सिप् ।
            असत्य + अम् ध्वज + ङे दा + लोट् + सिप् ।
            """.trimIndent(),
        ).filterIsInstance<ExecutionResult.Success>()

        assertEquals(SanskritValue.Satya(true), results.first().typedValue)
        assertEquals(SanskritValue.Satya(false), results.last().typedValue)
    }

    @Test
    fun `nominative victory branch returns a value instead of executing as an incomplete action`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            यदि एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि विजय + सुँ असँ + लट् + तिप् अन्यथा गुरु + सुँ असँ + लट् + तिप् ततः मुद्र् + णिच् + लोट् + सिप् ॥
            यावत् विजय + सुँ न भू + लट् + तिप् तावत् पञ्चन् + म + ङस् प्रयत्न + ङस् परि + अन्त + अम् प्रयत्न + टा डुकृञ् + उ + लोट् + सिप् ।
            """.trimIndent(),
        )

        assertTrue(results.none { it is ExecutionResult.Failure || it is ExecutionResult.NeedsInput }, results.toString())
        val completion = results.filterIsInstance<ExecutionResult.Success>().single { it.loopOutcome != null }
        assertEquals(ExecutionResult.LoopOutcome.VIJAYA, completion.loopOutcome)
        assertEquals(1L, completion.iterationCount)
    }

    @Test
    fun `host may budget an otherwise unbounded yavat loop`() {
        val results = PaniniVM(executionLimits = ExecutionLimits(maxConditionIterations = 2L)).evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वारः + अम् मुद्र् + णिच् + लोट् + सिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            """.trimIndent(),
        )

        val failure = assertIs<ExecutionResult.Failure>(results.last())
        assertTrue(failure.message.contains("host execution budget of 2"), results.toString())
        assertEquals(2, results.filterIsInstance<ExecutionResult.Success>()
            .count { it.outputKind == OutputKind.CONSOLE && it.value == "वारः" })
    }

    @Test
    fun `a grammatical loop bound is not restricted by the former host safety ceiling`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् एक + अम् च विद् + लोट् + थास् ॥
            एक + दशन् + सहस्र + कृत्वसुच् यावत् फल + सुँ तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            """.trimIndent(),
        )

        val completion = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.loopOutcome != null }
        assertEquals(0L, completion.iterationCount)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
    }

    @Test
    fun `bounded yavat loop runs until its Sanskrit upper bound`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वारः + अम् मुद्र् + णिच् + लोट् + सिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            त्रि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् अन्यथा समाप्तम् + अम् मुद्र् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        assertEquals(3, results.filterIsInstance<ExecutionResult.Success>()
            .count { it.outputKind == OutputKind.CONSOLE && it.value == "वारः" }, results.toString())
        assertEquals(1, results.filterIsInstance<ExecutionResult.Success>()
            .count { it.outputKind == OutputKind.CONSOLE && it.value == "समाप्तम्" }, results.toString())
        val completion = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.loopOutcome != null }
        assertEquals(ExecutionResult.LoopOutcome.SAMAPTI, completion.loopOutcome)
        assertEquals(3L, completion.iterationCount)
        assertTrue(results.any { it is ExecutionResult.Success && it.value == "समाप्ति" })
    }

    @Test
    fun `true body result terminates a negated phala loop immediately`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वारः + अम् मुद्र् + णिच् + लोट् + सिप् ।
            द्वि + औट् एक + अम् च विद् + लोट् + थास् ॥
            पञ्चन् + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् अन्यथा समाप्तम् + अम् मुद्र् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        assertEquals(1, results.filterIsInstance<ExecutionResult.Success>()
            .count { it.outputKind == OutputKind.CONSOLE && it.value == "वारः" }, results.toString())
        assertTrue(results.none { it is ExecutionResult.Success && it.value == "समाप्तम्" }, results.toString())
        val completion = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.loopOutcome != null }
        assertEquals(ExecutionResult.LoopOutcome.VIJAYA, completion.loopOutcome)
        assertEquals(1L, completion.iterationCount)
        assertTrue(results.any { it is ExecutionResult.Success && it.value == "विजय" })
        assertTrue(results.none { it is ExecutionResult.Failure })
    }

    @Test
    fun `loop publishes a structured outcome for genitive access without assignment`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            द्वि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् अवस्था + अम् ग्रहँ + श्ना + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।
            """.trimIndent(),
        )

        val values = results.filterIsInstance<ExecutionResult.Success>().map { it.value }
        assertEquals(listOf("समाप्ति", "द्वि"), values.takeLast(2), results.toString())
        val attemptCount = assertIs<SanskritValue.Sankhya>(
            results.filterIsInstance<ExecutionResult.Success>().last().typedValue,
        )
        assertEquals(2, attemptCount.value)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
    }

    @Test
    fun `typed numeric attribute keeps its type through natural retrieval pipelines`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            द्वि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        val console = results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }
        assertEquals(listOf("द्वि", "द्वि"), console.map { it.value }, results.toString())
        console.forEach {
            assertEquals(2, assertIs<SanskritValue.Sankhya>(it.typedValue).value)
        }
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
    }

    @Test
    fun `plural numeral attribute remains typed after natural retrieval`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            त्रि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        val printed = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.outputKind == OutputKind.CONSOLE }
        assertEquals("त्रि", printed.value)
        assertEquals(3, assertIs<SanskritValue.Sankhya>(printed.typedValue).value)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
    }

    @Test
    fun `structured attribute may participate directly in a condition`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            त्रि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            यदि परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् द्वि + औट् च विद् + लोट् + थास् तर्हि जय + अम् मुद्र् + लोट् + सिप् अन्यथा पराजय + अम् मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        val printed = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.outputKind == OutputKind.CONSOLE }
        assertEquals(OutputKind.CONSOLE, printed.outputKind)
        assertEquals("जय", printed.value, results.toString())
    }

    @Test
    fun `nested structured attribute remains typed inside a condition`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            त्रि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            क्रीडा + मतुप् + ङस् फलित + सुँ परिणाम + सुँ असँ + लट् + तिप् ।
            यदि क्रीडा + मतुप् + ङस् फलित + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् द्वि + औट् च विद् + लोट् + थास् तर्हि जय + अम् मुद्र् + लोट् + सिप् अन्यथा पराजय + अम् मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        val printed = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.outputKind == OutputKind.CONSOLE }
        assertEquals("जय", printed.value, results.toString())
    }

    @Test
    fun `attribute result flows through multiple typed tatah stages`() {
        val results = PaniniVM().evalScript(
            """
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            त्रि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ततः द्वि + औट् च गुण + णिच् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।
            """.trimIndent(),
        )

        val printed = results.filterIsInstance<ExecutionResult.Success>()
            .single { it.outputKind == OutputKind.CONSOLE }
        val number = assertIs<SanskritValue.Sankhya>(printed.typedValue)
        assertEquals(6, number.value)
        assertEquals("षट्", printed.value)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
    }

    @Test
    fun `ordinary action result may start a pipeline`() {
        val result = PaniniVM().eval(
            "त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् ततः मुद्र् + लोट् + सिप् ।",
        )

        val printed = assertIs<ExecutionResult.Success>(result, result.toString())
        assertEquals(OutputKind.CONSOLE, printed.outputKind)
        assertEquals("षट्", printed.value)
    }

    @Test
    fun `pipeline result may control a conditional stage`() {
        val result = PaniniVM().eval(
            "त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् " +
                "ततः यदि फल + अम् द्वि + औट् च विद् + लोट् + थास् " +
                "तर्हि जय + अम् मुद्र् + लोट् + सिप् अन्यथा पराजय + अम् मुद्र् + लोट् + सिप् ।",
        )

        val printed = assertIs<ExecutionResult.Success>(result, result.toString())
        assertEquals("जय", printed.value)
    }

    @Test
    fun `declared result schema validates the automatic loop structure`() {
        val results = PaniniVM().evalScript(
            """
            अवस्था + सुँ प्रयत्न-सङ्ख्या + सुँ च परिणाम + ङस् क्षेत्र + जस् असँ + लट् + झि ।
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            द्वि + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            परिणाम + मतुप् + ङस् प्रयत्न-सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।
            """.trimIndent(),
        )

        val count = assertIs<SanskritValue.Sankhya>(
            results.filterIsInstance<ExecutionResult.Success>().last().typedValue,
        )
        assertEquals(2, count.value)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
    }

    @Test
    fun `result schema rejects a mismatched automatic structure`() {
        val results = PaniniVM().evalScript(
            """
            अवस्था + सुँ क्षेत्र + सुँ च परिणाम + ङस् क्षेत्र + जस् असँ + लट् + झि ।
            प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            एक + अम् द्वि + औट् च विद् + लोट् + थास् ॥
            एक + कृत्वसुच् यावत् फल + सुँ न तावत् प्रयत्न + टा कृ + लोट् + सिप् ।
            """.trimIndent(),
        )

        assertTrue(results.any { it is ExecutionResult.Failure }, results.toString())
    }
}
