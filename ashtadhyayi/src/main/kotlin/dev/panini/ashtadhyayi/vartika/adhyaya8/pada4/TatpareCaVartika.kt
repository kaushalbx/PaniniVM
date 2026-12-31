package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 8.4.48: in abuse the त् of a पुत्र that stands before पुत्रादिनी is not doubled either: पुत्रपुत्रादिनी त्वमसि पापे. 8.4.48 asks [word]. */
object TatpareCaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.48:tatpare-ca", text = "तत्परे चेति वक्तव्यम्",
    hindiExplanation = "आक्रोश में पुत्रादिनी परे भी पूर्व पुत्र के तकार को द्वित्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840048,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.48", text, "https://ashtadhyayi.com/sutraani/8/4/48")
    const val word = "पुत्रपुत्रादिन्"
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$sutra keeps 8.4.47 from the त् of the first पुत्र.")
}
