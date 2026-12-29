package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.192 नेरनिधाने: नि॒मू॒लम्, नि॒तृ॒णम्; but निद॑ण्डः, with the staff laid away (Kāśikā).
 */
object NerAnidhaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.192",
    text = "नेरनिधाने",
    hindiExplanation = "छिपाने से भिन्न अर्थ में नि से परे उत्तरपद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620192,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        (s.bahuvrihi || s.tatpurusha) && s.first == "नि" && !(SamasaSense.NIDHANA in s.senses) && !(SamasaSense.KTANTA in s.senses) && s.second !in setOf("अन्त")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.192: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
