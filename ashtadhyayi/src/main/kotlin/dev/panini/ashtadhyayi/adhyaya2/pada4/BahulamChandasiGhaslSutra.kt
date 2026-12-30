package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.39 बहुलं छन्दसि: in the Veda अद् gives घस् freely, where no other sūtra gives it and not always where one does: घस्ताम्. */
object BahulamChandasiGhaslSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.39", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में अद् को बहुल करके घस्लृ आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 2, pada = 4, optional = true, kramaValue = 240039,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("3.1.68", "6.4.72"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0001", "02.9901")?.takeIf {
        sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LANG }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceRootWith(requireNotNull(root(context)), "01.0812", sutra), "2.4.39 replaces अद् with घस्.")

    override fun applyAll(state: DerivationState) = listOf(DerivationChange(state, "2.4.39 declined: अद् stays.", applied = false), apply(state))
}
