package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya3.pada1.hasSanadyantaDhatu
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.73 बहुलं छन्दसि: in the Veda the लुक् of शप् is free: हनति and शयते of अदादि roots, and त्राध्वम् of another. */
object BahulamChandasiShapoLukSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.73", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में शप् का बहुल करके लुक् होता है।",
    type = SutraType.VIBHASHA, chapter = 2, pada = 4, optional = true, kramaValue = 240073,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.105", "2.4.72", "2.4.75", "7.3.77", "6.1.77", "6.1.78", "6.1.97", "6.1.101", "7.3.84", "7.3.86"),
), DerivationSutra {
    private fun shap(context: DerivationState) = context.terms.firstOrNull { it.upadesha == "शप्" }?.takeIf {
        sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && !context.says(DerivationalEnvironment.ASHIR_ANG) &&
            // Where another vikaraṇa stands for शप् (3.1.69–3.1.81) there is none to go.
            context.terms.last { it.kind == TermKind.DHATU }.sourceDhatuId in shown && context.appliedSutras.none { it in setOf("6.1.87", "6.4.105", "7.3.77", "7.3.78") } && !context.hasSanadyantaDhatu() }

    /** बहुलम्, as the Veda shows it: हनति, शयते; त्राध्वम्, यन्धि, पूर्धि, अघस्ताम्. */
    private val shown = setOf("02.0002", "02.0026", "01.1120", "01.1139", "03.0004", "01.0812")

    override fun matches(context: DerivationState) = shap(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first { it.applied }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val shap = requireNotNull(shap(state))
        val own = state.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }.gana == DhatuGana.ADADI
        val elided = AdiprabhritibhyahShapahSutra.elide(state, shap, number)
        val kept = DerivationChange(if (own) state.retaining(sutra) else state, "$number: शप् stays.", applied = own)
        return if (own) listOf(elided, kept) else listOf(kept, elided)
    }
}
