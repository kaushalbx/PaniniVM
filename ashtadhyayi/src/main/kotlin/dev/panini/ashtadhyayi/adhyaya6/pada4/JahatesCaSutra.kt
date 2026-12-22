package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.116 जहातेश्च: the आ of हा (ओहाक्) is optionally इ there, beside the ई of 6.4.113: जहितः or जहीतः (Kāśikā).
 */
object JahatesCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.116",
    text = "जहातेश्च",
    hindiExplanation = "हलादि कित्-ङित् सार्वधातुक परे हा (त्यागे) को विकल्प से इकार होता है: जहितः, जहीतः।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640116,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.terms.any { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() }) return null // जेहीयते
        if (listOf("6.4.112", "6.4.113", "6.4.114", "6.4.115", "6.4.116", "6.4.117", "6.4.118").any { it in context.appliedSutras } || "6.4.1" !in context.activeAdhikaras || !context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "03.0009" } ?: return null
        return root.takeIf { it.varnas.lastOrNull() in setOf(Svara.AA, Svara.II) && isKngitSarvadhatuka(context, it) && nextInitial(context, it) is Vyanjana && nextInitial(context, it) != Vyanjana.YA && !(context.effectiveContext.rupa.lakara == Lakara.LOT && "3.4.87" in context.appliedSutras) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I), sutra), "6.4.116 gives हा a final इ.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.116 declined: 6.4.113 gives ई.", applied = false))
}
