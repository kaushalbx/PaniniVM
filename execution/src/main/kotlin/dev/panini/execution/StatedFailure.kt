package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.core.SupAffix
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.Vikarana

/**
 * `ऊनत्व + ङसिँ न सिध् + श्यन् + लट् + तिप्` (ऊनत्वात् न सिध्यति, "it does not succeed, for being too little"): the program's own
 * failure, with its cause, a quality in the ablative (2.3.25 विभाषा गुणेऽस्त्रियाम्). अन्यथा ऊनत्वात् … handles it ([FailureCause]).
 */
object StatedFailure {
    /** The cause [node] states, or null when it is another sentence. */
    fun cause(node: Invocation): String? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val verb = sentence.tinganta
        if (verb.dhatu.mulaDhatu !in setOf("सिध्", "षिधुँ") || verb.vikarana != Vikarana.SHYAN || verb.lakara != Lakara.LAT ||
            verb.ting.affix?.purusha != Purusha.PRATHAMA || verb.upasargas.isNotEmpty() || verb.dhatu.sanadiPratyayas.isNotEmpty()) return null
        val words = sentence.padas.filter { it !== verb }
        if (words.size != 2 || words.none { (it as? AvyayaPada)?.form == "न" }) return null
        val quality = words.filterIsInstance<SubantaPada>().singleOrNull()?.takeIf { SupAffix.NGASI in it.sup.affixCandidates } ?: return null
        return (quality.pratipadika as? MulaPratipadika)?.takeIf { it.vikaras.isEmpty() }?.text?.takeIf(FailureCause::names)
    }
}
