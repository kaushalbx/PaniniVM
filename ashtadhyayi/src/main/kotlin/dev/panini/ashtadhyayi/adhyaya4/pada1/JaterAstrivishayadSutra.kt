package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.63 जातेरस्त्रीविषयादयोपधात्: कुक्कुटी, ब्राह्मणी, नाडायनी. A word used of females alone (मक्षिका), one with य before its अ (क्षत्रिया) and the अजादि (अश्वा, शूद्रा) take टाप्; हय, गवय, मुकय, मत्स्य and मनुष्य are taken in. */
object JaterAstrivishayadSutra : StriAffixSutra(
    "4.1.63", "जातेरस्त्रीविषयादयोपधात्",
    "जो केवल स्त्रीलिङ्ग न हो और यकारोपध न हो ऐसे जातिवाचक से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.15"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.JATI) && !state.says(DerivationalEnvironment.NITYA_STRI) && stem.endsInA() && !stem.isAjadi() && !stem.isIn("शूद्र") &&
            (stem.upadha() != Vyanjana.YA || stem.isIn("हय", "गवय", "मुकय", "मत्स्य", "मनुष्य"))
}
