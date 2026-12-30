package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.32 जान्तनशां विभाषा: रङ्क्त्वा, रक्त्वा; भङ्क्त्वा, भक्त्वा; नंष्ट्वा, नष्ट्वा. */
object JantanasamVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.32", text = "जान्तनशां विभाषा",
    hindiExplanation = "क्त्वा परे जकारान्त और नश् के न् का लोप विकल्प से नहीं होता।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640032,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun mayKeep(root: DerivationTerm) = root.varnas.last() == Vyanjana.JA || root.sourceDhatuId == "04.0091"

    /** 6.4.24 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.32 acts through 6.4.24.")
}
