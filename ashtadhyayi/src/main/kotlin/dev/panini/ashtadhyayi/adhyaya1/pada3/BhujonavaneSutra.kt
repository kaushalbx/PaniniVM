package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.AVANA
import dev.panini.derivation.DerivationalEnvironment.BHOJANA

/** 1.3.66 भुजोऽनवने: भुङ्क्ते, eats; भुनक्त्येनमग्निः, protects. */
object BhujonavaneSutra : PadaSutra("1.3.66", "भुजोऽनवने",
    "पालन से भिन्न अर्थ में भुज् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = answer(context) == true

    /** Without a word on it, भुज् may mean either. */
    override fun answer(context: PadaRuleContext): Boolean? = when {
        !context.isRoot("07.0017") || context.says(AVANA) -> false
        context.says(BHOJANA) -> true
        else -> null
    }
}
