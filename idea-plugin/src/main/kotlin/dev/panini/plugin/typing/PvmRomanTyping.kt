package dev.panini.plugin.typing

import com.intellij.codeInsight.AutoPopupController
import com.intellij.codeInsight.editorActions.TypedHandlerDelegate
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.actionSystem.ToggleAction
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.EditorModificationUtilEx
import com.intellij.openapi.fileTypes.FileType
import com.intellij.openapi.ide.CopyPasteManager
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.Key
import com.intellij.psi.PsiFile
import dev.panini.plugin.PvmFile
import dev.panini.plugin.settings.PvmSettings
import java.awt.datatransfer.StringSelection

/** Writes Devanāgarī as Roman letters are typed: r gives र्, then A makes it रा. */
class PvmRomanTypedHandler : TypedHandlerDelegate() {
    /** The word being typed: what was typed, and where it stands in the text. */
    private data class Word(val start: Int, val roman: String)

    override fun beforeCharTyped(c: Char, project: Project, editor: Editor, file: PsiFile, fileType: FileType): Result {
        if (file !is PvmFile || !PvmSettings.current().romanTyping || !RomanSanskrit.isRoman(c)) return Result.CONTINUE
        if (editor.caretModel.caretCount > 1 || editor.isViewer) return Result.CONTINUE
        val document = editor.document
        val caretLine = document.getLineStartOffset(document.getLineNumber(editor.caretModel.offset))
        if (document.charsSequence.subSequence(caretLine, editor.caretModel.offset).trimStart().startsWith("#")) return Result.CONTINUE
        if (editor.selectionModel.hasSelection()) EditorModificationUtilEx.deleteSelectedText(editor)
        val caret = editor.caretModel.offset
        val word = wordAt(editor, caret)
        val roman = word.roman + c
        val written = RomanSanskrit.toDevanagari(roman)
        ApplicationManager.getApplication().runWriteAction { document.replaceString(word.start, caret, written) }
        editor.caretModel.moveToOffset(word.start + written.length)
        editor.putUserData(WORD, Word(word.start, roman))
        if (c.isLetter()) AutoPopupController.getInstance(project).scheduleAutoPopup(editor)
        return Result.STOP
    }

    private fun wordAt(editor: Editor, caret: Int): Word {
        val text = editor.document.charsSequence
        editor.getUserData(WORD)?.let { word ->
            val written = RomanSanskrit.toDevanagari(word.roman)
            if (word.start + written.length == caret && text.startsWith(written, word.start)) return word
        }
        // A consonant left bare earlier takes the vowel typed after it.
        if (caret >= 2 && text[caret - 1] == '्') RomanSanskrit.consonantKey(text[caret - 2])?.let { return Word(caret - 2, it) }
        if (caret >= 1 && text[caret - 1] == '।') return Word(caret - 1, "|")
        return Word(caret, "")
    }

    private companion object { val WORD = Key.create<Word>("dev.panini.plugin.typing.word") }
}

/** Turns typing with Roman letters on and off. */
class PvmToggleRomanTypingAction : ToggleAction() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
    override fun isSelected(event: AnActionEvent): Boolean = PvmSettings.current().romanTyping
    override fun setSelected(event: AnActionEvent, state: Boolean) { PvmSettings.current().romanTyping = state }
    override fun update(event: AnActionEvent) {
        super.update(event)
        event.presentation.isEnabledAndVisible = event.getData(CommonDataKeys.PSI_FILE) is PvmFile
    }
}

/** What an action does with the selected text, or with the word at the caret where nothing is selected. */
abstract class PvmSelectionAction : AnAction() {
    override fun getActionUpdateThread(): ActionUpdateThread = ActionUpdateThread.BGT
    override fun update(event: AnActionEvent) {
        event.presentation.isEnabledAndVisible = event.getData(CommonDataKeys.PSI_FILE) is PvmFile && event.getData(CommonDataKeys.EDITOR) != null
    }

    override fun actionPerformed(event: AnActionEvent) {
        val editor = event.getData(CommonDataKeys.EDITOR) ?: return
        if (!editor.selectionModel.hasSelection()) editor.selectionModel.selectWordAtCaret(false)
        editor.selectionModel.selectedText?.let { perform(event.project ?: return, editor, it) }
    }

    protected abstract fun perform(project: Project, editor: Editor, text: String)
}

class PvmRomanToDevanagariAction : PvmSelectionAction() {
    override fun perform(project: Project, editor: Editor, text: String) = WriteCommandAction.runWriteCommandAction(project) {
        EditorModificationUtilEx.insertStringAtCaret(editor, RomanSanskrit.toDevanagari(text))
    }
}

class PvmCopyAsIastAction : PvmSelectionAction() {
    override fun perform(project: Project, editor: Editor, text: String) =
        CopyPasteManager.getInstance().setContents(StringSelection(RomanSanskrit.toIast(text)))
}
