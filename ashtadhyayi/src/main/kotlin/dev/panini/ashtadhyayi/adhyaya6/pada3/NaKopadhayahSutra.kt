package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.37 न कोपधायाः: पाचिकाभार्यः, मद्रिकाभार्यः. */
object NaKopadhayahSutra : SamasaVidhiSutra("6.3.37", "न कोपधायाः",
    "उपधा में क वाले स्त्रीशब्द का पुंवद्भाव नहीं होता।", setOf(SamasaType.KARMADHARAYA, SamasaType.BAHUVRIHI), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaMorphologicalFeature.K_UPADHA in context.purvaPada.morphologicalFeatures
}
