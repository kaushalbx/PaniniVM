package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.40 उष्ट्रः सादिवाम्योः: उष्ट्र॑सादि, उष्ट्र॑वामि (Kāśikā).
 */
object UshtrahSadivamyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.40",
    text = "उष्ट्रः सादिवाम्योः",
    hindiExplanation = "सादि और वामि से पहले उष्ट्र अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620040,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "उष्ट्र" && s.second in setOf("सादि", "वामि")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.40: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
