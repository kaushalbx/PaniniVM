package dev.panini.execution

import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SubantaPada

/**
 * A procedure given to another as its input: a word denotes itself (स्वं रूपं शब्दस्य 1.1.68), so the input holds the
 * procedure's name, and क्रमेण कुरु with that input does what the name says.
 */
object ProcedureInput {
    /** The word in the instrumental by which [node] does something (क्रमेण कुरु, क्रमेण सूचीम् अनुक्रमय), when it is no procedure's own name. */
    fun means(node: Invocation, procedures: Set<String>): SubantaPada? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val means = sentence.padas.filterIsInstance<SubantaPada>().filter { it.sup.supports(Vibhakti.TRTIYA, Vacana.EKAVACANA) }
        if (means.any { it.pratipadika.referenceKey() in procedures }) return null
        return means.singleOrNull()
    }

    /** कुरु with it in the instrumental can only call a procedure; another verb may take the instrumental otherwise. */
    fun onlyCalls(node: Invocation): Boolean {
        val verb = (node.vakya as? AkhyataVakya)?.tinganta ?: return false
        return verb.canonicalDhatuIdentity() == CanonicalDhatuIdentity.KRU && verb.upasargas.isEmpty() && verb.dhatu.sanadiAffixes.isEmpty()
    }

    /** [node] with the procedure [name] in place of the input [means]. */
    fun naming(node: Invocation, means: SubantaPada, name: String): Invocation {
        val sentence = node.vakya as AkhyataVakya
        val procedure = SubantaPada("$name + ${means.sup.text}", MulaPratipadika(name, name), means.sup).inheritLocation(means)
        return node.copy(vakya = sentence.copy(padas = sentence.padas.map { if (it === means) procedure else it }))
    }
}
