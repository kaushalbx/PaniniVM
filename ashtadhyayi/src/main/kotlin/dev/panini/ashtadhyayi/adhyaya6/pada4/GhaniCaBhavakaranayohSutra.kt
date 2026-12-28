package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.27 घञि च भावकरणयोः: रञ्ज् drops its nasal before a घञ् that says the act or its means: राग; but रङ्ग, the place. The vārttika adds घिनुण्: रागिन्.
 */
object GhaniCaBhavakaranayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.27",
    text = "घञि च भावकरणयोः",
    hindiExplanation = "भाव और करण के घञ् परे रञ्ज् के न् का लोप होता है: राग। घिनुण् में भी (वा॰): रागिन्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640027,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val root = context.terms.getOrNull(index)?.takeIf { it.varnas.size == 4 && it.varnas.first() == Vyanjana.RA && it.varnas.last() in setOf(Vyanjana.JA, Vyanjana.GA) && it.varnas[2] in setOf(Vyanjana.NA, Vyanjana.NYA, Vyanjana.NGA) } ?: return null
        val affix = context.terms.getOrNull(index + 1) ?: return null
        val said = context.effectiveContext.requestedMeaning
        return root.takeIf { affix.id == "krt" && affix.upadesha == "घिनुँण्" || affix.upadesha == "घञ्" && said in setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARANA_ARTHA) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.deleteTermVarnas(requireNotNull(root(context)).id, 2, 1, sutra), "6.4.27 drops the nasal of रञ्ज्.")
}
