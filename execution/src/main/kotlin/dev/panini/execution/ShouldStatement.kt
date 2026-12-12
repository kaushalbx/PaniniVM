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
 * happens; where it does not, it fails. Only a comparison (सम, न्यून, अधिक) is a test; सङ्ख्यात्वेन भवेत् and शून्यं न भवेत् guard a procedure.
 */
object ShouldStatement {
    const val CODE: String = "SHOULD_HOLD"

    /** The condition [node] says should hold, written as a यदि clause would write it, or null. */
    fun condition(node: Invocation): Invocation? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val verb = sentence.tinganta
        if (verb.lakara != Lakara.LING || verb.ting.affix?.purusha != Purusha.PRATHAMA || verb.upasargas.isNotEmpty() ||
            verb.dhatu.sanadiPratyayas.isNotEmpty() || verb.vikarana == Vikarana.YAK ||
            verb.canonicalDhatuIdentity() !in setOf(CanonicalDhatuIdentity.BHU, CanonicalDhatuIdentity.AS) ||
            sentence.padas.none(::comparison)) return null
        val states = verb.copy(sourceText = "असँ + लट् + ${verb.ting.sourceText}", dhatu = DhatuPrakriti("असँ", "असँ"),
            lakara = Lakara.LAT, vikarana = null).inheritLocation(verb)
        return node.copy(vakya = sentence.copy(padas = sentence.padas.map { if (it === verb) states else it }, tinganta = states))
    }

    fun failure(node: Invocation): ExecutionDiagnostic = ExecutionDiagnostic(CODE, message(node))

    fun message(node: Invocation): String = node.vakya.padas.joinToString(" ") { it.sourceText }
        .let { "'$it' इति न सिद्धम्। (This should hold, and does not.)" }

    private fun comparison(pada: Pada): Boolean = (pada as? SubantaPada)?.sup?.supports(dev.panini.core.Vibhakti.PRATHAMA) == true &&
        (pada.pratipadika as? MulaPratipadika)?.text in setOf("सम", "न्यून", "अधिक")
}
