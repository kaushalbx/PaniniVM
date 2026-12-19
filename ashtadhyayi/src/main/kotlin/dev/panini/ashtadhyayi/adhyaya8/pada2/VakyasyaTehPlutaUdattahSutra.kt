package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.82 वाक्यस्य टेः प्लुत उदात्तः: from here to the end of the pāda, the ṭi of a sentence becomes an udātta pluta, under the conditions the following sūtras give.
 */
object VakyasyaTehPlutaUdattahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.82",
    text = "वाक्यस्य टेः प्लुत उदात्तः",
    hindiExplanation = "यह अधिकार सूत्र है। यहाँ से पाद के अन्त तक, वाक्य की टि (अन्तिम स्वर और उसके बाद का भाग) को उदात्त प्लुत होता है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820082,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.2.82 heading.")
}
