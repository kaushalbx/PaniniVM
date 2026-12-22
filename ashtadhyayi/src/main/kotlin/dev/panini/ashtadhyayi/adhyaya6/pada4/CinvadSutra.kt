package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Prayoga
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.62 स्यसिच्सीयुट्तासिषु भावकर्मणोरुपदेशेऽज्झनग्रहदृशां वा चिण्वदिट् च: in the passive and bhāve, before स्य, सिच्,
 * सीयुट् and तास्, a root that ends in a vowel in its upadeśa is optionally treated as before चिण्, and the affix
 * takes इट्. So the vṛddhi of 7.2.115 and the युक् of 7.3.33, taught before the ṇit चिण्, apply: दास्यते or दायिष्यते,
 * चेष्यते or चायिष्यते, करिष्यते or कारिष्यते.
 *
 * हन्, ग्रह् and दृश् take it too: घानिष्यते (7.3.54, 7.2.116), ग्राहिष्यते (no 7.2.37), दर्शिष्यते (no 6.1.58). सीयुट् is the āgama
 * before the ending: दायिषीष्ट. A stem in णि ends in a vowel too. This इट् is asiddha for 6.4.51 (Kāśikā: इट् चासिद्धस्तेन मे
 * लुप्यते णिः), so its णि is dropped: कारिता beside कारयिता, अचोरिषाताम्, and with 6.4.93 शामिष्यते, शमिष्यते, शमयिष्यते.
 * The ordinary form comes first, as the default derivation keeps it.
 */
object CinvadSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.62", text = "स्यसिच्सीयुट्तासिषु भावकर्मणोरुपदेशेऽज्झनग्रहदृशां वा चिण्वदिट् च",
    hindiExplanation = "भाव और कर्म में स्य, सिच्, सीयुट्, तास् परे होने पर उपदेश में अजन्त धातु तथा हन्, ग्रह्, दृश् को विकल्प से चिण्वत् कार्य और इट् होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = false, kramaValue = 640062,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    /** The mark on an affix the root treats as चिण्. */
    const val CINVAT = "6.4.62"
    private const val DECLINED = "6.4.62:na"
    private val hanGrahDrsh = setOf("हन्", "ग्रह्", "दृश्")
    private val affixes = setOf("स्य", "सिँच्", "सिच्", "तासि", "तासिँ", "तास्", "सीयुट्")

    override val hasAlternatives = true

    /** The lakāras whose affix 6.4.62 names; in the passive their इट् waits for its decision (7.2.37). */
    fun awaits(state: DerivationState): Boolean {
        val rupa = state.effectiveContext.rupa
        if (rupa.prayoga !in setOf(Prayoga.KARMANI, Prayoga.BHAVE)) return false
        if (CINVAT in state.allEffectiveTerms.flatMap { it.establishedBySutras } || DECLINED in state.allEffectiveTerms.flatMap { it.establishedBySutras }) return false
        val rootIndex = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val named = rootIndex >= 0 && affixAfter(state.terms, stemEnd(state.terms, rootIndex))?.let { it.upadesha in affixes && !it.itProcessingPending } == true
        return !named && (rupa.lakara in setOf(dev.panini.core.Lakara.LRT, dev.panini.core.Lakara.LRNG, dev.panini.core.Lakara.LUT, dev.panini.core.Lakara.LUNG) || state.effectiveContext.isAshirling) || pending(state) != null
    }

    /** The term after the root at [rootIndex] that 6.4.62 names: the first affix, or the सीयुट् before the ending. */
    fun affixAfter(terms: List<DerivationTerm>, rootIndex: Int): DerivationTerm? =
        terms.drop(rootIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA || it.upadesha == "सीयुट्" }

    /** Where the stem ends: at its णिच् or णिङ्, or at the root itself. */
    private fun stemEnd(terms: List<DerivationTerm>, rootIndex: Int): Int =
        terms.indexOfFirst { it.kind == TermKind.PRATYAYA && it.upadesha in setOf("णिच्", "णिङ्") }.takeIf { it > rootIndex } ?: rootIndex

    /** The affix 7.2.115 and 7.3.33 read after a root: a सीयुट् marked as चिण्, else the first affix. */
    fun gradingAffix(terms: List<DerivationTerm>, rootIndex: Int): DerivationTerm? =
        affixAfter(terms, rootIndex)?.takeIf { CINVAT in it.establishedBySutras }
            ?: terms.drop(rootIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA }

    /**
     * The substitutes of हन्, इण् and इङ् (2.4.42–2.4.45, 2.4.50) wait for the choice of 6.4.62 and do not come where the affix is
     * as चिण्: तेन हनिणिङामादेशा न भवन्ति (Kāśikā), घानिषीष्ट beside वधिषीष्ट. Before चिण् itself there is nothing to wait for (अवधि).
     */
    fun withholdsAdesha(state: DerivationState): Boolean =
        state.allEffectiveTerms.any { CINVAT in it.establishedBySutras } || !meansCin(state) && awaits(state)

    /** लुङ् with त: 3.1.66 gives चिण् itself there. */
    private fun meansCin(state: DerivationState) = state.effectiveContext.rupa.let {
        it.lakara == dev.panini.core.Lakara.LUNG && it.purusha == dev.panini.core.Purusha.PRATHAMA && it.vacana == dev.panini.core.Vacana.EKAVACANA }

    /** The affix 6.4.62 may still act on: its root and lakāra are fit and the option is not yet decided. */
    fun pending(state: DerivationState): DerivationTerm? = target(state)?.second

    private fun target(state: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
        if (state.effectiveContext.rupa.prayoga !in setOf(Prayoga.KARMANI, Prayoga.BHAVE)) return null
        val rootIndex = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0) return null
        val root = state.terms[rootIndex]
        val dhatu = root.sourceDhatuId?.let { DhatuPatha.find(it) } ?: return null
        val end = stemEnd(state.terms, rootIndex)
        if (end > rootIndex) {
            if (state.terms[end].itProcessingPending) return null
        } else if (root.gana == dev.panini.core.DhatuGana.CURADI || state.effectiveContext.requestedSanadi.isNotEmpty()) return null // its णिच् comes first
        else if (dhatu.sourceVarnas.lastOrNull() !is Svara && dhatu.sourceSurface !in hanGrahDrsh) return null
        // In विधिलिङ् the सीयुट् follows यक् (3.1.67, sārvadhātuka), not the root: क्षीयेत, not *क्षायीयेत.
        if (state.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LING && !state.effectiveContext.isAshirling) return null
        val affix = affixAfter(state.terms, end) ?: return null
        if (affix.upadesha !in affixes || affix.varnas.isEmpty() || affix.itProcessingPending) return null
        if (CINVAT in affix.establishedBySutras || DECLINED in affix.establishedBySutras) return null
        return root to affix
    }

    override fun matches(context: DerivationState): Boolean = target(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (_, affix) = requireNotNull(target(state))
        fun marked(mark: String) = state.terms.map { if (it.id == affix.id) it.copy(establishedBySutras = it.establishedBySutras + mark) else it }
        // The root's own इट् may stand already, placed before the lakāra became स्य or तास्.
        val hasIt = state.allEffectiveTerms.any { it.id == "it-agama" }
        val withMark = marked(CINVAT)
        val cinvat = if (hasIt) withMark else {
            val index = withMark.indexOfFirst { it.id == affix.id }
            val it = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
                itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = affix.id, mergeIntoAugmentTarget = false)
            withMark.take(index) + it + withMark.drop(index)
        }
        return listOf(
            DerivationChange(state.copy(terms = marked(DECLINED), stage = maxOf(state.stage, DerivationStage.ANGAKARYA)), "6.4.62 is optional: the root is not treated as before चिण्."),
            DerivationChange(state.copy(terms = cinvat, stage = maxOf(state.stage, DerivationStage.ANGAKARYA)),
                "6.4.62 treats ${affix.upadesha} as चिण् for the root and gives it इट्."),
        )
    }
}
