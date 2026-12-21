package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.130 अकर्मधारये राज्यम्: ब्रा॒ह्म॒ण॒राज्य॑म्; but प॒र॒म॒रा॒ज्यम् (Kāśikā).
 */
object AkarmadharayeRajyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.130",
    text = "अकर्मधारये राज्यम्",
    hindiExplanation = "कर्मधारय को छोड़ तत्पुरुष में राज्य आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620130,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && !s.karmadharaya && s.second == "राज्य"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.130: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
