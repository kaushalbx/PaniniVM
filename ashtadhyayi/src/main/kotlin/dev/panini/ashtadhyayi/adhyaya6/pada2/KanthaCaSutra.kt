package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.124 कन्था च: सौ॒श॒मि॒कन्थ॑म् (Kāśikā).
 */
object KanthaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.124",
    text = "कन्था च",
    hindiExplanation = "नपुंसक तत्पुरुष में कन्था आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620124,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "कन्था" && SamasaSense.NAPUMSAKA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.124: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
