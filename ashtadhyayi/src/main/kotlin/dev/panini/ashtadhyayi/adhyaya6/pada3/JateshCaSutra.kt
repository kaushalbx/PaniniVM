package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.41 जातेश्च: कठीभार्यः; but कठमानिनी. */
object JateshCaSutra : SamasaVidhiSutra("6.3.41", "जातेश्च",
    "जातिवाची स्त्रीशब्द का, मानिन् परे न हो तो, पुंवद्भाव नहीं होता।", setOf(SamasaType.KARMADHARAYA, SamasaType.BAHUVRIHI), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaMorphologicalFeature.JATI in context.purvaPada.morphologicalFeatures && context.uttaraPada.upadesha != "मानिन्"
}
