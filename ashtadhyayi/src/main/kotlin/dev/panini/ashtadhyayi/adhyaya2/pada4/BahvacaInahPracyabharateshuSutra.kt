package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.66 बह्वच इञः प्राच्यभरतेषु: the इञ् after a stem of more than two vowels, in the lines of the east and of the Bharatas, goes for many: पन्नागाराः, युधिष्ठिराः. */
object BahvacaInahPracyabharateshuSutra : TaddhitaLukSutra(
    "2.4.66", "बह्वच इञः प्राच्यभरतेषु",
    "अनेकाच् शब्द से प्राच्य और भरत गोत्र के इञ् का बहुत्व में लुक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha == "इञ्" && stem.varnas.count { it is Svara } > 2 &&
        (state.says(DerivationalEnvironment.PRACYA_BHARATA) || state.says(DerivationalEnvironment.PRACYA_GOTRA)) && state.isManyMen()
}
