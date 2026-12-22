package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.3.36: the ā-final portion of अर्तिह्रीव्लीरीक्नूयीक्ष्माय्यातां पुङ्णौ. */
object ArtihriPukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.36",
    text = "अर्तिह्रीव्लीरीक्नूयीक्ष्माय्यातां पुङ्णौ",
    hindiExplanation = "आकारान्त धातु को णिच् परे पुक् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730036,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.terms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            (context.terms.any { eligibleRoot(it) || named(it) } || context.terms.any { krIJi(it) } || context.terms.any { caOfCi(context, it) }) &&
            context.allEffectiveTerms.none { it.createdBySutra == sutra } && !LilorNukLukavSutra.pending(context)

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { eligibleRoot(it) || named(it) || krIJi(it) || caOfCi(context, it) }
        // 6.1.48 क्रीङ्जीनां णौ: क्री and जि take आ, done here because the replacement rewrites the upadeśa.
        // क्नूयी and क्ष्मायी lose their य् before the प् (6.1.66): क्नोपयति, क्ष्मापयति.
        val base = if (root.varnas.last() == dev.panini.shiksha.Vyanjana.YA) context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, "6.1.66") else if (krIJi(root)) context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra) else context
        val augment = DerivationTerm(
            id = "${root.id}-puk", surface = "पुँक्", upadesha = "पुँक्",
            kind = TermKind.AGAMA, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = root.id,
        )
        return DerivationChange(base.addTerm(augment), "7.3.36 introduces raw पुक् for placement at the end of the ā-final root before णिच्.")
    }

    /** चा of चि (6.1.54), भा of भी (6.1.56) and स्मा of स्मि (6.1.57): चापयति, भापयते, विस्मापयते; and मा, दा, ला of 6.1.50 and 6.1.51: मापयति, दापयते. */
    private fun caOfCi(context: DerivationState, term: DerivationTerm) = context.appliedSutras.any { it == "6.1.54" || it == "6.1.56" || it == "6.1.57" || it == "6.1.50" || it == "6.1.51" || it == "6.1.55" } && term.kind == TermKind.DHATU && term.varnas.lastOrNull() == Svara.AA

    /** अर्ति (ऋ of both gaṇas), ह्री, व्ली, री (रीङ् too), क्नूयी, क्ष्मायी: अर्पयति, ह्रेपयति, रेपयति (Kāśikā). */
    private fun named(term: DerivationTerm): Boolean = term.kind == TermKind.DHATU && term.id != "abhyasa" &&
        (term.sourceDhatuId in setOf("01.1086", "03.0017", "03.0003", "09.0037", "09.0035", "04.0033") && term.varnas.lastOrNull() is Svara ||
            term.sourceDhatuId in setOf("01.0558", "01.0559") && term.varnas.lastOrNull() == dev.panini.shiksha.Vyanjana.YA)

    /** 6.1.48 names जि जये (Kāśikā), not the चुरादि जि (जाययति), and इङ् अध्ययने: अध्यापयति. */
    private fun krIJi(term: DerivationTerm): Boolean = term.kind == TermKind.DHATU && term.id != "abhyasa" && (term.upadesha in setOf("जि", "डुक्रीञ्", "क्री") || term.sourceDhatuId == "02.0041" && term.varnas == listOf(Svara.I)) && term.sourceDhatuId != "10.0324"

    private fun eligibleRoot(term: DerivationTerm): Boolean =
        term.kind == TermKind.DHATU && term.varnas.lastOrNull() == Svara.AA && term.sourceDhatuId != "02.0068" && !ShachaYukSutra.governs(term) &&
            (listedRootEndsIn(term, setOf(Svara.AA, Svara.E, Svara.AI, Svara.O)) || dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.isGang(term))
}
