package dev.panini.plugin

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.ExternalAnnotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.application.runReadAction
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.progress.ProgressManager
import com.intellij.openapi.util.TextRange
import com.intellij.openapi.util.text.StringUtil
import com.intellij.psi.PsiFile
import dev.panini.analysis.FrameDiagnostic
import dev.panini.analysis.FrameDiagnosticSeverity
import dev.panini.analysis.KriyaFrame
import dev.panini.analysis.UktiAnalysis
import dev.panini.execution.ErrorGuide
import dev.panini.execution.EvenNominatives
import dev.panini.execution.PrakriyaDiagnostic
import dev.panini.execution.PrakriyaDiagnosticSeverity
import dev.panini.execution.PrakriyaScriptValidator
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.vyakaranam.parser.PaniniParser

/**
 * The checks of a whole program, run after a pause in typing and without holding the editor: they need only the text and its
 * parsed document. Colours stay with [PvmAnnotator], which is quick.
 */
class PvmExternalAnnotator : ExternalAnnotator<PvmExternalAnnotator.Source, List<PvmExternalAnnotator.Finding>>() {
    class Source(val file: PvmFile, val text: String, val document: ProgramDocument?)

    /** One thing found, with its fixes; [code] is a code of the error reference where it has one. */
    class Finding(val range: TextRange, val severity: HighlightSeverity, val message: String, val code: String? = null,
        val diagnostic: PrakriyaDiagnostic? = null, val missingProcedure: Pair<String, String?>? = null)

    override fun collectInformation(file: PsiFile, editor: Editor, hasErrors: Boolean): Source? = collectInformation(file)

    override fun collectInformation(file: PsiFile): Source? = (file as? PvmFile)?.takeIf { it.text.isNotBlank() }
        ?.let { Source(it, it.text, it.canonicalDocument()) }

    override fun doAnnotate(source: Source): List<Finding> {
        val all = findings(source)
        // The two readings of an instrumental in a passive say more than that its relation is not settled, so only they are shown.
        val open = all.filter { it.code == "ROLE_LEFT_OPEN" }.map { it.range }
        val found = all.filterNot { it.code != "ROLE_LEFT_OPEN" && it.severity == HighlightSeverity.WARNING && it.range in open }
        // A warning the writer has settled is marked in the comment above its sentence.
        return found.filterNot { it.severity == HighlightSeverity.WARNING && PvmSuppression.isSuppressed(source.text, it.range.startOffset, it.code) }
    }

    override fun apply(file: PsiFile, findings: List<Finding>, holder: AnnotationHolder) {
        val length = file.textLength
        for (finding in findings) {
            if (finding.range.endOffset > length) continue
            val annotation = holder.newAnnotation(finding.severity, finding.message).range(finding.range)
            finding.code?.takeIf { ErrorGuide.entry(it) != null }?.let { code ->
                annotation.tooltip(tooltip(finding.message, code))
                annotation.withFix(PvmExplainErrorFix(code))
            }
            finding.diagnostic?.let { diagnostic ->
                diagnostic.corrections.forEach { correction ->
                    val range = TextRange(correction.span.start.coerceIn(0, length), correction.span.endExclusive.coerceIn(0, length))
                    annotation.withFix(PvmSourceReplacementQuickFix(range, correction.replacement, correction.description))
                }
                diagnostic.replacement?.takeIf { diagnostic.corrections.isEmpty() }?.let {
                    annotation.withFix(PvmSourceReplacementQuickFix(finding.range, it, diagnostic.message))
                }
                diagnostic.missingParameters.forEach { annotation.withFix(PvmSupplyMissingArgumentQuickFix(finding.range.endOffset, it)) }
            }
            finding.missingProcedure?.let { (name, domain) -> annotation.withFix(PvmCreateProcedureFix(name, domain, finding.range.startOffset)) }
            if (finding.severity == HighlightSeverity.WARNING && finding.code != null)
                annotation.withFix(PvmSuppressWarningFix(finding.code, finding.range.startOffset))
            annotation.create()
        }
    }

    private fun tooltip(message: String, code: String): String {
        val section = ErrorGuide.section(code)?.let { ", §$it" }.orEmpty()
        return "<html>${StringUtil.escapeXmlEntities(message).replace("\n", "<br>")}<br>" +
            "<a href=\"${PvmErrorLinkHandler.PREFIX}$code\">What $code means$section</a></html>"
    }

    private fun findings(source: Source): List<Finding> {
        val text = source.text
        val document = source.document
        if (document != null) return unresolvedProcedures(source.file, document) +
            PrakriyaScriptValidator.validate(text, document).map { finding(text, it) } + frameFindings(PvmGrammarAnalyses.of(document)) +
            EvenNominatives.find(text).map { even -> Finding(TextRange(even.start, even.endExclusive), HighlightSeverity.WEAK_WARNING, even.message,
                diagnostic = PrakriyaDiagnostic(even.start, even.endExclusive - even.start, even.message, PrakriyaDiagnosticSeverity.WARNING, replacement = even.inCases)) }

        // Parsing may fail after the syntax was read, with a diagnostic that has its own code and place.
        val semantic = runCatching { PrakriyaScriptValidator.validate(text) }.getOrDefault(emptyList())
            .filter { it.code != "INVALID_SOURCE" || it.replacement != null }
        if (semantic.any { it.severity == PrakriyaDiagnosticSeverity.ERROR }) return semantic.map { finding(text, it) }
        val syntax = runCatching { PaniniParser().validate(text) }.getOrDefault(emptyList()).map { error ->
            val start = offset(text, error.line, error.column)
            Finding(TextRange(start, (start + (error.offendingText?.length ?: 1).coerceAtLeast(1)).coerceAtMost(text.length)),
                HighlightSeverity.ERROR, "PaniniVM syntax error: ${error.message}", "SYNTAX_ERROR")
        }
        return semantic.map { finding(text, it) } + syntax
    }

    private fun finding(text: String, diagnostic: PrakriyaDiagnostic): Finding {
        val start = diagnostic.offset.coerceIn(0, text.length)
        return Finding(TextRange(start, (start + diagnostic.length).coerceIn(start, text.length)),
            if (diagnostic.severity == PrakriyaDiagnosticSeverity.WARNING) HighlightSeverity.WARNING else HighlightSeverity.ERROR,
            diagnostic.message, diagnostic.code, diagnostic)
    }

    private fun unresolvedProcedures(file: PvmFile, document: ProgramDocument): List<Finding> = runReadAction {
        if (!file.isValid) return@runReadAction emptyList()
        val knownNames = PvmProjectFileIndex.knownOperationStems(file)
        PvmSymbolResolver.prakriyaReferenceSpans(document).mapNotNull { span ->
            ProgressManager.checkCanceled()
            val identity = PvmSymbolResolver.prakriyaReferenceIdentityAt(document, span.start, knownNames) ?: return@mapNotNull null
            if (resolvePrakriyaTargets(file, identity).isNotEmpty()) return@mapNotNull null
            val qualified = identity.second?.let { "$it :: ${identity.first}" } ?: identity.first
            Finding(TextRange(span.start, span.endExclusive), HighlightSeverity.ERROR, "Unresolved PaniniVM prakriyā '$qualified'.",
                missingProcedure = identity)
        }
    }

    /** The analyzer's own kāraka and kriyā diagnostics, each once at its place. */
    private fun frameFindings(analyses: List<UktiAnalysis>): List<Finding> = analyses.flatMap { analysis ->
        analysis.frames.flatMap { frame -> frame.diagnostics.map { frame to it } } + analysis.diagnostics.mapNotNull { diagnostic ->
            analysis.frames.firstOrNull { it.vakya.sourceText == diagnostic.sourceText }?.let { it to diagnostic }
        }
    }.mapNotNull { (frame, diagnostic) -> diagnosticSpan(frame, diagnostic)?.let { diagnostic to it } }
        .distinctBy { (diagnostic, span) -> Triple(diagnostic.code, span.start, span.endExclusive) }
        .map { (diagnostic, span) ->
            Finding(TextRange(span.start, span.endExclusive), diagnostic.severity.highlightSeverity(), diagnostic.message, diagnostic.code.name)
        }

    private fun diagnosticSpan(frame: KriyaFrame, diagnostic: FrameDiagnostic): DocumentSourceSpan? {
        val padas = frame.relations.map { it.participant.pada } + listOfNotNull(frame.kriya?.analysis?.pada)
        padas.filter { it.sourceText == diagnostic.sourceText }.mapNotNull { (it as? SourceLocatedNode)?.sourceSpan }
            .minByOrNull { it.endExclusive - it.start }?.let { return it }
        if (diagnostic.sourceText != frame.vakya.sourceText) return null
        val spans = padas.mapNotNull { (it as? SourceLocatedNode)?.sourceSpan }
        return if (spans.isEmpty()) null else DocumentSourceSpan(spans.minOf { it.start }, spans.maxOf { it.endExclusive })
    }

    private fun FrameDiagnosticSeverity.highlightSeverity(): HighlightSeverity = when (this) {
        FrameDiagnosticSeverity.ERROR -> HighlightSeverity.ERROR
        FrameDiagnosticSeverity.WARNING -> HighlightSeverity.WARNING
        FrameDiagnosticSeverity.INFO -> HighlightSeverity.INFORMATION
    }

    /** The offset of a line (from 1) and column (from 0). */
    private fun offset(text: String, line: Int, column: Int): Int =
        (text.split('\n').take(line - 1).sumOf { it.length + 1 } + column).coerceIn(0, text.length)
}
