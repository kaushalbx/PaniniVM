package dev.panini.execution

import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.*

/** A written display object fills the role; sequence results must not duplicate it. */
object PriorResultInjection {
    /**
     * ततः पङ्क्तिं प्रतिवर्त्य विलोमे स्थापय: the absolutive clause, which would take the piped result, writes its own
     * object, so the stage takes no second, implicit copy. An open coordination (ततः द्वे च योजयित्वा …) still takes it.
     */
    fun priorClauseWritesObject(node: Invocation): Boolean {
        val padas = node.vakya.padas
        val absolutive = padas.indexOfFirst { pada ->
            ((pada as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.krtAffix in
                setOf(dev.panini.core.KrtAffix.KTVA, dev.panini.core.KrtAffix.LYAP)
        }
        if (absolutive <= 0) return false
        val clause = padas.subList(0, absolutive)
        if (clause.any { it is AvyayaPada && it.form in setOf("च", "वा") || it is SamuccitaSubanta }) return false
        fun objectEnding(sup: SupPratyaya) = SupAffix.candidates(sup.text).all { it.vibhakti == Vibhakti.DVITIYA }
        return clause.any { when (it) {
            is SubantaPada -> objectEnding(it.sup)
            is SankhyaPada -> objectEnding(it.sup)
            is SankhyaPuranaPada -> objectEnding(it.sup)
            else -> false
        } }
    }

    fun hasExplicitDisplayObject(node: Invocation): Boolean {
        val verb = node.vakya.padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return false
        if (verb.canonicalDhatuIdentity() != CanonicalDhatuIdentity.MUDR) return false
        fun objectEnding(sup: SupPratyaya) = SupAffix.candidates(sup.text).any {
            it.vibhakti == Vibhakti.DVITIYA
        }
        return node.vakya.padas.any { when (it) {
            is SubantaPada -> objectEnding(it.sup)
            is SankhyaPada -> objectEnding(it.sup)
            is SankhyaPuranaPada -> objectEnding(it.sup)
            is SamuccitaSubanta -> it.members.any { member -> objectEnding(member.sup) }
            else -> false
        } }
    }
}
