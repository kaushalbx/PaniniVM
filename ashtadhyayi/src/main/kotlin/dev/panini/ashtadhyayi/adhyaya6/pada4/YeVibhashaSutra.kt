package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.43 ये विभाषा: जायते, जन्यते; सायते, सन्यते; खायते, खन्यते (Kāśikā); खायात्, खन्यात्. The form with न् is given first. Modelled before यक्,
 * the kit यासुट् and यङ् (जाजायते, जञ्जन्यते; सासायते, संसन्यते; चाखायते, चङ्खन्यते).
 */
object YeVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.43",
    text = "ये विभाषा",
    hindiExplanation = "यकारादि कित्-ङित् प्रत्यय परे जन्, सन् और खन् को विकल्प से आकार आदेश होता है: खायात्, खन्यात्; जाजायते, जञ्जन्यते।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640043,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun beforeYang(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && root.id != "abhyasa" && affix.upadesha == "यङ्" && affix.varnas.isNotEmpty() && !affix.itProcessingPending
    }?.first?.takeIf { context.terms.none { it.id == "abhyasa" } }

    private fun root(context: DerivationState) = (dev.panini.ashtadhyayi.adhyaya7.pada4.rootBeforeKitYasut(context) ?: beforeYang(context))
        ?.takeIf { "6.4.51" !in context.appliedSutras && it.sourceDhatuId in setOf("03.0025", "04.0044", "01.0535", "08.0002", "01.1020") && it.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.NA) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.size - 2, 2, listOf(Svara.AA), emptyMap(), sutra), "6.4.43 puts आ for the final न्.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.43 declined: the न् stays.", applied = false))
}
