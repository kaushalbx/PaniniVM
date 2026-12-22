package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.ganapatha.GanaPatha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.1.27: कण्ड्वादिभ्यो यक्. */
object KandvadibhyoYakSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.27",
    text = "कण्ड्वादिभ्यो यक्",
    hindiExplanation = "कण्ड्वादि गण के धातुओं के बाद यक् प्रत्यय होता है, प्रातिपदिकों के बाद नहीं।",
    type = SutraType.UTSARGA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310027,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun eligible(context: DerivationState, term: DerivationTerm): Boolean =
        term.kind == TermKind.DHATU &&
            GanaPatha.isEligibleMember(35, term.upadesha, term.lexicalUses) &&
            context.allEffectiveTerms.none { it.id == "${term.id}-yak" }

    override fun matches(context: DerivationState): Boolean = // सुख and दुःख of the चुरादि gaṇa are other roots: सुखयति.
        context.terms.none { it.gana == dev.panini.core.DhatuGana.CURADI || it.sourceDhatuId?.startsWith("10.") == true } && context.terms.any { eligible(context, it) }

    override fun apply(context: DerivationState): DerivationChange {
        val terms = context.terms.flatMap { term ->
            if (eligible(context, term)) {
                listOf(term, DerivationTerm("${term.id}-yak", "यक्", TermKind.PRATYAYA, upadesha = "यक्", createdBySutra = number, itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA))
            } else listOf(term)
        }
        return DerivationChange(
            state = context.copy(terms = terms),
            explanation = "3.1.27 introduces यक् after eligible कण्ड्वादि terms.",
        )
    }
}
