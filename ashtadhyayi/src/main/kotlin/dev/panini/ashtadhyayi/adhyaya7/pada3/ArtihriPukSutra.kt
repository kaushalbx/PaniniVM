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
            (context.terms.any { eligibleRoot(it) } || context.terms.any { krIJi(it) } || context.terms.any { caOfCi(context, it) }) &&
            context.allEffectiveTerms.none { it.createdBySutra == sutra }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { eligibleRoot(it) || krIJi(it) || caOfCi(context, it) }
        // 6.1.48 क्रीङ्जीनां णौ: क्री and जि take आ, done here because the replacement rewrites the upadeśa.
        val base = if (krIJi(root)) context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra) else context
        val augment = DerivationTerm(
            id = "${root.id}-puk", surface = "पुँक्", upadesha = "पुँक्",
            kind = TermKind.AGAMA, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = root.id,
        )
        return DerivationChange(base.addTerm(augment), "7.3.36 introduces raw पुक् for placement at the end of the ā-final root before णिच्.")
    }

    /** चा of चि (6.1.54): चापयति. */
    private fun caOfCi(context: DerivationState, term: DerivationTerm) = "6.1.54" in context.appliedSutras && term.kind == TermKind.DHATU && term.varnas.lastOrNull() == Svara.AA

    private fun krIJi(term: DerivationTerm): Boolean = term.kind == TermKind.DHATU && term.upadesha in setOf("जि", "डुक्रीञ्", "क्री")

    private fun eligibleRoot(term: DerivationTerm): Boolean =
        term.kind == TermKind.DHATU && term.varnas.lastOrNull() == Svara.AA && term.surface !in ShachaYukSutra.roots &&
            listedRootEndsIn(term, setOf(Svara.AA, Svara.E, Svara.AI, Svara.O))
}
