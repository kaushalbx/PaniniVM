package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.110 न रपरसृपिसृजिस्पृशिस्पृहिसवनादीनाम्: no ṣatva for a स् followed by र, for सृप्, सृज्, स्पृश्, स्पृह्, or for the सवनादि words (गोसनि, अश्वसनि): विस्रंसते, अभिसर्पति, गोसनिम्.
 */
internal object NaRaparaSrpiSrjiSprshiSprhiSavanadinamSutra : ShatvaPratishedhaSutra("8.3.110", "न रपरसृपिसृजिस्पृशिस्पृहिसवनादीनाम्",
    "जिस सकार के बाद रेफ हो, उसे और सृप्, सृज्, स्पृश्, स्पृह् धातुओं तथा सवन आदि शब्दों के सकार को षकार नहीं होता, जैसे विस्रंसते, अभिसर्पति, गोसनिम्।", 830110) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean {
        if (index != 0) return false
        val prior = state.previousTerm(term) ?: return false
        val joined = state.isUpasarga(prior) || DerivationalEnvironment.SAMASA_PURVAPADA in state.context.environments
        if (!joined || !inKuNimitta(prior)) return false
        val root = term.sourceDhatuId?.let { DhatuPatha.find(it)?.sourceSurface }
        return term.varnas.getOrNull(1) == Vyanjana.RA || root in setOf("सृप्", "सृज्", "स्पृश्", "स्पृह्") ||
            (prior.upadesha in setOf("गो", "अश्व") && term.beginsWith("सनि"))
    }
}
