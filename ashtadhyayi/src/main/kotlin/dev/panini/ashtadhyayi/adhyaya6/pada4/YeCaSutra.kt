package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.109 ये च: कुर्यात्, कुर्याताम्, कुर्युः. */
object YeCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.109", text = "ये च",
    hindiExplanation = "यकारादि प्रत्यय परे कृ के बाद के उ का नित्य लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640109,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun drops(next: DerivationTerm) = next.id == "yasut" && next.varnas.first() == Vyanjana.YA && !next.itProcessingPending

    /** 6.4.108 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.109 acts through 6.4.108.")
}
