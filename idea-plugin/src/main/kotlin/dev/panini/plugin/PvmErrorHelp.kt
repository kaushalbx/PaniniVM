package dev.panini.plugin

import com.intellij.codeInsight.highlighting.TooltipLinkHandler
import com.intellij.codeInsight.intention.IntentionAction
import com.intellij.codeInsight.intention.LowPriorityAction
import com.intellij.codeInsight.intention.preview.IntentionPreviewInfo
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.popup.JBPopupFactory
import com.intellij.openapi.util.text.StringUtil
import com.intellij.psi.PsiFile
import com.intellij.ui.components.JBTextArea
import com.intellij.util.ui.JBUI
import dev.panini.execution.ErrorGuide

/** The error reference, opened from the link under a message. */
class PvmErrorLinkHandler : TooltipLinkHandler() {
    override fun handleLink(code: String, editor: Editor): Boolean {
        PvmErrorHelp.show(code, editor)
        return true
    }

    override fun getDescription(code: String, editor: Editor): String? =
        ErrorGuide.explain(code)?.let { "<html>${StringUtil.escapeXmlEntities(it).replace("\n", "<br>")}</html>" }

    companion object { const val PREFIX = "#pvm-error/" }
}

internal object PvmErrorHelp {
    fun show(code: String, editor: Editor) {
        val text = ErrorGuide.explain(code) ?: return
        val area = JBTextArea(text).apply {
            font = PvmUiFonts.forText(editor.component.font, text)
            isEditable = false
            lineWrap = true
            wrapStyleWord = true
            columns = 60
            border = JBUI.Borders.empty(8, 10)
        }
        JBPopupFactory.getInstance().createComponentPopupBuilder(area, area).setTitle(code).setMovable(true).setResizable(true)
            .createPopup().showInBestPositionFor(editor)
    }
}

/** Shows what an error code means, in full. */
class PvmExplainErrorFix(private val code: String) : IntentionAction, LowPriorityAction {
    override fun getText(): String = "Explain $code"
    override fun getFamilyName(): String = "Explain PaniniVM error"
    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean = editor != null
    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) { editor?.let { PvmErrorHelp.show(code, it) } }
    override fun startInWriteAction(): Boolean = false
    override fun generatePreview(project: Project, editor: Editor, file: PsiFile): IntentionPreviewInfo =
        ErrorGuide.explain(code)?.let { IntentionPreviewInfo.Html(StringUtil.escapeXmlEntities(it).replace("\n", "<br>")) } ?: IntentionPreviewInfo.EMPTY
}

/** `# noinspection CODE` on the line above a sentence settles that warning there. */
internal object PvmSuppression {
    private const val MARK = "noinspection"

    fun isSuppressed(text: String, offset: Int, code: String?): Boolean = code != null &&
        commentsAbove(text, offset).any { line -> line.substringAfter(MARK, "").split(' ', ',').any { it == code } }

    /** The comment lines that stand right above the sentence that holds [offset]. */
    private fun commentsAbove(text: String, offset: Int): List<String> =
        text.substring(0, sentenceLine(text, offset)).removeSuffix("\n").split('\n').takeLastWhile { it.trimStart().startsWith("#") }

    /** Where the line begins on which the sentence at [offset] begins. */
    fun sentenceLine(text: String, offset: Int): Int {
        fun lineStart(at: Int) = text.lastIndexOf('\n', at - 1) + 1
        var start = lineStart(offset)
        while (start > 0) {
            val above = text.substring(lineStart(start - 1), start - 1).trim()
            if (above.isEmpty() || above.startsWith("#") || above.last() in "।॥") break
            start = lineStart(start - 1)
        }
        return start
    }

    fun comment(code: String) = "# $MARK $code"
}

class PvmSuppressWarningFix(private val code: String, private val offset: Int) : IntentionAction, LowPriorityAction {
    override fun getText(): String = "Suppress $code for this sentence"
    override fun getFamilyName(): String = "Suppress PaniniVM warning"
    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean =
        editor != null && file is PvmFile && offset <= editor.document.textLength

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val document = editor?.document ?: return
        val line = PvmSuppression.sentenceLine(document.text, offset)
        val indent = document.text.substring(line).takeWhile { it == ' ' || it == '\t' }
        document.insertString(line, "$indent${PvmSuppression.comment(code)}\n")
    }

    override fun startInWriteAction(): Boolean = true
}

/** Declares the procedure a sentence calls, above that sentence; its one body sentence is there to be replaced. */
class PvmCreateProcedureFix(private val name: String, private val domain: String?, private val offset: Int) : IntentionAction {
    override fun getText(): String = "Declare procedure '$name'"
    override fun getFamilyName(): String = "Declare PaniniVM procedure"
    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean =
        editor != null && file is PvmFile && offset <= editor.document.textLength

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val document = editor?.document ?: return
        val item = (file as? PvmFile)?.canonicalDocument()?.itemSpans?.firstOrNull { offset >= it.start && offset < it.endExclusive }
        val at = PvmSuppression.sentenceLine(document.text, item?.start ?: offset)
        document.insertString(at, declaration(name, domain) + "\n\n")
    }

    override fun startInWriteAction(): Boolean = true

    companion object {
        internal fun declaration(name: String, domain: String?): String = (domain?.let { "${spaced(it)} + ङस् " }.orEmpty()) +
            "${spaced(name)} + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    शून्य + सुँ असँ + लट् + तिप् ॥"

        private fun spaced(term: String) = term.replace(Regex("\\s*\\+\\s*"), " + ").trim()
    }
}
