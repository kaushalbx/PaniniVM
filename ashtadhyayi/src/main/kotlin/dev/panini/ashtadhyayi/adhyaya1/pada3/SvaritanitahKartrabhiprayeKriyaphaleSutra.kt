package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.PARARTHA

/** 1.3.72 स्वरितञितः कर्त्रभिप्राये क्रियाफले: यजते, पचते, कुरुते; यजन्ति याजकाः. */
object SvaritanitahKartrabhiprayeKriyaphaleSutra : GeneralPadaSutra("1.3.72", "स्वरितञितः कर्त्रभिप्राये क्रियाफले",
    "स्वरितेत् और ञित् धातुओं से, क्रिया का फल कर्ता को मिले तो, आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.marked == PadaType.UBHAYAPADA && "णिच्" !in c.sanadi && !c.says(PARARTHA) }
}
