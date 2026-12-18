package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.3.37: शाच्छासाह्वाव्यावेपां युक्, as in पाययति and ह्वाययति. */
object ShachaYukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.37",
    text = "शाच्छासाह्वाव्यावेपां युक्",
    hindiExplanation = "शा, छा, सा, ह्वा, व्या, वे, पा को णिच् परे युक् होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730037,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    internal val roots = setOf("शा", "छा", "सा", "ह्वा", "व्या", "वा", "पा")
    override fun matches(context: DerivationState): Boolean =
        context.terms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            context.terms.any { it.kind == TermKind.DHATU && it.surface in roots } &&
            context.allEffectiveTerms.none { it.createdBySutra == sutra }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.surface in roots }
        val augment = DerivationTerm(id = "${root.id}-yuk", surface = "युँक्", upadesha = "युँक्",
            kind = TermKind.AGAMA, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = root.id)
        return DerivationChange(context.addTerm(augment), "7.3.37 introduces युक् after ${root.surface} before ṇic.")
    }
}
