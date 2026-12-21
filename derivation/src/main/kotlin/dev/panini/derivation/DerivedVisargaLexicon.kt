package dev.panini.derivation

import dev.panini.core.SupAffix
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Vyanjana
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import java.text.Normalizer

/** Forward-verified candidates under an explicit lexicon, not an exhaustive inverse analyzer.
 * The legacy visarga view and full nominal view share the same source derivations.
 * No expected sandhi output participates in construction or lookup. */
class DerivedVisargaLexicon private constructor(
    private val bySurface: Map<String, List<Candidate>>,
    private val nominalBySurface: Map<String, List<NominalCandidate>>,
    private val avyayaBySurface: Map<String, List<AvyayaCandidate>>,
    val failures: List<Failure>,
    val avyayaFailures: List<AvyayaFailure>,
    val entriesWithoutGender: List<PratipadikaEntry>,
    val unresolvedSources: List<UnresolvedSource>,
    /** Stems whose paradigms are derived only when a word asks for them. */
    private val onDemand: OnDemandParadigms? = null,
    private val sandhiEngine: SandhiEngine = SandhiEngine(),
) {
    data class Candidate(val entry: PratipadikaEntry, val request: SubantaDerivationRequest,
        val derivation: DerivationResult, val pada: SandhiEngine.Pada, val source: VisargaSource)
    /** A complete forward nominal proof. Non-visarga words have no visarga source. */
    data class NominalCandidate(val entry: PratipadikaEntry, val request: SubantaDerivationRequest,
        val derivation: DerivationResult, val pada: SandhiEngine.Pada)
    data class AvyayaCandidate(val upadesha: String,
        val derivation: DerivationResult, val pada: SandhiEngine.Pada, val source: String)
    data class PadaCandidate(val derivation: DerivationResult, val pada: SandhiEngine.Pada)
    data class Failure(val request: SubantaDerivationRequest, val errorType: String, val message: String?)
    data class AvyayaFailure(val request: TaddhitaDerivationRequest, val errorType: String, val message: String?)
    data class UnresolvedSource(val request: SubantaDerivationRequest, val derivation: DerivationResult)

    /** Homographic cases/genders retain separate derivations; no first-match source guess. */
    fun candidates(surface: String): List<Candidate> = bySurface[normalized(surface)].orEmpty()
    val surfaces: Set<String> get() = bySurface.keys.toSet()
    fun nominalCandidates(surface: String): List<NominalCandidate> = nominalBySurface[normalized(surface)].orEmpty() +
        onDemand?.forms(surface).orEmpty().mapNotNull { form ->
            val word = sandhiEngine.padaFromDerivation(form.derivation, "lexical-candidate")
            // A visarga whose source the derivation does not show is left out, as in the built lexicon.
            if (word.term.varnas.lastOrNull() != Ayogavaha.VISARGA) NominalCandidate(form.entry, form.request, form.derivation, word)
            else visargaSource(form.derivation, word)?.let { NominalCandidate(form.entry, form.request, form.derivation, word.copy(visargaSource = it)) }
        }
    val nominalSurfaces: Set<String> get() = nominalBySurface.keys.toSet()
    fun avyayaCandidates(surface: String): List<AvyayaCandidate> = avyayaBySurface[normalized(surface)].orEmpty()
    val avyayaSurfaces: Set<String> get() = avyayaBySurface.keys.toSet()
    fun padaCandidates(surface: String): List<PadaCandidate> =
        nominalCandidates(surface).map { PadaCandidate(it.derivation, it.pada) } +
            avyayaCandidates(surface).map { PadaCandidate(it.derivation, it.pada) }

    /** The same lexicon without these stems' proofs and failures, so one build serves a probe too. */
    fun excluding(stems: Set<String>): DerivedVisargaLexicon = if (stems.isEmpty()) this else DerivedVisargaLexicon(
        bySurface.mapValues { (_, list) -> list.filter { it.request.pratipadika !in stems } }.filterValues { it.isNotEmpty() },
        nominalBySurface.mapValues { (_, list) -> list.filter { it.request.pratipadika !in stems } }.filterValues { it.isNotEmpty() },
        avyayaBySurface, failures.filter { it.request.pratipadika !in stems }, avyayaFailures,
        entriesWithoutGender.filter { it.text !in stems },
        unresolvedSources.filter { it.request.pratipadika !in stems }, onDemand, sandhiEngine)

    companion object {
        private fun normalized(text: String) = Normalizer.normalize(text, Normalizer.Form.NFC)

        /** Where the final visarga of [word] comes from, as its own derivation shows; null when it does not. */
        private fun visargaSource(result: DerivationResult, word: SandhiEngine.Pada): VisargaSource? {
            if (word.term.hasRutvaAt(word.term.varnas.lastIndex)) return VisargaSource.ESTABLISHED_RU
            val tail = result.final.terms.last { it.varnas.isNotEmpty() }
            val change = result.final.substitutions.lastOrNull { it.targetId == tail.id }
            return VisargaSource.R.takeIf { change?.sutra == "8.3.15" && change.sourceVarnaIndex == tail.varnas.lastIndex &&
                change.originalVarnas?.getOrNull(tail.varnas.lastIndex) == Vyanjana.RA && change.replacementVarnas == listOf(Ayogavaha.VISARGA) }
        }

        fun build(entries: Collection<PratipadikaEntry>,
            nominalEngine: SubantaEngine = SubantaEngine(), sandhiEngine: SandhiEngine = SandhiEngine(),
            avyayaRequests: Collection<TaddhitaDerivationRequest> = emptyList(),
            ganaAvyayaUpadeshas: Collection<String> = emptyList(),
            taddhitaEngine: TaddhitaEngine = TaddhitaEngine(),
            parallel: Boolean = false,
            /** More stems, whose forms are derived when a word asks for them; [surfaces] does not list those forms. */
            onDemand: Collection<PratipadikaEntry> = emptyList(),
            /** Kṛt stems with an upasarga, worked out for the word that asks. */
            prefixed: PrefixedKrdantas? = null): DerivedVisargaLexicon {
            val index = mutableMapOf<String, MutableList<Candidate>>()
            val nominalIndex = mutableMapOf<String, MutableList<NominalCandidate>>()
            val avyayaIndex = mutableMapOf<String, MutableList<AvyayaCandidate>>()
            val failures = mutableListOf<Failure>()
            val avyayaFailures = mutableListOf<AvyayaFailure>()
            val unresolved = mutableListOf<UnresolvedSource>()
            val requests = entries.distinct().flatMap { entry ->
                entry.linga.flatMap { linga -> SupAffix.entries.map { affix -> entry to SubantaDerivationRequest(entry.text, affix.vibhakti,
                    affix.vacana, linga, stemFormation = entry.stemFormation, pratipadikaUpadesha = entry.upadesha) } }
            }
            // Each request derives independently. In parallel every thread has its own engines; results are
            // merged in request order, so the lexicon is identical to a serial build.
            val engines = ThreadLocal.withInitial { SubantaEngine() to SandhiEngine() }
            fun derive(request: SubantaDerivationRequest): Result<List<Pair<DerivationResult, SandhiEngine.Pada>>> = runCatching {
                val (nominal, sandhi) = if (parallel) engines.get() else nominalEngine to sandhiEngine
                nominal.deriveAll(request).map { it to sandhi.padaFromDerivation(it, "lexical-candidate") }
            }
            val derived = if (parallel) requests.parallelStream().map { derive(it.second) }.toList() else requests.map { derive(it.second) }
            for ((position, pair) in requests.withIndex()) {
                val (entry, request) = pair
                run {
                    try {
                        for ((result, word) in derived[position].getOrElse { error -> throw (error as? RuntimeException ?: throw error) }) {
                            if (word.term.varnas.lastOrNull() != Ayogavaha.VISARGA) {
                                nominalIndex.getOrPut(normalized(word.term.surface)) { mutableListOf() } +=
                                    NominalCandidate(entry, request, result, word)
                                continue
                            }
                            val source = visargaSource(result, word)
                            if (source == null) {
                                unresolved += UnresolvedSource(request, result)
                                continue
                            }
                            val candidate = Candidate(entry, request, result, word.copy(visargaSource = source), source)
                            index.getOrPut(normalized(word.term.surface)) { mutableListOf() } += candidate
                            nominalIndex.getOrPut(normalized(word.term.surface)) { mutableListOf() } +=
                                NominalCandidate(entry, request, result, candidate.pada)
                        }
                    } catch (error: RuntimeException) {
                        failures += Failure(request, error::class.simpleName ?: "RuntimeException", error.message)
                    }
                }
            }
            for (request in avyayaRequests.distinct()) {
                try {
                    val result = taddhitaEngine.derive(request)
                    val pada = sandhiEngine.padaFromDerivation(result, "avyaya-${request.pratipadika}")
                    avyayaIndex.getOrPut(normalized(pada.term.surface)) { mutableListOf() } +=
                        AvyayaCandidate(request.pratipadika, result, pada, DeclaredAvyayaDerivations.source)
                } catch (error: RuntimeException) {
                    avyayaFailures += AvyayaFailure(request,
                        error::class.simpleName ?: "RuntimeException", error.message)
                }
            }
            for (upadesha in ganaAvyayaUpadeshas.distinct()) {
                require(dev.panini.ganapatha.SvaradiGana.contains(upadesha)) {
                    "$upadesha is not an attested member of the existing svarādi gaṇa."
                }
                val request = SubantaDerivationRequest(upadesha, dev.panini.core.Vibhakti.PRATHAMA,
                    dev.panini.core.Vacana.EKAVACANA, dev.panini.core.Linga.PUMS,
                    pratipadikaUpadesha = upadesha)
                try {
                    val result = nominalEngine.derive(request)
                    require(result.applications.map { it.sutra }.containsAll(listOf("1.1.37", "2.4.82")))
                    val rawPada = sandhiEngine.padaFromDerivation(result, "svaradi-$upadesha")
                    val tail = result.final.terms.last { it.varnas.isNotEmpty() }
                    val finalChange = result.final.substitutions.lastOrNull { it.targetId == tail.id }
                    val source = VisargaSource.R.takeIf {
                        rawPada.term.varnas.lastOrNull() == Ayogavaha.VISARGA &&
                            finalChange?.sutra == "8.3.15" &&
                            finalChange.sourceVarnaIndex == tail.varnas.lastIndex &&
                            finalChange.originalVarnas?.getOrNull(tail.varnas.lastIndex) == Vyanjana.RA &&
                            finalChange.replacementVarnas == listOf(Ayogavaha.VISARGA)
                    }
                    val pada = rawPada.copy(visargaSource = source)
                    avyayaIndex.getOrPut(normalized(pada.term.surface)) { mutableListOf() } +=
                        AvyayaCandidate(upadesha, result, pada, DeclaredSvaradiAvyayas.source)
                } catch (error: RuntimeException) {
                    failures += Failure(request, error::class.simpleName ?: "RuntimeException", error.message)
                }
            }
            return DerivedVisargaLexicon(index.mapValues { it.value.toList() },
                nominalIndex.mapValues { it.value.toList() }, avyayaIndex.mapValues { it.value.toList() },
                failures.toList(), avyayaFailures.toList(),
                entries.filter { it.linga.isEmpty() }.distinct(), unresolved.toList(),
                entries.map { it.text }.toSet().let { known -> onDemand.filter { it.text !in known } }.takeIf { it.isNotEmpty() || prefixed != null }
                    ?.let { held -> OnDemandParadigms(held) { word -> prefixed?.stemsFor(word).orEmpty() } }, sandhiEngine)
        }
    }
}
