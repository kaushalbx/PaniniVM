package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.DhatuPrakriti
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.Vikarana

/**
 * योगः पञ्चभिः समः भवेत्, "the sum should be equal to five" (3.3.161 विधि): a program's test of itself. Where it holds nothing
 * happens; where it does not, it fails. A comparison (सम, न्यून, अधिक) and membership (सूच्याम् एकं भवेत्) are tests; सङ्ख्यात्वेन भवेत् and शून्यं न भवेत् guard a procedure.
 */
object ShouldStatement {
    const val CODE: String = "SHOULD_HOLD"

    /** The condition [node] says should hold, written as a यदि clause would write it, or null. */
    fun condition(node: Invocation): Invocation? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val verb = sentence.tinganta
        if (verb.lakara != Lakara.LING || verb.ting.affix?.purusha != Purusha.PRATHAMA || verb.upasargas.isNotEmpty() ||
            verb.dhatu.sanadiPratyayas.isNotEmpty() || verb.isKarmani ||
            verb.canonicalDhatuIdentity() !in setOf(CanonicalDhatuIdentity.BHU, CanonicalDhatuIdentity.AS) ||
            sentence.padas.none(::comparison) && !membership(sentence.padas - verb)) return null
        val states = verb.copy(sourceText = "असँ + लट् + ${verb.ting.sourceText}", dhatu = DhatuPrakriti("असँ", "असँ"),
            lakara = Lakara.LAT, vikarana = null).inheritLocation(verb)
        return node.copy(vakya = sentence.copy(padas = sentence.padas.map { if (it === verb) states else it }, tinganta = states))
    }

    fun failure(node: Invocation): ExecutionDiagnostic = ExecutionDiagnostic(CODE, message(node))

    fun message(node: Invocation): String = node.vakya.padas.joinToString(" ") { it.sourceText }
        .let { "'$it' इति न सिद्धम्। (This should hold, and does not.)" }

    /** `सूची + ङि एक + सुँ`, with न or without: a thing and what it is in, and nothing else. */
    private fun membership(padas: List<Pada>): Boolean {
        val words = padas.filterNot { (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.function == dev.panini.vyakaranam.ast.AvyayaFunction.NISHEDHA }
        return words.size == 2 && words.all { it is SubantaPada } && words.count { (it as SubantaPada).sup.text == "ङि" } == 1 &&
            words.count { (it as SubantaPada).sup.text in setOf("सुँ", "औ", "जस्") } == 1
    }

    private fun comparison(pada: Pada): Boolean = (pada as? SubantaPada)?.sup?.supports(dev.panini.core.Vibhakti.PRATHAMA) == true &&
        (pada.pratipadika as? MulaPratipadika)?.text in setOf("सम", "न्यून", "अधिक")

    /** A test before a procedure's first action states what its inputs must be. */
    const val PRECONDITION: String = "PRECONDITION"

    /** A test after a procedure's last action states what its result must be; फल there is that result. */
    const val POSTCONDITION: String = "POSTCONDITION"

    /** [PRECONDITION] or [POSTCONDITION] for the test at [index] of a procedure's [body], or null for an ordinary test. */
    fun contractCode(body: List<dev.panini.vyakaranam.ast.ProgramNode?>, index: Int): String? {
        fun test(node: dev.panini.vyakaranam.ast.ProgramNode?) = (node as? Invocation)?.let(::condition) != null
        if (!test(body.getOrNull(index))) return null
        // A prohibition's check is not part of the procedure's contract.
        if (Prohibitions.isCheck((body[index] as Invocation).sourceText)) return null
        val actions = body.indices.filterNot { test(body[it]) || FormerValue.isNote(body[it]) }
        return when {
            actions.isEmpty() || index < actions.first() -> PRECONDITION
            index > actions.last() -> POSTCONDITION
            else -> null
        }
    }

    fun contractMessage(code: String, node: Invocation): String = node.vakya.padas.joinToString(" ") { it.sourceText }.let {
        if (code == PRECONDITION) "'$it' इति आह्वाने न सिद्धम्। (The call does not meet what the procedure requires.)"
        else "'$it' इति फले न सिद्धम्। (The procedure's result does not meet what it promises.)"
    }
}
