package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.99 अम् सम्बुद्धौ: before the vocative singular चतुर् and अनडुह् take अम्, not the आम् of 7.1.98. Kāśikā: हे प्रियचत्वः, हे प्रियानड्वन्.
 */
object AmSambuddhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.99",
    text = "अम् सम्बुद्धौ",
    hindiExplanation = "सम्बुद्धि परे होने पर चतुर् और अनडुह् को अम् आगम होता है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710099,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.1.98"),
), DerivationSutra {
    override fun matches(context: DerivationState) = CaturanuduhorAmSutra.matches(context) && context.samjnas.any { it.targetId == context.terms.last().id && it.samjna == Samjna.SAMBUDDHI } &&
        context.allEffectiveTerms.none { it.createdBySutra == sutra }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.lastIndex - 1]
        return DerivationChange(context.addTerm(DerivationTerm("am-augment:${stem.id}", "अम्", TermKind.AGAMA, upadesha = "अम्", createdBySutra = sutra,
            augmentTargetId = stem.id, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "7.1.99 puts अम् into ${stem.surface} before the vocative singular.")
    }
}
