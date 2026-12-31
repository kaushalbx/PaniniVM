package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.47 अचित्तहस्तिधेनोष्ठक्: आपूपिक, हास्तिक, धैनुक. */
object AcittahastidhenoshThakSutra : TaddhitaAffixSutra(
    "4.2.47", "अचित्तहस्तिधेनोष्ठक्",
    "अचेतनवाची तथा हस्तिन्, धेनु से समूह अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.ACITTA) || stem.isIn("हस्तिन्", "हस्तिनी", "धेनु")
}
