package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.66 ऊङुतः: कुरू, ब्रह्मबन्धू; and of a kind of lifeless things अलाबू, कर्कन्धू, but not रज्जु, हनु. One with य before its उ has none (अध्वर्यु). */
object UngUtahSutra : StriAffixSutra(
    "4.1.66", "ऊङुतः",
    "उकारान्त मनुष्यजातिवाचक से ऊङ् होता है।",
    "ऊङ्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.JATI) && stem.varnas.lastOrNull() == Svara.U && stem.upadha() != Vyanjana.YA &&
            (state.says(DerivationalEnvironment.MANUSHYA) || state.says(DerivationalEnvironment.APRANI) && !stem.isIn("रज्जु", "हनु"))
}
