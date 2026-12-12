package dev.panini.analysis

import dev.panini.core.Linga
import dev.panini.core.SupAffix
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NominalAgreementRuleTest {
    @Test fun `case and number must come from one shared reading`() {
        assertTrue(NominalAgreementRule.sharedSup(SupAffix.candidates("सुँ"), SupAffix.candidates("सुँ")).isNotEmpty())
        assertEquals(emptySet(), NominalAgreementRule.sharedSup(SupAffix.candidates("सुँ"), SupAffix.candidates("जस्")))
        assertEquals(emptySet(), NominalAgreementRule.sharedSup(SupAffix.candidates("अम्"), SupAffix.candidates("ङि")))
    }

    @Test fun `only two known and different genders disagree`() {
        assertTrue(NominalAgreementRule.lingaCompatible(emptySet(), setOf(Linga.STRI)))
        assertTrue(NominalAgreementRule.lingaCompatible(setOf(Linga.PUMS, Linga.NAPUMSAKA), setOf(Linga.NAPUMSAKA)))
        assertFalse(NominalAgreementRule.lingaCompatible(setOf(Linga.PUMS), setOf(Linga.STRI)))
    }
}
