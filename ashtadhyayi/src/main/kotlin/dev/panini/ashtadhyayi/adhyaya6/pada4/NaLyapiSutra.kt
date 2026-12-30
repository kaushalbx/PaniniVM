package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.69 न ल्यपि: प्रदाय, प्रधाय, प्रमाय, प्रस्थाय, प्रगाय, प्रपाय, प्रहाय, अवसाय. */
object NaLyapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.69", text = "न ल्यपि",
    hindiExplanation = "ल्यप् परे ६.४.६६ का ई नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640069,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(affix: DerivationTerm) = affix.matchesAffix(KrtAffix.LYAP)

    /** 6.4.66 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.69 acts through 6.4.66.")
}
