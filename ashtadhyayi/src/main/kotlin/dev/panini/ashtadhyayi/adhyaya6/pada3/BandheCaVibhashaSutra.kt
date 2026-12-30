package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 6.3.13 बन्धे च विभाषा: हस्तेबन्धः or हस्तबन्धः. */
object BandheCaVibhashaSutra : SamasaAlukSutra("6.3.13", "बन्धे च विभाषा",
    "घञन्त बन्ध परे सप्तमी का विकल्प से अलुक् होता है।", Vibhakti.SAPTAMI, vibhasha = true, priority = 50, types = setOf(SamasaType.TATPURUSA, SamasaType.BAHUVRIHI)) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = second.upadesha == "बन्ध" && first.isHaladanta()
}
