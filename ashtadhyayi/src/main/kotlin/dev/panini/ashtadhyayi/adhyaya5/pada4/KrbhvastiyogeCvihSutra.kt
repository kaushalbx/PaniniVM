package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.4.50 कृभ्वस्तियोगे संपद्यकर्तरि च्विः: च्वि after what a thing comes to be and was not (अभूततद्भावे), beside कृ, भू or अस्:
 * शुक्लीकरोति. Every sound of the affix is dropped, so only its effect on the stem shows (7.4.32, 7.4.26).
 */
object KrbhvastiyogeCvihSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.50",
    text = "कृभ्वस्तियोगे संपद्यकर्तरि च्विः",
    hindiExplanation = "अभूततद्भाव में, कृ-भू-अस् के योग में च्वि प्रत्यय होता है, जैसे शुक्लीकरोति।",
    type = SutraType.UTSARGA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540050,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.samjnas.any { it.samjna == Samjna.CVI } && context.terms.any { it.kind == TermKind.PRATIPADIKA } &&
            context.allEffectiveTerms.none { it.upadesha == "च्वि" }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.copy(terms = context.terms + DerivationTerm("taddhita_cvi", "", TermKind.PRATYAYA, upadesha = "च्वि",
            createdBySutra = sutra)),
        "$sutra adds च्वि, all of whose sounds are dropped.")
}
