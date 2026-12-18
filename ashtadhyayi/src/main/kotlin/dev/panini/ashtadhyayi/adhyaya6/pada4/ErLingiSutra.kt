package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.67 एर्लिङि (with 6.4.66 घुमास्थागापाजहातिसां): before a kit liṅ (āśīrliṅ) the घु roots, मा, स्था, गा, पा
 * (to drink), हा (ओहाक्) and सो take ए for their आ: देयात्, धेयात्, स्थेयात्, गेयात्, पेयात्, हेयात्, सेयात्.
 */
object ErLingiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.67",
    text = "एर्लिङि",
    hindiExplanation = "घु, मा, स्था, गा, पा, हा और सा के आकार को कित् लिङ् परे एकार होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640067,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {

    private fun root(context: DerivationState): DerivationTerm? = aFinalRootBeforeKitLing(context)?.takeIf { isGhumasthadi(it, context) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = toE(context, requireNotNull(root(context)), sutra,
        "6.4.67 replaces the आ of the root with ए before the kit liṅ.")
}
