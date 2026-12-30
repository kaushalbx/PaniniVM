package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.32 तस्यादित उदात्तमर्धह्रस्वम्: the first half mora of a स्वरित is high, whatever its length, and the rest low. */
object TasyaditaUdattamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.32", text = "तस्यादित उदात्तमर्धह्रस्वम्",
    hindiExplanation = "स्वरित का आदि का आधा मात्रा उदात्त होता है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120032,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The high part and the low part of a svarita of so many [matras]. */
    fun parts(matras: Int): Pair<Double, Double> = 0.5 to matras - 0.5

    /** 1.2.31 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.32 acts through 1.2.31.")
}
