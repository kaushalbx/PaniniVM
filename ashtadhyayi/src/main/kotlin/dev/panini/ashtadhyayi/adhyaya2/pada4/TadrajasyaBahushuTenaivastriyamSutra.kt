package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.62 तद्राजस्य बहुषु तेनैवास्त्रियाम्: a तद्राज affix goes when many are meant by it, women apart: अङ्गाः, वङ्गाः, मगधाः, but आङ्गः and आङ्ग्यः स्त्रियः. */
object TadrajasyaBahushuTenaivastriyamSutra : TaddhitaLukSutra(
    "2.4.62", "तद्राजस्य बहुषु तेनैवास्त्रियाम्",
    "स्त्रीलिङ्ग से भिन्न बहुत्व में तद्राज प्रत्यय का लुक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA, DerivationalMeaning.TADRAJA, DerivationalMeaning.SVARTHA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.hasSamjna(affix, Samjna.TADRAJA) && state.isManyMen()
}
