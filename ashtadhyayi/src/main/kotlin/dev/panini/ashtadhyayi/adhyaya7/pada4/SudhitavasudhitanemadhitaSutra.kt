package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.45 सुधितवसुधितनेमधितधिष्वधिषीय च: in the Veda धा is धि after सु, वसु and नेम before क्त, and before the endings of धिष्व and धिषीय: सुधितम्, वसुधितम्, नेमधिता, धिष्व स्तोमम्, धिषीय. */
object SudhitavasudhitanemadhitaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.45", text = "सुधितवसुधितनेमधितधिष्वधिषीय च",
    hindiExplanation = "वेद में सुधित, वसुधित, नेमधित, धिष्व और धिषीय निपातित हैं।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = true, kramaValue = 740045,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.42", "6.1.10"),
), DerivationSutra {
    private fun site(context: DerivationState): DerivationTerm? {
        val words = context.effectiveContext.krtWords
        rootBeforeTiKit(context, setOf("डुधाञ्"))?.let { root ->
            return root.takeIf { context.terms.last().matchesAffix(KrtAffix.KTA) && (nearestUpasarga(context) == "सु" || words?.upapada in setOf("वसु", "नेम")) }
        }
        val rupa = context.effectiveContext.rupa
        val said = rupa.vacana == Vacana.EKAVACANA && rupa.pada == PadaType.ATMANEPADA && (rupa.lakara == Lakara.LOT && rupa.purusha == Purusha.MADHYAMA && context.terms.none { it.upadesha == "शप्" && it.varnas.isNotEmpty() } && "3.4.91" in context.appliedSutras && "3.1.68" in context.appliedSutras ||
            context.effectiveContext.isAshirling && rupa.purusha == Purusha.UTTAMA)
        return context.terms.firstOrNull { said && it.kind == TermKind.DHATU && it.sourceDhatuId == "03.0011" && it.varnas == listOf(Vyanjana.DHA, Svara.AA) }
            ?.takeIf { context.terms.none { term -> term.id == "abhyasa" } && context.terms.size > 1 }
    }

    /** धत्स्व is said in the Veda beside धिष्व. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state)) +
        if (state.effectiveContext.rupa.lakara == Lakara.LOT) listOf(DerivationChange(state, "7.4.45 is not used here: धत्स्व.", applied = false)) else emptyList()

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.I), sutra) }, "7.4.45 gives धा the Vedic stem धि.")
}
