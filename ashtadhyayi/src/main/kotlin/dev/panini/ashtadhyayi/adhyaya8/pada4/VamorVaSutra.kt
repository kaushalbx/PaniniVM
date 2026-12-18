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

/** 8.4.23 वमोर्वा — before व् or म् it is optional: प्रहण्वः/प्रहन्वः, प्रहण्मः/प्रहन्मः. */
object VamorVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.23",
    text = "वमोर्वा",
    hindiExplanation = "व् या म् परे होने पर हन् के न् को विकल्प से ण् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840023,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = hanNasal(state)?.takeIf { it.beforeVam && !it.afterAntar }
    override val appliesByDefault = false
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val t = requireNotNull(target(state))
        return listOf(DerivationChange(state.replaceTermVarna(t.termId, t.index, listOf(Vyanjana.NNA), sutra),
            "8.4.23: the न of हन् before व्/म् optionally becomes ण."),
            DerivationChange(state, "8.4.23 declined.", applied = false))
    }
}
