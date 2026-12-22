package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.62 नेट्यलिटि रधेः: before an affix with इट्, other than लिट्, रध् does not take the नुम् of 7.1.61: रधिता, रधितुम्; but ररन्धिव (Kāśikā).
 */
object NetyalitiRadhehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.62",
    text = "नेट्यलिटि रधेः",
    hindiExplanation = "लिट् से भिन्न इडादि प्रत्यय परे रहते रध् को नुम् नहीं होता: रधिता।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710062,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    internal fun forbids(context: DerivationState, root: DerivationTerm): Boolean =
        root.listedRoot()?.upadesha == "रधँ" && context.effectiveContext.let { it.rupa.lakara != Lakara.LIT || "सन्" in it.requestedSanadi } &&
            context.terms.getOrNull(context.terms.indexOf(root) + 1)?.upadesha == "इट्"

    private fun root(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        ?.takeIf { sutra !in context.appliedSutras && it.varnas.size == 3 && forbids(context, it) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.retainTermVarna(root.id, root.varnas.lastIndex, root.varnas.last(), sutra), "7.1.62: रध् takes no नुम् before इट्.")
    }
}
