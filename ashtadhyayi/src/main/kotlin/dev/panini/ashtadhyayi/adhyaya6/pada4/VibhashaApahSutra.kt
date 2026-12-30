package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.57 विभाषाऽऽपः: प्रापय्य गतः, प्राप्य गतः. */
object VibhashaApahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.57", text = "विभाषाऽऽपः",
    hindiExplanation = "ल्यप् परे आप् के बाद के णि को विकल्प से अय् होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640057,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.51"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState): DerivationTerm? {
        val at = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        return context.terms.getOrNull(at)?.takeIf { context.terms.getOrNull(at + 1)?.matchesAffix(KrtAffix.LYAP) == true && context.terms.getOrNull(at - 1)?.sourceDhatuId in setOf("05.0016", "10.0376") }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && "6.4.51" !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(site(context)).id, 0, listOf(Svara.A, Vyanjana.YA), sutra), "6.4.57 puts अय् for the णि after आप् before ल्यप्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.57 declined.", applied = false))
}
