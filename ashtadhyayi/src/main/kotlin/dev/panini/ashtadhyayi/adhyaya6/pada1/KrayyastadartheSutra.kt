package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalMeaning
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.82 क्रय्यस्तदर्थे: क्री before यत् takes अय् when the thing is for that, set out for purchase. Kāśikā:
 * क्रय्यो गौः, क्रय्यः कम्बलः; otherwise क्रेयं नो धान्यं न चास्ति प्रसारितम्.
 */
object KrayyastadartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.82",
    text = "क्रय्यस्तदर्थे",
    hindiExplanation = "क्रय के लिए प्रसारित अर्थ में क्री धातु के एकार को यत् परे होने पर अय् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610082,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = guneBeforeYat(state, setOf("क्री"), DerivationalMeaning.KRAYARTHA)
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(target(context))
        return DerivationChange(context.ayAdesha(dhatu, sutra), "6.1.82: अय् for the ए of क्री before यत्, set out for purchase.")
    }
}
