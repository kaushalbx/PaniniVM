package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Linga

/** 2.4.7 विशिष्टलिङ्गो नदी देशोऽग्रामाः: गङ्गाशोणम्, कुरुकुरुक्षेत्रम्; of one gender गङ्गायमुने. */
object VishishtalingoNadiSutra : DvandvaEkavadSutra("2.4.7", "विशिष्टलिङ्गो नदी देशोऽग्रामाः",
    "भिन्न लिङ्ग वाली नदियों और ग्राम से भिन्न देशों का द्वन्द्व एकवत् होता है।") {
    override fun applies(context: SamasaRuleContext) = (SamasaSemanticRelation.RIVERS in context.semanticRelations || SamasaSemanticRelation.COUNTRIES in context.semanticRelations) && context.padas.map { it.linga ?: Linga.PUMS }.distinct().size > 1
}
