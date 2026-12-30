package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.optionalItPending
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Vyanjana

/**
 * An ātmanepada सिच् that begins with a झल् — no इट् stands before it, and 7.2.35/7.2.42 have nothing left to add —
 * together with the root it follows. Both 1.2.11 and 1.2.12 read this locus.
 */
internal fun jhaladiAtmanepadaSic(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
    val sicIndex = context.terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }.takeIf { it >= 0 }
        ?: context.terms.indexOfFirst { isLingSiyut(context, it) }
    if (sicIndex <= 0) return null
    if (context.terms.any { it.id == "it-agama" }) return null
    val ending = context.terms.last()
    if (ending.sourceTingAffix?.pada != PadaType.ATMANEPADA) return null
    if (ArdhadhatukasyedValadehSutra.matches(context) || context.optionalItPending()) return null
    val dhatu = context.terms[sicIndex - 1].takeIf { it.kind == TermKind.DHATU } ?: return null
    return dhatu to context.terms[sicIndex]
}

internal fun markKit(context: DerivationState, sic: DerivationTerm, sutra: String, why: String) = DerivationChange(
    context.replaceTerm(sic.id, sic.copy(establishedBySutras = sic.establishedBySutras + sutra)), why)

/** A सिच् made kit by 1.2.11, 1.2.12, 1.2.14 or 1.2.17: 1.1.5 क्ङिति च then blocks guṇa and vṛddhi before it. */
fun isKitSic(term: DerivationTerm): Boolean =
    term.upadesha == "सिँच्" && term.establishedBySutras.any { it in setOf("1.2.11", "1.2.12", "1.2.13", "1.2.14", "1.2.15", "1.2.16", "1.2.17") }

/** The āśīrliṅ सीयुट् once it-processing is done: the liṅ of 1.2.11 (its स् survives, 7.2.79 being sārvadhātuka). */
internal fun isLingSiyut(context: DerivationState, term: DerivationTerm): Boolean =
    context.effectiveContext.isAshirling && term.id == "siyut" && !term.itProcessingPending &&
        term.varnas.firstOrNull() == Vyanjana.SA

/** An āśīrliṅ सीयुट् made kit by 1.2.11 or 1.2.12: कृषीष्ट, भित्सीष्ट, but नेषीष्ट. */
fun isKitLingSiyut(context: DerivationState): Boolean = context.terms.any {
    it.id == "siyut" && it.establishedBySutras.any { sutra -> sutra in setOf("1.2.11", "1.2.12", "1.2.13") }
}

/** Whether 1.2.11 or 1.2.12 is still to decide the kit-ness of a liṅ or सिच्. */
fun lingSicKitPending(context: DerivationState): Boolean =
    LingSicavAtmanepadesuSutra.matches(context) || UshcaSutra.matches(context)
