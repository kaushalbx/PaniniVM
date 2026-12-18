package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 1.1.19 ईदूतौ च सप्तम्यर्थे: a word ending in ई or ऊ that stands in the sense of the locative is pragṛhya. Such a
 * form arises where the locative ending is dropped (7.1.39 सुपां सुलुक्…, a Vedic rule). Kāśikā: सोमो गौरी अधि
 * श्रितः (गौरी for गौर्याम्), मामकी तनू इति. The locative sense is read from the pada's supplied rūpa: no regular
 * locative ends in ई or ऊ, so such a form can only be the one this sūtra names.
 */
object IdutauCaSaptamyartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.19",
    text = "ईदूतौ च सप्तम्यर्थे",
    hindiExplanation = "सप्तमी के अर्थ में वर्तमान ईकारान्त और ऊकारान्त शब्द प्रगृह्य होते हैं।",
    type = SutraType.SAMJNA,
    chapter = 1,
    pada = 1,
    optional = false,
    kramaValue = 110019,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = context.terms.filter { term ->
        term.formedPadaRupa?.vibhakti == Vibhakti.SAPTAMI &&
            term.varnas.lastOrNull() in setOf(Svara.II, Svara.UU) &&
            context.samjnas.none { it.targetId == term.id && it.samjna == Samjna.PRAGRHYA }
    }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.19 designates an ई/ऊ-final word in the locative sense as pragṛhya.")
}
