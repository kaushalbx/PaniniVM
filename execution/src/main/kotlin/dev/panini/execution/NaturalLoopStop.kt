package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.TingantaPada

/** Morphological recognition of the unprefixed imperative तिष्ठ, or भावे स्थीयताम्, used inside a loop. */
object NaturalLoopStop {
    fun matches(invocation: Invocation): Boolean {
        val head = invocation.vakya.padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return false
        return invocation.vakya.padas.size == 1 &&
            head.dhatu.mulaDhatu == "स्था" &&
            head.dhatu.sanadiPratyayas.isEmpty() &&
            head.upasargas.isEmpty() &&
            head.lakara == Lakara.LOT &&
            (head.ting.text == "सिप्" || head.isBhaveImperative())
    }
}

/** 3.4.69 भावे: the impersonal imperative of an akarmaka root, always third person singular ātmanepada: स्थीयताम्. */
internal fun TingantaPada.isBhaveImperative(): Boolean =
    vikarana == dev.panini.vyakaranam.ast.Vikarana.YAK && lakara == Lakara.LOT && ting.affix == dev.panini.core.TingAffix.TA
