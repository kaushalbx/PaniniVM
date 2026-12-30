package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.5 अध्ययनतोऽविप्रकृष्टाख्यानाम्: पदकक्रमकम्. */
object AdhyayanatoViprakrshtakhyanamSutra : DvandvaEkavadSutra("2.4.5", "अध्ययनतोऽविप्रकृष्टाख्यानाम्",
    "पढ़ने में जो पास-पास हैं उनका द्वन्द्व एकवत् होता है।") {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.NEAR_IN_STUDY in context.semanticRelations
}
