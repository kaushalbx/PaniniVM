package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya6.pada1.IkoYanAciSutra
import dev.panini.ashtadhyayi.adhyaya6.pada1.SavarnaDirghaSutra
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import kotlin.test.*

class VowelSandhiAffixIdentityTest {
    @Test fun `present ting guard requires affix identity rather than spelling alone`() {
        for (kind in listOf(TermKind.PRATYAYA, TermKind.PRATIPADIKA)) {
            val state = DerivationState(listOf(
                DerivationTerm("left", "इ", TermKind.PRATIPADIKA),
                DerivationTerm("right", "अ", kind, upadesha = TingAffix.JHI.upadesha),
            ), stage = DerivationStage.PADA_FORMED,
                context = DerivationalContext(rupa = Rupa(lakara = Lakara.LAT)))
            assertEquals(kind != TermKind.PRATYAYA, IkoYanAciSutra.matches(state))
        }
    }

    @Test fun `lot jhi guard waits only while the jha stands and ignores an unrelated pada`() {
        fun state(kind: TermKind, surface: String) = DerivationState(listOf(
            DerivationTerm("left", "अ", TermKind.PRATIPADIKA),
            DerivationTerm("right", surface, kind, upadesha = TingAffix.JHI.upadesha),
        ), stage = DerivationStage.PADA_FORMED, context = DerivationalContext(rupa = Rupa(lakara = Lakara.LOT)))
        // झि still unreplaced: nothing to lengthen yet. Once it is अन्तु (या + अन्तु = यान्तु) the vowels meet.
        assertEquals(false, SavarnaDirghaSutra.matches(state(TermKind.PRATYAYA, "झि")))
        assertEquals(true, SavarnaDirghaSutra.matches(state(TermKind.PRATYAYA, "अन्तु")))
        assertEquals(true, SavarnaDirghaSutra.matches(state(TermKind.PRATIPADIKA, "अ")))
    }
}
