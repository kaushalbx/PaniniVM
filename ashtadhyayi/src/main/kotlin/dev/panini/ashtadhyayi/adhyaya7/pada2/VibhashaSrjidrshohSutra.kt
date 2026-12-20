package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.65 विभाषा सृजिदृशोः: थल् after सृज् and दृश् takes इट् only optionally: सस्रष्ठ or ससर्जिथ, दद्रष्ठ or ददर्शिथ (Kāśikā).
 */
object VibhashaSrjidrshohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.65",
    text = "विभाषा सृजिदृशोः",
    hindiExplanation = "सृज् और दृश् से परे थल् को विकल्प से इट् होता है: सस्रष्ठ, ससर्जिथ; दद्रष्ठ, ददर्शिथ।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = true,
    kramaValue = 720065,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun index(context: DerivationState): Int? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        if (context.terms.any { it.id == "it-agama" }) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.listedRoot()?.sourceSurface in setOf("सृज्", "दृश्") }
        return (index + 1).takeIf { index >= 0 && it == context.terms.lastIndex && context.terms[it].upadesha == "थल्" && !context.terms[it].itProcessingPending }
    }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.insertKvasuIt(requireNotNull(index(context)), sutra), "7.2.65 gives थल् इट्.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.2.65 declined: थल् stays without इट्.", applied = false))
}
