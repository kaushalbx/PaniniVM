package dev.panini.ashtadhyayi.vartika.adhyaya1.pada2

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*

/** Vārttika on 1.2.48: बहुश्रेयसी, विद्यमानश्रेयसी keep the long vowel. */
object IyasoBahuvrihehVartika : SamasaVidhiSutra(
    "vartika:1.2.48:iyaso-bahuvriheh", "ईयसो बहुव्रीहेः प्रतिषेधो वक्तव्यः",
    "ईयस् अन्त वाले बहुव्रीहि में ह्रस्व नहीं होता।",
    setOf(SamasaType.BAHUVRIHI), priority = 60,
) {
    /** Asked by 1.2.48. */
    internal fun names(context: SamasaRuleContext) = dev.panini.ashtadhyayi.vartika.VartikaSetting.on && context.samasaType == SamasaType.BAHUVRIHI &&
        context.uttaraPada.linga == Linga.STRI && SamasaMorphologicalFeature.IYAS_ENDING in context.uttaraPada.morphologicalFeatures

    override fun applies(context: SamasaRuleContext) = names(context)

    override fun apply(context: SamasaRuleContext) = formed(context)
}
