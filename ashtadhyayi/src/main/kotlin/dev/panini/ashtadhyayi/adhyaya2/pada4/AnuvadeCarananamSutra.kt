package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.3 अनुवादे चरणानाम्: उदगात् कठकालापम्; told for the first time, कठकालापाः. */
object AnuvadeCarananamSutra : DvandvaEkavadSutra("2.4.3", "अनुवादे चरणानाम्",
    "पहले से ज्ञात बात के कहने में वेदशाखाओं का द्वन्द्व एकवत् होता है।") {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.CARANA_RESTATED in context.semanticRelations
}
