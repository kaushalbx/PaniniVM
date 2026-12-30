package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.22 छाया बाहुल्ये: इक्षुच्छायम्, the shade of much cane. */
object ChayaBahulyeSutra : TatpurushaNapumsakaSutra("2.4.22", "छाया बाहुल्ये",
    "बहुतायत में छाया-अन्त तत्पुरुष नपुंसक होता है।") {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "छाया" && SamasaSemanticRelation.ABUNDANCE in context.semanticRelations
}
