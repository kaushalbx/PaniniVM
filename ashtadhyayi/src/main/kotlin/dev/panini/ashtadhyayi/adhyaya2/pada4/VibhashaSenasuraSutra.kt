package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*

/** 2.4.25 विभाषा सेनासुराच्छायाशालानिशानाम्: ब्राह्मणसेनम् or ब्राह्मणसेना. The feminine, which usage prefers, is given first. */
object VibhashaSenasuraSutra : TatpurushaNapumsakaSutra("2.4.25", "विभाषा सेनासुराच्छायाशालानिशानाम्",
    "सेना, सुरा, छाया, शाला और निशा-अन्त तत्पुरुष विकल्प से नपुंसक होता है।", vibhasha = true) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha in setOf("सेना", "सुरा", "छाया", "शाला", "निशा")

    override val takenByDefault get() = false
}
