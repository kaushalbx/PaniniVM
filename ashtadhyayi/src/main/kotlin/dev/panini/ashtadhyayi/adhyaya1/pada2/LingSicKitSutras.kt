package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.derivation.isAshirling
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

private val ik: Set<Varna> = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR)

/**
 * An ātmanepada सिच् that begins with a झल् — no इट् stands before it, and 7.2.35/7.2.42 have nothing left to add —
 * together with the root it follows. Both 1.2.11 and 1.2.12 read this locus.
 */
private fun jhaladiAtmanepadaSic(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
    val sicIndex = context.terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }.takeIf { it >= 0 }
        ?: context.terms.indexOfFirst { isLingSiyut(context, it) }
    if (sicIndex <= 0) return null
    if (context.terms.any { it.id == "it-agama" }) return null
    val ending = context.terms.last()
    if (ending.sourceTingAffix?.pada != PadaType.ATMANEPADA) return null
    if (dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context) ||
        dev.panini.ashtadhyayi.adhyaya7.pada2.LingsicorAtmanepadesuSutra.matches(context)) return null
    val dhatu = context.terms[sicIndex - 1].takeIf { it.kind == TermKind.DHATU } ?: return null
    return dhatu to context.terms[sicIndex]
}

private fun markKit(context: DerivationState, sic: DerivationTerm, sutra: String, why: String) = DerivationChange(
    context.replaceTerm(sic.id, sic.copy(establishedBySutras = sic.establishedBySutras + sutra)), why)

/**
 * 1.2.11 लिङ्सिचावात्मनेपदेषु (with 1.2.9 इको झल् and 1.2.10 हलन्ताच्च): after a root whose final consonant follows
 * an इक् vowel, a झलादि सिच् in the ātmanepada is kit, so 1.1.5 withholds guṇa: अभित्त, अरुद्ध, not अभेत्त.
 */
object LingSicavAtmanepadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.11", text = "लिङ्सिचावात्मनेपदेषु",
    hindiExplanation = "इक् के समीप हल् से परे झलादि लिङ् और सिच् आत्मनेपद में कित् होते हैं।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 2, optional = false, kramaValue = 120011,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (dhatu, sic) = jhaladiAtmanepadaSic(context) ?: return false
        if (sutra in sic.establishedBySutras) return false
        val v = dhatu.varnas
        return v.size >= 2 && v.last() is Vyanjana && v[v.size - 2] in ik
    }

    override fun apply(context: DerivationState): DerivationChange =
        markKit(context, requireNotNull(jhaladiAtmanepadaSic(context)).second, sutra,
            "1.2.11 makes the झलादि ātmanepada सिच् kit after a हलन्त root with an इक् before its final consonant.")
}

/** 1.2.12 उश्च: after an ऋ-final root a झलादि ātmanepada सिच् is kit too: अकृत, अकृषाताम्, not अकर्षत. */
object UshcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.12", text = "उश्च",
    hindiExplanation = "ऋवर्णान्त धातु से परे झलादि लिङ् और सिच् आत्मनेपद में कित् होते हैं।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 2, optional = false, kramaValue = 120012,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (dhatu, sic) = jhaladiAtmanepadaSic(context) ?: return false
        return sutra !in sic.establishedBySutras && dhatu.varnas.lastOrNull() in setOf(Svara.R, Svara.RR)
    }

    override fun apply(context: DerivationState): DerivationChange =
        markKit(context, requireNotNull(jhaladiAtmanepadaSic(context)).second, sutra,
            "1.2.12 makes the झलादि ātmanepada सिच् kit after an ऋ-final root.")
}

/** 1.2.17 स्थाघ्वोरिच्च: the आ of स्था and the घु roots becomes इ before an ātmanepada सिच्, which is kit: अस्थिषाताम्, अदिषाताम्. */
object SthaghvorIccaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.17", text = "स्थाघ्वोरिच्च",
    hindiExplanation = "स्था और घु धातुओं के आ को इ होता है और आत्मनेपद में सिच् कित् होता है।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 2, optional = false, kramaValue = 120017,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (dhatu, sic) = jhaladiAtmanepadaSic(context) ?: return false
        return sic.upadesha == "सिँच्" && dhatu.varnas.lastOrNull() == Svara.AA && (dhatu.sourceDhatuId == "01.1077" ||
            dev.panini.derivation.SamjnaAssignment(dhatu.id, dev.panini.shiksha.Samjna.GHU) in context.samjnas)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (dhatu, sic) = requireNotNull(jhaladiAtmanepadaSic(context))
        val marked = context.replaceTerm(sic.id, sic.copy(establishedBySutras = sic.establishedBySutras + sutra))
        return DerivationChange(marked.replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(Svara.I), sutra),
            "1.2.17 makes the आ of ${dhatu.surface} इ and the ātmanepada सिच् kit.")
    }
}

/** A सिच् made kit by 1.2.11, 1.2.12 or 1.2.17: 1.1.5 क्ङिति च then blocks guṇa and vṛddhi before it. */
fun isKitSic(term: DerivationTerm): Boolean =
    term.upadesha == "सिँच्" && term.establishedBySutras.any { it in setOf("1.2.11", "1.2.12", "1.2.17") }

/** The āśīrliṅ सीयुट् once it-processing is done: the liṅ of 1.2.11 (its स् survives, 7.2.79 being sārvadhātuka). */
private fun isLingSiyut(context: DerivationState, term: DerivationTerm): Boolean =
    context.effectiveContext.isAshirling && term.id == "siyut" && !term.itProcessingPending &&
        term.varnas.firstOrNull() == Vyanjana.SA

/** An āśīrliṅ सीयुट् made kit by 1.2.11 or 1.2.12: कृषीष्ट, भित्सीष्ट, but नेषीष्ट. */
fun isKitLingSiyut(context: DerivationState): Boolean = context.terms.any {
    it.id == "siyut" && ("1.2.11" in it.establishedBySutras || "1.2.12" in it.establishedBySutras)
}

/** Whether 1.2.11 or 1.2.12 is still to decide the kit-ness of a liṅ or सिच्. */
fun lingSicKitPending(context: DerivationState): Boolean =
    LingSicavAtmanepadesuSutra.matches(context) || UshcaSutra.matches(context)
