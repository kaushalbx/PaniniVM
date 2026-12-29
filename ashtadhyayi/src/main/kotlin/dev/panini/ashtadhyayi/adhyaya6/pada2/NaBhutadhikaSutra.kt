package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.91 न भूताधिकसंजीवमद्राश्मकज्जलम्: भू॒ता॒र्मम्, अ॒श्मा॒र्मम् (Kāśikā).
 */
object NaBhutadhikaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.91",
    text = "न भूताधिकसंजीवमद्राश्मकज्जलम्",
    hindiExplanation = "अर्म से पहले भूत, अधिक, संजीव, मद्र, अश्मन् और कज्जल आद्युदात्त नहीं होते।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620091,
    role = SutraRole.Nishedha,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "अर्म" && s.first in setOf("भूत", "अधिक", "संजीव", "मद्र", "अश्मन्", "मद्राश्मन्", "कज्जल")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, "6.1.223"), "6.2.91: the accent of 6.2.90 is barred (${s.first} + ${s.second}).")
    }
}
