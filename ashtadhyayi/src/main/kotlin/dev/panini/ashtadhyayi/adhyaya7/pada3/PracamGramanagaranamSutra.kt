package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.14 प्राचां ग्रामनगराणाम्: पूर्वैषुकामशमः, पूर्वकार्ष्णमृत्तिकः, पूर्वपाटलिपुत्रकः, पूर्वकान्यकुब्जः. */
object PracamGramanagaranamSutra : UttarapadaVrddhiSutra(
    "7.3.14", "प्राचां ग्रामनगराणाम्",
    "पूर्व देश के ग्राम और नगरवाची उत्तरपद के आदि अच् को दिशावाची से पर वृद्धि होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = after(stem, DIK)?.takeIf { state.says(PRACYA_DESHA) && state.says(DIK_PURVA) }?.let { MemberVrddhi(it, *LATER) }
}
