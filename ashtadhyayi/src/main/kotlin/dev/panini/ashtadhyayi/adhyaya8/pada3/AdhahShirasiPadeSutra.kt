package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.3.47 अधःशिरसी पदे — in a compound, the visarga of अधस् and शिरस् becomes स् before पद: अधस्पदम्, शिरस्पदम्. */
object AdhahShirasiPadeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.47",
    text = "अधःशिरसी पदे",
    hindiExplanation = "समास में अधस् और शिरस् के विसर्ग को पद परे सकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830047,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.34", "8.3.37"),
), DerivationSutra {
    private val words = setOf("अधः".toVarnas(), "शिरः".toVarnas())
    private fun target(state: DerivationState): DerivationTerm? {
        if (!state.isPurvapadaBoundary()) return null
        val left = state.ownSVisargaBeforeKupu()?.takeIf { it.varnas in words } ?: return null
        return left.takeIf { state.followingTerm(left)?.upadesha == "पद" }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.replaceVisarga(left, Vyanjana.SA, sutra),
            "8.3.47 replaces the visarga of ${left.surface} with स् before पद.")
    }
}
