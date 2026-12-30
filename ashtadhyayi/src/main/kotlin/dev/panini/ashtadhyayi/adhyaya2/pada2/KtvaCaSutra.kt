package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.KrtAffix
import dev.panini.core.SamasaType

/** 2.2.22 क्त्वा च: उच्चैःकृत्य beside उच्चैः कृत्वा; in the compound क्त्वा is ल्यप् (7.1.37). */
object KtvaCaSutra : SamasaVidhiSutra("2.2.22", "क्त्वा च",
    "तृतीया से आरम्भ वाले उपपदों का क्त्वान्त के साथ विकल्प से समास होता है।", setOf(SamasaType.UPAPADA_TATPURUSA), vibhasha = true) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.krtAffix in setOf(KrtAffix.KTVA, KrtAffix.LYAP) && context.purvaPada.upadesha in setOf("उच्चैस्", "नीचैस्", "शनैस्", "तिर्यक्", "मुखतस्")
}
