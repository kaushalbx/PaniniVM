package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 1.3.11 स्वरितेनाधिकारः: a word marked with the svarita in the Aṣṭādhyāyī is a heading that runs on into the rules after it
 * (प्रत्ययः 3.1.1, धातोः 3.1.91, अङ्गस्य 6.4.1). The oral mark is lost; how far each heading runs is what tradition tells, and it is
 * stated on the heading itself ([SutraRole.Adhikara]).
 */
object SvaritenadhikarahSutra : Sutra<Sutra<*, *>, IntRange>(
    number = "1.3.11", text = "स्वरितेनाधिकारः", hindiExplanation = "स्वरित चिह्न से अधिकार जाना जाता है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 3, optional = false, kramaValue = 130011,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION,
) {
    override fun matches(context: Sutra<*, *>): Boolean = context.role is SutraRole.Adhikara

    /** The stretch of sūtras the heading governs. */
    override fun apply(context: Sutra<*, *>): IntRange =
        (context.role as SutraRole.Adhikara).let { (it.customStartKrama ?: context.kramaValue)..it.endKrama }
}
