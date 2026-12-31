package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.12 दाश्वान् साह्वान् मीढ्वांश्च: दाश्, सह् and मिह् before क्वसु are not doubled and take no इट्: दाश्वान्, साह्वान्, मीढ्वान्.
 *
 * Vārttikas: `CariCaliPatiVadinamVartika`, `HanterGhatvamCaVartika`, `KrnadinamKeVartika`, `PaterNilukVartika`.
 */
object DashvanSahvanMidhvamsSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.12", text = "दाश्वान् साह्वान् मीढ्वांश्च",
    hindiExplanation = "दाश्वस्, साह्वस् और मीढ्वस् क्वसु में निपातित हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610012,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.8", "7.2.35", "7.2.67"),
), DerivationSutra {
    private val forms = mapOf("01.1025" to "दाश्", "01.0988" to "साह्", "01.1147" to "मीढ्")

    /** 6.1.8 does not double them. */
    fun governs(context: DerivationState) = root(context) != null

    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.sourceDhatuId in forms && affix.upadesha == "क्वसुँ" }?.first

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { if (it.sourceDhatuId == "01.1025") context.retaining(sutra) else context.replaceTermVarnaRange(it.id, 0, it.varnas.size, forms.getValue(it.sourceDhatuId!!).toVarnas(), emptyMap(), sutra) }, "6.1.12 gives the root the form it has before क्वसु.")
}
