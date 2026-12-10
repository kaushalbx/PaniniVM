package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.shiksha.Samjna
import kotlin.test.*

class DacAnukaranaTest {
    private fun derive(stem: String, vararg environments: DerivationalEnvironment): DerivationResult {
        val term = DerivationTerm("pratipadika", stem, TermKind.PRATIPADIKA, upadesha = stem)
        return DerivationEngine(Ashtadhyayi.executableSutras).derive(DerivationState(terms = listOf(term),
            samjnas = setOf(SamjnaAssignment(term.id, Samjna.PRATIPADIKA), SamjnaAssignment(term.id, Samjna.AVYAKTANUKARANA)),
            context = DerivationalContext(environments = environments.toSet())))
    }

    @Test fun `an imitation with dac is doubled and its t takes pararupa (5_4_57, 6_1_100)`() {
        for ((stem, form) in listOf("पटत्" to "पटपटा", "दमत्" to "दमदमा")) {
            val result = derive(stem, DerivationalEnvironment.KRIYAYOGA)
            assertEquals(form, result.final.surface)
            val trace = result.applications.map { it.sutra }
            assertTrue(trace.containsAll(listOf("5.4.57", "vartika:5.4.57:daci-dve", "6.1.100", "6.4.143")), trace.toString())
        }
    }

    @Test fun `dac needs kriyayoga and two vowels`() {
        assertTrue(derive("पटत्").applications.none { it.sutra == "5.4.57" })
        assertTrue(derive("श्रत्", DerivationalEnvironment.KRIYAYOGA).applications.none { it.sutra == "5.4.57" })
    }
}
