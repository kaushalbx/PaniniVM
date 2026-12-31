package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.6 विभाषौषधिवनस्पतिभ्यः: after a prior member naming a herb or a tree, optionally. Vārttika
 * द्व्यक्षरत्र्यक्षरेभ्य इति वक्तव्यम्: only one of two or three syllables. Kāśikā: दूर्वावणम् / दूर्वावनम्,
 * शिरीषवणम् / शिरीषवनम्. The meaning is supplied (OSHADHI_VANASPATI).
 *
 * Vārttikas: `DvyaksharaTryaksharebhyahVartika`, `IrikadibhyahPratishedhaVartika`.
 */
object VibhashaushadhiVanaspatibhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.6",
    text = "विभाषौषधिवनस्पतिभ्यः",
    hindiExplanation = "ओषधि और वनस्पति वाचक पूर्वपद से परे वन के नकार को विकल्प से णकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840006,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) =
        if (DerivationalEnvironment.OSHADHI_VANASPATI !in state.context.environments) null
        else vanaBoundary(state) { left -> dev.panini.ashtadhyayi.vartika.adhyaya8.pada4.DvyaksharaTryaksharebhyahVartika.admits(left) &&
            !dev.panini.ashtadhyayi.vartika.adhyaya8.pada4.IrikadibhyahPratishedhaVartika.forbids(left) }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = vanaNatva(context, requireNotNull(target(context)), sutra, "after a herb or tree")
}
