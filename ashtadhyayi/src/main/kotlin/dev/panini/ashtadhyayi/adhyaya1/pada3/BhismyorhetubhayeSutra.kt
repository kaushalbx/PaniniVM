package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.HETUBHAYA

/** 1.3.68 भीस्म्योर्हेतुभये: मुण्डो भीषयते, जटिलो विस्मापयते. */
object BhismyorhetubhayeSutra : PadaSutra("1.3.68", "भीस्म्योर्हेतुभये",
    "प्रयोजक से भय या विस्मय हो तो ण्यन्त भी और स्मि से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.causative("03.0002", "01.1099") && c.says(HETUBHAYA) }
}
