package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.4.20 अन्तः — the न of अन् after an upasarga is ण even at the end of the pada (8.4.37 notwithstanding): हे प्राण्. */
object AntahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.20",
    text = "अन्तः",
    hindiExplanation = "उपसर्गस्थ निमित्त से परे अन् धातु के पदान्त न् को भी ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840020,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) =
        AnitehSutra.rootNasal(state)?.takeIf { AnitehSutra.isPadaFinal(state, it) }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.NNA), sutra),
            "8.4.20: the pada-final न of अन् becomes ण after the upasarga.")
    }
}
