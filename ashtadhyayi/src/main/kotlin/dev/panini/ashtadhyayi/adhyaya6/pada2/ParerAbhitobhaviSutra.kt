package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.182 परेरभितोभाविमण्डलम्: प॒रि॒कू॒लम्, प॒रि॒म॒ण्ड॒लम् (Kāśikā).
 */
object ParerAbhitobhaviSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.182",
    text = "परेरभितोभाविमण्डलम्",
    hindiExplanation = "परि से परे दोनों ओर होने वाली वस्तु का नाम और मण्डल अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620182,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.first == "परि" && (SamasaSense.ABHITOBHAVIN in s.senses || s.second == "मण्डल")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.182: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
