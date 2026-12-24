package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.areNumeralMembers
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.derivation.isSvadiAffix
import dev.panini.derivation.substituteFinalVarnaWithRutva
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object SasajusoRuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.66",
    text = "ससजुषो रुः",
    hindiExplanation = "पदान्त स् तथा सजुष् के अन्तिम ष् के स्थान पर रुँ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820066,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.RUTVA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val eligibleStage = context.stage == DerivationStage.IT_PROCESSED ||
            context.stage == DerivationStage.PADA_FORMED ||
            context.stage == DerivationStage.FINAL
        if (!eligibleStage) return false
        // 8.2.73 and 8.2.74 are its apavādas for a root's स् before a dropped तिप् or सिप्: अचकात्, अचकाः.
        if (context.tipyanasteh() != null || context.sipiDhatoh() != null) return false

        val internalIndex = internalPadaIndex(context)
        val target = context.terms.getOrNull(internalIndex.takeIf { it >= 0 } ?: context.terms.lastIndex) ?: return false
        if (target.itProcessingPhase != dev.panini.derivation.ItProcessingPhase.PROCESSED ||
            target.itDesignations.isNotEmpty() || target.deferredItDesignations.isNotEmpty()) return false
        // The stem in क्वसु (जगन्वस्) is a prātipadika, not yet a pada.
        if (target.upadesha == "क्वसुँ" && target.kind == TermKind.PRATYAYA) return false
        return target.varnas.lastOrNull() == Vyanjana.SA || target.varnas.takeLast(sajus.size) == sajus
    }

    override fun apply(context: DerivationState): DerivationChange {
        val internalIndex = internalPadaIndex(context)
        val target = context.terms[internalIndex.takeIf { it >= 0 } ?: context.terms.lastIndex]
        if (isVasu(target) || isSramsuDhvamsu(target)) return DerivationChange(
            context.replaceTermVarna(target.id, target.varnas.lastIndex, listOf(Vyanjana.DA), "8.2.72"),
            "8.2.72 वस्रंसुध्वंस्वनडुहां दः: the pada-final स् of a वसु stem, स्रंस् or ध्वंस् becomes द्, not रुँ: विद्वद्भ्याम्, उखास्रद्भ्याम्.")
        val source = if (target.varnas.takeLast(sajus.size) == sajus) Vyanjana.SSA else Vyanjana.SA
        // A long numeral may have त्रयस् more than once (त्रयोदशाधिक…त्रयोविंशति…); one application serves every such place.
        val others = if (internalIndex < 0) emptyList() else
            context.terms.zipWithNext().filter { (left, right) -> left.id != target.id && left.varnas.lastOrNull() == Vyanjana.SA && context.areNumeralMembers(left, right) }
        return DerivationChange(
            others.fold(context.substituteFinalVarnaWithRutva(target.id, number)) { state, (left, _) -> state.substituteFinalVarnaWithRutva(left.id, number) },
            "8.2.66 substitutes रुँ for पद-final ${source}्.",
        )
    }

    /**
     * 8.2.70 अम्नरूधरवरित्युभयथा छन्दसि and 8.2.71 भुवश्च महाव्याहृतेः: in the Veda, the final स् of अम्नस्, ऊधस्,
     * अवस्, and of भुवस् as the mahāvyāhṛti, becomes रुँ or a plain र्: अम्न एव/अम्नरेव, ऊध एव/ऊधरेव, भुवः/भुवर्.
     * By a vārttika प्रचेतस् has the same option before राजन्, in speech too: प्रचेता राजन्, प्रचेतो राजन्. The other vārttika
     * (अहर्पतिः) is read by 8.3.15.
     */
    private fun ubhayatha(context: DerivationState, target: DerivationTerm): String? {
        val next = context.terms.getOrNull(context.terms.indexOf(target) + 1)
        if (target.varnas == pracetas && next?.varnas?.take(5) == "राजन्".toVarnas()) return "8.2.70"
        if (!context.context.has(DerivationalEnvironment.CHANDAS)) return null
        return when (target.varnas) {
            in ubhayathaWords -> "8.2.70"
            bhuvas -> "8.2.71".takeIf { context.context.has(DerivationalEnvironment.MAHAVYAHRTI) }
            else -> null
        }
    }

    private val ubhayathaWords = listOf("अम्नस्", "ऊधस्", "अवस्").map { it.toVarnas() }
    private val pracetas = "प्रचेतस्".toVarnas()
    private val bhuvas = "भुवस्".toVarnas()

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val rutva = apply(state)
        val target = state.terms[internalPadaIndex(state).takeIf { it >= 0 } ?: state.terms.lastIndex]
        val rule = ubhayatha(state, target) ?: return listOf(rutva)
        return listOf(rutva, DerivationChange(state.replaceTermVarna(target.id, target.varnas.lastIndex, listOf(Vyanjana.RA), rule),
            "$rule: in the Veda the final स् of ${target.surface} becomes र् (the other option)."))
    }

    /** A stem in क्वसु or वसु; [VasransudhvasvanaduhamDahSutra] is 8.2.72 inside a compound. */
    /** उखास्रत्, पर्णध्वत्: the क्विप् stem of स्रंस् or ध्वंस्. */
    private fun isSramsuDhvamsu(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA &&
        dev.panini.core.KrtAffix.KVIP.upadesha in term.sourceSuffixUpadeshas &&
        term.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } in setOf("स्रन्सुँ", "ध्वन्सुँ")

    private fun isVasu(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA &&
        term.varnas.takeLast(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.SA) &&
        ("क्वसुँ" in term.sourceSuffixUpadeshas || term.upadesha == "विद्वस्")

    private fun internalPadaIndex(context: DerivationState): Int = context.terms.indices.firstOrNull { index ->
        if (index >= context.terms.lastIndex || context.terms[index].varnas.lastOrNull() != Vyanjana.SA) return@firstOrNull false
        val leftId = context.terms[index].id
        val rightId = context.terms[index + 1].id
        val bothPadas = context.terms.all { it.kind == TermKind.PRATIPADIKA } &&
            listOf(leftId, rightId).all { id -> context.samjnas.any { it.targetId == id && it.samjna == Samjna.PADA } }
        val bothSankhya = context.areNumeralMembers(context.terms[index], context.terms[index + 1])
        val internalSvadiPada = context.terms[index + 1].isSvadiAffix() &&
            context.samjnas.any { it.targetId == leftId && it.samjna == Samjna.PADA }
        // An upasarga is a pada, its सुप् dropped by 2.4.82 (1.4.14 with 1.1.62): निस् + गत gives निर्गत, दुस् + गत दुर्गत.
        // Only its own स्, not a root's that 6.1.87 has joined to it (प्रोष्य).
        val upasarga = context.samjnas.any { it.targetId == leftId && it.samjna == Samjna.UPASARGA } && context.terms[index].surface == context.terms[index].upadesha
        bothPadas || bothSankhya || internalSvadiPada || upasarga
    } ?: -1

    private val sajus: List<Varna> = listOf(Vyanjana.SA, Svara.A, Vyanjana.JA, Svara.U, Vyanjana.SSA)
}
