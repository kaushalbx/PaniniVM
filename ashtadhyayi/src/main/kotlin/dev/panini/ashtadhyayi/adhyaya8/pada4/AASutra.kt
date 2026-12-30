package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.4.68 अ अ: the अ taught as open, so that आ may be its savarṇa, is closed when it is spoken: वृक्षः. */
object AASutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.68", text = "अ अ",
    hindiExplanation = "शास्त्र में विवृत माना गया अकार प्रयोग में संवृत होता है।",
    type = SutraType.PARIBHASHA, chapter = 8, pada = 4, optional = false, kramaValue = 840068,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The effort with which the vowel is said once every rule has acted: only the short अ is closed. */
    fun spoken(vowel: Svara): AbhyantaraPrayatna = if (vowel == Svara.A) AbhyantaraPrayatna.SAMVRTA else AbhyantaraPrayatna.VIVRTA

    /** the spoken form asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.68 acts through the spoken form.")
}
