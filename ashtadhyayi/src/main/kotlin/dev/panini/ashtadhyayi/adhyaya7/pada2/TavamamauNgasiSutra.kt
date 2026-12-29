package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.96: before ङस्: तव, मम.
 */
object TavamamauNgasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.96",
    text = "तवममौ ङसि",
    hindiExplanation = "ङस् परे युष्मद् और अस्मद् के मपर्यन्त भाग को तव और मम आदेश होते हैं: तव, मम।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720096,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsMaparyanta(sutra) { it == SupAffix.NGAS }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceUpToM(sutra, "तव", "मम", joins = false),
        "7.2.96 puts तव or मम for the pronoun up to its म्.")
}
