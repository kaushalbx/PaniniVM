package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.95: before ङे: तुभ्यम्, मह्यम्.
 */
object TubhyamahyauNgayiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.95",
    text = "तुभ्यमह्यौ ङयि",
    hindiExplanation = "ङे परे युष्मद् और अस्मद् के मपर्यन्त भाग को तुभ्य और मह्य आदेश होते हैं: तुभ्यम्, मह्यम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720095,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsMaparyanta(sutra) { it == SupAffix.NGE }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceUpToM(sutra, "तुभ्य", "मह्य", joins = false),
        "7.2.95 puts तुभ्य or मह्य for the pronoun up to its म्.")
}
