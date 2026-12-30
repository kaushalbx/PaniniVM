package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.SAMMANANA

/** 1.3.36 सम्माननोत्सञ्जनाचार्यकरणज्ञानभृतिविगणनव्ययेषु नियः: माणवकमुपनयते, मद्राः करं विनयन्ते. */
object SammananotsanjanacaryakaranajnanabhrtivigananavyayeshuNiyahSutra : PadaSutra("1.3.36", "सम्माननोत्सञ्जनाचार्यकरणज्ञानभृतिविगणनव्ययेषु नियः",
    "सम्मानन, उत्सञ्जन, आचार्यकरण, ज्ञान, भृति, विगणन और व्यय में नी से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1049", "01.9902") && c.says(SAMMANANA) }
}
