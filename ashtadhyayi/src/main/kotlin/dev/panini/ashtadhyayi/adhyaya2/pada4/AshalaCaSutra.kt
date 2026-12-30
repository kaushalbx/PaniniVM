package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.24 अशाला च: स्त्रीसभम्, a gathering of women. */
object AshalaCaSutra : TatpurushaNapumsakaSutra("2.4.24", "अशाला च",
    "शाला न हो, समूह हो, तो सभा-अन्त तत्पुरुष नपुंसक होता है।") {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "सभा" && SamasaSemanticRelation.GATHERING in context.semanticRelations
}
