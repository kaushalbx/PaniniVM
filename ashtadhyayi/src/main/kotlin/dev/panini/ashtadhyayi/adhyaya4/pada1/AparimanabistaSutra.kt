package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.22 अपरिमाणबिस्ताचितकम्बल्येभ्यो न तद्धितलुकि: where a taddhita has gone by लुक्, a द्विगु that does not end in a measure takes टाप्: पञ्चाश्वा, bought for five horses; so also द्विबिस्ता, द्व्याचिता, द्विकम्बल्या. */
object AparimanabistaSutra : StriNishedhaSutra(
    "4.1.22", "अपरिमाणबिस्ताचितकम्बल्येभ्यो न तद्धितलुकि",
    "तद्धित का लुक् होने पर अपरिमाणान्त, बिस्त, आचित और कम्बल्य अन्त वाले द्विगु से ङीप् नहीं होता।",
    forbids = setOf("4.1.21"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.TADDHITA_LUK) && state.says(DerivationalEnvironment.DVIGU) && !stem.headIs("काण्ड") && !PurushatPramaneSutra.teaches(stem, state) &&
            (!state.says(DerivationalEnvironment.PARIMANA_VACANA) || stem.headIs("बिस्त", "आचित", "कम्बल्य"))
}
