package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.121 न नञ्पूर्वात् तत्पुरुषादचतुरसंगतलवणवटयुधकतरसलसेभ्यः: अपतित्व, अपटुत्व, अरमणीयत्व. */
object NaNanpurvatTatpurushadacaturasamgaSutra : TaddhitaNishedhaSutra(
    "5.1.121", "न नञ्पूर्वात् तत्पुरुषादचतुरसंगतलवणवटयुधकतरसलसेभ्यः",
    "सूत्र में कहे शब्दों से पूर्व सूत्र का प्रत्यय या लुक् नहीं होता।",
    setOf(DerivationalMeaning.TASYA_BHAVA), setOf("5.1.122", "5.1.123", "5.1.124", "5.1.128", "5.1.129", "5.1.130", "5.1.131", "5.1.132", "5.1.133"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.NAN_PURVA) && !stem.isIn("अचतुर", "असंगत", "अलवण", "अवट", "अयुध", "अकत", "अरस", "अलस")
}
