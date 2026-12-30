package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.32 विभाषा जसि: before जस् a dvandva may be one: कतरकतमे, कतरकतमाः. */
object VibhashaJasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.32", text = "विभाषा जसि",
    hindiExplanation = "जस् परे द्वन्द्व में विकल्प से।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110032,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeJas()?.takeIf { context.effectiveContext.samasaType == SamasaType.DVANDVA && it.endsInSarvadi() }?.takeIf { !context.hasSamjna(it, Samjna.SARVANAMA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(requireNotNull(site(context)).id, Samjna.SARVANAMA))), "1.1.32 names the stem a sarvanāma.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.1.32 declined.", applied = false))
}
