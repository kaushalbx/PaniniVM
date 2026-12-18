package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.133 वा संज्ञायाम्: in a name the अनङ् of धनुस् is optional; this is the branch without it. शतधनुः / शतधन्वा. */
object VaSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.133",
    text = "वा संज्ञायाम्",
    hindiExplanation = "संज्ञा में धनुस् को अनङ् आदेश विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540133,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha in setOf("ऊधस्", "धनुस्") &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithSuffix(context, emptyList())
}
