package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.34 बहुलं छन्दसि: in the Veda ह्वे has samprasāraṇa freely: हुवे, ह्वये. */
object BahulamChandasiHvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.34", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में ह्वे को बहुल करके सम्प्रसारण होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610034,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.45", "6.1.8"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("01.1163")?.takeIf { it.varnas.lastOrNull() == Svara.E && context.effectiveContext.requestedSanadi.isEmpty() && context.effectiveContext.rupa.lakara != null }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceRootWithForm(requireNotNull(root(context)), "हु", ItStatus.ANIT, sutra), "6.1.34 gives ह्वे samprasāraṇa (with 6.1.108) in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.34 declined.", applied = false))
}
