package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.60 इञः प्राचाम्: after the इञ् of an eastern line the affix of the युवन् goes: पान्नागारि. Not दाक्षायण, nor the Bharatas’ आर्जुनायन. */
object InahPracamSutra : TaddhitaLukSutra(
    "2.4.60", "इञः प्राचाम्",
    "पूर्व देश के गोत्र में जो इञ्, तदन्त से युव-प्रत्यय का लुक् होता है।",
    setOf(DerivationalMeaning.YUVAN_APATYA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.madeWith("इञ्") && state.says(DerivationalEnvironment.PRACYA_GOTRA) && !NaTaulvalibhyahSutra.teaches(stem)
}
