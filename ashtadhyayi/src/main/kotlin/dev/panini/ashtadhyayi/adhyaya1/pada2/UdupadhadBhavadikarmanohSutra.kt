package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.21 उदुपधाद्भावादिकर्मणोरन्यतरस्याम्: द्युतितमनेन, द्योतितमनेन; मुदितमनेन, मोदितमनेन; प्रद्युतितः, प्रद्योतितः. */
object UdupadhadBhavadikarmanohSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.21", text = "उदुपधाद्भावादिकर्मणोरन्यतरस्याम्",
    hindiExplanation = "उकारोपध धातु से भाव और आदिकर्म में सेट् निष्ठा विकल्प से कित् नहीं होती।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = true, kramaValue = 120021,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "7.3.86", "6.4.24"),
), DerivationSutra {
    override val appliesByDefault = false

    /** The Kāśikā holds it to the roots with शप्: गुध्यति, गुधितम्. */
    private fun affix(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (!context.says(DerivationalEnvironment.BHAVADIKARMAN) || root.varnas.getOrNull(root.varnas.lastIndex - 1) != Svara.U || root.varnas.last() !is Vyanjana) return null
        if (root.sourceDhatuId?.let { DhatuPatha.find(it)?.gana } !in setOf(DhatuGana.BHVADI, DhatuGana.ADADI)) return null
        return context.terms.lastOrNull { it.isNistha() && !it.itProcessingPending && context.isSet(it) && sutra !in it.establishedBySutras }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(affix(context)), sutra, "").state, "1.2.21: the niṣṭhā with इट् is not kit.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.2.21 declined.", applied = false))
}
