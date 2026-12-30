package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.24 पुरुषात् प्रमाणेऽन्यतरस्याम्: a moat two men deep is द्विपुरुषा or द्विपुरुषी. */
object PurushatPramaneSutra : StriNishedhaSutra(
    "4.1.24", "पुरुषात् प्रमाणेऽन्यतरस्याम्",
    "प्रमाण अर्थ वाले पुरुष अन्त द्विगु से तद्धितलुक् में विकल्प से ङीप् नहीं होता।",
    forbids = setOf("4.1.21"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.TADDHITA_LUK) && state.says(DerivationalEnvironment.DVIGU) && stem.headIs("पुरुष") && state.says(DerivationalEnvironment.PRAMANE)
}
