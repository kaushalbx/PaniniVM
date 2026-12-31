package dev.panini

import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.Prayoga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.phitsutra.PhitArtha
import dev.panini.phitsutra.PhitWord
import dev.panini.unadipatha.UnadiDerivationEngine

internal object DerivationCliCommands {
    fun paradigm(args: List<String>): List<String> {
        val stem = args.getOrNull(0) ?: error("Usage: --paradigm राम")
        return SubantaEngine().deriveSupportedParadigm(stem).surfaces.map { (affix, surface) ->
            "${affix.vibhakti} ${affix.vacana}: $surface"
        }
    }

    fun nominal(args: List<String>): List<String> {
        val stem = args.getOrNull(0) ?: error("Usage: --derive राम SASTHI BAHUVACANA")
        val vibhakti = CliArgumentParsers.vibhakti(args.getOrNull(1) ?: error("Missing vibhakti."))
        val vacana = CliArgumentParsers.vacana(args.getOrNull(2) ?: error("Missing vacana."))
        val result = SubantaEngine().derive(SubantaDerivationRequest(stem, vibhakti, vacana))
        return buildList {
            add("$vibhakti $vacana: ${result.final.surface}")
            DerivationTraceRenderer.appendTo(this, result, includeRole = true)
        }
    }

    fun karaka(args: List<String>): List<String> {
        val stem = args.getOrNull(0) ?: error("Usage: --derive-karaka <pratipadika> <karaka> <vacana> <dhatu> [prayoga] [--implied-object]")
        val karaka = CliArgumentParsers.karaka(args.getOrNull(1) ?: error("Missing karaka."))
        val vacana = CliArgumentParsers.vacana(args.getOrNull(2) ?: error("Missing vacana."))
        val dhatu = args.getOrNull(3) ?: error("Missing dhatu.")
        val options = args.drop(4)
        require(options.count { it == "--implied-object" } <= 1) { "Duplicate --implied-object option." }
        require(options.none { it.startsWith("--") && it != "--implied-object" }) { "Unknown kāraka derivation option." }
        val positional = options.filterNot { it == "--implied-object" }
        require(positional.size <= 1) { "Expected at most one prayoga." }
        val prayoga = positional.singleOrNull()?.let(CliArgumentParsers::prayoga) ?: Prayoga.KARTARI
        val result = SubantaEngine().deriveFromKaraka(
            KarakaSubantaDerivationRequest(
                pratipadika = stem,
                karaka = karaka,
                vacana = vacana,
                dhatu = dhatu,
                prayoga = prayoga,
                intendedObject = if ("--implied-object" in options) dev.panini.analysis.IntendedObject.Implied else null,
            ),
        )
        return buildList {
            add("${requireNotNull(result.initial.context.rupa.vibhakti)} $vacana: ${result.final.surface}")
            result.karakaResolution?.let { resolution ->
                add("Semantic Karaka Resolution Trace:")
                resolution.evidence.forEach { add("  ${it.sutra} — ${it.reason} (${it.text})") }
            }
            DerivationTraceRenderer.appendTo(this, result, includeRole = true)
        }
    }

    /** The accents of an underived stem by the Phiṭsūtras; after it come its genders and what it means, as the names of [Linga] and [PhitArtha]. */
    fun accent(args: List<String>): List<String> {
        val text = args.firstOrNull() ?: error("Usage: --accent <stem> [PUMS|STRI|NAPUMSAKA]... [${PhitArtha.entries.joinToString("|")}]... [--veda]")
        val said = args.drop(1).filter { it != "--veda" }
        val lingas = said.mapNotNull { name -> Linga.entries.find { it.name == name } }.toSet()
        val arthas = said.filter { name -> Linga.entries.none { it.name == name } }
            .map { name -> PhitArtha.entries.find { it.name == name } ?: error("'$name' is neither a gender nor a meaning the Phiṭsūtras ask for: ${PhitArtha.entries.joinToString()}") }.toSet()
        return WordAccent().stem(PhitWord(text, lingas, arthas, "--veda" in args)).map { form -> "${form.marked()}  ${form.applications.joinToString { "${it.sutra} ${it.trace}" }}" }
    }

    /** A PVM sentence, or every sentence of a file, with the accents of its words, then each word with the rules that give its accent. After it come the names of what is meant. */
    fun accents(args: List<String>): List<String> {
        val source = args.firstOrNull() ?: error("Usage: --accents \"देवदत्त + सुँ पचँ + लट् + तिप् ।\"|file.pvm [${dev.panini.execution.SentenceAccents.names.joinToString("|")}]...")
        val file = java.io.File(source).takeIf { source.endsWith(".pvm") }
        val meant = dev.panini.execution.SentenceAccents.meant(args.drop(1))
        return dev.panini.execution.SentenceAccents.of(file?.readText() ?: source, meant).flatMap { sentence ->
            listOf(sentence.marked) + sentence.words.map { "  ${it.marked}  ${it.reason}" } }
    }

    fun unadi(args: List<String>): List<String> {
        val dhatu = args.getOrNull(0) ?: error("Usage: --derive-unadi <dhatu> <pratyaya>")
        val pratyaya = args.getOrNull(1) ?: error("Usage: --derive-unadi <dhatu> <pratyaya>")
        val result = UnadiDerivationEngine.derive(dhatu, pratyaya)
        return buildList {
            add("=== Uṇādi Derivation Tracing for ($dhatu + $pratyaya) ===")
            add("Initial State: ${result.initial.terms.joinToString(" + ") { it.surface }}")
            add("Final Derived Surface: ${result.final.surface}")
            DerivationTraceRenderer.appendTo(this, result, includeRole = true)
        }
    }

    fun verb(args: List<String>): List<String> {
        val dhatu = args.getOrNull(0) ?: error("Usage: --verb भू [LAT|LRT|LOT|LANG|LING] [EKAVACANA|DVIVACANA|BAHUVACANA]")
        val requestedLakara = args.getOrNull(1)?.let(CliArgumentParsers::lakaraOrNull)
        val lakara = requestedLakara ?: Lakara.LAT
        val vacana = args.getOrNull(if (requestedLakara == null) 1 else 2)?.let(CliArgumentParsers::vacana) ?: Vacana.EKAVACANA
        val result = TingantaEngine().derive(TingantaDerivationRequest(dhatu, vacana, lakara = lakara))
        return buildList {
            add("$dhatu: ${result.final.surface}")
            DerivationTraceRenderer.appendTo(this, result)
        }
    }
}
