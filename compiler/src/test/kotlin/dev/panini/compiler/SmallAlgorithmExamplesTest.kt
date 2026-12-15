package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** prime_check, list_reverse, stack and count_matching print the same in both backends. */
class SmallAlgorithmExamplesTest {
    /** The program without the भवेत् test of its own answer, since these tests change its input. */
    private fun example(name: String) = File("examples/algorithms/$name.pvm").readLines(Charsets.UTF_8)
        .filterNot { "भू + लिङ् + तिप्" in it }.joinToString("\n")

    private fun interpreted(source: String): List<String> {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.filterIsInstance<ExecutionResult.Failure>().toString())
        return results.filterIsInstance<ExecutionResult.Success>().map { it.value }
    }

    private fun compiledLast(source: String, name: String): String {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult").toDisplayText()
    }

    /** The interpreter shows exactly [expected], both backends print the same console lines, and the compiled program ends on [finalResult]. */
    private fun assertPrints(source: String, name: String, expected: List<String>, finalResult: String = expected.last()) {
        val results = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Success>()
        val shown = results.filter { it.value.isNotBlank() && it.outputKind != dev.panini.execution.OutputKind.INTERNAL }.map { it.value }
        assertEquals(expected, shown, "interpreter")
        val printed = results.filter { it.outputKind == dev.panini.execution.OutputKind.CONSOLE }.map { it.value }
        @Suppress("UNCHECKED_CAST")
        val (values, compiledPrinted) = PaniniRuntime.captureConsole {
            BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        }
        assertEquals(printed, compiledPrinted, "compiled console output")
        assertEquals(finalResult, values.getValue("LastResult").toDisplayText(), "compiler")
    }

    private fun check(source: String, name: String, expectedLast: String) {
        assertEquals(expectedLast, interpreted(source).last())
        assertEquals(expectedLast, compiledLast(source, name))
    }

    @Test fun `thirteen is prime`() = check(example("prime_check"), "PrimeThirteen", "सत्यम्")

    @Test fun `fifteen is not prime`() = check(
        example("prime_check").replace("लक्ष्य + सुँ त्रि + दशन् + जस्", "लक्ष्य + सुँ पञ्चन् + दशन् + जस्"), "PrimeFifteen", "असत्यम्")

    @Test fun `both reversals agree`() {
        val printed = interpreted(example("list_reverse")).filter { it.startsWith("[") }
        assertEquals(listOf("[चतुर्, त्रि, द्वि, एक]", "[चतुर्, त्रि, द्वि, एक]"), printed.takeLast(2))
        assertEquals("[चतुर्, त्रि, द्वि, एक]", compiledLast(example("list_reverse"), "ListReverse"))
    }

    @Test fun `the stack pops its last push`() {
        val printed = interpreted(example("stack"))
        // Each field read is itself a result, so the popped value comes before the reading of the rest.
        assertEquals(listOf("सप्तन्", "सप्तन्", "[पञ्चन्]", "[पञ्चन्]"), printed.takeLast(4))
        assertEquals("[पञ्चन्]", compiledLast(example("stack"), "StackPop"))
    }

    @Test fun `meru prastara builds each row from the one above`() = assertPrints(example("meru_prastara"), "MeruPrastara",
        listOf("[एक]", "[एक, एक]", "[एक, द्वे, एक]", "[एक, त्रीणि, त्रीणि, एक]", "[एक, चत्वारि, षट्, चत्वारि, एक]",
            "[एक, पञ्च, दश, दश, पञ्च, एक]"))

    @Test fun `three discs reach the third peg in seven moves`() = assertPrints(example("tower_of_hanoi"), "TowerOfHanoi",
        listOf("[एक, त्रि]", "[एक, द्वि]", "[त्रि, द्वि]", "[एक, त्रि]", "[द्वि, एक]", "[द्वि, त्रि]", "[एक, त्रि]"),
        // The last call ends on a यदि whose condition fails, so its result is असत्यम् (§9).
        finalResult = "असत्यम्")

    @Test fun `nadi and dina are anagrams and sita and tisa are not`() =
        assertPrints(example("anagram"), "Anagram", listOf("सत्यम्", "असत्यम्"))

    @Test fun `the sieve leaves the ten primes up to thirty`() = assertPrints(example("sieve_of_eratosthenes"), "Sieve",
        listOf("[द्वि, त्रीणि, पञ्च, सप्त, एकादश, त्रयोदश, सप्तदश, नवदश, त्रयोविंशतिः, नवविंशतिः]"))

    @Test fun `only the nested sequence of brackets is balanced`() = assertPrints(example("balanced_brackets"), "BalancedBrackets",
        listOf("सत्यम्", "असत्यम्", "असत्यम्", "असत्यम्"))

    @Test fun `the best run of the debts and gains sums to six`() =
        assertPrints(example("max_subarray"), "MaxSubarray", listOf("षट्"))

    @Test fun `three members are even`() = check(example("count_matching"), "CountMatching", "त्रीणि")

    @Test fun `आशा is a palindrome by varṇa and राम is not`() {
        val verdicts = interpreted(example("palindrome")).filter { it.endsWith("सत्यम्") }
        assertEquals("सत्यम्" to "असत्यम्", verdicts.first() to verdicts.last())
        assertEquals("असत्यम्", compiledLast(example("palindrome"), "Palindrome"))
        val single = example("palindrome").replace("आशा + सुँ राम + सुँ इति", "आशा + सुँ इति")
        assertEquals("सत्यम्", compiledLast(single, "PalindromeSingle"))
    }

    private val word = "राम + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
        "जन + ङसिँ प्रथम + ङि मूल्य + अम् ग्रहँ + क्त्वा पद + ङि स्था + णिच् + लोट् + सिप् ।\n"

    @Test fun `a word's varṇas are taken from it`() =
        check(word + "पद + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।", "WordVarnas", "[र्, आ, म्, अ]")

    @Test fun `a written word gives its own varṇas`() =
        check("सीता + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।", "LiteralWordVarnas", "[स्, ई, त्, आ]")

    @Test fun `words reverse by their varṇas`() {
        assertEquals(listOf("आतीस्", "अमार्"), interpreted(example("word_reverse")).filter { it == "आतीस्" || it == "अमार्" }.distinct())
        assertEquals("अमार्", compiledLast(example("word_reverse"), "WordReverse"))
    }

    @Test fun `joined varṇas are the word again`() = check(
        "सीता + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ततः फल + अम् सम् + डुधाञ् + लोट् + सिप् ।", "VarnaRoundTrip", "सीता")

    @Test fun `a list of words is joined by sandhi, and only words are joined`() = check(
        "राम + सुँ सीता + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "जन + अम् सम् + डुधाञ् + लोट् + सिप् ।", "JoinWords", "रामसीता")

    @Test fun `a list with a number in it is not joined`() {
        val source = "राम + सुँ पञ्चन् + जस् इति जन + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
            "जन + अम् सम् + डुधाञ् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "JoinNumber") }
    }

    @Test fun `varṇas are taken only from a word`() {
        val source = "पञ्चन् + शस् सङ्ख्या + ङि स्था + णिच् + लोट् + सिप् ।\nसङ्ख्या + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "VarnasOfNumber") }
    }

    @Test fun `a value name that holds no word has no varṇas and fails plainly`() {
        // प्रथम-शब्द was never given a word: its letters are no Sanskrit word, so this fails instead of crashing.
        val source = "प्रथम-शब्द + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।"
        val failure = PaniniVM().evalScript(source).last()
        assertTrue(failure is ExecutionResult.Failure && failure.error == dev.panini.execution.ExecutionError.INVALID_VALUE, "$failure")
        val compiled = kotlin.test.assertFailsWith<Exception> { compiledLast(source, "VarnasOfUnboundName") }
        val chain = generateSequence<Throwable>(compiled) { it.cause }.toList()
        assertTrue(chain.none { it.message.orEmpty().contains("Unsupported Devan") }, chain.joinToString { "${it::class.simpleName}: ${it.message}" })
    }

    @Test fun `euclid finds six for forty-eight and eighteen`() = check(example("gcd"), "Gcd", "षट्")

    @Test fun `भारत has three vowels`() = check(example("vowel_count"), "VowelCount", "त्रीणि")

    @Test fun `a pratyāhāra denotes its varṇas with their long savarṇas`() =
        check("अच् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "AcSounds", "अ आ इ ई उ ऊ ऋ ॠ ऌ ए ओ ऐ औ")

    @Test fun `a long vowel is in इक् and a consonant is not`() {
        val test = { member: String -> "यदि $member + सुँ इक् + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        check(test("ई"), "IkLong", "सत्यम्")
        check(test("आ"), "IkA", "असत्यम्")
    }

    @Test fun `the least subset difference is computed from reachable sums`() {
        check(example("min_subset_sum_diff"), "MinSubset", "एकम्")
        // {1, 2, 3, 9}: total 15, best part 6, difference 3.
        check(example("min_subset_sum_diff").replace("एक + सुँ षष् + जस् एक + दशन् + जस् पञ्चन् + जस्",
            "एक + सुँ द्वि + औ त्रि + जस् नवन् + जस्"), "MinSubsetOther", "त्रीणि")
    }

    @Test fun `the dot product multiplies place by place`() {
        check(example("vector_dot_product"), "DotProduct", "त्रयोविंशतिः")
        // (2, 3) · (1, 5) = 2 + 15 = 17.
        check(example("vector_dot_product").replace("चतुर् + जस् पञ्चन् + जस् इति दक्षिण", "एक + सुँ पञ्चन् + जस् इति दक्षिण"),
            "DotProductOther", "सप्तदश")
    }

    @Test fun `modular exponentiation squares and halves`() {
        check(example("modulo_exponentiation"), "ModExp", "पञ्च")
        // (3 ^ 6) mod 7 = 729 mod 7 = 1.
        check(example("modulo_exponentiation").replace("घात + सुँ पञ्चन् + जस्", "घात + सुँ षष् + जस्"), "ModExpOther", "एकम्")
    }

    @Test fun `fibonacci runs to the stated term`() {
        check(example("fibonacci"), "Fibonacci", "एकविंशतिः")
        check(example("fibonacci").replace("लक्ष्यपद + सुँ अष्टन् + जस्", "लक्ष्यपद + सुँ दशन् + जस्"), "FibonacciTen", "पञ्चपञ्चाशत्")
    }

    @Test fun `a loop keeps a value named परिणाम apart from its own record`() = check(
        "सप्तन् + शस् परिणाम + ङि स्था + णिच् + लोट् + सिप् ।\nशून्य + अम् गणना + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "यावत् गणना + सुँ द्वि + भ्याम् न्यून + सुँ असँ + लट् + तिप् तावत् गणना + अम् एक + अम् च युज् + णिच् + क्त्वा गणना + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "परिणाम + अम् मुद्र् + णिच् + लोट् + सिप् ।", "LoopResultName", "सप्तन्")

    @Test fun `the hypotenuse is computed from named sides`() = check(example("pythagorean_triplet"), "Hypotenuse", "पञ्च")

    @Test fun `a pratyāhāra cannot name a stored value`() {
        val source = "पञ्चन् + शस् अच् + ङि स्था + णिच् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "StoreInAc") }
    }

    @Test fun `a piped absolutive clause with its own object takes no second copy`() = check(word +
        "पद + ङसिँ वर्ण + शस् ग्रहँ + क्त्वा पङ्क्ति + ङि स्था + णिच् + लोट् + सिप् " +
        "ततः पङ्क्ति + अम् प्रति + वृताँ + णिच् + क्त्वा विलोम + ङि स्था + णिच् + लोट् + सिप् ततः विलोम + अम् मुद्र् + णिच् + लोट् + सिप् ।",
        "PipedOwnObject", "[अ, म्, आ, र्]")

    private val runaway = "अनन्त + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nअनन्त + टा डुकृञ् + उ + लोट् + सिप् ॥\n" +
        "अनन्त + टा डुकृञ् + उ + लोट् + सिप् ।"

    @Test fun `runaway recursion fails instead of crashing`() {
        val last = PaniniVM().evalScript(runaway).last()
        assertTrue(last is ExecutionResult.Failure && "host stack" in last.message, last.toString())
        val compiled = kotlin.test.assertFailsWith<java.lang.reflect.InvocationTargetException> { compiledLast(runaway, "Runaway") }
        assertTrue(compiled.targetException is CompiledPaniniExecutionException, compiled.targetException.toString())
    }

    @Test fun `a host may cap the call depth`() {
        val vm = PaniniVM(executionLimits = dev.panini.execution.ExecutionLimits(maxCallDepth = 5))
        val last = vm.evalScript(runaway).last()
        assertTrue(last is ExecutionResult.Failure && "depth limit of 5" in last.message, last.toString())
    }

    @Test fun `a verb ending must match its root's pada`() {
        // विदँ विचारणे (rudhādi) is ātmanepada, so सिप् is wrong and थास् is right.
        assertTrue(PaniniVM().evalScript("त्रि + शस् द्वि + औट् च विद् + लोट् + सिप् ।").last() is ExecutionResult.Failure)
        check("त्रि + शस् द्वि + औट् च विद् + लोट् + थास् ।", "VidAtmanepada", "सत्यम्")
    }

    @Test fun `an upasarga fixes the pada of some roots`() {
        // 1.3.83 व्याङ्परिभ्यो रमः: रमुँ is ātmanepada, but after वि it takes parasmaipada (विरम), never विरमस्व.
        val twoSum = java.io.File("examples/algorithms/two_sum.pvm").readText()
        val loop = { ending: String -> twoSum.replace("वि + रमुँ + लोट् + सिप्", "वि + रमुँ + लोट् + $ending") }
        val wrong = PaniniVM().evalScript(loop("थास्")).last()
        assertTrue(wrong is ExecutionResult.Failure && "1.3.83" in wrong.message, wrong.toString())
        val compiled = runCatching { compiledLast(loop("थास्"), "VirameAtmanepada") }.exceptionOrNull()
        assertTrue(compiled != null && "1.3.83" in generateSequence(compiled) { it.cause }.joinToString { it.message.orEmpty() }, compiled.toString())
        // A plain रमुँ keeps its own ātmanepada, so the upasarga is what licenses सिप्.
        assertTrue(PaniniVM().evalScript("रमुँ + लोट् + सिप् ।").last() is ExecutionResult.Failure)
        assertTrue(PaniniVM().evalScript(loop("सिप्")).none { it is ExecutionResult.Failure })
    }

    @Test fun `a compiled effect needs the host's approval`() {
        val source = "वार्ता + अम् प्रेष् + णिच् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.NeedsApproval)
        val refused = kotlin.test.assertFailsWith<java.lang.reflect.InvocationTargetException> { compiledLast(source, "SendUnapproved") }
        assertTrue("needs approval for" in refused.targetException.message.orEmpty(), refused.targetException.toString())
        val granted = PaniniRuntime.grantedEffects
        try {
            PaniniRuntime.grantedEffects = dev.panini.execution.ExecutionEffect.entries.toSet()
            assertTrue("वार्ता" in compiledLast(source, "SendApproved"))
        } finally {
            PaniniRuntime.grantedEffects = granted
        }
    }

    @Test fun `अम् names its pratyāhāra before a case ending`() {
        check("अम् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "AmSounds", "अ आ इ ई उ ऊ ऋ ॠ ऌ ए ओ ऐ औ ह् य् व् र् ल् ञ् म् ङ् ण् न्")
        val test = { member: String -> "यदि $member + सुँ अम् + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        check(test("ऊ"), "AmLongU", "सत्यम्")
        check(test("क्"), "AmKa", "असत्यम्")
    }

    private fun file(path: String) = File("examples/$path.pvm").readText(Charsets.UTF_8)

    @Test fun `a kośa keeps values under word keys`() {
        check(file("collections/kosha"), "Kosha", "पञ्चन्")
        check(file("collections/kosha").replace("लता + ङि मूल्य", "राम + ङि मूल्य"), "KoshaRama", "दशन्")
        // A key held in a name is looked up by its value.
        check(file("collections/kosha") + "\nलता + अम् अन्वेष्य + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "मूल्य-कोश + ङसिँ अन्वेष्य + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "KoshaNamedKey", "पञ्चन्")
    }

    @Test fun `a kośa counts its entries, holds its keys and is iterated over them`() {
        val kosha = file("collections/kosha")
        check("$kosha\nमूल्य-कोश + अम् गण् + णिच् + लोट् + सिप् ।", "KoshaCount", "द्वे")
        val member = { key: String -> "$kosha\nयदि $key + सुँ मूल्य-कोश + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        check(member("लता"), "KoshaHasKey", "सत्यम्")
        check(member("लक्ष्मण"), "KoshaLacksKey", "असत्यम्")
        // Iteration gives the keys in the order they were placed; a value is then read by its key.
        val each = "$kosha\nमूल्य-कोश + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(listOf("राम", "लता"), interpreted(each).takeLast(2))
        check(each, "KoshaEach", "लता")
        check("$kosha\nमूल्य-कोश + ङस् पद + अम् प्रति मूल्य-कोश + ङसिँ पद + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।",
            "KoshaEachValue", "पञ्चन्")
    }

    @Test fun `the kośa collection example counts, tests, iterates and orders`() {
        val source = file("collections/kosha_collection")
        val printed = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == dev.panini.execution.OutputKind.CONSOLE }.map { it.value }
        // Two entries; लता is a key; the keys in placing order; the dearest, heaviest thing first.
        assertEquals(listOf("द्वे", "सत्यम्", "राम", "लता", "कोश(मूल्य: पञ्चन्, भार: नवन्)"), printed)
        check(source, "KoshaCollection", "कोश(मूल्य: पञ्चन्, भार: नवन्)")
    }

    @Test fun `kośas are grouped by the value under a key, as they are ordered`() {
        val things = file("collections/kosha_collection").lines().filter { it.startsWith("कोश + ङस् मूल्य") || it.startsWith("रत्न + सुँ") }
            .joinToString("\n", postfix = "\n")
        // Prices 5, 3, 5: two classes, the first holding रत्न and फलक in their written order.
        check(things + "वस्तु + अम् मूल्य + टा वि + भजँ + लोट् + सिप् ।", "GroupByKey",
            "[वर्ग(कुञ्जी: पञ्चन्, सदस्यसूची: [कोश(मूल्य: पञ्चन्, भार: नवन्), कोश(मूल्य: पञ्चन्, भार: चतुर्)]), " +
                "वर्ग(कुञ्जी: त्रि, सदस्यसूची: [कोश(मूल्य: त्रि, भार: द्वि)])]")
        // मूल्येन अधिकतमम्: the superlative by a key; the first of equal members wins.
        check(things + "वस्तु + ङि मूल्य + टा अधिक + तमप् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "GreatestByKey",
            "कोश(मूल्य: पञ्चन्, भार: नवन्)")
        check(things + "वस्तु + ङि मूल्य + टा न्यून + तमप् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "LeastByKey",
            "कोश(मूल्य: त्रि, भार: द्वि)")
        // यस्य मूल्यं त्रिभिः समम् अस्ति: the member found by the value under a key.
        check(things + "वस्तु + ङि यद् + ङस् मूल्य + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "FindByKey",
            "कोश(मूल्य: त्रि, भार: द्वि)")
        // Partition reads a truth value the members hold.
        val marked = "कोश + ङस् मूल्य + ङि पञ्चन् + शस् स्था + णिच् + लोट् + सिप् ततः फल + ङस् विक्रीत + ङि सत्य + अम् स्था + णिच् + क्त्वा रत्न + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "कोश + ङस् मूल्य + ङि त्रि + शस् स्था + णिच् + लोट् + सिप् ततः फल + ङस् विक्रीत + ङि असत्य + अम् स्था + णिच् + क्त्वा पुष्प + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "रत्न + सुँ पुष्प + सुँ च इति वस्तु + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
        check(marked + "वस्तु + अम् विक्रीत + टा प्रति + वि + भजँ + लोट् + सिप् ।", "PartitionByKey",
            "द्विविभाग(सत्यसूची: [कोश(मूल्य: पञ्चन्, विक्रीत: सत्यम्)], असत्यसूची: [कोश(मूल्य: त्रि, विक्रीत: असत्यम्)])")
        // A key some member lacks is an error, as in ordering.
        val lacking = things.replace("फल + ङस् भार + ङि द्वि + औट् स्था + णिच् + क्त्वा पुष्प", "फल + ङस् रङ्ग + ङि द्वि + औट् स्था + णिच् + क्त्वा पुष्प")
        val failure = PaniniVM().evalScript(lacking + "वस्तु + अम् भार + टा वि + भजँ + लोट् + सिप् ।").filterIsInstance<ExecutionResult.Failure>()
        assertTrue(failure.any { "member 2" in it.message }, failure.joinToString { it.message })
    }

    /** A kośa may be the collection a यद् clause selects from: its keys whose values fit. With none, the clause has no domain. */
    @Test fun `a यद् clause selects keys of a kośa, and needs a collection`() {
        val kosha = "कोश + ङस् राम + ङि दशन् + शस् स्था + णिच् + लोट् + सिप् ततः फल + ङस् लता + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा " +
            "मूल्य-कोश + ङि स्था + णिच् + लोट् + सिप् ।\n"
        check(kosha + "मूल्य-कोश + ङि यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।",
            "RelativeKosha", "[राम]")
        val failure = PaniniVM().evalScript("यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।")
            .filterIsInstance<ExecutionResult.Failure>().single()
        assertTrue("2.3.41" in failure.message, failure.message)
    }

    @Test fun `a मतुप् record is read as a kośa of its fields`() {
        val record = "गुण + मतुप् + ङस् मूल्य + सुँ दशन् + जस् असँ + लट् + तिप् ।\n" +
            "गुण + मतुप् + ङस् परिमाण + सुँ पञ्चन् + जस् असँ + लट् + तिप् ।\n"
        check(record + "गुण + मतुप् + ङसिँ परिमाण + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "RecordLookup", "पञ्चन्")
        // The field may be named by a value, which a written field access cannot do.
        check(record + "मूल्य + अम् क्षेत्र + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "गुण + मतुप् + ङसिँ क्षेत्र + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "RecordNamedField", "दशन्")
        check(record + "गुण + मतुप् + अम् गण् + णिच् + लोट् + सिप् ।", "RecordCount", "द्वे")
        check(record + "यदि परिमाण + सुँ गुण + मतुप् + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।", "RecordHasField", "सत्यम्")
        val each = record + "गुण + मतुप् + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(listOf("मूल्य", "परिमाण"), interpreted(each).takeLast(2))
        check(each, "RecordEach", "परिमाण")
        // Written field access is unchanged.
        check(record + "गुण + मतुप् + ङस् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "RecordField", "दशन्")
    }

    @Test fun `kośas are ordered by the value under a key`() {
        val things = "कोश + ङस् मूल्य + ङि दशन् + शस् स्था + णिच् + क्त्वा रत्न + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "कोश + ङस् मूल्य + ङि त्रि + शस् स्था + णिच् + क्त्वा पुष्प + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "कोश + ङस् मूल्य + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा फलक + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "रत्न + सुँ पुष्प + सुँ फलक + सुँ च इति वस्तु + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
        // वस्तूनि मूल्येन अनुक्रमय: then the first is the cheapest.
        check(things + "वस्तु + अम् मूल्य + टा अनु + क्रमुँ + णिच् + क्त्वा क्रमित + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "क्रमित + ङसिँ प्रथम + ङि वस्तु + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "OrderByKey", "कोश(मूल्य: त्रि)")
        val lacking = things + "वस्तु + अम् परिमाण + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(lacking).last() is ExecutionResult.Failure)
        // वस्तूनि मूल्येन प्रतिक्रमय: the reverse order, so the first is the dearest.
        check(things + "वस्तु + अम् मूल्य + टा प्रति + क्रमुँ + णिच् + क्त्वा क्रमित + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "क्रमित + ङसिँ प्रथम + ङि वस्तु + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "OrderByKeyReverse", "कोश(मूल्य: दशन्)")
    }

    @Test fun `a second key breaks ties, stably and in either direction`() {
        // Each value is written with its own number: द्वि takes the dual (औट्), the others the plural (शस्).
        fun count(n: String) = if (n == "द्वि") "$n + औट्" else "$n + शस्"
        val thing = { price: String, weight: String, name: String ->
            "कोश + ङस् मूल्य + ङि ${count(price)} स्था + णिच् + लोट् + सिप् ततः फल + ङस् भार + ङि ${count(weight)} " +
                "स्था + णिच् + क्त्वा $name + ङि स्था + णिच् + लोट् + सिप् ।\n"
        }
        val things = thing("पञ्चन्", "नवन्", "रत्न") + thing("त्रि", "द्वि", "पुष्प") + thing("पञ्चन्", "चतुर्", "फलक") +
            "रत्न + सुँ पुष्प + सुँ फलक + सुँ च इति वस्तु + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
        val ordered = { verb: String, keys: String ->
            things + "वस्तु + अम् $keys $verb + क्रमुँ + णिच् + क्त्वा क्रमित + ङि स्था + णिच् + लोट् + सिप् ।\n" +
                "क्रमित + ङसिँ द्वि + तीय + ङि वस्तु + अम् ग्रहँ + श्ना + लोट् + सिप् ।"
        }
        // मूल्येन भारेण च अनुक्रमय: पुष्प (3), then फलक (5, 4) before रत्न (5, 9).
        check(ordered("अनु", "मूल्य + टा भार + टा च"), "OrderByTwoKeys", "कोश(मूल्य: पञ्चन्, भार: चतुर्)")
        // In reverse: रत्न (5, 9), फलक (5, 4), पुष्प.
        check(ordered("प्रति", "मूल्य + टा भार + टा च"), "OrderByTwoKeysReverse", "कोश(मूल्य: पञ्चन्, भार: चतुर्)")
        // By price alone the tie keeps the written order: पुष्प, रत्न, फलक.
        check(ordered("अनु", "मूल्य + टा"), "OrderByOneKeyStable", "कोश(मूल्य: पञ्चन्, भार: नवन्)")
        check(ordered("प्रति", "मूल्य + टा"), "OrderByOneKeyStableReverse", "कोश(मूल्य: पञ्चन्, भार: चतुर्)")
    }

    @Test fun `वि + भज् divides a word at a varṇa`() {
        val split = { word: String, at: String -> "$word + अम् $at + ङि वि + भजँ + लोट् + सिप् ।" }
        check(split("रामायण", "य्"), "SplitAtYa", "[रामा, अण]")
        // आ occurs twice; the parts between keep their own varṇas.
        check(split("रामायण", "आ"), "SplitAtAa", "[र्, म्, यण]")
        // Compared as varṇas: राम is र् आ म् अ, which रामायण does not contain, so it stays whole.
        check(split("रामायण", "राम"), "SplitAbsent", "[रामायण]")
        // An empty leading part is not a word.
        check(split("रामायण", "राम्"), "SplitLeading", "[आयण]")
        // Division of numbers is unchanged.
        check("दशन् + शस् द्वि + औट् च वि + भज् + णिच् + लोट् + सिप् ।", "DivisionStill", "पञ्च")
    }

    @Test fun `वि + भज् divides a word at an ordinal place`() {
        val split = { at: String -> "रामायण + अम् $at + ङि वि + भजँ + लोट् + सिप् ।" }
        // रामायणं तृतीये विभज: र् आ | म् आ य् अ ण् अ, the third varṇa beginning the second part.
        check(split("त्रि + तीय"), "SplitAtThird", "[रा, मायण]")
        check(split("द्वि + तीय"), "SplitAtSecond", "[र्, आमायण]")
        // A place held in an ordinal parameter: the fifth varṇa (य्) begins the second part, after four (र् आ म् आ).
        check("विभजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "स्थान + सुँ नाम मान + सुँ पूरण + सुँ असँ + लट् + तिप् ।\n" +
            "रामायण + अम् स्थान + ङि वि + भजँ + लोट् + सिप् ॥\n" +
            "पञ्चन् + मट् + अम् विभजन + टा डुकृञ् + उ + लोट् + सिप् ।", "SplitAtNamedPlace", "[रामा, यण]")
        // The first varṇa begins no second part, and a place beyond the word is outside it.
        assertTrue(PaniniVM().evalScript(split("प्रथम")).last() is ExecutionResult.Failure)
        assertTrue(PaniniVM().evalScript(split("दशन् + मट्")).last() is ExecutionResult.Failure) // रामायण has eight varṇas
    }

    @Test fun `a missing kośa key is an error`() {
        val source = file("collections/kosha").replace("लता + ङि मूल्य", "लक्ष्मण + ङि मूल्य")
        val last = PaniniVM().evalScript(source).last()
        assertTrue(last is ExecutionResult.Failure && "no key लक्ष्मण" in last.message, last.toString())
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "KoshaMissing") }
    }

    @Test fun `कोश cannot name a stored value`() {
        val source = "पञ्चन् + शस् कोश + ङि स्था + णिच् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "StoreInKosha") }
    }

    @Test fun `आदि and अन्त compare a word's varṇas`() {
        val printed = interpreted(file("linguistic/word_boundary")).filter { it.endsWith("सत्यम्") }
        assertEquals(listOf("सत्यम्", "असत्यम्", "सत्यम्"), printed.chunked(2).map { it.last() })
        assertEquals("सत्यम्", compiledLast(file("linguistic/word_boundary"), "WordBoundary"))
        val condition = { part: String, whole: String, side: String ->
            "यदि $part + सुँ $whole + ङस् $side + सुँ असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
                "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        check(condition("सीता", "राम", "आदि"), "NotPrefix", "असत्यम्")
        check(condition("रामायण", "राम", "आदि"), "LongerThanWhole", "असत्यम्")
        check(condition("आ", "सीता", "अन्त"), "VowelSuffix", "सत्यम्")
        // रामायणस्य आदिः राम्: the predicate may come first; the word, not its place, makes it the predicate.
        val predicateFirst = { part: String, whole: String, side: String ->
            "यदि $whole + ङस् $side + सुँ $part + सुँ असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
                "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        check(predicateFirst("राम्", "रामायण", "आदि"), "PredicateFirstPrefix", "सत्यम्")
        check(predicateFirst("आ", "सीता", "अन्त"), "PredicateFirstSuffix", "सत्यम्")
        check(predicateFirst("राम", "रामायण", "आदि"), "PredicateFirstNotPrefix", "असत्यम्")
    }

    @Test fun `breadth-first search visits level by level`() = assertPrints(example("breadth_first_search"),
        "BreadthFirstSearch", listOf("ग्राम", "आश्रम", "वन", "समुद्र", "नदी"),
        finalResult = "परिणाम(अवस्था: विजय, प्रयत्न-सङ्ख्या: पञ्चन्)")

    @Test fun `the Lo Shu square is magic`() = assertPrints(example("magic_square"), "MagicSquare",
        listOf("[पञ्चदश, पञ्चदश, पञ्चदश, पञ्चदश, पञ्चदश, पञ्चदश, पञ्चदश, पञ्चदश]", "सत्यम्"))

    @Test fun `swapping two cells breaks the square`() = assertPrints(
        example("magic_square").replace("द्वि + औ सप्तन् + जस् षष् + जस्", "सप्तन् + जस् द्वि + औ षष् + जस्"), "BrokenSquare",
        listOf("[पञ्चदश, पञ्चदश, पञ्चदश, विंशतिः, दश, पञ्चदश, विंशतिः, पञ्चदश]", "असत्यम्"))
}
