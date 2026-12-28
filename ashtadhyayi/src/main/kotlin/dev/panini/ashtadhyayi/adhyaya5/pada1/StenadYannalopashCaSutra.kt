package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 5.1.125 स्तेनाद्यन्नलोपश्च: स्तेय. */
object StenadYannalopashCaSutra : TaddhitaAffixSutra(
    "5.1.125", "स्तेनाद्यन्नलोपश्च",
    "स्तेन से भाव-कर्म में यत् होता है और न का लोप होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("यत्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("स्तेन")

    /** The न goes with its अ: स्ते + य. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        state.deleteTermVarnas(stem.id, stem.varnas.size - 2, 2, sutra)
}
