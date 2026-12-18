package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.93 सन्वल्लघुनि चङ्परेऽनग्लोपे: when the root syllable after the abhyāsa is light, before चङ्-para णि, the
 * abhyāsa is treated as before सन्; so 7.4.79 सन्यतः turns its अ into इ: अचीकरत्, अपीपठत्, अबीभवत्.
 * No अक् of the aṅga may have been deleted (अनग्लोपे): कथ → अचकथत्.
 */
object SanvalLaghuniCanpareSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.93",
    text = "सन्वल्लघुनि चङ्परेऽनग्लोपे",
    hindiExplanation = "चङ्परक णि परे लघु धातु-अक्षर होने पर अभ्यास को सन्वत् कार्य होता है।",
    type = SutraType.ATIDESHA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740093,
    role = SutraRole.Atidesha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = sanvatAbhyasa(context)?.varnas?.let {
        it.size == 2 && it[1] == Svara.A
    } == true

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(sanvatAbhyasa(context))
        return DerivationChange(
            context.replaceTermVarna(abhyasa.id, 1, listOf(Svara.I), sutra),
            "7.4.93 makes the abhyāsa सन्वत्, and 7.4.79 सन्यतः gives इ for its अ.",
        )
    }
}
