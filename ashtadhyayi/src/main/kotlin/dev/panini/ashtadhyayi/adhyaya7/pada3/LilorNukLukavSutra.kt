package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.39 लीलोर्नुग्लुकावन्यतरस्यां स्नेहविपातने: when fat is melted (`SNEHAVIPATANA`), the ई-final ली takes नुक् before णि and ला (or ली made ला by
 * 6.1.51) takes लुक्, each optionally: घृतं विलीनयति, विलाययति; विलालयति, विलापयति (Kāśikā). Otherwise पुक्: जतु विलापयति.
 */
object LilorNukLukavSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.39",
    text = "लीलोर्नुग्लुकावन्यतरस्यां स्नेहविपातने",
    hindiExplanation = "घी आदि पिघलाने के अर्थ में णि परे रहते ली को विकल्प से नुक् और ला को लुक् होता है: घृतं विलीनयति, विलाययति; विलालयति, विलापयति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730039,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val li = setOf("04.0034", "09.0036")

    private fun root(context: DerivationState): DerivationTerm? {
        if (DerivationalEnvironment.SNEHAVIPATANA !in context.effectiveContext.environments || context.allEffectiveTerms.any { it.createdBySutra == sutra }) return null
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { DECLINED !in it.establishedBySutras &&
            (it.sourceDhatuId in li && it.varnas.lastOrNull() in setOf(Svara.II, Svara.AA) || it.sourceDhatuId == "02.0053" && it.varnas.lastOrNull() == Svara.AA) }
    }

    /** The root has gone without the augment, so पुक् (or vṛddhi) follows. */
    internal fun declined(term: DerivationTerm) = DECLINED in term.establishedBySutras

    /** This rule is still to choose for [context]. */
    internal fun pending(context: DerivationState) = root(context) != null

    private const val DECLINED = "7.3.39:na"

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val name = if (root.varnas.last() == Svara.II) "नुँक्" else "लुँक्"
        val augment = DerivationTerm(id = "${root.id}-yuk", surface = name, upadesha = name, kind = TermKind.AGAMA, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = root.id)
        return DerivationChange(context.addTerm(augment), "7.3.39 gives ${root.surface} the augment $name before णि.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        return listOf(apply(state), DerivationChange(state.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + DECLINED)), "7.3.39 declined: the augment is optional."))
    }
}
