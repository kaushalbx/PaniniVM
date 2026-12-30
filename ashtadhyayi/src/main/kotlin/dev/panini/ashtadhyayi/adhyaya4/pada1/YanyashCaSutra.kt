package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.16 यञश्च: गार्गी, वात्सी. Only the यञ् of descent counts (आपत्यग्रहणं कर्तव्यम्), so द्वैप्या; the speaker states गोत्र. */
object YanyashCaSutra : StriAffixSutra(
    "4.1.16", "यञश्च",
    "अपत्यार्थक यञन्त प्रातिपदिक से ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.4", "4.1.63"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("यञ्") && state.says(DerivationalEnvironment.GOTRA)
}
