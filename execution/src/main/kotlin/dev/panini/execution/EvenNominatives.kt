package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.*

/**
 * `भाजक + सुँ शेष + सुँ भू + लोट् + तिप्`, where both words name values already set. No kāraka or case rule says which of two nominatives is the subject:
 * PVM takes the first (§7.0.1), and the sentence with the two exchanged would run as well. `शेष + अम् भाजक + ङि स्था + णिच् + लोट् + सिप्` (शेषं भाजके स्थापय) says it
 * by the cases. This is no fault of the program, so only an editor shows it.
 */
object EvenNominatives {
    data class Found(val start: Int, val endExclusive: Int, val subject: String, val said: String, val inCases: String) {
        val message: String get() = "Only the order says that $subject is set to $said, not the other way round. " +
            "With the cases: $inCases."
    }

    fun find(source: String): List<Found> = runCatching { find(source, PvmScript.parseWritten(source)) }.getOrDefault(emptyList())

    private fun find(source: String, statements: List<PvmScriptStatement>): List<Found> {
        val top = mutableSetOf<String>()
        return statements.flatMap { statement -> when (statement) {
            is PvmScriptStatement.Sentence -> inOrder(source, listOf(statement), top)
            is PvmScriptStatement.PrakriyaDefinition -> inOrder(source, statement.body, statement.body.mapNotNullTo(top.toMutableSet()) {
                PrakriyaSignatureDeclarationParser.parameter(it)?.nameStem })
            else -> emptyList()
        } }
    }

    private fun inOrder(source: String, sentences: List<PvmScriptStatement.Sentence>, set: MutableSet<String>): List<Found> =
        sentences.flatMap { it.program?.grammaticalInvocations().orEmpty() }.mapNotNull { invocation ->
            val sentence = invocation.vakya as? AkhyataVakya ?: return@mapNotNull null
            val verb = sentence.tinganta
            val words = sentence.padas.filterIsInstance<SubantaPada>()
            val becomes = verb.dhatu.mulaDhatu in setOf("भू", "असँ", "अस्") && verb.lakara == Lakara.LOT && verb.dhatu.sanadiPratyayas.isEmpty() && verb.upasargas.isEmpty()
            val found = if (becomes && sentence.padas.size == 3 && words.size == 2 && words.all { it.sup.text == "सुँ" } && words.all { name(it) in set }) of(source, words, verb) else null
            when {
                becomes -> words.firstOrNull()?.let(::name)?.let(set::add)
                verb.dhatu.mulaDhatu in setOf("ष्ठा", "स्था") -> words.lastOrNull { it.sup.text == "ङि" }?.let(::name)?.let(set::add)
            }
            found
        }

    private fun name(pada: SubantaPada): String? = (pada.pratipadika as? MulaPratipadika)?.takeIf { it.vikaras.isEmpty() && it.text != "फल" }?.referenceKey()

    private fun of(source: String, words: List<SubantaPada>, verb: TingantaPada): Found? {
        val (subject, said) = words
        val start = subject.sourceSpan?.start ?: return null
        val end = verb.sourceSpan?.endExclusive ?: return null
        fun stem(pada: SubantaPada) = source.substring(pada.sourceSpan!!.start, pada.sourceSpan!!.endExclusive).substringBeforeLast("+").trim()
        return Found(start, end, stem(subject), stem(said), "${stem(said)} + अम् ${stem(subject)} + ङि स्था + णिच् + लोट् + सिप्")
    }
}
