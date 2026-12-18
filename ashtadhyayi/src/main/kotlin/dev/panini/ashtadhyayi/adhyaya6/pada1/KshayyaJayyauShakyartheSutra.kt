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
 * 6.1.81 क्षय्यजय्यौ शक्यार्थे (अयादेश from 6.1.78 एचोऽयवायावः, यि प्रत्यये from 6.1.79): क्षि and जि before यत्
 * meaning "able to be" take अय्. Kāśikā: क्षेतुं शक्यं क्षय्यम्, जेतुं शक्यं जय्यम्; otherwise क्षेयं पापम्, जेयो वृषलः.
 */
object KshayyaJayyauShakyartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.81",
    text = "क्षय्यजय्यौ शक्यार्थे",
    hindiExplanation = "शक्य अर्थ में क्षि और जि धातु के एकार को यत् परे होने पर अय् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610081,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = guneBeforeYat(state, setOf("क्षि", "जि"), DerivationalMeaning.SHAKYA)
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(target(context))
        return DerivationChange(context.ayAdesha(dhatu, sutra), "6.1.81: अय् for the ए of ${dhatu.upadesha} before यत् in the śakya sense.")
    }
}
