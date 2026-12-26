package dev.panini.plugin.run

import com.intellij.openapi.Disposable
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.service
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.EditorFactory
import com.intellij.openapi.editor.event.EditorFactoryEvent
import com.intellij.openapi.editor.event.EditorFactoryListener
import com.intellij.openapi.editor.markup.HighlighterLayer
import com.intellij.openapi.editor.markup.LineMarkerRenderer
import com.intellij.openapi.editor.markup.RangeHighlighter
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VfsUtilCore
import com.intellij.ui.JBColor
import dev.panini.execution.ProgramSentences
import dev.panini.execution.SentenceStop
import java.awt.Color
import java.io.File

/** Which sentences of a file ran: every sentence by the lines it is on (from 0), and whether it did. */
internal class PvmFileCoverage(val file: File, val text: String, val sentences: List<Pair<IntRange, Boolean>>) {
    val ran: Int get() = sentences.count { it.second }

    fun summary(): String = "Coverage of ${file.name}: $ran of ${sentences.size} sentences ran." +
        sentences.filterNot { it.second }.map { it.first.first + 1 }.distinct().takeIf { it.isNotEmpty() }?.let { " Not reached: line ${it.joinToString(", ")}." }.orEmpty()
}

/** Gathers what the tests ran, over every program of a run. */
internal class PvmCoverageRecord {
    private val starts = linkedMapOf<File, MutableSet<Int>>()

    fun reached(entry: File, stop: SentenceStop) {
        val file = stop.sourceFile.let { if (it == null || it == entry.name) entry.absoluteFile else File(entry.absoluteFile.parentFile, it) }
        starts.getOrPut(file) { mutableSetOf() } += stop.span.start
    }

    fun files(): List<PvmFileCoverage> = starts.mapNotNull { (file, reached) ->
        val text = runCatching { file.readText() }.getOrNull() ?: return@mapNotNull null
        fun line(offset: Int) = text.asSequence().take(offset).count { it == '\n' }
        PvmFileCoverage(file, text, ProgramSentences.of(text).map { line(it.start)..line((it.endExclusive - 1).coerceAtLeast(it.start)) to
            // An input put into a sentence may stand for its first word, so where it began to run may be a word further on.
            reached.any { start -> start in it.start until it.endExclusive } })
    }
}

/** Shows in the editors, beside each sentence, whether the last tests ran it. The marks of a file go when it is edited. */
internal class PvmCoverage(private val project: Project) : Disposable {
    private val covered = mutableMapOf<File, PvmFileCoverage>()
    private val marks = mutableMapOf<Editor, List<RangeHighlighter>>()

    init {
        EditorFactory.getInstance().addEditorFactoryListener(object : EditorFactoryListener {
            override fun editorCreated(event: EditorFactoryEvent) { if (event.editor.project == project) mark(event.editor) }
            override fun editorReleased(event: EditorFactoryEvent) { marks.remove(event.editor) }
        }, this)
        EditorFactory.getInstance().eventMulticaster.addDocumentListener(object : com.intellij.openapi.editor.event.DocumentListener {
            override fun documentChanged(event: com.intellij.openapi.editor.event.DocumentEvent) =
                marks.keys.filter { it.document == event.document }.forEach(::clear)
        }, this)
    }

    val shown: Boolean get() = covered.isNotEmpty()

    /** From any thread. */
    fun show(files: List<PvmFileCoverage>) = ApplicationManager.getApplication().invokeLater({
        hide()
        files.associateByTo(covered) { it.file }
        EditorFactory.getInstance().allEditors.filter { it.project == project }.forEach(::mark)
    }, project.disposed)

    fun hide() {
        covered.clear()
        marks.keys.toList().forEach(::clear)
    }

    private fun clear(editor: Editor) { marks.remove(editor)?.forEach(RangeHighlighter::dispose) }

    private fun mark(editor: Editor) {
        val path = FileDocumentManager.getInstance().getFile(editor.document)?.takeIf { it.isInLocalFileSystem } ?: return
        val coverage = covered[VfsUtilCore.virtualToIoFile(path).absoluteFile] ?: return
        if (editor.document.text != coverage.text.replace("\r\n", "\n")) return
        clear(editor)
        marks[editor] = coverage.sentences.flatMap { (lines, ran) -> lines.map { it to ran } }.groupBy({ it.first }, { it.second })
            .filterKeys { it < editor.document.lineCount }.map { (line, ran) ->
                editor.markupModel.addLineHighlighter(line, HighlighterLayer.FIRST, null).apply {
                    // A line with a sentence that did not run is marked so, whatever else on it did.
                    lineMarkerRenderer = LineMarkerRenderer { _, graphics, area ->
                        graphics.color = if (ran.all { it }) RAN else NOT_RUN
                        graphics.fillRect(area.x, area.y, BAR, area.height)
                    }
                }
            }
    }

    override fun dispose() = hide()

    private companion object {
        const val BAR = 4
        val RAN = JBColor(Color(0x59A869), Color(0x499C54))
        val NOT_RUN = JBColor(Color(0xDB5860), Color(0xC75450))
    }
}

class PvmHideCoverageAction : AnAction(), DumbAware {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.EDT
    override fun update(event: AnActionEvent) { event.presentation.isEnabledAndVisible = event.project?.service<PvmCoverage>()?.shown == true }
    override fun actionPerformed(event: AnActionEvent) { event.project?.service<PvmCoverage>()?.hide() }
}
