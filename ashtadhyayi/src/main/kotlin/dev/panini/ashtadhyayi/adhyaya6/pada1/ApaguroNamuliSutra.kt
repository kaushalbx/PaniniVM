package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya7.pada4.nearestUpasarga
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.53 अपगुरो णमुलि: the एच् of गुर् after अप may be आ before णमुल्: अपगारम्, अपगोरम्. */
object ApaguroNamuliSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.53", text = "अपगुरो णमुलि",
    hindiExplanation = "अप से परे गुर् के एच् को णमुल् में विकल्प से आ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610053,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.sourceDhatuId == "06.0131" && root.varnas.getOrNull(1) == Svara.O && affix.matchesAffix(KrtAffix.NAMUL) }?.first
        ?.takeIf { nearestUpasarga(context) == "अप" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.replaceTermVarna(it.id, 1, listOf(Svara.AA), sutra) }, "6.1.53 puts आ for the ओ of गुर्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.53 declined.", applied = false))
}
