package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.4.49 शरोऽचि: a शर् before a vowel is not doubled: कर्षति, वर्षति, आदर्शः; but दर्श्श्यते, where no vowel follows. 8.4.46 asks [forbids].
 */
object SharoAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.49",
    text = "शरोऽचि",
    hindiExplanation = "अच् परे शर् (श्, ष्, स्) को द्वित्व नहीं होता।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840049,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    internal fun forbids(target: Varna, next: Varna?): Boolean = next is Svara &&
        dev.panini.ashtadhyayi.Ashtadhyayi.pratyaharaEngine.contains(dev.panini.pratyahara.Pratyahara.SHAR, target)

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.49 keeps 8.4.46 from a शर् before a vowel.")
}
