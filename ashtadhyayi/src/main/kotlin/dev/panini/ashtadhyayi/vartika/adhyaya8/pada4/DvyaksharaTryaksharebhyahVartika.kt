package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource


/** Vārttika on 8.4.6: only a herb or tree of two or three syllables: दूर्वावणम्, शिरीषवणम्, but देवदारुवनम्. */
object DvyaksharaTryaksharebhyahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.6:dvyakshara-tryaksharebhyah", text = "द्व्यक्षरत्र्यक्षरेभ्य इति वक्तव्यम्",
    hindiExplanation = "दो या तीन अक्षरों वाले ओषधि-वनस्पति नामों के बाद ही ण् होता है।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840006,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.PADA_BOUNDARY,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.6", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.4.6.htm")

    internal fun admits(left: DerivationTerm) = !VartikaSetting.on || left.varnas.count { it is Svara } in 2..3

    /** 8.4.6 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 8.4.6.")
}
