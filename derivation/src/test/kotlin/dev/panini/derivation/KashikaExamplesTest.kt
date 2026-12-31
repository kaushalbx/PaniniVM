package dev.panini.derivation

import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/** Examples and counter-examples of the Kāśikā that no other test has: kashika_sandhi.txt and kashika_forms.txt. */
class KashikaExamplesTest {
    private val sandhi = SandhiEngine()
    private val rows = rowsOf("sandhi")
    private val forms = rowsOf("forms")

    private fun rowsOf(name: String) = checkNotNull(javaClass.getResource("/form-benchmark/kashika_$name.txt")).readText().lines()
        .filter { it.isNotBlank() && !it.startsWith("#") }.map { it.trim() }

    private fun check(kinds: String, rows: List<String> = this.rows) {
        val chosen = rows.filter { it.split("|")[1] in kinds.map(Char::toString) }
        val wrong = chosen.parallelStream().map { row ->
            val (_, kind, made, forms) = row.split("|")
            val given = runCatching { when (kind) {
                "S" -> words(made)
                "C" -> compound(made)
                // T with a sense and what else is meant: अन्तिक =ATISHAYANA, प्रग =TATRA_BHAVA :CHANDAS.
                "T" -> if (" =" in made) made.split(" ").let { TaddhitaEngine().deriveAll(TaddhitaDerivationRequest(it[0], DerivationalMeaning.valueOf(it[1].drop(1)), it.meant())).map { made -> made.final.surface }.toSet() } else made.split(" ").let { StatedAffixes.taddhita(it[0], it[1], it.drop(2).toSet()).map { it.stem }.toSet() }
                // W: a root, its upasargas before it with ">", its upapada with "-", and a stated kṛt affix.
                "W" -> if (" =" in made) made.split(" ").let { (root, affix, sense) -> root.substringAfter('-').let { KrtSenseEngine().deriveAll(KrtSenseRequest(this.root(it.substringAfterLast('>').removeSuffix("+णिच्")).id, DerivationalMeaning.valueOf(sense.drop(1)),
                    root.substringBefore('-').takeIf { "-" in root }, if ("-" in root) UpapadaRelation.SUP else null, it.split(">").dropLast(1), it.endsWith("णिच्"), made.split(" ").meant(), affix = affix)) }.map { it.stem }.toSet() } else made.split(" ").let { (root, affix) -> root.substringAfter('-').let { StatedAffixes.krt(this.root(it.substringAfterLast('>').removeSuffix("+णिच्")).id, affix, it.split(">").dropLast(1),
                    root.substringBefore('-').takeIf { "-" in root }, it.endsWith("णिच्")) }.map { it.stem }.toSet() }
                "V" -> verb(made.split(" "))
                // N: a noun, its gender, case and number, and SAMBUDDHI for address: मातृ STRI SASTHI BAHUVACANA.
                "N" -> made.split(" ").let { (stem, linga, case, number) -> SubantaEngine().deriveAll(SubantaDerivationRequest(stem, dev.panini.core.Vibhakti.valueOf(case), Vacana.valueOf(number),
                    dev.panini.core.Linga.valueOf(linga), if (linga == "STRI" && stem.endsWith("ा")) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED, environments = made.split(" ").meant(), sambodhana = "SAMBUDDHI" in made)).map { it.final.surface }.toSet() }
                else -> krt(made.split(" "))
            } }.getOrElse { setOf("$it") }
            val (not, said) = forms.split(" ").partition { it.startsWith("!") }
            "$row => $given".takeUnless { given.containsAll(said) && not.none { it.drop(1) in given } }
        }.toList().filterNotNull()
        System.getenv("PANINI_FORM_REPORT")?.let { java.io.File("$it/kashika-$kinds-${rows.size}.txt").writeText(wrong.joinToString("\n")) }
        assertEquals("", wrong.joinToString("\n"), "${chosen.size - wrong.size} of ${chosen.size}")
    }

    private fun List<String>.meant() = filter { it.startsWith(":") }.map { DerivationalEnvironment.valueOf(it.drop(1)) }.toSet()

    @Test fun `words that meet`() = check("S")
    @Test fun `members of a compound`() = check("C")
    @Test fun `verbs after their upasargas`() = check("V")
    @Test fun `krt words after their upasargas`() = check("K")

    @Test fun `verbs of the other rules`() = check("V", forms)
    @Test fun `krt words of the other rules`() = check("K", forms)
    @Test fun `words with a stated krt affix`() = check("W", forms)
    @Test fun `nouns in their cases`() = check("N", forms)
    @Test fun `taddhitas`() = check("T", forms)

    private fun pada(id: String, word: String): SandhiEngine.Pada {
        val text = word.takeWhile { it !in ":>~*" }
        val stem = word.substringAfter('>', text)
        val mark = word.substringAfter(':', "")
        val samjna = when { "*PRAGRHYA" in word -> Samjna.PRAGRHYA; mark == "ISI" -> Samjna.ISI; mark == "USI" -> Samjna.USI; else -> null }
        return SandhiEngine.Pada(DerivationTerm(id, text, TermKind.PRATIPADIKA, upadesha = stem, sourceDhatuId = word.substringAfter('~', "").takeIf(String::isNotEmpty)?.let { root(it).id }),
            samjnas = setOfNotNull(samjna), visargaSource = if (!text.endsWith("ः")) null else if (mark == "R") VisargaSource.R else VisargaSource.S)
    }

    private fun joined(made: String, vararg always: DerivationalEnvironment): Set<String> {
        val (stated, words) = made.split(" ").partition { it.startsWith("+") }
        return sandhi.joinAll(words.mapIndexed { i, word -> pada("w$i", word) }, environments = always.toSet() + stated.map { DerivationalEnvironment.valueOf(it.drop(1)) })
            .map { sandhi.render(it).replace(" ", "") }.toSet()
    }

    private fun words(made: String) = joined(made)

    private fun compound(made: String) = joined(made, DerivationalEnvironment.SAMASA_PURVAPADA)

    private fun root(name: String): Dhatu = DhatuPatha.find(name)?.takeIf { it.id == name } ?: DhatuPatha.all
        .filter { it.upadesha == name.substringAfter(":") && (":" !in name || it.gana.name == name.substringBefore(":")) }.let { all -> all.firstOrNull { it.operations.isEmpty() } ?: all.first() }

    /** Every way the last upasarga and then the ones before it join. */
    private fun prefixed(prefixes: String, words: Set<String>, dhatu: String, abhyasa: Int = 0, senses: Set<DerivationalEnvironment> = emptySet()): Set<String> {
        if (prefixes == "-") return words
        return prefixes.split("+").foldRight(words) { prefix, all -> all.flatMap { word ->
            val term = DerivationTerm("r", word, TermKind.PRATIPADIKA, upadesha = word, sourceDhatuId = dhatu)
            val marked = if (abhyasa == 0) term else term.copy(completedPadaOrigins = List(term.varnas.size) { i -> if (i < abhyasa) setOf("r", ABHYASA_ORIGIN) else setOf("r") })
            sandhi.joinAll(listOf(SandhiEngine.Pada(DerivationTerm("p", if (prefix == "आङ्") "आ" else prefix, TermKind.PRATIPADIKA, upadesha = prefix), samjnas = setOf(Samjna.UPASARGA)), SandhiEngine.Pada(marked)),
                environments = setOf(DerivationalEnvironment.KRIYAYOGA) + senses.intersect(setOf(DerivationalEnvironment.BHUSHANA))).map { it.final.surface }
        }.toSet() }.flatMap { listOf(it, if (it.endsWith("द्")) it.dropLast(2) + "त्" else it) }.toSet()
    }

    private fun verb(parts: List<String>): Set<String> {
        val dhatu = if ("यक्" in parts) null else runCatching { root(parts[1]) }.getOrNull() // सुख of 3.1.27 is not सुखँ of the चुरादि gaṇa.
        val senses = parts.drop(6).filter { it.startsWith(":") }.map { DerivationalEnvironment.valueOf(it.drop(1)) }.toSet()
        val nama = parts.drop(6).firstOrNull { it.startsWith("=") }?.let { DerivationalMeaning.valueOf(it.drop(1)) }
        val extra = parts.drop(6).firstOrNull { !it.startsWith(":") && !it.startsWith("=") }
        val passive = extra == "KARMANI"
        val made = TingantaEngine().deriveAll(TingantaDerivationRequest(dhatu?.id?.takeIf { nama == null } ?: parts[1], Vacana.valueOf(parts[5]), Purusha.valueOf(parts[4]), Lakara.valueOf(parts[2]),
            pada = PadaType.valueOf(parts[3]).takeUnless { passive }, sanadiPratyayas = extra.takeUnless { passive }?.split("+").orEmpty(),
            prayoga = if (passive) Prayoga.KARMANI else Prayoga.KARTARI, environments = senses, nama = nama, upasargas = parts[0].split("+") - "-"))
        if (dhatu == null || nama != null) return made.map { it.final.surface }.toSet().let { forms ->
            // The root of सेनयति is known by its noun (8.3.65).
            if (nama == null) forms else prefixed(parts[0], forms, parts[1]) }
        return made.groupBy({ r -> r.final.terms.firstOrNull()?.takeIf { it.id == ABHYASA_ORIGIN }?.varnas?.size ?: 0 }, { it.final.surface })
            .flatMap { (length, forms) -> prefixed(parts[0], forms.toSet(), dhatu.id, length, senses) }.toSet()
    }

    private fun krt(parts: List<String>): Set<String> {
        val dhatu = root(parts[1])
        val upasarga = parts[0].takeIf { it != "-" }.orEmpty()
        val engine = KrdantaEngine()
        return engine.deriveAll(KrdantaDerivationRequest(dhatu = dhatu.id, samjna = Samjna.valueOf(parts[2]), upasarga = upasarga.ifEmpty { null },
            meaning = parts.drop(3).firstOrNull { it.startsWith("=") }?.let { DerivationalMeaning.valueOf(it.drop(1)) },
            environments = parts.drop(3).filter { it.startsWith(":") }.map { DerivationalEnvironment.valueOf(it.drop(1)) }.toSet())).flatMap { made ->
            // वह् takes its upasarga when the word is finished: उपोढ.
            if (dhatu.upadesha == "वहँ" && upasarga.isNotEmpty()) engine.joinedWords(dhatu.id, listOf(upasarga), null, "", made.final).map { it.first } else listOf(made.final.surface)
        }.toSet()
    }
}
