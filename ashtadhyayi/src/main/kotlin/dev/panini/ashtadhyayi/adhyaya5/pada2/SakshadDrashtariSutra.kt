package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.91 साक्षाद्द्रष्टरि संज्ञायाम्: साक्षिन्. */
object SakshadDrashtariSutra : TaddhitaAffixSutra(
    "5.2.91", "साक्षाद्द्रष्टरि संज्ञायाम्",
    "साक्षात् से देखने वाले के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.DRASHTR), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("साक्षात्")

    /** अव्ययानां भमात्रे टिलोपः (vārttika on 6.4.144). */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "साक्ष्")
}
