package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.25 श्रज्यावमकन्पापवत्सु भावे कर्मधारये: गम॑नश्रेष्ठम्, वच॑नज्यायः, गम॑नपापीयः (Kāśikā).
 */
object ShrajyavamakanSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.25",
    text = "श्रज्यावमकन्पापवत्सु भावे कर्मधारये",
    hindiExplanation = "कर्मधारय में श्रेष्ठ, ज्येष्ठ, अवम, कनिष्ठ, पापिष्ठ आदि से पहले भाववाची पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620025,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && SamasaSense.BHAVA in s.senses && s.second in setOf("श्रेष्ठ", "श्रेयस्", "ज्येष्ठ", "ज्यायस्", "अवम", "कनिष्ठ", "कनीयस्", "पापिष्ठ", "पापीयस्")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.25: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
