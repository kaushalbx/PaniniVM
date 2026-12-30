package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext

/** 1.3.63 आम्प्रत्ययवत्कृञोऽनुप्रयोगस्य: ईक्षाञ्चक्रे, but ईक्षामास and ईक्षाम्बभूव: of the three only कृ follows the root that took आम्. */
object AmpratyayavatkrnonuprayogasyaSutra : PadaSutra("1.3.63", "आम्प्रत्ययवत्कृञोऽनुप्रयोगस्य",
    "आम्-प्रत्ययान्त के बाद प्रयुक्त कृ का पद आम् की प्रकृति के समान होता है।", emptySet(), action = dev.panini.sutra.SutraAction.ATIDESHA) {
    override fun matches(context: PadaRuleContext): Boolean = context.isRoot("08.0010") && context.amPada != null

    override fun apply(context: PadaRuleContext) = dev.panini.analysis.PadaRuleResult(setOfNotNull(context.amPada))
}
