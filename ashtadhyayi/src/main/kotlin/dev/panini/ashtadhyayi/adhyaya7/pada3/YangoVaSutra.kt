package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.94 यङो वा: after यङ् (dropped by luk) a हलादि pit sārvadhātuka optionally takes ईट्: लालपीति, वावदीति; चर्कर्ति
 * without it (Kāśikā).
 */
object YangoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.94",
    text = "यङो वा",
    hindiExplanation = "यङ्लुक् में हलादि पित् सार्वधातुक को विकल्प से ईट् होता है, जैसे लालपीति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730094,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun target(context: DerivationState) = context.terms.lastOrNull()?.takeIf { term ->
        // The ending must be sārvadhātuka and follow the root: not after स्य or सिच् (लालपिष्यति).
        // In लिङ् the ending follows the ṅit यासुट् (3.4.103), not the root: लालप्यात्.
        sutra !in context.appliedSutras && context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG) && context.droppedTerms.any { it.upadesha == "यङ्" && it.droppedBySutra == "2.4.74" } &&
            listOf("तिप्", "सिप्", "मिप्").any(term::matchesUpadesha) && !term.itProcessingPending &&
            term.hasEffectiveMarker(ItMarker.P) && term.varnas.firstOrNull() is Vyanjana
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.II, affix.varnas.first()), sutra),
            "7.3.94 adds ईट् to the हलादि pit ending after यङ्लुक्.")
    }
}
