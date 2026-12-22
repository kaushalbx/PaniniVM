package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.46 न व्यो लिटि: before लिट् व्येञ् does not take the आ of 6.1.45: संविव्याय, संविव्ययिथ (Kāśikā).
 */
object NaVyoLitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.46",
    text = "न व्यो लिटि",
    hindiExplanation = "लिट् परे रहते व्येञ् को आकार नहीं होता: संविव्याय।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610046,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    internal fun forbids(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara == Lakara.LIT && context.effectiveContext.requestedSanadi.isEmpty() && context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1162" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && forbids(context) && context.terms.any { it.id == "abhyasa" }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        return DerivationChange(context.retainTermVarna(root.id, 0, root.varnas[0], sutra), "6.1.46: व्ये keeps its ए.")
    }
}
