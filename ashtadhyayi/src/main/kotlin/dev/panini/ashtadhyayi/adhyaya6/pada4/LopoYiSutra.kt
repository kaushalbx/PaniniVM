package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.118 लोपो यि: the आ of हा is dropped before a kit or ṅit sārvadhātuka that begins with य्: जह्यात्, जह्याताम्, जह्युः (Kāśikā).
 */
object LopoYiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.118",
    text = "लोपो यि",
    hindiExplanation = "यकारादि कित्-ङित् सार्वधातुक परे हा के आ का लोप होता है: जह्यात्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640118,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.terms.any { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() }) return null // जेहीयते
        if (listOf("6.4.112", "6.4.113", "6.4.114", "6.4.115", "6.4.116", "6.4.117", "6.4.118").any { it in context.appliedSutras } || "6.4.1" !in context.activeAdhikaras || !context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "03.0009" } ?: return null
        return root.takeIf { it.varnas.lastOrNull() in setOf(Svara.AA, Svara.II) && isKngitSarvadhatuka(context, it) && nextInitial(context, it) == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra), "6.4.118 drops the आ of हा before य्.")
    }
}
