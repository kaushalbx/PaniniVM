package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.41 किमः संख्यापरिमाणे डति च: कति, कियत्: how many. */
object KimahSankhyaparimaneDatiSutra : TaddhitaAffixSutra(
    "5.2.41", "किमः संख्यापरिमाणे डति च",
    "संख्या पूछने में किम् से डति और वतुप् (व को घ) होते हैं।",
    setOf(DerivationalMeaning.SANKHYA_PARIMANA), listOf("डति", "वतुँप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("किम्")

    /** Before वतुप् the stem and the affix are as 5.2.40 has them; डति drops the टि (6.4.143). */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        if (affix.upadesha == "डति") state else KimidambhyamVoGhahSutra.forKiyat(state, stem, affix)
}
