package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya7.pada1.hasShedMarkers
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.85 रायो हलि: राभ्याम्, राभिः; but रायौ, रायः (Kāśikā).
 */
object RayoHaliSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.85",
    text = "रायो हलि",
    hindiExplanation = "रै के अन्त्य को हलादि विभक्ति परे आकार आदेश होता है: राभ्याम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720085,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.PRATIPADIKA && it.upadesha == "रै" && it.varnas.lastOrNull() == Svara.AI }
        val affix = context.terms.getOrNull(index + 1)?.takeIf { index >= 0 && it.sourceSupAffix != null && it.hasShedMarkers() } ?: return null
        return context.terms[index].takeIf { affix.varnas.firstOrNull() is Vyanjana }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.AA), sutra).copy(stage = DerivationStage.ANGAKARYA), "7.2.85 puts आ for the ऐ of रै.")
    }
}
