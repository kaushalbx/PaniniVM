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
    /** Tried only for a word nothing else here accounts for: compounds of the stems, and तसि (5.4.45) after one. */
    private val compounds: ((String) -> List<OnDemandParadigms.Form>)? = null,
    private val tasiStems: Set<String> = emptySet(),
) {
    private val further = java.util.concurrent.ConcurrentHashMap<String, List<PadaCandidate>>()

    private fun furtherCandidates(surface: String): List<PadaCandidate> {
        val word = normalized(surface)
        if (compounds == null || !word.endsWith('ः')) return emptyList()
        // A svarādi word in र् (प्रातर्, पुनर्) is that word, never a compound that happens to be written like it.
        if (dev.panini.ganapatha.SvaradiGana.contains(word.dropLast(1) + "र्")) return emptyList()
        return further.getOrPut(word) {
            // 5.4.42, 5.4.43: बहुशः, अल्पशः, पादशः.
            val shas = if (!word.endsWith("शः")) emptyList() else listOfNotNull(runCatching {
                val result = TaddhitaEngine().deriveShas(word.removeSuffix("शः"))
                val pada = sandhiEngine.padaFromDerivation(result, "lexical-candidate")
                pada.takeIf { normalized(it.term.surface) == word }?.let { visargaSource(result, it) }?.let { PadaCandidate(result, pada.copy(visargaSource = it)) }
            }.getOrNull())
            val stem = word.removeSuffix("तः")
            val tasi = if (stem == word) emptyList() else listOf(stem, stem + "न्").filter { it in tasiStems }.mapNotNull { base -> runCatching {
                val result = TaddhitaEngine().derive(TaddhitaDerivationRequest(base, DerivationalMeaning.APADANA))
                val pada = sandhiEngine.padaFromDerivation(result, "lexical-candidate")
                pada.takeIf { normalized(it.term.surface) == word }?.let { visargaSource(result, it) }?.let { PadaCandidate(result, pada.copy(visargaSource = it)) }
            }.getOrNull() }
            // इतस्ततः: two adverbs in तसिल् said together, each a word of its own; the last one's स् is the visarga.
            val pair = avyayaBySurface.filterKeys { it.length < word.length && word.endsWith(it) && it.endsWith("तः") }.flatMap { (last, candidates) ->
                if (avyayaBySurface.keys.none { it.endsWith("तः") && it.dropLast(1) + "स्" + last == word }) emptyList()
                else candidates.mapNotNull { found -> visargaSource(found.derivation, found.pada)?.let { PadaCandidate(found.derivation, found.pada.copy(visargaSource = it), respelled = true) } } }
            shas + tasi + pair + compounds.invoke(word).mapNotNull { form ->
                val pada = sandhiEngine.padaFromDerivation(form.derivation, "lexical-candidate")
                visargaSource(form.derivation, pada)?.let { PadaCandidate(form.derivation, pada.copy(visargaSource = it)) }
            }.distinctBy { listOf(it.pada.term.varnas, it.pada.rupa, it.pada.visargaSource) }
        }
    }

    data class Candidate(val entry: PratipadikaEntry, val request: SubantaDerivationRequest,
        val derivation: DerivationResult, val pada: SandhiEngine.Pada, val source: VisargaSource)
    /** A complete forward nominal proof. Non-visarga words have no visarga source. */
    data class NominalCandidate(val entry: PratipadikaEntry, val request: SubantaDerivationRequest,
        val derivation: DerivationResult, val pada: SandhiEngine.Pada)
    data class AvyayaCandidate(val upadesha: String,
        val derivation: DerivationResult, val pada: SandhiEngine.Pada, val source: String)
    /** [respelled]: the word was written in another licensed spelling than the derived form (संदेहः for सन्देहः, कर्त्तव्यः for कर्तव्यः), which it keeps. */
    data class PadaCandidate(val derivation: DerivationResult, val pada: SandhiEngine.Pada, val respelled: Boolean = false)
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
        known(surface).ifEmpty { furtherCandidates(surface) }.ifEmpty {
            plainSpelling(normalized(surface)).takeIf { compounds != null && surface.endsWith('ः') && it != normalized(surface) }
                ?.let { plain -> known(plain).ifEmpty { furtherCandidates(plain) } }.orEmpty().map { it.copy(respelled = true) }
        }

    private fun known(surface: String): List<PadaCandidate> = nominalCandidates(surface).map { PadaCandidate(it.derivation, it.pada) } +
        avyayaCandidates(surface).map { PadaCandidate(it.derivation, it.pada) }

    /** The same lexicon without these stems' proofs and failures, so one build serves a probe too. */
    fun excluding(stems: Set<String>): DerivedVisargaLexicon = if (stems.isEmpty()) this else DerivedVisargaLexicon(
        bySurface.mapValues { (_, list) -> list.filter { it.request.pratipadika !in stems } }.filterValues { it.isNotEmpty() },
        nominalBySurface.mapValues { (_, list) -> list.filter { it.request.pratipadika !in stems } }.filterValues { it.isNotEmpty() },
        avyayaBySurface, failures.filter { it.request.pratipadika !in stems }, avyayaFailures,
        entriesWithoutGender.filter { it.text !in stems },
        unresolvedSources.filter { it.request.pratipadika !in stems }, onDemand, sandhiEngine, compounds, tasiStems)

    companion object {
        private val NASALS = mapOf('ङ' to "कखगघङ", 'ञ' to "चछजझञ", 'ण' to "टठडढण", 'न' to "तथदधन", 'म' to "पफबभम").flatMap { (nasal, stops) -> stops.map { it to nasal } }.toMap()

        /**
         * The spelling the derivations give: the class nasal for an anusvāra before a stop or a nasal (8.4.58, 8.4.59: सन्न्यास), a consonant after र् single (8.4.46 doubles it by
         * option, and 8.4.53 makes र्ध्ध र्द्ध), and no avagraha.
         */
        internal fun plainSpelling(word: String): String {
            val text = word.replace("ऽ", "")
            val nasal = buildString { text.forEachIndexed { i, c -> val by = NASALS[text.getOrNull(i + 1)]; if (c == 'ं' && by != null) append(by).append('्') else append(c) } }
            return Regex("र्(.)्(.)").replace(nasal) { m -> val (a, b) = m.destructured
                if (a == b || listOf("क" to "ख", "ग" to "घ", "च" to "छ", "ज" to "झ", "ट" to "ठ", "ड" to "ढ", "त" to "थ", "द" to "ध", "प" to "फ", "ब" to "भ").any { it == a to b }) "र्$b" else m.value }
        }

        private fun normalized(text: String) = Normalizer.normalize(text, Normalizer.Form.NFC)

        /** Where the final visarga of [word] comes from, as its own derivation shows; null when it does not. */
        private fun visargaSource(result: DerivationResult, word: SandhiEngine.Pada): VisargaSource? {
            if (word.term.hasRutvaAt(word.term.varnas.lastIndex)) return VisargaSource.ESTABLISHED_RU
            val tail = result.final.terms.last { it.varnas.isNotEmpty() }
            // A change elsewhere in the word may come after it: अन्तः has 8.4.58 on its न् last.
            val change = result.final.substitutions.lastOrNull { it.targetId == tail.id && it.sourceVarnaIndex == tail.varnas.lastIndex }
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
            prefixed: PrefixedKrdantas? = null,
            /** Also compounds and negations of all these stems, and तसि after them, for a word that is none of them. */
            compounds: Boolean = false): DerivedVisargaLexicon {
            val index = mutableMapOf<String, MutableList<Candidate>>()
            val nominalIndex = mutableMapOf<String, MutableList<NominalCandidate>>()
            val avyayaIndex = mutableMapOf<String, MutableList<AvyayaCandidate>>()
            val failures = mutableListOf<Failure>()
            val avyayaFailures = mutableListOf<AvyayaFailure>()
            val unresolved = mutableListOf<UnresolvedSource>()
            val requests = entries.distinct().flatMap { entry ->
                entry.linga.flatMap { linga -> SupAffix.entries.map { affix -> entry to SubantaDerivationRequest(entry.text, affix.vibhakti,
                    affix.vacana, linga, stemFormation = entry.stemFormation, pratipadikaUpadesha = entry.upadesha,
                    sourceSuffixUpadeshas = entry.madeWith, sourceDhatuId = entry.madeFrom) } }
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
                    val finalChange = result.final.substitutions.lastOrNull { it.targetId == tail.id && it.sourceVarnaIndex == tail.varnas.lastIndex }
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
                // A stem with a case form that could not be built is asked for on demand, where only that form is missing.
                (failures.map { it.request.pratipadika } + unresolved.map { it.request.pratipadika }).toSet().let { partial ->
                    // A gaṇa names बाल without its gender; the list that gives the gender then supplies the paradigm.
                    // A list may have one more gender (मित्र, the sun, beside मित्र, a friend), so genders are compared too.
                    val known = entries.filter { it.text !in partial }.flatMap { entry -> entry.linga.map { entry.text to it } }.toSet()
                    (onDemand.filter { entry -> entry.upadesha != entry.text || entry.linga.any { entry.text to it !in known } } + entries.filter { it.text in partial }).takeIf { it.isNotEmpty() || prefixed != null }
                        ?.let { held -> OnDemandParadigms(held) { word -> prefixed?.stemsFor(word).orEmpty() } }
                }, sandhiEngine,
                if (compounds) TaddhitaStems(entries + onDemand).let { made -> CompoundStems(entries + onDemand, made::isStem) { word -> prefixed?.stemsFor(word).orEmpty() }.let { stems ->
                    val taddhitas = OnDemandParadigms(emptyList()) { word -> made.stemsFor(word) }
                    val joined = OnDemandParadigms(emptyList()) { word -> stems.stemsFor(word) }
                    val forms: (String) -> List<OnDemandParadigms.Form> = { word -> taddhitas.forms(word).ifEmpty { joined.forms(word) } }
                    forms } } else null,
                if (compounds) (entries + onDemand).map { normalized(it.text) }.toSet() else emptySet())
        }
    }
}
