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

/**
 * 5.4.84 द्विस्तावा त्रिस्तावा वेदिः: द्विस्तावा and त्रिस्तावा are given ready-made for an altar of that relative
 * size. द्विस्तावा वेदिः.
 */
object DvistavaTristavaVedihSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.84",
    text = "द्विस्तावा त्रिस्तावा वेदिः",
    hindiExplanation = "वेदि के अर्थ में द्विस्तावा और त्रिस्तावा निपातित हैं।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540084,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVIGU,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size == 2 &&
        context.purvaPada.upadesha in setOf("द्वि", "त्रि") &&
        context.uttaraPada.upadesha == "स्ताव" &&
        SamasaSemanticRelation.ALTAR_RELATIVE_DIMENSION in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas)
}
