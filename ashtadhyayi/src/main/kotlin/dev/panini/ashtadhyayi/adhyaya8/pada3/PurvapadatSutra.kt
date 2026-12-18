package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.106 पूर्वपदात्: in the Veda, in the view of some teachers (एकेषाम् continues from 8.3.104), the initial स् of an
 * uttarapada becomes ष् after an इण् or कु in the pūrvapada: त्रिषन्धिः or त्रिसन्धिः, मधुष्ठानम् or मधुस्थानम्.
 */
internal object PurvapadatSutra : ShatvaSutra("8.3.106", "पूर्वपदात्",
    "वेद में, कुछ आचार्यों के मत से, पूर्वपद में स्थित इण् या कवर्ग के बाद उत्तरपद के सकार को विकल्प से षकार होता है, जैसे त्रिषन्धिः या त्रिसन्धिः।", 830106,
    vibhasha = true) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.CHANDAS !in state.context.environments) null else state.padadiSa({ inKuNimitta(it) }, { true }, compound = true, upasarga = false)
}
