package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.68 वान्यस्य संयोगादेः: another आ-final root beginning with a consonant cluster takes ए optionally: ग्लेयात् /
 * ग्लायात्, म्लेयात् / म्लायात्.
 */
object VanyasyaSamyogadehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.68",
    text = "वान्यस्य संयोगादेः",
    hindiExplanation = "अन्य संयोगादि आकारान्त धातु के आकार को कित् लिङ् परे विकल्प से एकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640068,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        // ज्या has its samprasāraṇa before the kit यासुट्: जीयात्.
        if (dev.panini.ashtadhyayi.adhyaya6.pada1.GrahijyaSamprasaranaSutra.matches(context) || ErLingiSutra.matches(context) || sutra in context.appliedSutras) return null
        return aFinalRootBeforeKitLing(context)?.takeIf { it.varnas.size >= 3 && it.varnas[0] is Vyanjana && it.varnas[1] is Vyanjana }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = toE(context, requireNotNull(root(context)), sutra,
        "6.4.68 optionally replaces the आ of a saṃyogādi root with ए before the kit liṅ.")
}
