package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.75 ताभ्यामन्यत्रोणादयः: कृषिः (what is ploughed), तन्तुः (what is stretched), वर्त्म, चर्म. */
object TabhyamAnyatronadayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.75", text = "ताभ्यामन्यत्रोणादयः",
    hindiExplanation = "उणादि प्रत्यय अपादान और सम्प्रदान से भिन्न कारक में होते हैं।",
    type = SutraType.NITYA, chapter = 3, pada = 4, optional = false, kramaValue = 340075,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The kāraka that a word made with an uṇādi affix may name. */
    fun allows(karaka: Karaka) = karaka != Karaka.APADANA && karaka != Karaka.SAMPRADANA

    /** whoever gives an uṇādi word its sense asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "3.4.75 acts through whoever gives an uṇādi word its sense.")
}
