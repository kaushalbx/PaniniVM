package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.100 अरिष्टगौडपूर्वे च: अ॒रि॒ष्टपु॑रम्, गौ॒डपु॑रम् (Kāśikā).
 */
object ArishtagaudapurveCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.100",
    text = "अरिष्टगौडपूर्वे च",
    hindiExplanation = "अरिष्ट या गौड से आरंभ होने वाले पूर्वपद का अन्त, पुर से पहले, उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620100,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पुर" && (s.first.startsWith("अरिष्ट") || s.first.startsWith("गौड"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.100: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
