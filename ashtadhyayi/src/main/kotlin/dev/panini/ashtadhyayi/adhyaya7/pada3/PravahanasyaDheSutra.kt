package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.28 प्रवाहणस्य ढे: प्रावाहणेयः, प्रवाहणेयः. */
object PravahanasyaDheSutra : UttarapadaVrddhiSutra(
    "7.3.28", "प्रवाहणस्य ढे",
    "ढ प्रत्यय परे प्रवाहण के उत्तरपद को वृद्धि और पूर्वपद को विकल्प से होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = if (stem == "प्रवाहण".toVarnas() && state.terms.last().upadesha == "ढक्") MemberVrddhi(3, *FIRST_OPTIONAL) else null
}
