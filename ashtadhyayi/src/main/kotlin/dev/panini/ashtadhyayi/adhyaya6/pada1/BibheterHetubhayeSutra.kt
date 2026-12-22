package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.56 बिभेतेर्हेतुभये: when the causer himself is what is feared (`HETUBHAYA`), भी optionally takes आ before णि: मुण्डो भापयते or, by
 * 7.3.40, भीषयते; but कुञ्चिकयैनं भाययति (Kāśikā).
 */
object BibheterHetubhayeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.56",
    text = "बिभेतेर्हेतुभये",
    hindiExplanation = "प्रयोजक ही भय का कारण हो तो णि परे रहते भी को विकल्प से आ होता है: भापयते, भीषयते।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610056,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        if (nic < 1 || DerivationalEnvironment.HETUBHAYA !in context.effectiveContext.environments) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "03.0002" && it.varnas.lastOrNull() in setOf(Svara.I, Svara.II) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra), "6.1.56 gives ${root.surface} आ before णि.")
    }

    override val appliesByDefault = false

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.56 declined: भी keeps its ई.", applied = false))
}
