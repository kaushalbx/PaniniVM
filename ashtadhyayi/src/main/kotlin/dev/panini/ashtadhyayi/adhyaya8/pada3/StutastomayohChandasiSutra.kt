package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.105 स्तुतस्तोमयोश्छन्दसि: in the Veda the स् of स्तुत and स्तोम after इण् or कु becomes ष्: त्रिभिष्टुतस्य, गोष्टोमम्.
 */
internal object StutastomayohChandasiSutra : ShatvaSutra("8.3.105", "स्तुतस्तोमयोश्छन्दसि",
    "वेद में इण् या कवर्ग के बाद स्तुत और स्तोम के सकार को षकार होता है, जैसे त्रिभिष्टुतस्य, गोष्टोमम्।", 830105) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDAS !in state.context.environments) null else (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val left = state.terms[i].takeIf { it.varnas.isNotEmpty() } ?: return@firstNotNullOfOrNull null
            val right = state.nextSoundedTerm(i) ?: return@firstNotNullOfOrNull null
            SaSite(right.id, 0).takeIf { inKuNimitta(left) && startsWithAny("स्तुत", "स्तोम")(right.surface) }
        }
}
