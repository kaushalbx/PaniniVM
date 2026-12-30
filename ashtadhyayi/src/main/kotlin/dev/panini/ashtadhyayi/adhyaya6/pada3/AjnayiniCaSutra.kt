package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.5 आज्ञायिनि च: मनसाज्ञायी. */
object AjnayiniCaSutra : SamasaAlukSutra("6.3.5", "आज्ञायिनि च",
    "आज्ञायिन् परे मनस् की तृतीया का अलुक् होता है।", Vibhakti.TRTIYA) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = first.upadesha == "मनस्" && second.upadesha == "आज्ञायिन्"
}
