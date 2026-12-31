package dev.panini.unadipatha

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Every word of the Uṇādipāṭha is derived again: the root as its sūtra leaves it and the affix go through the Aṣṭādhyāyī, and the stem that
 * comes out is compared with the word the Siddhāntakaumudī gives.
 */
class UnadiWordsTest {
    @Test fun `the Ashtadhyayi derives each word from the root and affix of its sutra`() {
        val wrong = UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { sutra to it } }.parallelStream().map { (sutra, word) ->
            val made = runCatching { UnadiDerivationEngine.stemOf(sutra, word) }.getOrElse { "error ${it.message?.take(60)}" }
            "${sutra.number} ${sutra.krtStem(word)} -> $made".takeIf { made != sutra.krtStem(word) }
        }.toList().filterNotNull()
        System.getenv("PANINI_FORM_REPORT")?.let { java.io.File("$it-unadi.txt").writeText(wrong.joinToString("\n")) }
        assertEquals(emptyList(), wrong)
    }
}
