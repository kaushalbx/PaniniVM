package dev.panini.derivation

import dev.panini.core.Linga
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class KrdantaBhavaPratipadikasTest {
    @Test fun `ktin nouns are feminine and bhave kta nouns neuter, each by its linganushasana sutra`() {
        val entries = KrdantaBhavaPratipadikas.entries().groupBy { it.text }
        println("KRDANTA stems=${entries.size}")
        for (stem in listOf("कृति", "मति", "स्थिति")) {
            val entry = entries.getValue(stem).single { it.lingaPratyaya == "क्तिन्" }
            assertEquals(setOf(Linga.STRI), entry.linga, stem)
        }
        for (stem in listOf("हसित", "गत")) {
            val entry = entries.getValue(stem).single { it.lingaPratyaya == "क्त" }
            assertEquals(setOf(Linga.NAPUMSAKA), entry.linga, stem)
            assertTrue(entry.lingaRuleIds.isNotEmpty())
        }
    }
}
