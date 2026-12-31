package dev.panini.execution.binding

import dev.panini.core.Karaka
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.ProgramNodeTransformer
import dev.panini.vyakaranam.ast.Quotation

/**
 * अङ्कम् एकेन करणेन वर्धय: an instruction that has a means may be told which word is it (1.4.42). The word करण then says only what the
 * instruction already asks for, so the instruction is carried out as अङ्कम् एकेन वर्धय.
 */
object StatedMeans {
    fun lower(node: ProgramNode): ProgramNode = object : ProgramNodeTransformer() {
        override fun visitInvocation(node: Invocation): ProgramNode = unsaid(dev.panini.execution.StatedSense.marked(node))
        override fun visitQuotation(node: Quotation): ProgramNode = dev.panini.execution.StatedSense.quoted(node)?.let(::visitInvocation) ?: super.visitQuotation(node)
    }.transform(node)

    /** [node] without the word that says what is its means, or [node] itself where there is none. */
    fun unsaid(node: Invocation): Invocation {
        val sentence = node.vakya as? AkhyataVakya ?: return node
        val words = sentence.padas
        val stated = words.indices.filter { at -> states(words, at) }
        if (stated.isEmpty()) return node
        val dhatu = DhatuCache.resolve(sentence.tinganta) ?: return node
        if (!ProgramMeansConstruction.takesMeans(sentence.tinganta, dhatu)) return node
        val rest = words.filterIndexed { at, _ -> at !in stated }
        return node.copy(vakya = sentence.copy(sourceText = rest.joinToString(" ") { it.sourceText }, padas = rest))
    }

    /** A person or a doer noun would be read as the agent without the word; beside च, करण is a thing of that name. */
    private fun states(words: List<Pada>, at: Int): Boolean = at > 0 && StatedRole.of(words[at - 1], words[at]) == Karaka.KARANA &&
        !ProgramMeansConstruction.namesDoer(words[at - 1]) && (words.getOrNull(at + 1) as? AvyayaPada)?.form != "च"
}
