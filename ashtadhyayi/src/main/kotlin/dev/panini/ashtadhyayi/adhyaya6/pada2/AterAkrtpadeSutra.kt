package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.191 अतेरकृत्पदे: अ॒त्य॒ङ्कु॒शो नागः, अ॒ति॒का॒र॒कः; but अति॑गार्ग्यः, a fine Gārgya (Kāśikā).
 */
object AterAkrtpadeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.191",
    text = "अतेरकृत्पदे",
    hindiExplanation = "अतिक्रान्त अर्थ वाले अति से परे पद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620191,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        (s.bahuvrihi || s.tatpurusha) && s.first == "अति" && (SamasaSense.ATIKRANTA in s.senses || s.second in setOf("पद", "पदा"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.191: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
