package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.117 आ च हौ: before हि हा has आ, इ or ई: जहाहि, जहिहि, जहीहि (Kāśikā).
 */
object AaCaHauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.117",
    text = "आ च हौ",
    hindiExplanation = "हि परे रहते हा को आ, इ और ई होते हैं: जहाहि, जहिहि, जहीहि।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640117,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.terms.any { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() }) return null // जिहास
        if (listOf("6.4.112", "6.4.113", "6.4.114", "6.4.115", "6.4.116", "6.4.117", "6.4.118").any { it in context.appliedSutras } || "6.4.1" !in context.activeAdhikaras || !context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "03.0009" } ?: return null
        return root.takeIf { it.varnas.lastOrNull() in setOf(Svara.AA, Svara.II) && context.effectiveContext.rupa.lakara == Lakara.LOT && "3.4.87" in context.appliedSutras }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        return listOf(DerivationChange(state.retainTermVarna(root.id, root.varnas.lastIndex, root.varnas.last(), sutra), "6.4.117 keeps the आ of हा before हि.")) +
            listOf(Svara.I, Svara.II).map { DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(it), sutra), "6.4.117 gives हा ${it.devanagari} before हि.") }
    }
}
