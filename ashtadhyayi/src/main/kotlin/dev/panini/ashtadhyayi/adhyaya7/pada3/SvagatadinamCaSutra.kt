package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.7 स्वागतादीनां च: स्वागतिकः, स्वाध्वरिकः, स्वाङ्गिः, व्याङ्गिः, व्याडिः, व्यावहारिकः, स्वापतेयः. */
object SvagatadinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.7", text = "स्वागतादीनां च",
    hindiExplanation = "स्वागत आदि शब्दों में ऐ, औ आगम नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730007,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val words = setOf("स्वागत", "स्वध्वर", "स्वङ्ग", "व्यङ्ग", "व्यड", "व्यवहार", "स्वपति")

    fun forbids(stem: DerivationTerm) = stem.surface in words

    /** 7.3.3 and 7.3.4 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.7 acts through 7.3.3 and 7.3.4.")
}
