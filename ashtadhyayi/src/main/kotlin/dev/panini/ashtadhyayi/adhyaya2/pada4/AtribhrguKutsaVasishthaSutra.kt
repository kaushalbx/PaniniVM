package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.65 अत्रिभृगुकुत्सवसिष्ठगोतमाङ्गिरोभ्यश्च: अत्रयः, भृगवः, कुत्साः, वसिष्ठाः, गोतमाः, अङ्गिरसः. */
object AtribhrguKutsaVasishthaSutra : TaddhitaLukSutra(
    "2.4.65", "अत्रिभृगुकुत्सवसिष्ठगोतमाङ्गिरोभ्यश्च",
    "अत्रि, भृगु, कुत्स, वसिष्ठ, गोतम, अङ्गिरस् से गोत्र-प्रत्यय का बहुत्व में लुक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("अत्रि", "भृगु", "कुत्स", "वसिष्ठ", "गोतम", "अङ्गिरस्") && state.isManyMen()
}
