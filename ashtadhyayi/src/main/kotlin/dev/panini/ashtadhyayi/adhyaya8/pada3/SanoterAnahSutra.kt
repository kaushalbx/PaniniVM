package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.108 सनोतेरनः: in the Veda the स् of सन् that has lost its न becomes ष् after इण् or कु: गोषाः, नृषाः; with the न kept it does not (गोसनिम्, 8.3.110).
 */
internal object SanoterAnahSutra : ShatvaSutra("8.3.108", "सनोतेरनः",
    "वेद में, नकार का लोप हुआ हो तो, इण् या कवर्ग के बाद सन् धातु के सकार को षकार होता है, जैसे गोषाः, नृषाः; नकार रहने पर नहीं, जैसे गोसनिम्।", 830108) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDAS !in state.context.environments) null else state.padadiSa({ inKuNimitta(it) }, startsWithAny("सा"), compound = true, upasarga = false)
}
