package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.90 अर्मे चावर्णं द्व्यच्त्र्यच्: दत्ता॑र्मम्, कुक्कु॑टार्मम्; but बृ॒ह॒द॒र्मम् (Kāśikā).
 */
object ArmeCavarnamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.90",
    text = "अर्मे चावर्णं द्व्यच्त्र्यच्",
    hindiExplanation = "अर्म से पहले अवर्णान्त दो या तीन स्वर वाला पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620090,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "अर्म" && s.firstVowels in 2..3 && s.first.toVarnas().last() in setOf(Svara.A, Svara.AA) && s.first !in setOf("महा", "नव")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.90: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
