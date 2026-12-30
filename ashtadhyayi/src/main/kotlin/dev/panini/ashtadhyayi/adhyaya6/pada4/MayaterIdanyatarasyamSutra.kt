package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.70 मयतेरिदन्यतरस्याम्: अपमित्य, अपमाय. */
object MayaterIdanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.70", text = "मयतेरिदन्यतरस्याम्",
    hindiExplanation = "ल्यप् परे मेङ् को विकल्प से इ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640070,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.sourceDhatuId == "01.1116" && root.varnas.last() == Svara.AA && affix.matchesAffix(KrtAffix.LYAP) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.I), sutra) }, "6.4.70 puts इ for the आ of मा (मेङ्) before ल्यप्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.70 declined.", applied = false))
}
