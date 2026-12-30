package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.52 बहुव्रीहेश्चान्तोदात्तात्: केशलूनी, ऊरुभिन्नी, where the first member is part of the body and the word is accented at its end; not after जात (दन्तजाता). A wife is पाणिगृहीती. */
object BahuvriheshCantodattatSutra : StriAffixSutra(
    "4.1.52", "बहुव्रीहेश्चान्तोदात्तात्",
    "स्वाङ्ग पूर्वपद वाले अन्तोदात्त क्तान्त बहुव्रीहि से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("क्त") && stem.endsInA() && state.says(DerivationalEnvironment.BAHUVRIHI) && state.says(DerivationalEnvironment.ANTODATTA) && state.says(DerivationalEnvironment.SVANGA) && !stem.headIs("जात") ||
            stem.isIn("पाणिगृहीत") && state.says(DerivationalEnvironment.STRI_VISHESHA)
}
