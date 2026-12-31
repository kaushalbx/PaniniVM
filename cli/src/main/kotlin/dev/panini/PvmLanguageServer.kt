package dev.panini

import dev.panini.core.Upasarga
import dev.panini.dhatupatha.DhatuPathaRegistration
import dev.panini.execution.ErrorGuide
import dev.panini.execution.PrakriyaDiagnosticSeverity
import dev.panini.execution.PrakriyaScriptValidator
import org.eclipse.lsp4j.CompletionItem
import org.eclipse.lsp4j.CompletionItemKind
import org.eclipse.lsp4j.CompletionList
import org.eclipse.lsp4j.CompletionOptions
import org.eclipse.lsp4j.CompletionParams
import org.eclipse.lsp4j.Diagnostic
import org.eclipse.lsp4j.DiagnosticSeverity
import org.eclipse.lsp4j.DidChangeConfigurationParams
import org.eclipse.lsp4j.DidChangeTextDocumentParams
import org.eclipse.lsp4j.DidChangeWatchedFilesParams
import org.eclipse.lsp4j.DidCloseTextDocumentParams
import org.eclipse.lsp4j.DidOpenTextDocumentParams
import org.eclipse.lsp4j.DidSaveTextDocumentParams
import org.eclipse.lsp4j.Hover
import org.eclipse.lsp4j.HoverParams
import org.eclipse.lsp4j.InitializeParams
import org.eclipse.lsp4j.InitializeResult
import org.eclipse.lsp4j.MarkupContent
import org.eclipse.lsp4j.MarkupKind
import org.eclipse.lsp4j.Position
import org.eclipse.lsp4j.PublishDiagnosticsParams
import org.eclipse.lsp4j.Range
import org.eclipse.lsp4j.ServerCapabilities
import org.eclipse.lsp4j.TextDocumentSyncKind
import org.eclipse.lsp4j.jsonrpc.messages.Either
import org.eclipse.lsp4j.launch.LSPLauncher
import org.eclipse.lsp4j.services.LanguageClient
import org.eclipse.lsp4j.services.LanguageClientAware
import org.eclipse.lsp4j.services.LanguageServer
import org.eclipse.lsp4j.services.TextDocumentService
import org.eclipse.lsp4j.services.WorkspaceService
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ConcurrentHashMap

/**
 * `pvm --lsp`: a language server over standard input and output, so editors other than IDEA (VS Code, Neovim, Helix,
 * Emacs) get the checks the IDEA plugin shows and completion of roots, prefixes and the file's procedures.
 */
class PvmLanguageServer : LanguageServer, LanguageClientAware {
    private var client: LanguageClient? = null
    private val documents = ConcurrentHashMap<String, String>()
    private val upasargas = Upasarga.entries.map { it.upadesha }.toSet()
    private val roots by lazy {
        DhatuPathaRegistration.allDhatus.map { dhatu ->
            CompletionItem(dhatu.upadesha).apply {
                kind = CompletionItemKind.Function
                detail = dhatu.arthaEnglish.ifBlank { dhatu.artha }
            }
        }.distinctBy { it.label }
    }

    override fun connect(client: LanguageClient) { this.client = client }

    override fun initialize(params: InitializeParams): CompletableFuture<InitializeResult> =
        CompletableFuture.completedFuture(InitializeResult(ServerCapabilities().apply {
            setTextDocumentSync(TextDocumentSyncKind.Full)
            completionProvider = CompletionOptions(false, listOf("+", " "))
            setHoverProvider(true)
        }))

    override fun shutdown(): CompletableFuture<Any> = CompletableFuture.completedFuture(null)
    override fun exit() { System.exit(0) }

    private fun check(uri: String) {
        val text = documents[uri] ?: return
        val diagnostics = runCatching { PrakriyaScriptValidator.validate(text) }.getOrElse { error ->
            listOf(dev.panini.execution.PrakriyaDiagnostic(0, 0, error.message ?: error.toString()))
        }.map { found ->
            Diagnostic(range(text, found.offset, found.length), buildString {
                append(found.message)
                found.replacement?.let { append("\nWrite: $it") }
                found.corrections.takeIf { found.replacement == null && it.isNotEmpty() }?.let { ways -> append("\nWrite: ${ways.joinToString(" or ") { it.replacement }}") }
                ErrorGuide.hint(found.code)?.let { append("\n$it") }
            }).apply {
                severity = if (found.severity == PrakriyaDiagnosticSeverity.WARNING) DiagnosticSeverity.Warning else DiagnosticSeverity.Error
                code = Either.forLeft(found.code)
                source = "pvm"
            }
        }
        client?.publishDiagnostics(PublishDiagnosticsParams(uri, diagnostics))
    }

    private fun position(text: String, offset: Int): Position {
        val before = text.take(offset.coerceIn(0, text.length))
        return Position(before.count { it == '\n' }, before.length - (before.lastIndexOf('\n') + 1))
    }

    private fun range(text: String, offset: Int, length: Int) = Range(position(text, offset), position(text, offset + length.coerceAtLeast(1)))

    private fun offset(text: String, position: Position): Int {
        val lines = text.split('\n')
        return lines.take(position.line).sumOf { it.length + 1 } + position.character.coerceAtMost(lines.getOrElse(position.line) { "" }.length)
    }

    private val documentService = object : TextDocumentService {
        override fun didOpen(params: DidOpenTextDocumentParams) {
            documents[params.textDocument.uri] = params.textDocument.text
            check(params.textDocument.uri)
        }

        override fun didChange(params: DidChangeTextDocumentParams) {
            documents[params.textDocument.uri] = params.contentChanges.last().text
            check(params.textDocument.uri)
        }

        override fun didClose(params: DidCloseTextDocumentParams) {
            documents.remove(params.textDocument.uri)
            client?.publishDiagnostics(PublishDiagnosticsParams(params.textDocument.uri, emptyList()))
        }

        override fun didSave(params: DidSaveTextDocumentParams) = check(params.textDocument.uri)

        /** Which text a root with its affix was read by: तनुँ + क्त is तत here, and तात with the marker उणादि; and the accent of the stem. */
        override fun hover(params: HoverParams): CompletableFuture<Hover?> {
            val text = documents[params.textDocument.uri].orEmpty()
            val told = dev.panini.execution.WordSource.hoverAt(text, offset(text, params.position))
            return CompletableFuture.completedFuture(told?.let { Hover(MarkupContent(MarkupKind.PLAINTEXT, it)) })
        }

        override fun completion(params: CompletionParams): CompletableFuture<Either<List<CompletionItem>, CompletionList>> {
            val text = documents[params.textDocument.uri].orEmpty()
            val before = text.take(offset(text, params.position))
            val prefixes = before.trimEnd().removeSuffix("+").trimEnd().split(Regex("\\s*\\+\\s*|\\s+")).takeLastWhile { it in upasargas }
            val items = buildList {
                // After its prefixes, the roots taught with them come first, in the form they are written.
                if (prefixes.isNotEmpty() && before.trimEnd().endsWith("+")) {
                    DhatuPathaRegistration.operationCatalog.prefixedForms(prefixes).forEach { (root, form) ->
                        add(CompletionItem(root).apply { kind = CompletionItemKind.Function; detail = form; sortText = "0$root" })
                    }
                }
                // After a stem, the taddhitas that a sūtra gives it, with the word each makes.
                if (before.trimEnd().endsWith("+")) dev.panini.execution.AffixSuggestions.after(before).forEach { given ->
                    add(CompletionItem(given.affix).apply { kind = CompletionItemKind.Operator; detail = "${given.word} · ${given.sutra}"; sortText = "0${given.affix}" })
                }
                Regex("([\\p{L}\\p{M}-]+) \\+ सुँ नाम प्रक्रिया").findAll(text).map { it.groupValues[1] }.distinct().forEach {
                    add(CompletionItem(it).apply { kind = CompletionItemKind.Method; detail = "प्रक्रिया"; sortText = "1$it" })
                }
                upasargas.forEach { add(CompletionItem(it).apply { kind = CompletionItemKind.Keyword; detail = "उपसर्गः"; sortText = "2$it" }) }
                roots.forEach { add(it.apply { sortText = "3${it.label}" }) }
            }
            return CompletableFuture.completedFuture(Either.forLeft(items))
        }
    }

    private val workspaceService = object : WorkspaceService {
        override fun didChangeConfiguration(params: DidChangeConfigurationParams) = Unit
        override fun didChangeWatchedFiles(params: DidChangeWatchedFilesParams) = Unit
    }

    override fun getTextDocumentService(): TextDocumentService = documentService
    override fun getWorkspaceService(): WorkspaceService = workspaceService

    companion object {
        fun run() {
            val server = PvmLanguageServer()
            val launcher = LSPLauncher.createServerLauncher(server, System.`in`, System.out)
            server.connect(launcher.remoteProxy)
            launcher.startListening().get()
        }
    }
}
