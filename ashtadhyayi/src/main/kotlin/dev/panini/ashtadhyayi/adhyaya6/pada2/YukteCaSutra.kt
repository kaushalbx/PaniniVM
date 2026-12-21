package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.66 युक्ते च: गोब॑ल्लवः, अश्व॑बल्लवः (Kāśikā). The sense is the speaker's to state.
 */
object YukteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.66",
    text = "युक्ते च",
    hindiExplanation = "किसी काम में लगे हुए का नाम हो तो पूर्वपद का आदि उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620066,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.YUKTA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.66: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
