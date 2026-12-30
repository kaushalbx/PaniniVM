package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.42 अभ्युत्सादयाम्प्रजनयाञ्चिकयांरमयामकः पावयाङ्क्रियाद् विदामक्रन्निति च्छन्दसि: अभ्युत्सादयामकः, प्रजनयामकः, चिकयामकः, रमयामकः; पावयाङ्क्रियात्; विदामक्रन्. Beside them the usual forms: अभ्युदसीषदत्, अवेदिषुः. */
object AbhyutsadayamPrajanayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.42", text = "अभ्युत्सादयाम्प्रजनयाञ्चिकयांरमयामकः पावयाङ्क्रियाद् विदामक्रन्निति च्छन्दसि",
    hindiExplanation = "वेद में अभ्युत्सादयामकः आदि रूप विकल्प से निपातित हैं।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310042,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.43", "3.1.44", "3.1.48", "3.4.103"),
), DerivationSutra {
    override val appliesByDefault = false

    private val causatives = setOf("सद्", "जन्", "रम्")

    /** कृ follows in the same lakāra: अकः, क्रियात्, अक्रन्. */
    override fun matches(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras || !context.says(DerivationalEnvironment.CHANDAS) || context.allEffectiveTerms.any { it.upadesha == "आम्" }) return false
        val rupa = context.effectiveContext.rupa
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        val causative = context.effectiveContext.requestedSanadi == setOf("णिच्")
        val ending = context.terms.last()
        if (causative && context.allEffectiveTerms.none { it.upadesha == "णिच्" }) return false
        if (ending.sourceTingAffix == null) return false
        return when {
            rupa.lakara == Lakara.LUNG && causative -> root.varnas.let { v -> causatives.any { it.toVarnas().first() == v.first() && it.toVarnas().last() == v.last() } } && ending.sourceTingAffix in setOf(TingAffix.SIP, TingAffix.TIP)
            rupa.lakara == Lakara.LUNG && context.effectiveContext.requestedSanadi.isEmpty() && ending.sourceTingAffix in setOf(TingAffix.SIP, TingAffix.TIP) -> root.sourceDhatuId == "05.0005"
            rupa.lakara == Lakara.LUNG && context.effectiveContext.requestedSanadi.isEmpty() -> root.sourceDhatuId == "02.0059" && ending.sourceTingAffix == TingAffix.JHI
            context.effectiveContext.isAshirling && causative -> root.sourceDhatuId in setOf("01.1121", "09.0014") && ending.sourceTingAffix == TingAffix.TIP
            else -> false
        }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        // चिकयाम्: doubling and कुत्व are given with the word.
        val stem = if (root.sourceDhatuId == "05.0005") context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "चिकय्".toVarnas(), emptyMap(), sutra) else context
        val at = stem.terms.indexOfLast { it.kind == TermKind.DHATU || it.upadesha == "णिच्" }
        val am = DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्", createdBySutra = sutra)
        return DerivationChange(stem.copy(terms = stem.terms.take(at + 1).filter { it.kind != TermKind.AGAMA } + am), "3.1.42 gives the Vedic word in आम्, to which कृ is added.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "3.1.42 declined.", applied = false))
}
