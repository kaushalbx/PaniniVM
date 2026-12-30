package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.14 अनुपसर्जनात्: the affixes from here on are not given after a member that is subordinate in a बहुव्रीहि: बहुकुरुचरा, not ङीप्. The sūtras that speak of a बहुव्रीहि or of its member themselves stand. */
object AnupasarjanatSutra : StriNishedhaSutra(
    "4.1.14", "अनुपसर्जनात्",
    "यहाँ से आगे के स्त्रीप्रत्यय उपसर्जन से नहीं होते।",
    forbids = setOf("4.1.15", "4.1.16", "4.1.17", "4.1.18", "4.1.19", "4.1.20", "4.1.39", "4.1.40", "4.1.41", "4.1.42", "4.1.43", "4.1.44", "4.1.45", "4.1.63", "4.1.65", "4.1.66", "4.1.68", "4.1.73", "4.1.75"), type = dev.panini.sutra.SutraType.ADHIKARA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.BAHUVRIHI) && !state.says(DerivationalEnvironment.JATI)
}
