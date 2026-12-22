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

/**
 * 7.3.37 शाच्छासाह्वाव्यावेपां युक्: पाययति, ह्वाययति, and वाययति of वेञ्, not of वा. Its vārttikas (Kāśikā): पा रक्षणे takes लुक्
 * (पालयति), and धूञ् and प्रीञ् take नुक् (धूनयति, प्रीणयति). For the चुरादि धूञ् and प्रीञ् the form without नुक् is kept too, since
 * grammarians differ on whether the vārttika reaches them: प्राययति, प्रीणयति.
 */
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
    private val roots = setOf("शा", "छा", "सा", "ह्वा", "व्या", "वा", "पा")
    private val nuk = setOf("05.0010", "09.0020", "09.0002", "10.0372", "10.0373")

    /** [term] takes an augment by this rule or its vārttikas, not the पुक् of 7.3.36. */
    internal fun governs(term: DerivationTerm): Boolean = term.kind == TermKind.DHATU && term.id != "abhyasa" &&
        (term.surface in roots && (term.surface != "वा" || term.sourceDhatuId.let { it == null || it == "01.1161" }) ||
            // छो with the तुक् of 6.1.73 before it: अच्छाययत्.
            term.sourceDhatuId == "04.0041" && term.varnas.lastOrNull() == dev.panini.shiksha.Svara.AA ||
            term.sourceDhatuId in nuk && term.varnas.lastOrNull() is dev.panini.shiksha.Svara)

    private fun augmentOf(root: DerivationTerm) = if (root.sourceDhatuId in nuk) "नुँक्" else if (root.sourceDhatuId == "02.0051") "लुँक्" else "युँक्"

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = state.terms.first(::governs)
        if (root.sourceDhatuId !in setOf("10.0372", "10.0373")) return listOf(apply(state))
        return listOf(DerivationChange(state.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + DECLINED)),
            "The vārttika on 7.3.37 is not taken to reach this चुरादि root."), apply(state))
    }

    private const val DECLINED = "7.3.37:na"
    override fun matches(context: DerivationState): Boolean =
        context.terms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            context.terms.any { governs(it) && DECLINED !in it.establishedBySutras } &&
            context.allEffectiveTerms.none { it.createdBySutra == sutra }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first(::governs)
        val augment = DerivationTerm(id = "${root.id}-yuk", surface = augmentOf(root), upadesha = augmentOf(root),
            kind = TermKind.AGAMA, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = root.id)
        return DerivationChange(context.addTerm(augment), "7.3.37 introduces ${augmentOf(root)} after ${root.surface} before ṇic.")
    }
}
