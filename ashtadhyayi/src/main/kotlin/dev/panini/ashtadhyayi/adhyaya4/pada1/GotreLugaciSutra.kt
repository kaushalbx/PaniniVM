package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.89 गोत्रेऽलुगचि: the gotra affix that 2.4.63–2.4.70 would take away stays when an affix with a vowel, of 4.1.83–4.4.2, is to follow: गार्गीय of the pupils of the Gargas; but गर्गरूप्य, गर्गीय (5.1.5). */
object GotreLugaciSutra : TaddhitaNishedhaSutra(
    "4.1.89", "गोत्रेऽलुगचि",
    "प्राग्दीव्यतीय अजादि प्रत्यय की विवक्षा में गोत्र-प्रत्यय का लुक् नहीं होता।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA), setOf("2.4.63", "2.4.64", "2.4.65", "2.4.66", "2.4.69", "2.4.70"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.AJADI_PRAGDIVYATIYA)
}
