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
    private fun example(name: String) = File("examples/algorithms/$name.pvm").readText(Charsets.UTF_8)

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

    private fun check(source: String, name: String, expectedLast: String) {
        assertEquals(expectedLast, interpreted(source).last())
        assertEquals(expectedLast, compiledLast(source, name))
    }

    @Test fun `thirteen is prime`() = check(example("prime_check"), "PrimeThirteen", "सत्यम्")

    @Test fun `fifteen is not prime`() = check(
        example("prime_check").replace("त्रि + दशन् + शस् लक्ष्य", "पञ्चन् + दशन् + शस् लक्ष्य"), "PrimeFifteen", "असत्यम्")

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

    @Test fun `only single varṇas are joined`() {
        val source = "राम + सुँ सीता + सुँ इति जन + सुँ नाम शब्द + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
            "जन + अम् सम् + डुधाञ् + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "JoinWords") }
    }

    @Test fun `varṇas are taken only from a word`() {
        val source = "पञ्चन् + शस् सङ्ख्या + ङि स्था + णिच् + लोट् + सिप् ।\nसङ्ख्या + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।"
        assertTrue(PaniniVM().evalScript(source).last() is ExecutionResult.Failure)
        kotlin.test.assertFailsWith<Exception> { compiledLast(source, "VarnasOfNumber") }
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
        check(example("modulo_exponentiation").replace("पञ्चन् + शस् घात", "षष् + शस् घात"), "ModExpOther", "एकम्")
    }

    @Test fun `fibonacci runs to the stated term`() {
        check(example("fibonacci"), "Fibonacci", "एकविंशतिः")
        check(example("fibonacci").replace("अष्टन् + शस् लक्ष्यपद", "दशन् + शस् लक्ष्यपद"), "FibonacciTen", "पञ्चपञ्चाशत्")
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
            "मूल्यकोश + ङसिँ अन्वेष्य + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "KoshaNamedKey", "पञ्चन्")
    }

    @Test fun `a kośa counts its entries, holds its keys and is iterated over them`() {
        val kosha = file("collections/kosha")
        check("$kosha\nमूल्यकोश + अम् गण् + णिच् + लोट् + सिप् ।", "KoshaCount", "द्वे")
        val member = { key: String -> "$kosha\nयदि $key + सुँ मूल्यकोश + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् " +
            "अन्यथा असत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
        check(member("लता"), "KoshaHasKey", "सत्यम्")
        check(member("लक्ष्मण"), "KoshaLacksKey", "असत्यम्")
        // Iteration gives the keys in the order they were placed; a value is then read by its key.
        val each = "$kosha\nमूल्यकोश + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(listOf("राम", "लता"), interpreted(each).takeLast(2))
        check(each, "KoshaEach", "लता")
        check("$kosha\nमूल्यकोश + ङस् पद + अम् प्रति मूल्यकोश + ङसिँ पद + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।",
            "KoshaEachValue", "पञ्चन्")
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
}
