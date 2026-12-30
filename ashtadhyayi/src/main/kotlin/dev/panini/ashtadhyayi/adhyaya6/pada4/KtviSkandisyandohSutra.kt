package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.31 क्त्वि स्कन्दिस्यन्दोः: स्कन्त्वा, स्यन्त्वा. */
object KtviSkandisyandohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.31", text = "क्त्वि स्कन्दिस्यन्दोः",
    hindiExplanation = "क्त्वा परे स्कन्द्, स्यन्द् के न् का लोप नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640031,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun keeps(root: DerivationTerm) = root.varnas in setOf("स्कन्द्".toVarnas(), "स्यन्द्".toVarnas())

    /** 6.4.24 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.31 acts through 6.4.24.")
}
