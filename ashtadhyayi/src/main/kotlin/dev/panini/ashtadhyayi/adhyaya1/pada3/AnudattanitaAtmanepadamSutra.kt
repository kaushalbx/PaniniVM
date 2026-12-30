package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.12 अनुदात्तङित आत्मनेपदम्: आस्ते, वस्ते; सूते, शेते. The entry of the Dhātupāṭha records the mark as its pada. */
object AnudattanitaAtmanepadamSutra : GeneralPadaSutra("1.3.12", "अनुदात्तङित आत्मनेपदम्",
    "अनुदात्तेत् और ङित् धातुओं से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.marked == PadaType.ATMANEPADA && "णिच्" !in c.sanadi || c.sanadi.lastOrNull() in setOf("यङ्", "क्यङ्") }
}
