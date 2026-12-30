package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.23 न यद्यनाकाङ्क्षे: with यद्, when nothing more is expected, neither क्त्वा nor णमुल्: यदयं भुङ्क्ते ततः पठति. But यदयं भुक्त्वा व्रजति ततोऽधीते. */
object NaYadyanakankseSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.23", text = "न यद्यनाकाङ्क्षे",
    hindiExplanation = "यद् शब्द के साथ, वाक्य में और आकाङ्क्षा न होने पर, क्त्वा और णमुल् नहीं होते।",
    type = SutraType.NISHEDHA, chapter = 3, pada = 4, optional = false, kramaValue = 340023,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** The kṛt engine asks it before any affix is chosen. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "3.4.23 withholds क्त्वा and णमुल्.")
}
