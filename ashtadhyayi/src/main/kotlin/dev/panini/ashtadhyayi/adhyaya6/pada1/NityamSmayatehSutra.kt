package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.57 नित्यं स्मयतेः: when the causer himself is what amazes (`HETUBHAYA`), स्मि always takes आ before णि: विस्मापयते; but कुञ्चिकयैनं
 * विस्माययति (Kāśikā).
 */
object NityamSmayatehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.57",
    text = "नित्यं स्मयतेः",
    hindiExplanation = "प्रयोजक ही भय का कारण हो तो णि परे रहते स्मि को नित्य आ होता है: विस्मापयते।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610057,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        if (nic < 1 || DerivationalEnvironment.HETUBHAYA !in context.effectiveContext.environments) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "01.1099" && it.varnas.lastOrNull() in setOf(Svara.I, Svara.II) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra), "6.1.57 gives ${root.surface} आ before णि.")
    }
}
