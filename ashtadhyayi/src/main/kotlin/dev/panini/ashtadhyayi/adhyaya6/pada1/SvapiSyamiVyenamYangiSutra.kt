package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.19 स्वपिस्यमिव्येञां यङि: before यङ् स्वप्, स्यम् and व्येञ् take samprasāraṇa: सोषुप्यते, सेसिम्यते, वेवीयते (Kāśikā). The vowel after it is joined
 * at once (6.1.108), and that of व्येञ् is long (6.4.2).
 */
object SvapiSyamiVyenamYangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.19",
    text = "स्वपिस्यमिव्येञां यङि",
    hindiExplanation = "यङ् परे रहते स्वप्, स्यम् और व्येञ् को सम्प्रसारण होता है: सोषुप्यते, सेसिम्यते, वेवीयते।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610019,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val forms: Map<String, List<Varna>> = mapOf("02.0063" to listOf(Vyanjana.SA, Svara.U, Vyanjana.PA), "01.0960" to listOf(Vyanjana.SA, Svara.I, Vyanjana.MA),
        "01.1162" to listOf(Vyanjana.VA, Svara.II))

    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && root.id != "abhyasa" && root.sourceDhatuId in forms && affix.upadesha == "यङ्" && affix.varnas.isNotEmpty() && !affix.itProcessingPending
    }?.first?.takeIf { sutra !in context.appliedSutras }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, forms.getValue(root.sourceDhatuId!!), emptyMap(), sutra),
            "6.1.19 gives samprasāraṇa to ${root.surface} before यङ्.")
    }
}
