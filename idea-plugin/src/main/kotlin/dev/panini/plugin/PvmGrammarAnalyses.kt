package dev.panini.plugin

import com.intellij.util.containers.CollectionFactory
import com.intellij.openapi.progress.ProgressManager
import dev.panini.analysis.UktiAnalysis
import dev.panini.execution.PvmScript
import dev.panini.execution.PvmScriptStatement
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.ast.ProgramDocument

/** The analysis of every sentence of a parsed document, worked out once for that document and never under a lock. */
internal object PvmGrammarAnalyses {
    private val known = CollectionFactory.createConcurrentWeakIdentityMap<ProgramDocument, List<UktiAnalysis>>()

    fun of(document: ProgramDocument): List<UktiAnalysis> = known[document] ?: analyze(document).let { known.putIfAbsent(document, it) ?: it }

    private fun analyze(document: ProgramDocument): List<UktiAnalysis> = PvmScript.fromDocument(document).flatMap { statement ->
        when (statement) {
            is PvmScriptStatement.Sentence -> listOf(statement)
            is PvmScriptStatement.PrakriyaDefinition -> statement.body
            else -> emptyList()
        }
    }.mapNotNull { sentence ->
        ProgressManager.checkCanceled()
        sentence.ukti?.let { runCatching { VyakaranamExecutionAdapter.analyzeAsWritten(it) }.getOrNull() }
    }
}
