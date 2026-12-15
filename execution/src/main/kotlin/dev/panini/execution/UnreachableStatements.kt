package dev.panini.execution

import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.ForEach
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Recurrence
import dev.panini.vyakaranam.ast.RelativeSelection
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.depthFirst
import dev.panini.vyakaranam.ast.grammaticalInvocations
import dev.panini.vyakaranam.ast.relationSpan

/**
 * Finds actions that can never run, because an action before them always leaves their block: a procedure result
 * (फलम् … अस्ति), a loop stop (तिष्ठ) or a script stop (विरम). The recognizers are the ones execution uses, and a
 * departure that depends on the caller, on data or on a loop running at all is never assumed.
 */
internal object UnreachableStatements {
    const val CODE = "UNREACHABLE_STATEMENT"

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> = buildList {
        // Declarations take effect without being executed, so only actions can be unreachable.
        val script = statements.filterIsInstance<PvmScriptStatement.Sentence>().filter(::isAction)
        Block(source, inProcedure = false, resultShadowed = true, this).check(script.mapNotNull { it.program })
        statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().forEach { definition ->
            Block(source, inProcedure = true, resultShadowed(definition), this).check(actions(definition))
        }
    }

    private fun isAction(sentence: PvmScriptStatement.Sentence): Boolean =
        sentence.semantics !is PvmSentenceSemantics.SchemaDeclaration

    /** A parameter or loop member named फल hides the result role, so such a sentence may not return. */
    fun resultShadowed(definition: PvmScriptStatement.PrakriyaDefinition): Boolean {
        val parameters = runCatching {
            PrakriyaSignatureCompiler.compile(definition.body, definition.prakriya.declaredResult,
                definition.prakriya.resultPredicate).parameters
        }.getOrNull() ?: return true
        return parameters.any { it.nameStem == RESULT } ||
            definition.body.mapNotNull { it.program }.flatMap { it.depthFirst() }.filterIsInstance<ForEach>().any { loop ->
                listOfNotNull(loop.member, loop.index, loop.reduction?.accumulator)
                    .any { it.pratipadika.referenceKey() == RESULT }
            }
    }

    /** Where a node is written. */
    fun written(source: String, node: ProgramNode): DocumentSourceSpan? {
        val spans = node.grammaticalInvocations().mapNotNull { it.relationSpan() }.toList()
        return if (spans.isNotEmpty()) DocumentSourceSpan(spans.minOf { it.start }, spans.maxOf { it.endExclusive })
            else SourceTextMap(source).locate(node.sourceText)?.span?.let { DocumentSourceSpan(it.start, it.endExclusive) }
    }

    /** The sentences of a procedure that are run, without its declarations and prohibitions. */
    fun actions(definition: PvmScriptStatement.PrakriyaDefinition): List<ProgramNode> = definition.body.filter { sentence ->
        isAction(sentence) && !sentence.isNishedha && !PrakriyaSignatureDeclarationParser.isDeclaration(sentence)
    }.mapNotNull { it.program }

    private class Block(
        private val source: String,
        private val inProcedure: Boolean,
        private val resultShadowed: Boolean,
        private val found: MutableList<PrakriyaDiagnostic>,
    ) {
        /** Reports the first action of a block that cannot be reached; whether the block always leaves. */
        fun check(nodes: List<ProgramNode>, inLoop: Boolean = false): Boolean {
            var left = false
            for (node in nodes) {
                if (left) {
                    report(node)
                    return true
                }
                left = leaves(node, inLoop)
            }
            return left
        }

        private fun leaves(node: ProgramNode, inLoop: Boolean): Boolean = when (node) {
            is Invocation -> NaturalScriptStop.matches(node) && !inProcedure ||
                inLoop && NaturalLoopStop.matches(node) ||
                inProcedure && ProcedureResultStatement.analyze(node, resultShadowed) is
                    ProcedureResultStatement.Analysis.Resolved
            is Sequence -> check(node.statements, inLoop)
            is Conditional -> {
                val consequent = leaves(node.consequent, inLoop)
                val alternate = node.alternate?.let { leaves(it, inLoop) } ?: false
                consequent && alternate
            }
            is Recurrence -> leaves(node.body, inLoop)
            // A loop may run no pass, and तिष्ठ leaves only the loop; its body is checked, nothing is concluded.
            is RelativeSelection -> if (node.distributive) false.also { leaves(node.main, true) } else leaves(node.main, inLoop)
            is ForEach -> false.also { leaves(node.body, true) }
            is Repeat -> false.also { leaves(node.body, true) }
            is WhileLoop -> false.also {
                leaves(node.body, true)
                node.exhausted?.let { leaves(it, inLoop) }
            }
            else -> false
        }

        private fun report(node: ProgramNode) {
            val span = written(source, node) ?: return
            found += PrakriyaDiagnostic(
                offset = span.start,
                length = span.endExclusive - span.start,
                message = "This action never runs: an action before it always leaves the block.",
                severity = PrakriyaDiagnosticSeverity.WARNING,
                code = CODE,
                offendingText = source.substring(span.start, span.endExclusive),
            )
        }
    }

    private const val RESULT = "फल"
}
