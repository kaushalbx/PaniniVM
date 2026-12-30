package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.39 वृद्धिनिमित्तस्य च तद्धितस्यारक्तविकारे: स्रौघ्नीभार्यः; but of a dye or a product काषायबृहतिकः. */
object VrddhinimittasyaCaSutra : SamasaVidhiSutra("6.3.39", "वृद्धिनिमित्तस्य च तद्धितस्यारक्तविकारे",
    "वृद्धि के निमित्त तद्धित से बने स्त्रीशब्द का पुंवद्भाव नहीं होता, रक्त और विकार अर्थ को छोड़कर।", setOf(SamasaType.KARMADHARAYA, SamasaType.BAHUVRIHI), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaMorphologicalFeature.VRDDHI_CAUSING_TADDHITA in context.purvaPada.morphologicalFeatures && SamasaMorphologicalFeature.COLOR_OR_MODIFICATION_TADDHITA !in context.purvaPada.morphologicalFeatures
}
