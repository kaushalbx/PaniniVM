package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.50 क्यस्य विभाषा: समिध्यिता, समिधिता; दृषद्यिता, दृषदिता. Like the य of 6.4.49 it goes whole, its अ with it. */
object KyasyaVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.50", text = "क्यस्य विभाषा",
    hindiExplanation = "हल् से पर क्य के य् का आर्धधातुक परे विकल्प से लोप होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640050,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.48"),
), DerivationSutra {
    override val appliesByDefault = false

    /** A root made with क्यच् or क्यङ्, before an ārdhadhātuka, where 6.4.48 would take its अ alone. */
    private fun root(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.DHATU }?.takeIf { AtoLopahSutra.matches(context) &&
        context.appliedSutras.any { made -> made in setOf("3.1.8", "3.1.10", "3.1.11") } && it.varnas.takeLast(2) == listOf(Vyanjana.YA, Svara.A) && it.varnas.getOrNull(it.varnas.size - 3) is Vyanjana }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.deleteTermVarnas(it.id, it.varnas.size - 2, 2, sutra) }, "6.4.50 drops क्य after a consonant.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.50 declined.", applied = false))
}
