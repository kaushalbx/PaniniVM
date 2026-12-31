package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: अष्ट्राविन्, मेखलाविन्, द्वयाविन्, उभयाविन्, रुजाविन्, हृदयाविन्. */
object AshtramekhaladinamDirghatvamVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:ashtra-mekhala", "छन्दसि विनिप्रकरणेऽष्ट्रामेखलाद्वयोभयरुजाहृदयानां दीर्घत्वं च",
    "वेद में अष्ट्रा, मेखला, द्वय, उभय, रुजा, हृदय से मत्वर्थ में विनि होता है और अन्त्य स्वर दीर्घ होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("विनिँ"), blocks = setOf("5.2.122", "5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("अष्ट्रा", "मेखला", "द्वय", "उभय", "रुजा", "हृदय")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        if (stem.varnas.last() == dev.panini.shiksha.Svara.AA) state else state.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(dev.panini.shiksha.Svara.AA), sutra)
}
