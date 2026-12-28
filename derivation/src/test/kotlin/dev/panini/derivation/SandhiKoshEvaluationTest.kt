package dev.panini.derivation

import java.io.File
import java.text.Normalizer

/** Explicit corpus benchmark runner; deliberately not part of the JUnit test suite. */
object SandhiKoshEvaluationRunner {
    private fun normalized(value: String) = Normalizer.normalize(value.trim(), Normalizer.Form.NFC)
    // Spacing and the shaping controls ZWNJ/ZWJ (U+200C/U+200D) only choose how a cluster is drawn;
    // neither carries a sound, so the loose match ignores both. Exact NFC matching keeps them.
    private fun compact(value: String) = normalized(value).filterNot { it.isWhitespace() || it == '‌' || it == '‍' }
    /** A consonant written with virāma before a separate vowel (तद् अपि) has the sounds of the joined spelling (तदपि). */
    private fun sounds(value: String): String {
        val text = compact(value)
        return buildString {
            for (c in text) {
                val sign = VOWEL_SIGNS[c]
                if (sign != null && lastOrNull() == '्') { deleteCharAt(lastIndex); append(sign) } else append(c)
            }
        }
    }
    private val VOWEL_SIGNS = mapOf('अ' to "", 'आ' to "ा", 'इ' to "ि", 'ई' to "ी", 'उ' to "ु", 'ऊ' to "ू", 'ऋ' to "ृ", 'ॠ' to "ॄ",
        'ए' to "े", 'ऐ' to "ै", 'ओ' to "ो", 'औ' to "ौ")
    /** Avagraha is an editor's sign for a vowel that sandhi has taken away; it has no sound of its own. Counted apart from the pass count. */
    private fun withoutAvagraha(value: String) = sounds(value.replace("ऽ", ""))
    private fun csv(value: Any?) = "\"" + value.toString().replace("\"", "\"\"") + "\""

    @JvmStatic
    fun main(args: Array<String>) {
        val basePath = System.getProperty("sandhikosh.evaluation.dir")
            ?: error("External corpus evaluation requires sandhikosh.evaluation.dir")
        // Several corpora (comma-separated) and both modes share one lexicon, which takes most of the time to build.
        val bases = basePath.split(',').map { File(it.trim()) }
        val lexicalPolicy = System.getProperty("sandhikosh.lexical.analysis", "none")
        require(lexicalPolicy in setOf("none", "declared")) { "Unknown lexical analysis policy: $lexicalPolicy" }
        // Dhātu and pratyaya names enter only when their whole paradigm forward-derives and every
        // visarga has a proven source; the rest are counted, not silently used or dropped.
        val started = System.nanoTime()
        fun seconds() = (System.nanoTime() - started) / 1_000_000_000
        val names = if (lexicalPolicy == "declared") (DhatuPratyayaNamePratipadikas.entries() + GanaPratipadikas.entries() + GhanPratipadikas.entries()).distinctBy { it.text } else emptyList()
        val fixed = if (lexicalPolicy == "declared") (dev.panini.derivation.lexicon.PaninianPratipadikaLexicon.declaredPratipadikas() +
            PratyaharaNamePratipadikas.entries()).distinctBy { it.text } else emptyList()
        println("SANDHIKOSH TIMING names listed at ${seconds()}s")
        // One build derives every paradigm once; incomplete names are then removed, never declared stems.
        val prefixed = if (lexicalPolicy == "declared") PrefixedKrdantas() else null
        val built = if (lexicalPolicy == "declared") DerivedVisargaLexicon.build(
            (fixed + names.filter { name -> fixed.none { it.text == name.text } }).distinctBy { it.text },
            avyayaRequests = DeclaredAvyayaDerivations.requests,
            ganaAvyayaUpadeshas = DeclaredSvaradiAvyayas.upadeshas, parallel = true,
            // The क्तिन् nouns and भावे क्त stems are too many to build whole; their forms are derived when a row asks.
            // So are the 8,000 ordinary nouns of a published list, taken whole and not picked from these rows.
            // So are the participles and the kṛt stems with an upasarga (उपस्थितः, स्वीकारः).
            onDemand = KrdantaBhavaPratipadikas.entries() + prefixed!!.participles() + ShabdaPratipadikas.entries() + TaughtAdjectives.entries() + NipatanaPratipadikas.entries() + DhatuPratyayaNamePratipadikas.wordNames() + ordinals(), prefixed = prefixed, compounds = true) else null
        val fixedTexts = fixed.map { it.text }.toSet()
        val incomplete = built?.let { lexicon ->
            (lexicon.failures.map { it.request.pratipadika } + lexicon.unresolvedSources.map { it.request.pratipadika }).toSet()
        }.orEmpty() - fixedTexts
        if (names.isNotEmpty()) println("SANDHIKOSH NAMES admitted=${names.count { it.text !in incomplete }} incomplete=${incomplete.size}")
        val lexicon = built?.excluding(incomplete)
        println("SANDHIKOSH TIMING lexicon built at ${seconds()}s")
        check(lexicon == null || (lexicon.failures.isEmpty() && lexicon.avyayaFailures.isEmpty() &&
            lexicon.unresolvedSources.isEmpty())) {
            "Declared lexical analysis has incomplete derivations; not silently continuing"
        }
        val modes = when (val mode = System.getProperty("sandhikosh.alternatives", "false")) { "both" -> listOf(false, true); else -> listOf(mode.toBoolean()) }
        val endpoint = SpeechBoundary.valueOf(System.getProperty("sandhikosh.final.boundary", "AVASANA"))
        for (base in bases) {
            val records = TestJsonParser.parse(File(base, "cases.json").readText()) as List<*>
            val evaluators = ThreadLocal.withInitial { SandhiSequenceEvaluator(lexicon = lexicon) }
            // Rows do not depend on each other; the reports are written in row order.
            val pool = java.util.concurrent.ForkJoinPool(System.getProperty("sandhikosh.threads", "8").toInt())
            val count = java.util.concurrent.atomic.AtomicInteger()
            val evaluated = try {
                pool.submit(java.util.concurrent.Callable { records.parallelStream().map { row ->
                    modes.map { alternatives -> evaluate(row as Map<*, *>, evaluators.get(), alternatives, endpoint) }.also {
                        count.incrementAndGet().let { n -> if (n % 1000 == 0) println("SANDHIKOSH TIMING ${base.name} $n/${records.size} at ${seconds()}s") }
                    }
                }.toList() }).get()
            } finally { pool.shutdown() }
            modes.forEachIndexed { mode, alternatives -> report(base, records, evaluated.map { it[mode] }, lexicon, lexicalPolicy, alternatives, endpoint) }
        }
    }

    /** चतुर्थ, अष्टम, द्वादश, शततम: the ordinals 5.2.48–5.2.58 make, and the numerals त्रि and चतुर्. */
    private fun ordinals(): List<dev.panini.vyakaranam.lexicon.PratipadikaEntry> {
        val both = setOf(dev.panini.core.Linga.PUMS, dev.panini.core.Linga.NAPUMSAKA)
        val deriver = dev.panini.sankhya.PuranaSankhyaDeriver(dev.panini.sankhya.CardinalSankhyaDeriver())
        return ((1L..100L).flatMap { n -> deriver.deriveVariants(n).map { it.final.surface } } + listOf("त्रि", "चतुर्")).distinct().map { dev.panini.vyakaranam.lexicon.PratipadikaEntry(it, both) }
    }

    private sealed interface Evaluated
    private object Skipped : Evaluated
    private class Failed(val error: Exception) : Evaluated
    /** What the report needs of a row, so that no derivation is held once the row is done. */
    private class Done(val analyzed: Int, val surfaces: List<String>, val actual: String, val terminal: Boolean, val sutras: List<String>,
        val nominalProofs: String, val boundary: String) : Evaluated

    private fun evaluate(record: Map<*, *>, evaluator: SandhiSequenceEvaluator, alternatives: Boolean, endpoint: SpeechBoundary): Evaluated {
        val expected = record["expected"] as String
        val parts = (record["split"] as String).split('+').map(String::trim)
        if (expected.isBlank() || parts.size < 2 || parts.any(String::isBlank)) return Skipped
        return try {
            val analyzed = parts.count { evaluator.candidates(it).isNotEmpty() }
            val outcomes = evaluator.evaluate(parts, alternatives, finalBoundary = endpoint, soundsOnly = true)
            val selected = outcomes.firstOrNull { normalized(it.surface) == normalized(expected) }
                ?: outcomes.firstOrNull { sounds(it.surface) == sounds(expected) } ?: outcomes.first()
            // The evaluator checks every boundary result is FINAL; the selected proof is re-derived once.
            val steps = selected.steps
            val nominalProofs = selected.inputs.filter { it.sourceDerivation != null }.joinToString("; ") { pada ->
                "${pada.term.surface}:${pada.term.upadesha}:${pada.rupa.vibhakti}:${pada.rupa.vacana}:" +
                    requireNotNull(pada.sourceDerivation).applications.joinToString(" ") { it.sutra }
            }
            val boundary = if (parts.size == 2) {
                val initial = steps.first().initial
                "${initial.terms.first().varnas.lastOrNull()} + ${initial.terms.last().varnas.firstOrNull()}"
            } else "MULTIPART(${parts.size})"
            Done(analyzed, outcomes.map { it.surface }.distinct(), selected.surface, steps.all { it.final.stage == DerivationStage.FINAL },
                steps.flatMap { result -> result.applications.map { it.sutra } }, nominalProofs, boundary)
        } catch (e: Exception) { Failed(e) }
    }

    private fun report(base: File, records: List<*>, evaluated: List<Evaluated>, lexicon: DerivedVisargaLexicon?, lexicalPolicy: String,
        alternatives: Boolean, endpoint: SpeechBoundary) {
        val suffix = (if (alternatives) "-alternatives" else "-sequence") +
            (if (lexicon != null) "-declared-lexicon" else "") +
            (if (endpoint == SpeechBoundary.AVASANA) "-avasana" else "")
        var pass = 0; var fail = 0; var errors = 0; var skipped = 0; var exact = 0
        var respelled = 0; var bareOfAvagraha = 0
        var analyzedRows = 0; var analyzedWordOccurrences = 0
        val failureCounts = mutableMapOf<String, Int>()
        val failureExamples = mutableMapOf<String, MutableList<String>>()
        val errorExamples = mutableMapOf<String, MutableList<String>>()
        val provenanceFailures = mutableListOf<String>()
        File(base, "results$suffix.csv").bufferedWriter(Charsets.UTF_8).use { out ->
            out.appendLine(listOf("sheet","row","id","type","split","expected","actual","status","exact_match","all_steps_final","sutras","error","nominal_proofs").joinToString(","))
            records.forEachIndexed { index, raw ->
                val record = raw as Map<*, *>
                val expected = record["expected"] as String
                val split = record["split"] as String
                val parts = split.split('+').map(String::trim)
                var actual = ""; var status = ""; var error = ""; var terminal = true
                val sutras = mutableListOf<String>()
                var nominalProofs = ""
                when (val outcome = evaluated[index]) {
                    is Skipped -> { status = "SKIPPED"; skipped++ }
                    is Done -> {
                        if (outcome.analyzed > 0) analyzedRows++
                        analyzedWordOccurrences += outcome.analyzed
                        actual = outcome.actual; terminal = outcome.terminal; sutras += outcome.sutras; nominalProofs = outcome.nominalProofs
                        if (outcome.surfaces.any { normalized(it) == normalized(expected) }) exact++
                        if (outcome.surfaces.any { withoutAvagraha(it) == withoutAvagraha(expected) }) bareOfAvagraha++
                        if (outcome.surfaces.any { sounds(it) == sounds(expected) }) {
                            status = "PASS"; pass++
                            if (outcome.surfaces.none { compact(it) == compact(expected) }) respelled++
                        } else {
                            status = "FAIL"; fail++
                            if (outcome.analyzed > 0) provenanceFailures +=
                                "row=${record["row"]} analyzed=${outcome.analyzed}/${parts.size} $split | expected=$expected | actual=$actual | proofs=$nominalProofs | sutras=${sutras.joinToString(" ")}"
                            val key = "${record["type"]}: ${outcome.boundary}"
                            failureCounts[key] = failureCounts.getOrDefault(key, 0) + 1
                            val examples = failureExamples.getOrPut(key) { mutableListOf() }
                            if (examples.size < 4) examples += "row=${record["row"]} $split | expected=$expected | actual=$actual | sutras=${sutras.joinToString(" ")}"
                        }
                    }
                    is Failed -> {
                        val e = outcome.error
                        status = "ERROR"; errors++; error = "${e.javaClass.simpleName}: ${e.message}"
                        val category = if (e is SandhiSequenceEvaluator.InvalidPadaInput)
                            "INVALID_PADA_INPUT" else "DERIVATION_RUNTIME: ${e.javaClass.simpleName}"
                        errorExamples.getOrPut(category) { mutableListOf() }
                            .add("row=${record["row"]} $split | error=${error.take(600)}")
                    }
                }
                out.appendLine(listOf(record["sheet"],record["row"],record["id"],record["type"],split,expected,actual,status,
                    normalized(actual) == normalized(expected),terminal,sutras.joinToString(" "),error,nominalProofs).joinToString(",", transform=::csv))
            }
        }
        val summary = "total=${records.size} pass=$pass fail=$fail errors=$errors skipped=$skipped exact=$exact respelled=$respelled without_avagraha=$bareOfAvagraha" +
            (if (lexicon != null) " lexical_policy=$lexicalPolicy analyzed_rows=$analyzedRows analyzed_word_occurrences=$analyzedWordOccurrences" else "")
        File(base,"summary$suffix.txt").writeText(summary)
        File(base,"provenance-failures$suffix.txt").writeText(
            "Failed rows with at least one forward-derived lexical proof. This is an evidence inventory, not an assertion that every input or the expected form is correct.\n" +
                provenanceFailures.joinToString("\n"))
        File(base,"failure-groups$suffix.txt").writeText(failureCounts.entries.sortedByDescending { it.value }
            .joinToString("\n\n") { (key, count) -> "$key: $count\n${failureExamples.getValue(key).joinToString("\n")}" })
        File(base,"error-groups$suffix.txt").writeText(errorExamples.entries.joinToString("\n\n") {
            (type, examples) -> "$type: ${examples.size}\n${examples.joinToString("\n")}"
        })
        println("SANDHIKOSH FINAL $summary")
    }
}
