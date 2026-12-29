package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.28 पूगेष्वन्यतरस्याम्: कुमा॑रचातकाः, else कु॒मा॒रचा॑तकाः by 6.2.26 (Kāśikā).
 */
object PugeshvanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.28",
    text = "पूगेष्वन्यतरस्याम्",
    hindiExplanation = "पूगवाची पद से पहले कुमार का आदि विकल्प से उदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620028,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first == "कुमार" && SamasaSense.PUGA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.28: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.28 is optional.", applied = false))
}
