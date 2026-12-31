package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 6.3.57: लोहितोदः, नीलोदः, क्षीरोदः. */
object UttarapadasyodakasyodahSamjnayamVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:6.3.57:uttarapadasya-udah", text = "संज्ञायामुत्तरपदस्य उदकशब्दस्य उदादेशो भवतीति वक्तव्यम्",
    hindiExplanation = "संज्ञा में उत्तरपद उदक को उद आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630057,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.uttaraPada.upadesha == "उदक" && SamasaSemanticRelation.PROPER_NAME in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(2))
}
