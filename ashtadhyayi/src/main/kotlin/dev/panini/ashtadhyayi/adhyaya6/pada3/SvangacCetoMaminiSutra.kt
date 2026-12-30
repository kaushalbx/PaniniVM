package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.40 स्वाङ्गाच्चेतोऽमानिनि: दीर्घकेशीभार्यः; but दीर्घकेशमानिनी. */
object SvangacCetoMaminiSutra : SamasaVidhiSutra("6.3.40", "स्वाङ्गाच्चेतोऽमानिनि",
    "अपने अङ्ग के वाची से हुए ईकारान्त स्त्रीशब्द का, मानिन् परे न हो तो, पुंवद्भाव नहीं होता।", setOf(SamasaType.KARMADHARAYA, SamasaType.BAHUVRIHI), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaMorphologicalFeature.BODY_PART_I_ENDING in context.purvaPada.morphologicalFeatures && context.uttaraPada.upadesha != "मानिन्"
}
