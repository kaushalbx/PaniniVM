package dev.panini.analysis

import dev.panini.core.Linga
import dev.panini.core.SupAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NominalAgreementRuleTest {
    @Test fun `agreement needs the same vibhakti, vacana and a shared linga`() {
        assertEquals(setOf(NominalAgreement(Linga.PUMS, Vacana.EKAVACANA, Vibhakti.PRATHAMA)),
            NominalAgreementRule.agreements(listOf(SupAffix.SU), setOf(Linga.PUMS, Linga.STRI, Linga.NAPUMSAKA),
                listOf(SupAffix.SU), setOf(Linga.PUMS)))
        assertTrue(NominalAgreementRule.agreements(listOf(SupAffix.SU), setOf(Linga.STRI), listOf(SupAffix.SU), setOf(Linga.PUMS)).isEmpty())
        assertTrue(NominalAgreementRule.sharedSup(listOf(SupAffix.SU), listOf(SupAffix.AM)).isEmpty())
    }

    @Test fun `absent linga evidence does not contradict but disjoint evidence does`() {
        assertTrue(NominalAgreementRule.lingaCompatible(emptySet(), setOf(Linga.PUMS)))
        assertFalse(NominalAgreementRule.lingaCompatible(setOf(Linga.STRI), setOf(Linga.PUMS)))
    }
}
