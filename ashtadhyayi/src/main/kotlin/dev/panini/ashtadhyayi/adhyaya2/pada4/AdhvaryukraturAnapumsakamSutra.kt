package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Linga

/** 2.4.4 अध्वर्युक्रतुरनपुंसकम्: अर्काश्वमेधम्; but राजसूयवाजपेये, which are neuter. */
object AdhvaryukraturAnapumsakamSutra : DvandvaEkavadSutra("2.4.4", "अध्वर्युक्रतुरनपुंसकम्",
    "यजुर्वेद के सोमयागों का, जो नपुंसक न हों, द्वन्द्व एकवत् होता है।") {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.SOMA_RITES in context.semanticRelations && context.padas.none { it.linga == Linga.NAPUMSAKA }
}
