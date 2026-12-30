package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.20 वयसि प्रथमे: कुमारी, किशोरी, and by वयस्यचरमे also वधूटी. The words of अजादि take टाप् (बाला), and those for old age (स्थविरा, वृद्धा). */
object VayasiPrathameSutra : StriAffixSutra(
    "4.1.20", "वयसि प्रथमे",
    "प्रथम वयस् (अन्तिम से भिन्न) के वाचक अकारान्त से ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.VAYAS) && stem.endsInA() && !stem.isAjadi() && !stem.isIn("स्थविर", "वृद्ध", "कन्या")
}
