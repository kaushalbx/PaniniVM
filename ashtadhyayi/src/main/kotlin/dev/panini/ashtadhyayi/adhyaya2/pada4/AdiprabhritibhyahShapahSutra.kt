package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.adhyaya3.pada1.hasSanadyantaDhatu
import dev.panini.core.DhatuGana
import dev.panini.core.LopaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 2.4.72: अदिप्रभृतिभ्यः शपः. The शप् vikaraṇa receives LUK after Adādi roots. */
object AdiprabhritibhyahShapahSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.72",
    text = "अदिप्रभृतिभ्यः शपः",
    hindiExplanation = "अदादिगण के धातुओं से परे शप् प्रत्यय का लुक् होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240072,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.97", "6.1.101"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        return "2.4.73" !in context.appliedSutras && "2.4.76" !in context.appliedSutras && dhatu.gana == DhatuGana.ADADI && context.terms.any { it.upadesha == "शप्" } && !context.hasSanadyantaDhatu()
    }

    override fun apply(context: DerivationState) = elide(context, context.terms.first { it.upadesha == "शप्" }, sutra)

    /** शप् goes by लुक्, as [by] teaches: this sūtra or, in the Veda, 2.4.73. */
    internal fun elide(context: DerivationState, shap: dev.panini.derivation.DerivationTerm, by: String) = DerivationChange(
        context.replaceTerm(shap.id, shap.copy(deletionType = LopaType.LUK)).removeTerm(shap.id, by), "$by applies लुक् to शप्.")
}
