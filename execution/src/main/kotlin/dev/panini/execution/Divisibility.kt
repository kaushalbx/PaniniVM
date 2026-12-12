package dev.panini.execution

import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.ProgramNodeTransformer
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.parser.PaniniParser

/**
 * अङ्कः त्रिभिः विभाज्यः अस्ति, "the number is divisible by three": विभाज्य is वि + भज् + णिच् + यत् (3.1.97 अचो यत्, णि dropped by 6.4.51), "to be divided",
 * as भाज्य, the dividend of the Līlāvatī;
 * and the instrumental is the divisor, the agent of the kṛtya (2.3.71 कृत्यानां कर्तरि वा). It holds when the remainder is zero,
 * so it reads as अङ्कस्य त्रयाणां च शेषः शून्येन समः अस्ति (§7.16), in a condition, a भवेत् or a यद् clause alike.
 */
object Divisibility {
    private val parser = PaniniParser()

    fun lower(node: ProgramNode): ProgramNode = object : ProgramNodeTransformer() {
        override fun visitInvocation(node: Invocation): ProgramNode = remainder(node) ?: node
    }.transform(node)

    private fun remainder(node: Invocation): Invocation? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val verb = sentence.tinganta
        if (verb.dhatu.mulaDhatu !in setOf("अस्", "असँ", "भू") || verb.upasargas.isNotEmpty()) return null
        val words = sentence.padas.filter { it !== verb }
        val predicate = words.singleOrNull(::divisible) ?: return null
        val divisor = words.singleOrNull { (it as? SupBearingPada)?.sup?.text in setOf("टा", "भ्याम्", "भिस्") } ?: return null
        val negation = words.filterIsInstance<AvyayaPada>()
        if (negation.any { it.form != "न" }) return null
        val subject = (words - predicate - divisor - negation.toSet()).singleOrNull() as? SupBearingPada ?: return null
        // कति … विभाज्याः is a question; Question builds its selection and lowers that.
        if (subject is dev.panini.vyakaranam.ast.SankhyaPada && subject.stems.map(String::trim) == listOf("किम्", "डति")) return null
        if (((subject as? SubantaPada)?.pratipadika as? dev.panini.vyakaranam.ast.MulaPratipadika)?.text == "किम्") return null
        val tense = verb.sourceText.split("+").map(String::trim).let { parts -> parts.getOrNull(parts.size - 2) } ?: return null
        val text = "${genitive(subject) ?: return null} ${genitive(divisor) ?: return null} च शेष + सुँ शून्य + टा सम + सुँ " +
            (if (negation.isEmpty()) "" else "न ") + "${verb.dhatu.sourceText} + $tense + तिप् ।"
        val rewritten = runCatching { parser.parse(text).body as? Invocation }.getOrNull() ?: return null
        return rewritten
    }

    private fun divisible(pada: Pada): Boolean = ((pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.let {
        it.upasargas == listOf("वि") && it.dhatu.mulaDhatu in setOf("भज्", "भजँ") &&
            it.dhatu.sanadiAffixes == listOf(dev.panini.core.SanadiAffix.NIC) && it.krtPratyaya == "यत्"
    } == true

    /** The same word in the genitive of its number: the dividend and the divisor of शेष. */
    private fun genitive(pada: Pada): String? {
        val sup = (pada as? SupBearingPada)?.sup?.text ?: return null
        val case = mapOf("सुँ" to "ङस्", "औ" to "ओस्", "जस्" to "आम्", "टा" to "ङस्", "भ्याम्" to "ओस्", "भिस्" to "आम्")[sup] ?: return null
        return pada.sourceText.trim().removeSuffix(sup).trimEnd() + " " + case
    }
}
