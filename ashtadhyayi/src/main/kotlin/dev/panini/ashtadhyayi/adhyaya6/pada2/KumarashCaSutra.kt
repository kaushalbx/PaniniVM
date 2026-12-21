package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.26 कुमारश्च: कु॒मा॒रश्र॑मणा, कु॒मा॒रता॑पसी (Kāśikā).
 */
object KumarashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.26",
    text = "कुमारश्च",
    hindiExplanation = "कर्मधारय में कुमार पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620026,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first == "कुमार"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.26: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
