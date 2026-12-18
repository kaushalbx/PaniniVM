package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 2.4.82 अव्ययादाप्सुपः — luk of sup after an indeclinable. */
object AvyayadApsupahSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.82", text = "अव्ययादाप्सुपः",
    hindiExplanation = "अव्यय से परे सुप् प्रत्यय का लुक् होता है।",
    type = SutraType.NITYA, chapter = 2, pada = 4, optional = false, kramaValue = 240082,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
    stage = SutraStage.PADA_FORMATION,
    // The indeclinable's sup-luk governs the boundary independently of any
    // incidental neuter gender; do not replace it with nominal singular luk.
    blocks = setOf("7.1.23", "6.1.68", "6.1.107"),
), DerivationSutra {
    // The avyaya is the whole prātipadika; in a compound numeral 1.1.38 marks its head (एका + दश + कृत्वस्).
    private fun avyayaStem(context: DerivationState) = context.terms.firstOrNull {
        it.kind == TermKind.PRATIPADIKA && SamjnaAssignment(it.id, Samjna.AVYAYA) in context.samjnas
    } ?: context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA }

    override fun matches(context: DerivationState): Boolean {
        val stem = avyayaStem(context) ?: return false
        val sup = context.terms.lastOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        if (sup.sourceSupAffix == null) return false
        val isAvyaya = SamjnaAssignment(stem.id, Samjna.AVYAYA) in context.samjnas
        val neuterHrasvaPending = context.effectiveContext.rupa.linga == Linga.NAPUMSAKA &&
            stem.varnas.lastOrNull { it is Svara } in setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.LL)
        return isAvyaya && !neuterHrasvaPending &&
            !(context.context.samasaType == SamasaType.AVYAYIBHAVA && stem.varnas.lastOrNull() == Svara.A) &&
            sup.droppedBySutra == null
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(avyayaStem(context))
        val sup = context.terms.last { it.kind == TermKind.PRATYAYA }
        val withoutSup = context.removeTerm(sup.id, sutra)
        // 1.1.62 प्रत्ययलोपे प्रत्ययलक्षणम्: the elided sup still makes the whole word a subanta pada (1.4.14),
        // so its final member ends the pada (सकृत् + स्: 8.2.23 then sees the pada-final cluster).
        val wordFinal = withoutSup.terms.last()
        return DerivationChange(
            withoutSup.withSamjnas(setOf(SamjnaAssignment(stem.id, Samjna.PADA), SamjnaAssignment(wordFinal.id, Samjna.PADA)))
                .copy(stage = DerivationStage.FINAL),
            "2.4.82 applies luk to sup after the indeclinable and retains the resulting pada designation on the survivor.",
        )
    }

}
