package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.5 संज्ञायां श्रवणाश्वत्थाभ्याम्: श्रवणा, अश्वत्थ. */
object SamjnayamShravanashvatthabhyamSutra : TaddhitaLukSutra(
    "4.2.5", "संज्ञायां श्रवणाश्वत्थाभ्याम्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.NAKSHATRA_KALA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("श्रवण", "श्रवणा", "अश्वत्थ") && state.says(DerivationalEnvironment.SAMJNA_VISHAYA)
}
