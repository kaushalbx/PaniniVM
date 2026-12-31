package dev.panini

import org.eclipse.lsp4j.DidOpenTextDocumentParams
import org.eclipse.lsp4j.HoverParams
import org.eclipse.lsp4j.MessageActionItem
import org.eclipse.lsp4j.MessageParams
import org.eclipse.lsp4j.Position
import org.eclipse.lsp4j.PublishDiagnosticsParams
import org.eclipse.lsp4j.ShowMessageRequestParams
import org.eclipse.lsp4j.TextDocumentIdentifier
import org.eclipse.lsp4j.TextDocumentItem
import org.eclipse.lsp4j.services.LanguageClient
import java.util.concurrent.CompletableFuture
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PvmLanguageServerTest {
    private class Editor : LanguageClient {
        val published = mutableListOf<PublishDiagnosticsParams>()
        override fun publishDiagnostics(diagnostics: PublishDiagnosticsParams) { published += diagnostics }
        override fun telemetryEvent(event: Any?) = Unit
        override fun showMessage(message: MessageParams) = Unit
        override fun showMessageRequest(request: ShowMessageRequestParams): CompletableFuture<MessageActionItem> = CompletableFuture.completedFuture(null)
        override fun logMessage(message: MessageParams) = Unit
    }

    private val uri = "file:///sentence.pvm"
    private fun opened(text: String, editor: Editor = Editor()) = PvmLanguageServer().apply {
        connect(editor)
        textDocumentService.didOpen(DidOpenTextDocumentParams(TextDocumentItem(uri, "pvm", 1, text)))
    }

    @Test fun `the accent of a noun is shown over it`() {
        val told = opened("घृत + अम् खाद् + लट् + तिप् ।").textDocumentService.hover(HoverParams(TextDocumentIdentifier(uri), Position(0, 1))).get()
        assertEquals("स्वरः: घृ॒त (फिट् 1.21 घृतादीनां च)", told.contents.right.value)
    }

    @Test fun `an open sentence is shown with both ways to close it`() {
        val editor = Editor()
        opened("नौ + भिस् वस्त्र + जस् आङ् + नी + यक् + लोट् + झ ।", editor)
        val found = editor.published.single().diagnostics.single()
        assertEquals("ROLE_LEFT_OPEN", found.code.left)
        val said = found.message
        assertTrue("Write: नौ + भिस् करण + भिस् or नौ + भिस् कर्तृ + भिस्" in said, said)
    }
}
