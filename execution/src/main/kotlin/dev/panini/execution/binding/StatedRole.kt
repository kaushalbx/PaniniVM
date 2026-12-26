package dev.panini.execution.binding

import dev.panini.core.Karaka
import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupBearingPada

/**
 * Kartā and karaṇa turn on what the speaker intends (1.4.42, 1.4.54) and share the instrumental (2.3.18), so the speaker may
 * say which a word is: रामेण यन्त्रेण करणेन फलं खाद्यते, or रामेण कर्त्रा. The word करण or कर्तृ stands right after the word it is
 * said of and agrees with it.
 */
object StatedRole {
    /** What [word] says of [before], the word it follows. */
    fun of(before: Pada?, word: Pada?): Karaka? {
        if (before !is SupBearingPada || word !is SubantaPada) return null
        fun numbers(pada: SupBearingPada) = pada.sup.affixCandidates.filter { it.vibhakti == Vibhakti.TRTIYA }.map { it.vacana }
        if (numbers(before).intersect(numbers(word).toSet()).isEmpty() || (before as? SubantaPada)?.let(::named) != null) return null
        return named(word)
    }

    private fun named(word: SubantaPada): Karaka? = when (val stem = word.pratipadika) {
        is MulaPratipadika -> when (stem.text) { "करण" -> Karaka.KARANA; "कर्तृ" -> Karaka.KARTR; else -> null }
        // 3.3.117 ल्युट् in the sense of means, 3.1.133 तृच् in the sense of agent.
        is KridantaPratipadika -> if (stem.dhatu.mulaDhatu !in setOf("कृ", "डुकृञ्") || stem.upasargas.isNotEmpty() || stem.dhatu.sanadiPratyayas.isNotEmpty()) null
            else when (stem.krtPratyaya) { "ल्युट्" -> Karaka.KARANA; "तृच्" -> Karaka.KARTR; else -> null }
        else -> null
    }
}
