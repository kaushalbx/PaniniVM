package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.PRAKASHANA

/** 1.3.23 प्रकाशनस्थेयाख्ययोश्च: तिष्ठते कन्या छात्रेभ्यः, त्वयि तिष्ठते. */
object PrakashanastheyakhyayoshcaSutra : PadaSutra("1.3.23", "प्रकाशनस्थेयाख्ययोश्च",
    "अपना अभिप्राय प्रकट करने में और निर्णायक के कथन में स्था से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1077", "01.9901") && c.says(PRAKASHANA) }
}
