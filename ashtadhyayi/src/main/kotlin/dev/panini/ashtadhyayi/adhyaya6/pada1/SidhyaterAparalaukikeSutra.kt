package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.49 सिध्यतेरपारलौकिके: when its end is not the next world (`APARALAUKIKA`), the एच् of the दिवादि सिध् is आ before णि: अन्नं साधयति; but तपस्तापसं सेधयति (Kāśikā).
 */
object SidhyaterAparalaukikeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.49",
    text = "सिध्यतेरपारलौकिके",
    hindiExplanation = "जब फल परलोक का न हो, तब णि परे रहते सिध् (दिवादि) के एच् को आ होता है: अन्नं साधयति; पर तपस्तापसं सेधयति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610049,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "04.0089" && it.varnas.getOrNull(1) == Svara.E && DerivationalEnvironment.APARALAUKIKA in context.effectiveContext.environments }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.AA), sutra), "6.1.49 puts आ for the ए of सेध् before णि.")
    }
}
