package dev.panini.execution

import dev.panini.execution.binding.referenceKey
import dev.panini.unadipatha.UnadiPatha
import kotlin.test.Test
import kotlin.test.assertEquals

/** Words written with the marker उणादि (§4.4). */
class UnadiWordsInProgramsTest {
    private fun said(line: String) = (PaniniVM().eval("$line मुद्र् + णिच् + लोट् + सिप् ।", sessionKey = "s") as ExecutionResult.Success).value

    @Test fun `each word is said as its sutra makes it`() {
        val sadhaka = PvmUktiSadhaka()
        val wrong = """
            डुकृञ् + उणादि(मनिन्) + अम्|कर्म
            डुकृञ् + उणादि(उण्) + अम्|कारुम्
            वा + उणादि(उण्) + टा|वायुना
            डुपचँष् + उणादि(इन्) + अम्|पचिम्
            पा + उणादि(तृच्) + शस्|पितॄन्
            कृक-वचँ + उणादि(ञुण्) + अम्|कृकवाकुम्
            डुकृञ् + उणादि(मनिन्) + भिस्|कर्मभिः
            राम + सुँ डुकृञ् + उणादि(टिषच्) + अम्|रामः डुकृञ्+उणादि(टिषच्)+अम्
        """.trimIndent().lines().mapNotNull { row ->
            val (source, expected) = row.split("|")
            val word = sadhaka.sadhayaScript("$source दृशिँर् + लट् + तिप् ।").substringBeforeLast(" पश्यति").trim().let { if (it.endsWith("ं")) it.dropLast(1) + "म्" else it }
            "$row => $word".takeIf { word != expected }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `it is asked which sutra makes it and what it means`() {
        assertEquals("उणादि 4.144 सर्वधातुभ्यो मनिन्", said("डुकृञ् + उणादि(मनिन्) + ङस् सूत्र + अम्"))
        assertEquals("संज्ञा", said("डुकृञ् + उणादि(मनिन्) + ङस् अर्थ + अम्"))
    }

    @Test fun `it holds a value like any name`() {
        val vm = PaniniVM()
        vm.eval("पञ्चन् + शस् डुकृञ् + उणादि(मनिन्) + ङि स्था + णिच् + लोट् + सिप् ।", sessionKey = "s")
        assertEquals("पञ्चन्", (vm.eval("डुकृञ् + उणादि(मनिन्) + अम् मुद्र् + णिच् + लोट् + सिप् ।", sessionKey = "s") as ExecutionResult.Success).value)
    }

    @Test fun `an affix no Unadi sutra gives the root is a warning`() {
        fun codes(source: String) = PrakriyaScriptValidator.validate(source).map { it.code }
        assertEquals(listOf<String?>("AFFIX_NOT_TAUGHT"), codes("डुकृञ् + उणादि(टिषच्) + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
        assertEquals(emptyList(), codes("डुकृञ् + उणादि(उण्) + सुँ वन + अम् गमॢँ + लट् + तिप् ।"))
    }

    @Test fun `every affix of the Unadipatha can be written after the marker`() {
        val affixes = UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { sutra.match(it).pratyaya } }.distinct()
        val unread = affixes.filter { affix -> runCatching { dev.panini.vyakaranam.parser.PaniniParser().parse("डुकृञ् + उणादि($affix) + अम् पठँ + लट् + तिप् ।") }.isFailure }
        assertEquals(emptyList(), unread)
    }

    @Test fun `the editors offer the affixes a sutra gives to the root`() {
        fun offered(before: String) = AffixSuggestions.after(before).associate { it.affix to "${it.word} ${it.sutra}" }
        assertEquals("कर्मन् उणादि 4.144", offered("डुकृञ् + ")["उणादि(मनिन्)"])
        assertEquals("कृकवाकु उणादि 1.6", offered("कृक-वचँ + ")["ञुण्"])
        assertEquals(null, offered("वचँ + ")["ञुण्"])
    }

    @Test fun `an affix only the Unadipatha teaches needs no marker`() {
        assertEquals("उणादि 1.1 कृवापाजिमिस्वदिसाध्यशूभ्य उण्", said("वा + उण् + ङस् सूत्र + अम्"))
        val sadhaka = PvmUktiSadhaka()
        fun word(source: String) = sadhaka.sadhayaScript("$source + टा दृशिँर् + लट् + तिप् ।").substringBeforeLast(" पश्यति").trim()
        // The third is उणादि 3.90; तनुँ + क्त alone stays the participle.
        assertEquals(listOf("वायुना", "कृकवाकुणा", "तातेन", "ततेन", "वस्त्रेण", "हरिणा"), listOf("वा + उण्", "कृक-वचँ + ञुण्", "तनुँ + उणादि(क्त)", "तनुँ + क्त", "वसँ + ष्ट्रन्", "हृञ् + इन्").map(::word))
    }

    @Test fun `with and without the marker it is one name`() {
        val vm = PaniniVM()
        vm.eval("पञ्चन् + शस् वा + उण् + ङि स्था + णिच् + लोट् + सिप् ।", sessionKey = "s")
        assertEquals("पञ्चन्", (vm.eval("वा + उणादि(उण्) + अम् मुद्र् + णिच् + लोट् + सिप् ।", sessionKey = "s") as ExecutionResult.Success).value)
    }

    /** Every pair of a root and an affix that needs no marker is read as it is with one. */
    @Test fun `each plain pair is the marked one`() {
        val parser = dev.panini.vyakaranam.parser.PaniniParser()
        fun stem(source: String) = runCatching { ((parser.parse("$source + अम् दृशिँर् + लट् + तिप् ।").grammaticalVakyas().single().padas.first()) as dev.panini.vyakaranam.ast.SubantaPada).pratipadika.referenceKey() }.getOrElse { "error" }
        val pairs = UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { it.root.upadesha to sutra.match(it).pratyaya } }.distinct().filterNot { dev.panini.unadipatha.PlainUnadiAffixes.needsMarker(it.first, it.second) }
        val marked = pairs.associateWith { (root, affix) -> stem("$root + उणादि($affix)") }
        assertEquals(emptyList(), pairs.filter { (root, affix) -> marked[root to affix] == "error" || stem("$root + $affix") != marked[root to affix] }.map { "${it.first} + ${it.second}: ${stem("${it.first} + ${it.second}")}, ${marked[it]}" })
        println("plain pairs ${pairs.size}")
    }

    @Test fun `a plain affix the root does not take is a warning`() {
        assertEquals(listOf<String?>("AFFIX_NOT_TAUGHT"), PrakriyaScriptValidator.validate("डुकृञ् + टिषच् + सुँ वन + अम् गमॢँ + लट् + तिप् ।").map { it.code })
    }
}
