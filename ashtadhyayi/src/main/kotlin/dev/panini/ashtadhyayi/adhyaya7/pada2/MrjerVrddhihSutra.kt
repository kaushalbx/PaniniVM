package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.114 मृजेर्वृद्धिः: मार्ष्टा, मार्ष्टुम् (Kāśikā). It stands where 7.3.86 would give guṇa; a kit or ṅit affix bars both (मृष्टः).
 */
object MrjerVrddhihSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.114",
    text = "मृजेर्वृद्धिः",
    hindiExplanation = "मृज् के इक् की वृद्धि होती है: मार्ष्टि, मार्जिता।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720114,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.3.86"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        ?.takeIf { it.sourceDhatuId in setOf("02.0061", "10.0386") && it.varnas == listOf(Vyanjana.MA, Svara.R, Vyanjana.JA) }

    override fun matches(context: DerivationState) = root(context) != null &&
        (dev.panini.ashtadhyayi.adhyaya7.pada3.PugantalaghupadhasyaCaSutra.matches(context) || beforeAjadiKngit(context))

    /** मृजेरजादौ संक्रमे विभाषा वृद्धिरिष्यते (Kāśikā on 1.1.5): परिमृजन्ति, परिमार्जन्ति. */
    private fun beforeAjadiKngit(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras) return false
        val affix = context.terms.last()
        if (affix.sourceTingAffix == null || affix.itProcessingPending || context.terms.getOrNull(context.terms.lastIndex - 1) != root(context)) return false
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.none { it.id == "abhyasa" }) return false
        return affix.varnas.firstOrNull() is Svara && context.isKngit(affix)
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = if (beforeAjadiKngit(state))
        listOf(DerivationChange(state.retainTermVarna(requireNotNull(root(state)).id, 1, Svara.R, sutra), "Before a vowel-initial kit or ṅit affix the vṛddhi is optional: the ऋ stays."), apply(state)) else listOf(apply(state))

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 1, listOf(Svara.AA, Vyanjana.RA), emptyMap(), sutra)
            .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)), "7.2.114 gives the ऋ of मृज् vṛddhi.")
    }
}
