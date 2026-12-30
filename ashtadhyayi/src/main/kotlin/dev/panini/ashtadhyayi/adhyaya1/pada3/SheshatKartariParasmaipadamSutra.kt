package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.KARTR_ABHIPRAYA

/** 1.3.78 शेषात् कर्तरि परस्मैपदम्: याति, प्रविशति: wherever nothing before has given the ātmanepada. */
object SheshatKartariParasmaipadamSutra : GeneralPadaSutra("1.3.78", "शेषात् कर्तरि परस्मैपदम्",
    "शेष धातुओं से कर्ता में परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.marked == PadaType.PARASMAIPADA && "णिच्" !in c.sanadi || (c.marked == PadaType.UBHAYAPADA || "णिच्" in c.sanadi) && !c.says(KARTR_ABHIPRAYA) }
}
