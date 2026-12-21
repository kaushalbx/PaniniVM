package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.83 अन्त्यात् पूर्वं बह्वचः: उ॒प॒सर॑जः, म॒न्दुर॑जः, आ॒म॒लकी॑जः; but द॒ग्ध॒जानि॑ (Kāśikā).
 */
object AntyatPurvamBahvacahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.83",
    text = "अन्त्यात् पूर्वं बह्वचः",
    hindiExplanation = "ज से पहले के, दो से अधिक स्वर वाले पद में अन्तिम से पहला स्वर उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620083,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "ज" && s.firstVowels > 2

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta - 1, sutra), "6.2.83: the first member is accented on its last vowel but one (${s.first} + ${s.second}).")
    }
}
