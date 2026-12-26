package dev.panini.plugin.edit

import dev.panini.analysis.DhatuArthaClass
import dev.panini.analysis.DhatuIdentity
import dev.panini.analysis.KarakaDhatuDomains
import dev.panini.analysis.KarakaRuleContext
import dev.panini.analysis.ParticipantFacts
import dev.panini.analysis.hasArtha
import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPathaRegistration
import dev.panini.execution.GrammaticalFeatures
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.shiksha.Karmatva
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada

/** A participant a verb may take and does not have: [ending] is what a word needs to be it. */
internal data class Need(val karaka: Karaka, val required: Boolean, val ending: String, val meaning: String)

/**
 * What the verb of a sentence still takes, from the operations the Dhātupāṭha gives that root. A root without one can only be spoken
 * of, so there the entry's own marking decides: a सकर्मक root has an object, an अकर्मक one has none, and every action has an agent.
 * For a causative, and for a few roots with an upasarga, a sūtra says more.
 */
internal object PvmVerbNeeds {
    private val meanings = mapOf(Karaka.KARTR to "who acts", Karaka.KARMAN to "what is acted on", Karaka.KARANA to "by means of what",
        Karaka.SAMPRADANA to "for whom", Karaka.APADANA to "from where", Karaka.ADHIKARANA to "where")

    fun of(document: ProgramDocument, verb: TingantaPada): List<Need> {
        val root = PvmUktiSadhaka().dhatuOf(verb) ?: return emptyList()
        val roles = SentenceRoles(document, verb)
        val words = document.wordsAround(verb.range!!.startOffset).filterIsInstance<SubantaPada>()
        val present = words.mapNotNull(roles::of).toSet()
        fun count(karaka: Karaka, vibhakti: Vibhakti) = words.count { word ->
            // An accusative of a causative may be left open between the two objects; it is one of them either way.
            word.sup.supports(vibhakti) && roles.of(word).let { it == karaka || it == null && vibhakti == Vibhakti.DVITIYA } }
        val features = GrammaticalFeatures(verb.upasargas.toSet(), verb.dhatu.sanadiPratyayas.toSet(), lakara = verb.lakara)
        val operations = DhatuPathaRegistration.operationCatalog.resolveAll(root.upadesha)
            .filter { it.trigger.copy(requiredAvyayas = emptySet()).matches(features) }
            .filter { it.signature.forbiddenKarakas.intersect(present).isEmpty() }
            // What an instruction made from हृ asks for says nothing of हारयति, "has it carried".
            .filter { verb.lakara.commands || !verb.causes(root) || it.trigger.requiredSanadi.isNotEmpty() }
        if (operations.isEmpty()) return lexical(root, verb, present, ::count)
        // A command is to the one addressed, who need not be named.
        val required = operations.map { operation -> operation.signature.requirements.map { it.karaka }.toSet() }
        val always = required.reduceOrNull { all, next -> all intersect next }.orEmpty()
        val possible = (required.flatten() + operations.flatMap { it.signature.optionalKarakas }).toSet() - present - Karaka.KARTR
        return Karaka.entries.filter { it in possible && it in meanings }.map { Need(it, it in always, ending(it, verb.isKarmani), meanings.getValue(it)) }
            .sortedBy { !it.required }
    }

    private fun lexical(root: Dhatu, verb: TingantaPada, present: Set<Karaka>, count: (Karaka, Vibhakti) -> Int): List<Need> {
        if (root.operations.any { it.trigger.requiredAvyayas.isEmpty() && verb.lakara.commands }) return emptyList()
        val passive = verb.isKarmani
        fun need(karaka: Karaka, meaning: String = meanings.getValue(karaka), ending: String = ending(karaka, passive)) = Need(karaka, false, ending, meaning)
        val third = !verb.lakara.commands && (passive || verb.ting.affix?.purusha == Purusha.PRATHAMA)
        val agent = need(Karaka.KARTR).takeIf { third && count(Karaka.KARTR, if (passive) Vibhakti.TRTIYA else Vibhakti.PRATHAMA) == 0 }
        val sanadi = verb.dhatu.sanadiPratyayas
        val rest = when {
            sanadi.isEmpty() || sanadi == listOf("णिच्") && !verb.causes(root) -> when {
                verb.upasargas.isNotEmpty() -> prefixed(root, verb.upasargas)?.let { listOf(need(Karaka.KARMAN, it)) }.orEmpty()
                taking(root) -> listOf(need(Karaka.KARMAN))
                else -> emptyList()
            }.filter { Karaka.KARMAN !in present }
            sanadi == listOf("णिच्") && verb.upasargas.isEmpty() && root.karmatva != null -> causative(root, verb, passive, count, ::need)
            else -> emptyList()
        }
        return listOfNotNull(agent) + rest
    }

    /** चोरयति: the णिच् of the tenth class adds no meaning (3.1.25). */
    private fun TingantaPada.causes(root: Dhatu) = dhatu.sanadiPratyayas == listOf("णिच्") && root.gana != DhatuGana.CURADI

    private fun taking(root: Dhatu) = root.karmatva != null && root.karmatva != Karmatva.AKARMAKA

    /** An upasarga can change what a root takes; it is known where a sūtra teaches the object of the two together. */
    private fun prefixed(root: Dhatu, upasargas: List<String>): String? {
        val last = upasargas.last()
        val surface = root.sourceSurface
        return when {
            last == "अधि" && surface in setOf("शी", "स्था", "आस्") -> "where, here what is acted on (1.4.46)"
            surface == "विश्" && upasargas.takeLast(2) == listOf("अभि", "नि") -> "where, here what is acted on (1.4.47)"
            surface == "वस्" && root.gana == DhatuGana.BHVADI && last in setOf("उप", "अनु", "अधि", "आङ्") -> "where, here what is acted on (1.4.48)"
            surface in setOf("क्रुध्", "द्रुह्") -> "at whom, here what is acted on (1.4.38)"
            else -> null
        }
    }

    private const val MADE_TO_ACT = "who is made to act"

    /**
     * The one made to act is the object with roots of going, knowing, eating and speech and with those that have no object (1.4.52),
     * either with हृ and कृ (1.4.53), and otherwise stays the agent, in the instrumental.
     */
    private fun causative(root: Dhatu, verb: TingantaPada, passive: Boolean, count: (Karaka, Vibhakti) -> Int, need: (Karaka, String, String) -> Need): List<Need> {
        val accusative = ending(Karaka.KARMAN, false)
        val nominative = ending(Karaka.KARMAN, true)
        val expressed = if (passive) nominative else accusative
        val objects = count(Karaka.KARMAN, if (passive) Vibhakti.PRATHAMA else Vibhakti.DVITIYA)
        val acted = meanings.getValue(Karaka.KARMAN)
        if (!taking(root)) return if (objects > 0) emptyList() else listOf(need(Karaka.KARMAN, "$MADE_TO_ACT (1.4.52)", expressed))
        // The vārttika on 1.4.53 adds दृश् in the ātmanepada: दर्शयते भृत्यान् राजा, भृत्यैर् इति वा.
        val either = root.sourceSurface in setOf("हृ", "कृ") || root.sourceSurface == "दृश्" && verb.ting.affix?.pada == PadaType.ATMANEPADA
        if (!either && madeObject(root, verb)) return when {
            // Which of the two the passive expresses is settled only for going (1.4.51): गम्यते माणवको ग्रामम्.
            passive -> if (!root.hasArtha(DhatuArthaClass.MOTION)) emptyList() else listOfNotNull(
                need(Karaka.KARMAN, "$MADE_TO_ACT (1.4.52)", nominative).takeIf { objects == 0 },
                need(Karaka.KARMAN, acted, accusative).takeIf { count(Karaka.KARMAN, Vibhakti.DVITIYA) == 0 })
            objects == 0 -> listOf(need(Karaka.KARMAN, "$MADE_TO_ACT (1.4.52)", accusative), need(Karaka.KARMAN, acted, accusative))
            objects == 1 -> listOf(need(Karaka.KARMAN, "$MADE_TO_ACT, or what is acted on (1.4.52)", accusative))
            else -> emptyList()
        }
        // Beside the passive's own agent another instrumental would not be told from it.
        val open = !passive && count(Karaka.KARTR, Vibhakti.TRTIYA) == 0 && !(either && objects > 1)
        return listOfNotNull(need(Karaka.KARMAN, acted, expressed).takeIf { objects == 0 },
            need(Karaka.KARTR, if (either) "$MADE_TO_ACT (1.4.53)" else MADE_TO_ACT, ending(Karaka.KARTR, true)).takeIf { open },
            need(Karaka.KARMAN, "$MADE_TO_ACT (1.4.53)", accusative).takeIf { open && either })
    }

    private fun madeObject(root: Dhatu, verb: TingantaPada): Boolean = when (root.sourceSurface) {
        // The vārttikas on 1.4.52 except these, and take दृश् in the parasmaipada.
        "नी", "वह्", "अद्", "खाद्", "भक्ष्" -> false
        "दृश्" -> verb.ting.affix?.pada == PadaType.PARASMAIPADA
        else -> root.hasArtha(DhatuArthaClass.MOTION, DhatuArthaClass.COGNITION, DhatuArthaClass.EATING, DhatuArthaClass.SPEECH) ||
            KarakaDhatuDomains.isCausativeObjectDomain(KarakaRuleContext(DhatuIdentity(root.sourceSurface),
                ParticipantFacts("causee", verb, emptySet()), emptyList(), Prayoga.CAUSATIVE, baseDhatu = root))
    }

    private fun ending(karaka: Karaka, passive: Boolean): String = when (karaka) {
        Karaka.KARMAN -> if (passive) "सुँ" else "अम्"
        Karaka.KARANA -> "टा"
        Karaka.SAMPRADANA -> "ङे"
        Karaka.APADANA -> "ङसिँ"
        Karaka.ADHIKARANA -> "ङि"
        else -> if (passive) "टा" else "सुँ"
    }
}
