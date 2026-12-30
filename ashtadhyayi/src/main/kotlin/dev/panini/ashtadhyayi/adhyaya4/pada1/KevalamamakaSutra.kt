package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.30 केवलमामकभागधेयपापापरसमानार्यकृतसुमङ्गलभेषजाच्च: केवली, पापी, सुमङ्गली in a name or in the Veda; in common speech केवला, पापा. */
object KevalamamakaSutra : StriAffixSutra(
    "4.1.30", "केवलमामकभागधेयपापापरसमानार्यकृतसुमङ्गलभेषजाच्च",
    "संज्ञा और छन्द में केवल, मामक आदि से ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        (state.says(DerivationalEnvironment.SAMJNA_VISHAYA) || state.says(DerivationalEnvironment.CHANDAS)) && stem.isIn("केवल", "मामक", "भागधेय", "पाप", "अपर", "समान", "आर्यकृत", "सुमङ्गल", "भेषज")
}
