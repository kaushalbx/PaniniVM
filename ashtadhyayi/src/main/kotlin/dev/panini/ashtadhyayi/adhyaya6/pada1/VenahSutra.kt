package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.40 वेञः: before लिट् वेञ् takes no samprasāraṇa, neither the root (6.1.15) nor the abhyāsa (6.1.17): ववौ, ववतुः, ववुः
 * (Kāśikā).
 */
object VenahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.40",
    text = "वेञः",
    hindiExplanation = "लिट् परे रहते वेञ् को सम्प्रसारण नहीं होता: ववौ, ववतुः।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610040,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** वेञ् before लिट्, not replaced by वय् (2.4.41). */
    internal fun forbids(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara == Lakara.LIT && "2.4.41" !in context.appliedSutras &&
            context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1161" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && forbids(context) && context.terms.any { it.id == "abhyasa" }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        return DerivationChange(context.retainTermVarna(root.id, 0, root.varnas[0], sutra), "6.1.40: वेञ् keeps its व्.")
    }
}
