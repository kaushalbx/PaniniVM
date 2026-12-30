package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.12 विभाषा वृक्षमृगतृणधान्यव्यञ्जनपशुशकुन्यश्ववडवपूर्वापराधरोत्तराणाम्: प्लक्षन्यग्रोधम् or प्लक्षन्यग्रोधाः; two trees are only प्लक्षन्यग्रोधौ, by the vārttika on it. */
object VibhashaVrkshamrgaSutra : DvandvaEkavadSutra("2.4.12", "विभाषा वृक्षमृगतृणधान्यव्यञ्जनपशुशकुन्यश्ववडवपूर्वापराधरोत्तराणाम्",
    "वृक्ष, मृग, तृण, धान्य, व्यञ्जन, पशु, शकुनि आदि का द्वन्द्व विकल्प से एकवत् होता है।", vibhasha = true) {
    private val ofMany = setOf(SamasaSemanticRelation.TREES, SamasaSemanticRelation.DEER, SamasaSemanticRelation.GRASSES, SamasaSemanticRelation.GRAINS, SamasaSemanticRelation.BIRDS)
    private val ofAny = setOf(SamasaSemanticRelation.CONDIMENTS, SamasaSemanticRelation.CATTLE)
    private val pairs = setOf("अश्व वडवा", "पूर्व अपर", "अधर उत्तर")

    override fun applies(context: SamasaRuleContext) = context.semanticRelations.any { it in ofAny || it in ofMany && SamasaSemanticRelation.MANY_OF_EACH in context.semanticRelations } || context.padas.joinToString(" ") { it.upadesha } in pairs
}
