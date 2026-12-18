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

/** 8.4.22 हन्तेरत्पूर्वस्य — after an upasarga's र्/ष्, the न of हन् preceded by अ becomes ण: प्रहण्यते, प्रहणनम्; not प्रघ्नन्ति. */
object HanterAtpurvasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.22",
    text = "हन्तेरत्पूर्वस्य",
    hindiExplanation = "उपसर्गस्थ निमित्त से परे अकारपूर्वक हन् के न् को ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840022,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = hanNasal(state)?.takeIf { !it.beforeVam && !it.afterAntar }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val t = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(t.termId, t.index, listOf(Vyanjana.NNA), sutra),
            "8.4.22: the न of हन् after अ becomes ण.")
    }
}
