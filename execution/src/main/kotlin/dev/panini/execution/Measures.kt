package dev.panini.execution

import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.parser.PaniniParser

/**
 * Quantities with a measure (प्रमाण, the sense of 5.2.37). `हस्त + सुँ मान + सुँ असँ + लट् + तिप्` (हस्तः मानम् अस्ति) declares
 * हस्त a measure. A numeral with a measure noun in its own case and number beside it (`पञ्चन् + शस् हस्त + शस्`, पञ्च
 * हस्तान्) is that many of the measure: the number is what runs, and the measure is checked before running. Joining or
 * taking away quantities of two measures is `UNIT_MISMATCH`; a name a measured result is placed in keeps the measure.
 */
object Measures {
    const val CODE: String = "UNIT_MISMATCH"
    private val parser = PaniniParser()

    private fun stem(pada: Pada?): String? = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text

    private fun declared(statement: PvmScriptStatement): String? {
        val vakya = ((statement as? PvmScriptStatement.Sentence)?.program as? Invocation)?.vakya as? AkhyataVakya ?: return null
        if (vakya.tinganta.dhatu.mulaDhatu != "असँ") return null
        val nouns = vakya.padas.filter { it !== vakya.tinganta }
        if (nouns.size != 2 || stem(nouns[1]) != "मान" || nouns.any { (it as? SubantaPada)?.sup?.text != "सुँ" }) return null
        return stem(nouns[0])
    }

    const val CONVERSION: String = "UNIT_CONVERSION"
    private val accusative = mapOf("सुँ" to "अम्", "औ" to "औट्", "जस्" to "शस्")

    /** The written words of a sentence, each its stem and endings joined by +. */
    private fun words(sentence: PvmScriptStatement.Sentence): List<String> {
        val words = mutableListOf<String>()
        sentence.text.trim().removeSuffix("।").trim().split(Regex("\\s+")).forEach { token ->
            if (token == "+" || words.lastOrNull()?.endsWith("+") == true) words[words.lastIndex] = words.last() + token else words += token
        }
        return words
    }

    /** `हस्त + सुँ षष् + जस् अङ्गुल + जस् असँ + लट् + तिप्` (हस्तः षड् अङ्गुलानि अस्ति): one measure is so many of another. */
    private fun ratio(statement: PvmScriptStatement, measures: Set<String>): Triple<String, String, String>? {
        val words = words(statement as? PvmScriptStatement.Sentence ?: return null)
        if (words.size != 4 || words[3] != "असँ+लट्+तिप्") return null
        val (larger, number, smaller) = words
        if (larger.substringBefore("+") !in measures || smaller.substringBefore("+") !in measures || !larger.endsWith("+सुँ")) return null
        if (number.substringAfterLast("+") != smaller.substringAfterLast("+") ||
            dev.panini.sankhya.PrimitiveSankhya.fromAnnotatedPratipadika(number.substringBefore("+")) == null) return null
        return Triple(larger.substringBefore("+"), number, smaller.substringBefore("+"))
    }

    private fun mismatch(units: List<String>, text: String): Nothing = throw PvmSemanticException(ExecutionDiagnostic(CODE,
        "भिन्नमानयोः योगः न भवति: ${units.joinToString(", ")}। (Quantities of different measures cannot be joined or " +
            "taken apart: ${units.joinToString(", ")}.)", offendingText = text))

    /**
     * The measures of time as the Amarakośa gives them (1.4.11–14: अष्टादश निमेषास्तु काष्ठा त्रिंशत्तु ताः कलाः, तास्तु
     * त्रिंशत् क्षणस्ते तु मुहूर्तो द्वादश, ते तु त्रिंशदहोरात्रः, पक्षस्ते दश पञ्च च, … मासस्तु तावुभौ, द्वौ द्वौ … ऋतुः,
     * तैरयनं त्रिभिः, अयने द्वे … वत्सरः): each larger measure, so many of the next smaller. A program that writes any of
     * them has them all, without declaring them.
     */
    val TIME: List<Triple<String, String, String>> = listOf(
        Triple("काष्ठा", "अष्टन्+दशन्+जस्", "निमेष"),
        Triple("कला", "त्रिंशत्+सुँ", "काष्ठा"),
        Triple("क्षण", "त्रिंशत्+सुँ", "कला"),
        Triple("मुहूर्त", "द्वि+दशन्+जस्", "क्षण"),
        Triple("अहोरात्र", "त्रिंशत्+सुँ", "मुहूर्त"),
        Triple("पक्ष", "पञ्चन्+दशन्+जस्", "अहोरात्र"),
        Triple("मास", "द्वि+औ", "पक्ष"),
        Triple("ऋतु", "द्वि+औ", "मास"),
        Triple("अयन", "त्रि+जस्", "ऋतु"),
        Triple("वत्सर", "द्वि+औ", "अयन"),
    )
    private val timeMeasures = TIME.flatMapTo(mutableSetOf()) { listOf(it.first, it.third) }

    private fun timeUsed(statements: List<PvmScriptStatement>): Boolean = statements.any { statement ->
        statement is PvmScriptStatement.Sentence && words(statement).any { it.substringBefore("+") in timeMeasures }
    }

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> {
        val time = timeUsed(statements)
        val measures = statements.mapNotNullTo(mutableSetOf(), ::declared).apply { if (time) addAll(timeMeasures) }
        if (measures.isEmpty()) return statements
        val ratios = statements.mapNotNull { ratio(it, measures) } + (if (time) TIME else emptyList())
        val held = mutableMapOf<String, String>()
        return statements.filter { declared(it) == null && ratio(it, measures) == null }.map { statement ->
            val sentence = statement as? PvmScriptStatement.Sentence ?: return@map statement
            val ukti = sentence.ukti ?: return@map statement
            converted(sentence, measures, ratios, held)?.let { steps ->
                val bodies = steps.map { parser.parse("$it ।").body }
                val body = bodies.singleOrNull() ?: dev.panini.vyakaranam.ast.Sequence(sentence.text.trim(), bodies,
                    List(bodies.size - 1) { dev.panini.vyakaranam.ast.SequenceConnector.VAKYANTARA.surface })
                return@map sentence.copy(ukti = ukti.copy(body = body))
            }
            val invocation = ukti.body as? Invocation ?: return@map nested(sentence, measures, held)
            val padas = invocation.vakya.padas.flatMap { if (it is dev.panini.vyakaranam.ast.SamuccitaSubanta) it.members else listOf(it) }
            val numerals = padas.filter { it is SankhyaPada || (it as? SubantaPada)?.pratipadika is dev.panini.vyakaranam.ast.SankhyaPratipadika ||
                stem(it)?.let { text -> dev.panini.sankhya.PrimitiveSankhya.fromAnnotatedPratipadika(text) } != null }
                .mapTo(mutableSetOf()) { it.sourceText.filterNot(Char::isWhitespace) }
            // The written words, each its stem and endings joined by +.
            val words = mutableListOf<String>()
            sentence.text.trim().removeSuffix("।").trim().split(Regex("\\s+")).forEach { token ->
                if (token == "+" || words.lastOrNull()?.endsWith("+") == true) words[words.lastIndex] = words.last() + token else words += token
            }
            fun ending(word: String) = word.substringAfterLast("+")
            val written = mutableListOf<String>()
            val keptWords = words.filterIndexed { index, word ->
                val unit = word.substringBefore("+").takeIf { it in measures && index > 0 && words[index - 1] in numerals &&
                    ending(word) == ending(words[index - 1]) }
                if (unit != null) written += unit
                unit == null
            }
            val kept = padas.filterNot { pada -> written.isNotEmpty() && stem(pada) in measures }
            val verb = (invocation.vakya as? AkhyataVakya)?.tinganta
            val target = kept.firstOrNull { (it as? SubantaPada)?.sup?.supports(Vibhakti.SAPTAMI) == true && verb?.dhatu?.mulaDhatu == "स्था" }
            val named = kept.filter { it !== target }.mapNotNull { stem(it)?.let(held::get) }
            val units = (written + named).distinct()
            val joins = verb?.dhatu?.mulaDhatu == "युज्"
            if (joins && units.size > 1) mismatch(units, sentence.text.trim())
            val unit = units.singleOrNull()?.takeIf { joins || verb?.dhatu?.mulaDhatu == "स्था" }
            stem(target)?.let { name -> if (unit != null) held[name] = unit else held.remove(name) }
            if (unit != null) held["फल"] = unit else if (verb != null && verb.dhatu.mulaDhatu != "मुद्र्") held.remove("फल")
            if (written.isEmpty()) return@map statement
            val text = keptWords.joinToString(" ") { it.replace("+", " + ") }
            sentence.copy(ukti = ukti.copy(body = parser.parse("$text ।").body))
        }
    }

    /**
     * `दीर्घ + अम् अङ्गुल + ङि परि + णीञ् + लोट् + सिप्` (दीर्घम् अङ्गुले परिणय): a quantity led into another measure, by a
     * declared ratio. Into the smaller measure it is multiplied, into the larger divided; between measures with no ratio
     * of their own it goes through the measures between, one step a sentence.
     */
    private fun converted(sentence: PvmScriptStatement.Sentence, measures: Set<String>,
                          ratios: List<Triple<String, String, String>>, held: MutableMap<String, String>): List<String>? {
        val (words, tail) = headAndTail(sentence.text)
        if (words.size != 3 || words[2] != "परि+णीञ्+लोट्+सिप्" || !words[1].endsWith("+ङि")) return null
        val target = words[1].substringBefore("+").takeIf { it in measures } ?: return null
        val name = words[0].substringBefore("+")
        val from = held[name] ?: throw PvmSemanticException(ExecutionDiagnostic(CONVERSION,
            "$name इत्यस्य मानं न ज्ञातम्। ($name has no measure to convert from.)", offendingText = sentence.text.trim()))
        fun count(number: String) =
            (number.substringBeforeLast("+") + "+" + accusative.getValue(number.substringAfterLast("+"))).replace("+", " + ")
        // Each step: into the smaller measure by its ratio, or into the larger.
        val edges = ratios.flatMap { (larger, number, smaller) ->
            listOf(Triple(larger, smaller, "${count(number)} च गुण + णिच्"), Triple(smaller, larger, "${count(number)} च वि + भज् + णिच्"))
        }
        val path = mutableMapOf(from to emptyList<String>())
        val queue = ArrayDeque(listOf(from))
        while (queue.isNotEmpty() && target !in path) {
            val at = queue.removeFirst()
            edges.filter { it.first == at && it.second !in path }.forEach { (_, next, step) ->
                path[next] = path.getValue(at) + step
                queue.addLast(next)
            }
        }
        val operations = path[target] ?: throw PvmSemanticException(ExecutionDiagnostic(CONVERSION,
            "$from इति मानात् $target इति मानं प्रति अनुपातः न उक्तः। (No ratio between $from and $target is declared.)",
            offendingText = sentence.text.trim()))
        held["फल"] = target
        val value = words[0].replace("+", " + ")
        if (operations.isEmpty()) return withTail(listOf("$value एक + अम् च गुण + णिच् + लोट् + सिप्"), tail)
        return withTail(operations.mapIndexed { index, operation -> "${if (index == 0) value else "फल + अम्"} $operation + लोट् + सिप्" }, tail)
    }

    /** A branch or loop: its measures are stripped and each action in it is checked as a plain sentence is. */
    private fun nested(sentence: PvmScriptStatement.Sentence, measures: Set<String>, held: Map<String, String>): PvmScriptStatement {
        val ukti = sentence.ukti ?: return sentence
        if ("॥" in sentence.text) return sentence
        val words = words(sentence)
        fun ending(word: String) = word.substringAfterLast("+")
        fun numeral(word: String) = dev.panini.sankhya.PrimitiveSankhya.fromAnnotatedPratipadika(word.substringBefore("+")) != null
        val stripped = words.indices.filter { index -> index > 0 && words[index].substringBefore("+") in measures &&
            numeral(words[index - 1]) && ending(words[index]) == ending(words[index - 1]) }.toSet()
        if (stripped.isEmpty() && held.isEmpty()) return sentence
        // Each clause is cut where a finite verb ends it; its units are those written in it and those its names hold.
        var units = mutableListOf<String>()
        words.forEachIndexed { index, word ->
            if (index in stripped) units += word.substringBefore("+")
            else held[word.substringBefore("+")]?.let { if (!word.contains("+ङि")) units += it }
            if (word.endsWith("+लोट्+सिप्") || word.endsWith("+लट्+तिप्")) {
                if (word.substringBefore("+") == "युज्" || word.contains("+युज्+")) units.distinct().takeIf { it.size > 1 }
                    ?.let { mismatch(it, sentence.text.trim()) }
                units = mutableListOf()
            }
        }
        if (stripped.isEmpty()) return sentence
        val text = words.filterIndexed { index, _ -> index !in stripped }.joinToString(" ") { it.replace("+", " + ") }
        return sentence.copy(ukti = ukti.copy(body = parser.parse("$text ।").body))
    }
}
