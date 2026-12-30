package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.SamasaType
import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 2.4.83 नाव्ययीभावादतोऽम्त्वपञ्चम्याः. */
object NavyayibhavadAtoAmtvapancamyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.83",
    text = "नाव्ययीभावादतोऽम्त्वपञ्चम्याः",
    hindiExplanation = "अदन्त अव्ययीभाव से परे, पञ्चमी को छोड़कर, सुप् के स्थान पर अम् होता है।",
    type = SutraType.APAVADA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240083,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.PADA_FORMATION,
    blocks = setOf("7.1.23", "7.1.24"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val stem = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA } ?: return false
        val sup = context.terms.lastOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        return "2.4.84" !in context.appliedSutras && context.context.samasaType == SamasaType.AVYAYIBHAVA && stem.varnas.lastOrNull() == Svara.A &&
            context.context.rupa.vibhakti != Vibhakti.PANCHAMI && !sup.matchesAffix(SupAffix.AM)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sup = context.terms.last { it.kind == TermKind.PRATYAYA }
        return DerivationChange(
            context.replaceWholeAffix(sup.id, listOf(Svara.A, Vyanjana.MA), sutra, WholeAffixDesignationPolicy.Consume, upadesha = SupAffix.AM.upadesha),
            "2.4.83 substitutes अम् for sup after an a-final avyayībhāva.",
        )
    }

}
