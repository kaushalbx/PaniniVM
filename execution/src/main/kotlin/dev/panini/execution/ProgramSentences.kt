package dev.panini.execution

import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.ForEach
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.grammaticalInvocations
import dev.panini.vyakaranam.ast.relationSpan
import dev.panini.vyakaranam.parser.PaniniParser

/** The sentences of a program that an [ExecutionObserver] is told of when they run: what a run did not reach is the rest of them. */
object ProgramSentences {
    /** Each by its place, in the order written; empty where [source] does not parse. Declarations run nothing and are left out. */
    fun of(source: String): List<DocumentSourceSpan> {
        val document = runCatching { PaniniParser().parseDocument(source) }.getOrNull() ?: return emptyList()
        val registry = PrakriyaRegistry().also { it.registerDeclarations(PvmScript.fromDocument(document), null) }
        val top = Imports.strip(PvmScript.fromDocument(document)).filterIsInstance<PvmScriptStatement.Sentence>()
            .filter { it.semantics == PvmSentenceSemantics.Executable || it.semantics is PvmSentenceSemantics.StructuredConditional }.mapNotNull { it.program }
        val bodies = registry.all().flatMap { procedure -> runCatching { procedure.bodyAnalysis.executableBodies }.getOrDefault(emptyList()) }
            .filter { RangeDeclarationReading.boundary(it) == null }
        return (top + bodies).flatMap(::announced).mapNotNull { node ->
            node.grammaticalInvocations().mapNotNull { it.relationSpan() }.minByOrNull { it.start }
        }.distinctBy { it.start }.sortedBy { it.start }
    }

    private fun announced(node: ProgramNode): List<ProgramNode> = when (node) {
        is Sequence -> node.statements.flatMap(::announced)
        is Conditional -> listOf(node) + announced(node.consequent) + node.alternate?.let(::announced).orEmpty()
        is WhileLoop -> listOf(node) + announced(node.body) + node.exhausted?.let(::announced).orEmpty()
        is ForEach -> listOf(node) + announced(node.body)
        is Repeat -> listOf(node) + announced(node.body)
        else -> listOf(node)
    }
}
