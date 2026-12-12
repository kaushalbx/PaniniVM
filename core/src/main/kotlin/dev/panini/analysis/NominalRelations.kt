package dev.panini.analysis

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.*
import dev.panini.vyakaranam.lexicon.StandardPratipadikaLexicon

/** Lexical possibilities, independent of the grammatical role in this clause. */
enum class NominalUse { ENTITY, MODIFIER, ENTITY_OR_MODIFIER }
enum class NominalMeaning { PROPERTY, CARDINAL, ORDINAL, QUANTITY, REFERENCE, ORIGIN }
enum class NominalRelationKind { ATTRIBUTIVE, PREDICATIVE }

data class NominalAgreement(val linga: Linga, val vacana: Vacana, val vibhakti: Vibhakti)

/** Indices address the frame's nominalPadas, retaining repeated identical words. */
data class NominalAttachment(
    val modifier: Int,
    val head: Int,
    val kind: NominalRelationKind,
    val agreements: Set<NominalAgreement>,
    val meanings: Set<NominalMeaning>,
    val explanation: String,
)

data class NominalRelationAnalysis(
    val nominalPadas: List<SubantaAnalysis>,
    /** Candidates, not asserted dependencies: matching morphology alone is insufficient. */
    val candidates: List<NominalAttachment>,
    val unattachedModifiers: Set<Int>,
    /** A substantivized adjective/pronoun may be an independent participant. */
    val independentReadings: Set<Int> = emptySet(),
)

object NominalRelationAnalyzer {
    fun analyze(padas: List<SubantaAnalysis>, permitsPredication: Boolean = false): NominalRelationAnalysis {
        val candidates = buildList {
            padas.forEachIndexed { modifierIndex, modifier ->
                val lexical = modifier.lexicalEntry ?: return@forEachIndexed
                if (lexical.nominalUse == NominalUse.ENTITY) return@forEachIndexed
                padas.forEachIndexed headLoop@{ headIndex, head ->
                    if (headIndex == modifierIndex || head.lexicalEntry?.nominalUse == NominalUse.MODIFIER) return@headLoop
                    val agreements = NominalAgreementRule.agreements(
                        modifier.supCandidates, modifier.linga, head.supCandidates, head.linga)
                    if (agreements.isEmpty()) return@headLoop
                    add(NominalAttachment(
                        modifierIndex, headIndex, NominalRelationKind.ATTRIBUTIVE, agreements,
                        lexical.nominalMeanings,
                        "Lexically licensed qualification with compatible liṅga, vacana and vibhakti; position is unrestricted.",
                    ))
                    val nominative = agreements.filterTo(mutableSetOf()) { it.vibhakti == Vibhakti.PRATHAMA }
                    if (permitsPredication && nominative.isNotEmpty()) add(NominalAttachment(
                        modifierIndex, headIndex, NominalRelationKind.PREDICATIVE, nominative,
                        lexical.nominalMeanings,
                        "A nominative qualification may predicate a property in a nominal or copular clause.",
                    ))
                }
            }
        }
        val attached = candidates.mapTo(mutableSetOf()) { it.modifier }
        return NominalRelationAnalysis(padas, candidates, padas.indices.filterTo(mutableSetOf()) {
            padas[it].lexicalEntry?.nominalUse == NominalUse.MODIFIER && it !in attached
        }, padas.indices.filterTo(mutableSetOf()) {
            padas[it].lexicalEntry?.nominalUse == NominalUse.ENTITY_OR_MODIFIER
        })
    }
}

/**
 * The one agreement rule for a qualifier and its head (sāmānādhikaraṇya): the same vibhakti and vacana, and a shared
 * liṅga. Clause analysis and execution-time attachment both call it, so they cannot disagree about what agrees.
 */
object NominalAgreementRule {
    /** The modifier's sup readings whose vibhakti and vacana some head reading shares. */
    fun sharedSup(modifier: Collection<dev.panini.core.SupAffix>, head: Collection<dev.panini.core.SupAffix>): Set<dev.panini.core.SupAffix> =
        modifier.filterTo(linkedSetOf()) { m -> head.any { h -> h.vibhakti == m.vibhakti && h.vacana == m.vacana } }

    /** Every attested liṅga-vacana-vibhakti combination the two words share. */
    fun agreements(
        modifier: Collection<dev.panini.core.SupAffix>, modifierLinga: Set<Linga>,
        head: Collection<dev.panini.core.SupAffix>, headLinga: Set<Linga>,
    ): Set<NominalAgreement> {
        val genders = modifierLinga intersect headLinga
        return sharedSup(modifier, head).flatMapTo(linkedSetOf()) { sup -> genders.map { NominalAgreement(it, sup.vacana, sup.vibhakti) } }
    }

    /** A word's liṅga as written: a strī affix settles it, another derivation leaves it unknown, else the lexicon's. */
    fun writtenLinga(pada: SubantaPada): Set<Linga> {
        val stem = pada.pratipadika
        val vikaras = when (stem) {
            is MulaPratipadika -> stem.vikaras
            is SankhyaPratipadika -> stem.vikaras
            is KridantaPratipadika -> stem.vikaras
            is UnadyantaPratipadika -> stem.vikaras
            is SamasaPratipadika -> stem.vikaras
        }
        if (vikaras.lastOrNull()?.isRecognizedStriAffix == true) return setOf(Linga.STRI)
        if (vikaras.isNotEmpty()) return emptySet()
        val lexicalForm = when (stem) {
            is MulaPratipadika -> stem.text
            is SankhyaPratipadika -> stem.semanticValue.word
            else -> return emptySet()
        }
        return StandardPratipadikaLexicon.findPratipadika(lexicalForm)?.linga.orEmpty()
    }

    /** Liṅga evidence that is absent does not contradict; only two known, disjoint sets do. */
    fun lingaCompatible(modifier: Set<Linga>, head: Set<Linga>): Boolean =
        modifier.isEmpty() || head.isEmpty() || modifier.any { it in head }
}
