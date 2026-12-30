package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.13 दिशोऽमद्राणाम्: पूर्वपाञ्चालकः, दक्षिणपाञ्चालकः; but पौर्वमद्रः. */
object DishoAmadranamSutra : UttarapadaVrddhiSutra(
    "7.3.13", "दिशोऽमद्राणाम्",
    "दिशावाची से पर मद्र को छोड़ जनपदवाची उत्तरपद के आदि अच् को वृद्धि होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = after(stem, DIK)?.takeIf { state.says(JANAPADA_DESHA) && state.says(DIK_PURVA) && later(stem, listOf("मद्र")) == null }?.let { MemberVrddhi(it, *LATER) }
}
