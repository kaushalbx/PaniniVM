package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.Linga
import dev.panini.core.SamasaType

/** 2.4.31 अर्धर्चाः पुंसि च: अर्धर्चः or अर्धर्चम्. The other words of the list are no compounds; what gender one has is the word's own. */
object ArdharcahPumsiCaSutra : SamasaVidhiSutra("2.4.31", "अर्धर्चाः पुंसि च",
    "अर्धर्च आदि पुंलिङ्ग और नपुंसक दोनों होते हैं।", setOf(SamasaType.TATPURUSA), priority = 30) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अर्ध" && context.uttaraPada.upadesha == "ऋच्"

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, linga = Linga.PUMS, orLinga = Linga.NAPUMSAKA)
}
