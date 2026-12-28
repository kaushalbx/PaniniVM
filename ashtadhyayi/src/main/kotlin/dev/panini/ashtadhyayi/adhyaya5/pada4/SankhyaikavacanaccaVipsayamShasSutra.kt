package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sankhya.SankhyaResolver
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 5.4.43: संख्यैकवचनाच्च वीप्सायाम्.
 * शस् after a numeral (or a word in the singular) in the sense of distribution, "so many at a time":
 * द्विशः (two at a time), त्रिशः, पञ्चशः. It is requested only by name ([Samjna.SHAS]), never by a bare taddhita request.
 */
object SankhyaikavacanaccaVipsayamShasSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.43",
    text = "संख्यैकवचनाच्च वीप्सायाम्",
    hindiExplanation = "वीप्सा अर्थ में संख्यावाचक (और एकवचनान्त) से 'शस्' तद्धित प्रत्यय होता है (उदा. द्विशः, त्रिशः)।",
    type = SutraType.UTSARGA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540043,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.PRATYAYA_SELECTION,
), DerivationSutra {

    override fun matches(context: DerivationState): Boolean {
        if (context.samjnas.none { it.samjna == Samjna.SHAS }) return false
        if (context.samjnas.any { it.samjna == Samjna.PURANA || it.samjna == Samjna.DHATU }) return false
        if (context.terms.any { it.kind == TermKind.DHATU || it.upadesha == "शस्" }) return false
        val lastTerm = context.terms.lastOrNull() ?: return false
        // एकवचन: a word that speaks of one measure: कार्षापणशः, माषशः, पादशः (Kāśikā). बहु is for 5.4.42.
        if (lastTerm.upadesha in setOf("कार्षापण", "माष", "पाद")) return true
        if (lastTerm.upadesha == "बहु") return false
        return SankhyaResolver.isSankhya(lastTerm.upadesha, context.samjnas.map { it.samjna }.toSet())
    }

    override fun apply(context: DerivationState): DerivationChange {
        val shasTerm = DerivationTerm(
            id = "taddhita_shas",
            surface = "शस्",
            kind = TermKind.PRATYAYA,
            upadesha = "शस्",
            createdBySutra = sutra,
        )
        return DerivationChange(
            state = context.copy(terms = context.terms + shasTerm),
            explanation = "$text: added the taddhita शस्, so many at a time",
        )
    }
}
