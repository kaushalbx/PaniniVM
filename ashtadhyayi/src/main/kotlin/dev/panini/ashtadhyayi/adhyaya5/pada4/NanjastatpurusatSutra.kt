package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.71 नञस्तत्पुरुषात्: after नञ् in a tatpuruṣa the samāsānta affixes that follow are denied. अराजा. */
object NanjastatpurusatSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.71",
    text = "नञस्तत्पुरुषात्",
    hindiExplanation = "नञ्-तत्पुरुष से उत्तरवर्ती समासान्त प्रत्ययों का निषेध होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540071,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.NAN_TATPURUSA,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.NAN_TATPURUSA

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.NotApplicable
}
