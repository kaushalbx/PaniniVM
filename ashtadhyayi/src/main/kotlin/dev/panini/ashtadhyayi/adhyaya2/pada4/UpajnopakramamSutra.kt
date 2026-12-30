package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.21 उपज्ञोपक्रमं तदाद्याचिख्यासायाम्: पाणिन्युपज्ञमकालकं व्याकरणम्, नन्दोपक्रमाणि मानानि. */
object UpajnopakramamSutra : TatpurushaNapumsakaSutra("2.4.21", "उपज्ञोपक्रमं तदाद्याचिख्यासायाम्",
    "पहले आरम्भ के कहने में उपज्ञा और उपक्रम-अन्त तत्पुरुष नपुंसक होता है।") {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha in setOf("उपज्ञा", "उपक्रम") && SamasaSemanticRelation.FIRST_ORIGIN in context.semanticRelations
}
