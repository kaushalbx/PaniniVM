package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.44 वोतो गुणवचनात्: पट्वी or पटु, मृद्वी or मृदु; not after खरु nor where two consonants stand before the उ (पाण्डु). */
object VotoGunavacanatSutra : StriAffixSutra(
    "4.1.44", "वोतो गुणवचनात्",
    "उकारान्त गुणवाचक से विकल्प से ङीष् होता है।",
    "ङीष्", vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.GUNA_VACANA) && stem.varnas.lastOrNull() == Svara.U && !stem.isIn("खरु") &&
            !(stem.upadha() is Vyanjana && stem.varnas.getOrNull(stem.varnas.size - 3) is Vyanjana)
}
