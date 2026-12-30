package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.KARTR_ABHIPRAYA
import dev.panini.derivation.DerivationalEnvironment.PARARTHA

/** 1.3.76 अनुपसर्गाज्ज्ञः: गां जानीते, his own cow. */
object AnupasargajjnahSutra : PadaSutra("1.3.76", "अनुपसर्गाज्ज्ञः",
    "कर्त्रभिप्राय क्रियाफल में उपसर्गरहित ज्ञा से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = answer(context) == true

    /** Without a word on whose the fruit is, both are open. */
    override fun answer(context: PadaRuleContext): Boolean? = when {
        !context.isRoot("09.0043") || context.upasargas.isNotEmpty() || context.says(PARARTHA) -> false
        context.says(KARTR_ABHIPRAYA) -> true
        else -> null
    }
}
