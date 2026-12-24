package dev.panini.derivation

import dev.panini.core.KrtAffix
import dev.panini.core.LingaSemanticClass
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.linganushasanam.LingaRuleContext
import dev.panini.linganushasanam.LinganushasanamEngine
import dev.panini.vyakaranam.lexicon.PratipadikaEntry

/**
 * Kṛdanta stems whose gender a Liṅgānuśāsana sūtra fixes, each derived forward by the kṛdanta engine from a
 * Dhātupāṭha root:
 * - क्तिन् nouns (3.3.94 स्त्रियां क्तिन्: कृति, मति, स्थिति), feminine by Liṅgānuśāsana 9 क्तिन्नन्तः;
 * - क्त in the sense of the action itself (3.3.114 नपुंसके भावे क्तः: हसित, गत), neuter by Liṅgānuśāsana 120
 *   निष्ठा च.
 * A क्त participle that qualifies a noun (उक्तः, कृतः) takes that noun's gender; no sūtra gives it one, so it is
 * not listed. Plain roots only, as for [GhanPratipadikas].
 */
object KrdantaBhavaPratipadikas {
    private data class Kind(val affix: KrtAffix, val semanticClasses: Set<LingaSemanticClass>)

    private val kinds = listOf(
        Kind(KrtAffix.KTIN, emptySet()),
        Kind(KrtAffix.KTA, setOf(LingaSemanticClass.BHAVA)),
    )

    fun entries(): List<PratipadikaEntry> {
        val engine = ThreadLocal.withInitial { KrdantaEngine() }
        val linga = LinganushasanamEngine()
        val roots = DhatuPatha.all.map { it.upadesha }.distinct()
        return kinds.flatMap { kind ->
            roots.parallelStream().map { root ->
                (runCatching { engine.get().deriveSourceStem(root, kind.affix.upadesha) }.getOrNull() as? KrdantaSourceStem.Productive)
                    ?.surface
            }.toList().filterNotNull().distinct().mapNotNull { stem ->
                val gender = linga.resolveOrNull(LingaRuleContext(stem, pratyaya = kind.affix.upadesha,
                    semanticClasses = kind.semanticClasses)) ?: return@mapNotNull null
                PratipadikaEntry(stem, gender.lingas, lingaRuleIds = setOf(gender.ruleId),
                    lingaPratyaya = kind.affix.upadesha, lingaSemanticClasses = kind.semanticClasses)
            }
        }
    }
}
