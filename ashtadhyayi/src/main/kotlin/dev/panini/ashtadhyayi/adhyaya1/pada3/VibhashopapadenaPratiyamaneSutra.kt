package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.derivation.DerivationalEnvironment.UPAPADA_PHALA

/** 1.3.77 विभाषोपपदेन प्रतीयमाने: स्वं यज्ञं यजति, स्वं यज्ञं यजते; स्वं कटं करोति, स्वं कटं कुरुते. */
object VibhashopapadenaPratiyamaneSutra : PadaSutra("1.3.77", "विभाषोपपदेन प्रतीयमाने",
    "उपपद से कर्त्रभिप्राय क्रियाफल प्रतीत हो तो आत्मनेपद विकल्प से होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.says(UPAPADA_PHALA) && (c.marked == PadaType.UBHAYAPADA || c.sanadi == listOf("णिच्") || c.isRoot("09.0043") && c.upasargas.isEmpty() || c.isRoot("01.1164") && c.upasargas.lastOrNull() == Upasarga.APA || c.isRoot("01.1031") && c.upasargas.lastOrNull() in setOf(Upasarga.SAM, Upasarga.UD, Upasarga.ANG)) }
}
