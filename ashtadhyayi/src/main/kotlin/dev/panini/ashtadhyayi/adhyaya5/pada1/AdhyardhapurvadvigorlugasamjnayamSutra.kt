package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.28 अध्यर्धपूर्वद्विगोर्लुगसंज्ञायाम्: अध्यर्धकंस, द्विकंस, द्विशूर्प, पञ्चगोणि. */
object AdhyardhapurvadvigorlugasamjnayamSutra : TaddhitaLukSutra(
    "5.1.28", "अध्यर्धपूर्वद्विगोर्लुगसंज्ञायाम्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    TaddhitaArtha.arhiya,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isAdhyardhaOrDvigu(state) && !state.says(DerivationalEnvironment.SAMJNA_VISHAYA) && !stem.endsWith("कुलिज") && listOf("कार्षापण", "सहस्र", "निष्क", "बिस्त").none(stem::endsWith) && affix.createdBySutra !in setOf("5.1.32", "5.1.33", "5.1.34", "5.1.35", "vartika:5.1.35:shatac-ca", "5.1.36", "5.1.54", "5.1.55")
}
