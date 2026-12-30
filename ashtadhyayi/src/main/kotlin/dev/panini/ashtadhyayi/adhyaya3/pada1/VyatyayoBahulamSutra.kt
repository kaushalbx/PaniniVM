package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** 3.1.85: व्यत्ययो बहुलम्. Models the attested Vedic मि -> नि variation in LET. */
object VyatyayoBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.85",
    text = "व्यत्ययो बहुलम्",
    hindiExplanation = "छन्दस् में प्रत्ययों का व्यत्यय बहुल रूप से होता है; यहाँ लेट् के मि का नि होता है।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310085,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("6.4.102", "6.4.106", "6.4.110"),
), DerivationSutra {
    override val hasAlternatives = true

    /** The vikaraṇa of कृ, वृ or श्रु before हि, for which the Veda has शप् and its लुक् (2.4.73): कृधि, अपा वृधि, श्रुधी हवम्. */
    private fun vikarana(context: DerivationState): DerivationTerm? = context.terms.firstOrNull { it.kind == TermKind.PRATYAYA && it.upadesha in setOf("उ", "श्नु") && it.varnas.lastOrNull() == Svara.U && !it.itProcessingPending }
        ?.takeIf { sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LOT && context.terms.last().varnas == listOf(Vyanjana.HA, Svara.I) &&
            "3.4.87" in context.appliedSutras && context.terms.first { root -> root.kind == TermKind.DHATU }.sourceDhatuId in roots }

    private val roots = mapOf("08.0010" to "कृ", "05.0008" to "वृ", "01.1092" to "श्रु")

    private fun withShap(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU }
        val bare = context.removeTerm(requireNotNull(vikarana(context)).id, sutra)
        val given = roots.getValue(requireNotNull(root.sourceDhatuId)).toVarnas()
        return DerivationChange(if (root.varnas == given) bare else bare.replaceTermVarnaRange(root.id, 0, root.varnas.size, given, emptyMap(), sutra),
            "3.1.85: in the Veda शप् stands for the vikaraṇa, and goes by 2.4.73.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> = if (vikarana(state) == null) listOf(apply(state))
        else listOf(DerivationChange(state, "3.1.85 declined: the vikaraṇa stays.", applied = false), withShap(state))

    override fun matches(context: DerivationState): Boolean {
        if (vikarana(context) != null) return true
        val ending = context.terms.lastOrNull() ?: return false
        return context.effectiveContext.rupa.lakara == Lakara.LET &&
            ending.matchesUpadesha("मिप्") && ending.varnas == listOf(Vyanjana.MA, Svara.I)
    }

    override fun apply(context: DerivationState): DerivationChange {
        if (vikarana(context) != null) return withShap(context)
        val ending = context.terms.last()
        return DerivationChange(
            context.replaceTermVarna(ending.id, 0, listOf(Vyanjana.NA), sutra),
            "3.1.85 permits the Vedic नि ending in place of मि.",
        )
    }
}
