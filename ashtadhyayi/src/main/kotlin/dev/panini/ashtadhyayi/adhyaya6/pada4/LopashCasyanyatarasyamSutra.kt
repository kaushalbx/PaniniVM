package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.107 लोपश्चास्यान्यतरस्यां म्वोः: सुन्वः, सुनुवः; तन्मः, तनुमः; but शक्नुवः, युवः (Kāśikā). The form with उ is given first.
 */
object LopashCasyanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.107",
    text = "लोपश्चास्यान्यतरस्यां म्वोः",
    hindiExplanation = "असंयोगपूर्व प्रत्यय के उकार का वकार और मकार परे विकल्प से लोप होता है: सुन्वः, सुनुवः।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640107,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun suffix(context: DerivationState): DerivationTerm? {
        // In लिङ् the यासुट् or सीयुट् stands before the व् or म्: सुन्वीवहि.
        if (context.effectiveContext.rupa.lakara == Lakara.LING) return null
        val index = context.terms.indexOfFirst { it.upadesha in setOf("श्नु", "उ") && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        val suffix = context.terms.getOrNull(index)?.takeIf { it.varnas.lastOrNull() == Svara.U } ?: return null
        // 6.4.108 makes it constant after कृ.
        if (NityamKarotehSutra.matches(context) || "6.4.110" in context.appliedSutras || context.terms.any { it.sourceDhatuId == "08.0010" }) return null
        val before = context.terms.take(index + 1).filter { it.id != "at-agama" }.flatMap { it.varnas }.dropLast(1)
        if (before.lastOrNull() is Vyanjana && before.getOrNull(before.lastIndex - 1) is Vyanjana) return null
        val next = context.terms.getOrNull(index + 1)?.takeIf { it === context.terms.last() && !it.itProcessingPending } ?: return null
        return suffix.takeIf { next.varnas.firstOrNull() in setOf(Vyanjana.VA, Vyanjana.MA) && isKngitSarvadhatuka(context, suffix) }
    }

    override fun matches(context: DerivationState) = suffix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val suffix = requireNotNull(suffix(context))
        return DerivationChange(context.deleteTermVarnas(suffix.id, suffix.varnas.lastIndex, 1, sutra), "6.4.107 drops the उ of the affix before व् or म्.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.107 declined: the उ stays.", applied = false))
}
