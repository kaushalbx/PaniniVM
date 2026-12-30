package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.20 संज्ञायां कन्थोशीनरेषु: सौशमिकन्थम्. */
object SamjnayamKanthoshinareshuSutra : TatpurushaNapumsakaSutra("2.4.20", "संज्ञायां कन्थोशीनरेषु",
    "उशीनर देश के नाम में कन्था-अन्त तत्पुरुष नपुंसक होता है।") {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "कन्था" && SamasaSemanticRelation.PROPER_NAME in context.semanticRelations && SamasaSemanticRelation.USHINARA in context.semanticRelations
}
