package dev.panini.derivation

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya3.pada2.BhuteSutra
import dev.panini.ashtadhyayi.adhyaya3.pada3.BhuteCaLrngSutra
import dev.panini.ashtadhyayi.adhyaya3.pada3.VotapyohSutra
import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.core.TingAffix
import dev.panini.core.Vacana

/** One lakāra, or the kṛt affixes in its place, with the sūtra that gives it. */
data class LakaraChoice(val lakara: Lakara?, val sutra: String, val krts: Set<String> = emptySet(), val anyPerson: Boolean = false, val anuprayoga: Anuprayoga? = null)

/**
 * The lakāra for what the speaker states: the time of the act and the circumstances that 3.2.84–3.2.123, 3.3.4–3.3.176 and 3.4.1–3.4.8 name. Nothing is read from
 * a form.
 */
class LakaraSenseEngine {
    /** Every lakāra that may stand, the special ones first. */
    fun choose(ask: LakaraAsk): List<LakaraChoice> {
        val special = teaching.filter { it.matches(ask) && (!BhuteSutra.governs(it) || BhuteSutra.matches(ask)) }
        val heard = special.filter { rule -> special.none { rule.sutra in it.bars } }.sortedByDescending { it.kramaValue }
        val prohibitions = forbidding.filter { it.matches(ask) }
        val given = mutableListOf<LakaraChoice>()
        var open = true
        for (rule in heard) {
            if (!open) break
            val gift = rule.apply(ask)
            val allowed = gift.lakaras.filter { lakara -> prohibitions.none { lakara in it.forbids && !it.vibhasha } }
            if (allowed.isEmpty() && gift.krts.isEmpty()) continue
            if (rule !== BhuteCaLrngSutra) given += allowed.map { LakaraChoice(it, rule.sutra, anyPerson = gift.anyPerson, anuprayoga = gift.anuprayoga) } +
                listOfNotNull(LakaraChoice(null, rule.sutra, gift.krts).takeIf { gift.krts.isNotEmpty() })
            open = rule.vibhasha || rule === BhuteCaLrngSutra
        }
        if (open) given += general(ask, prohibitions)
        return unfulfilled(ask, given).distinctBy { it.lakara to it.krts }
    }

    /** The forms of [dhatu] in each lakāra of [choose]. Where kṛt affixes stand instead, [KrtSenseEngine] makes the word. */
    fun deriveAll(ask: LakaraAsk, request: TingantaDerivationRequest, tinganta: TingantaEngine = TingantaEngine()): List<Pair<LakaraChoice, DerivationResult>> =
        choose(ask).filter { it.lakara != null }.map { choice ->
            // 3.4.2: हि and स्व, the endings of the second person singular, whoever acts.
            val spoken = if (choice.anyPerson) request.copy(purusha = Purusha.MADHYAMA, vacana = Vacana.EKAVACANA) else request
            choice to tinganta.derive(spoken.copy(lakara = requireNotNull(choice.lakara), chandas = request.chandas || ask.veda, ashis = LakaraArtha.ASHIS in ask.arthas && choice.lakara == Lakara.LING))
        }

    /** 3.3.139 and 3.3.140: where लिङ् would stand and the act does not come about, लृङ्; 3.3.141 leaves it open in the past up to 3.3.151. */
    private fun unfulfilled(ask: LakaraAsk, given: List<LakaraChoice>): List<LakaraChoice> {
        if (!ask.means(LakaraArtha.KRIYATIPATTI) || !(ask.past || ask.future) || given.none { it.lakara == Lakara.LING }) return given
        val nimitta = given.first { it.lakara == Lakara.LING }.sutra
        val rule = LakaraChoice(Lakara.LRNG, if (ask.past) BhuteCaLrngSutra.sutra else "3.3.139")
        val open = VotapyohSutra.matches(ask) && teaching.any { it.sutra == nimitta && it.kramaValue in 330142..330151 }
        return if (open) listOf(rule) + given else listOf(rule)
    }

    /** What stands for the time or the sense alone. */
    private fun general(ask: LakaraAsk, prohibitions: List<LakaraNishedhaSutra>): List<LakaraChoice> {
        fun choice(lakara: Lakara, sutra: String) = LakaraChoice(lakara, sutra)
        fun kept(lakara: Lakara) = prohibitions.none { lakara in it.forbids }
        fun open(lakara: Lakara) = prohibitions.filter { lakara in it.forbids }.all { it.vibhasha }
        if (ask.means(LakaraArtha.ASHIS)) return listOf(choice(Lakara.LING, "3.3.173"), choice(Lakara.LOT, "3.3.173"))
        if (ask.means(LakaraArtha.VIDHI) || ask.means(LakaraArtha.ADHISHTA)) return listOf(choice(Lakara.LING, "3.3.161"), choice(Lakara.LOT, "3.3.162"))
        if (ask.means(LakaraArtha.HETU_HETUMAT)) return listOf(choice(Lakara.LING, "3.3.156")) + if (ask.future) listOf(choice(Lakara.LRT, "3.3.13")) else emptyList()
        return when (ask.kala) {
            KriyaKala.BHUTA -> listOf(choice(Lakara.LUNG, "3.2.110"))
            KriyaKala.BHUTA_ANADYATANA -> listOf(if (open(Lakara.LANG)) choice(Lakara.LANG, "3.2.111") else choice(Lakara.LUNG, "3.2.110"))
            KriyaKala.BHUTA_PAROKSHA -> listOf(if (open(Lakara.LANG)) choice(Lakara.LIT, "3.2.115") else choice(Lakara.LUNG, "3.2.110"))
            KriyaKala.VARTAMANA -> listOf(choice(Lakara.LAT, "3.2.123"))
            KriyaKala.BHAVISHYAT -> listOf(choice(Lakara.LRT, "3.3.13"))
            KriyaKala.BHAVISHYAT_ANADYATANA -> listOfNotNull(choice(Lakara.LUT, "3.3.15").takeIf { open(Lakara.LUT) }, choice(Lakara.LRT, "3.3.13").takeIf { !kept(Lakara.LUT) })
            null -> emptyList()
        }
    }

    private companion object {
        val teaching: List<LakaraSutra> by lazy { Ashtadhyayi.registry.sutras.filterIsInstance<LakaraSutra>() }
        val forbidding: List<LakaraNishedhaSutra> by lazy { Ashtadhyayi.registry.sutras.filterIsInstance<LakaraNishedhaSutra>() }
    }
}
