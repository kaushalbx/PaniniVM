package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.64 पाककर्णपर्णपुष्पफलमूलवालोत्तरपदाच्च: ओदनपाकी, शालपर्णी, शङ्खपुष्पी, names of plants used of the feminine alone; सत्पुष्पा, संफला and अमूला are in अजादि. */
object PakakarnaparnaSutra : StriAffixSutra(
    "4.1.64", "पाककर्णपर्णपुष्पफलमूलवालोत्तरपदाच्च",
    "पाक, कर्ण, पर्ण, पुष्प, फल, मूल, वाल उत्तरपद वाले जातिवाचक से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.JATI) && stem.endsInA() && stem.headIs("पाक", "कर्ण", "पर्ण", "पुष्प", "फल", "मूल", "वाल") && !stem.isAjadi()
}
