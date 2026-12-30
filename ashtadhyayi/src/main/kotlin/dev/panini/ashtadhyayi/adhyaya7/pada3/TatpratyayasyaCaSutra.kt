package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.29 तत्प्रत्ययस्य च: प्रावाहणेयिः, प्रवाहणेयिः; प्रावाहणेयकम्, प्रवाहणेयकम्. */
object TatpratyayasyaCaSutra : UttarapadaVrddhiSutra(
    "7.3.29", "तत्प्रत्ययस्य च",
    "ढक् अन्त वाले प्रवाहणेय को भी तद्धित परे वैसा ही होता है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = if (stem == "प्रवाहणेय".toVarnas()) MemberVrddhi(3, *FIRST_OPTIONAL) else null
}
