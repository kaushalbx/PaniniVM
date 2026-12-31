package dev.panini.plugin.edit

import com.intellij.codeInsight.hint.HintManager
import com.intellij.codeInsight.intention.IntentionAction
import com.intellij.codeInsight.intention.preview.IntentionPreviewInfo
import com.intellij.codeInsight.template.TemplateManager
import com.intellij.codeInsight.template.impl.TextExpression
import com.intellij.lang.Language
import com.intellij.lang.refactoring.InlineActionHandler
import com.intellij.lang.refactoring.RefactoringSupportProvider
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.InputValidator
import com.intellij.openapi.ui.Messages
import com.intellij.openapi.ui.popup.JBPopupFactory
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiDocumentManager
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.refactoring.RefactoringActionHandler
import com.intellij.refactoring.rename.RenameHandler
import dev.panini.execution.Imports
import dev.panini.plugin.PvmFile
import dev.panini.plugin.PvmLanguage
import dev.panini.plugin.PvmProjectFileIndex
import dev.panini.plugin.PvmSymbolResolver
import dev.panini.plugin.PvmUiFonts
import dev.panini.plugin.isPvmLexicalRoot
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada

/** Makes [edits] as one step that can be undone. */
private fun apply(project: Project, editor: Editor, file: PsiFile?, name: String, edits: List<Edit>) =
    WriteCommandAction.runWriteCommandAction(project, name, null, {
        val document = editor.document
        edits.lastFirst().forEach { document.replaceString(it.range.startOffset, it.range.endOffset, it.text) }
        PsiDocumentManager.getInstance(project).commitDocument(document)
    }, *listOfNotNull(file).toTypedArray())

private inline fun orSay(editor: Editor, block: () -> Unit) {
    try { block() } catch (refusal: CannotEdit) { HintManager.getInstance().showErrorHint(editor, refusal.message.orEmpty()) }
}

private fun <T> choose(editor: Editor, title: String, items: List<T>, shown: (T) -> String, chosen: (T) -> Unit) {
    val font = PvmUiFonts.forText(editor.component.font, items.joinToString("", transform = shown), editor.colorsScheme.editorFontSize2D)
    JBPopupFactory.getInstance().createPopupChooserBuilder(items).setTitle(title)
        .setRenderer(object : javax.swing.DefaultListCellRenderer() {
            @Suppress("UNCHECKED_CAST")
            override fun getListCellRendererComponent(list: javax.swing.JList<*>?, value: Any?, index: Int, selected: Boolean, focused: Boolean): java.awt.Component =
                super.getListCellRendererComponent(list, (value as T?)?.let(shown).orEmpty(), index, selected, focused).also { it.font = font }
        })
        .setNamerForFiltering(shown).setItemChosenCallback(chosen).createPopup().showInBestPositionFor(editor)
}

/** Intentions that ask a question or change a whole sentence show no preview: what they do is chosen after. */
abstract class PvmEditIntention(private val family: String) : IntentionAction {
    override fun getFamilyName(): String = family
    override fun getText(): String = family
    override fun startInWriteAction(): Boolean = false
    override fun generatePreview(project: Project, editor: Editor, file: PsiFile): IntentionPreviewInfo = IntentionPreviewInfo.EMPTY
}

/** Another case, number, person or tense for the word at the caret. */
class PvmChangeFormIntention : PvmEditIntention("Change the form of this word…") {
    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean {
        val word = (file as? PvmFile)?.canonicalDocument()?.wordAt(editor?.caretModel?.offset ?: return false) ?: return false
        return word is SubantaPada || word is TingantaPada && word.priorAction == null
    }

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val source = file as? PvmFile ?: return
        val word = source.canonicalDocument()?.wordAt(editor?.caretModel?.offset ?: return) ?: return
        val forms = PvmWordForms.of(source.text, word)
        if (forms.isEmpty()) return HintManager.getInstance().showErrorHint(editor, "No other form of this word is known.")
        choose(editor, "Forms", forms, { "${it.surface}    ${it.label}" }) { apply(project, editor, file, familyName, listOf(it.edit)) }
    }
}

class PvmChangeVoiceIntention : PvmEditIntention("Change the voice of this sentence") {
    private var passive = false
    override fun getText(): String = if (passive) "Make this sentence active (कर्तरि)" else "Make this sentence passive (कर्मणि)"

    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean {
        val verb = verb(editor, file) ?: return false
        passive = verb.isKarmani
        // असँ and भू only join a subject to what is said of it.
        return verb.dhatu.mulaDhatu !in setOf("असँ", "अस्", "भू")
    }

    private fun verb(editor: Editor?, file: PsiFile?): TingantaPada? {
        val document = (file as? PvmFile)?.canonicalDocument() ?: return null
        return PvmVoice.verbAt(document, editor?.caretModel?.offset ?: return null)
    }

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val source = file as? PvmFile ?: return
        val document = source.canonicalDocument() ?: return
        orSay(editor ?: return) {
            apply(project, editor, file, familyName, PvmVoice.change(source.text, document, editor.caretModel.offset, PvmProjectFileIndex.knownOperationStems(source)))
        }
    }
}

/** Offers the participants the verb takes and does not have, and puts in the one chosen, with its ending, before the verb. */
class PvmVerbNeedsIntention : PvmEditIntention("Add what this verb takes…") {
    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean {
        val word = (file as? PvmFile)?.canonicalDocument()?.wordAt(editor?.caretModel?.offset ?: return false)
        return word is TingantaPada && word.priorAction == null
    }

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val document = (file as? PvmFile)?.canonicalDocument() ?: return
        val verb = document.wordAt(editor?.caretModel?.offset ?: return) as? TingantaPada ?: return
        val needs = PvmVerbNeeds.of(document, verb)
        if (needs.isEmpty()) return HintManager.getInstance().showInformationHint(editor, "This verb has all it takes.")
        choose(editor, "What ${verb.dhatu.mulaDhatu} takes", needs, { "${it.karaka.sanskritName}    … + ${it.ending}    ${it.meaning}${if (it.required) "" else " (optional)"}" }) { need ->
            WriteCommandAction.runWriteCommandAction(project, familyName, null, {
                editor.caretModel.moveToOffset(verb.range!!.startOffset)
                val manager = TemplateManager.getInstance(project)
                val template = manager.createTemplate("", "").apply { isToReformat = false }
                template.addVariable("WORD", TextExpression("शब्द"), true)
                template.addTextSegment(" + ${need.ending} ")
                manager.startTemplate(editor, template)
            }, file)
        }
    }
}

/** Says what a command is for, so that it is checked once the command is done (§19.19). */
class PvmPurposeIntention : PvmEditIntention("Say what this is for, and check it…") {
    private fun found(editor: Editor?, file: PsiFile?) =
        (file as? PvmFile)?.canonicalDocument()?.let { PvmPurpose.of(it, editor?.caretModel?.offset ?: return null) }

    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean = found(editor, file) != null

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val (place, purposes) = found(editor, file) ?: return
        choose(editor ?: return, "What it is for", purposes, { "${it.text.trim()}    ${it.meaning}" }) { put(project, editor, file, place, it) }
    }

    internal fun put(project: Project, editor: Editor, file: PsiFile?, place: Int, purpose: Purpose) =
        WriteCommandAction.runWriteCommandAction(project, familyName, null, {
            editor.caretModel.moveToOffset(place)
            val manager = TemplateManager.getInstance(project)
            val template = manager.createTemplate("", "").apply { isToReformat = false }
            template.addTextSegment(purpose.before)
            template.addVariable("VALUE", TextExpression(purpose.value), true)
            template.addTextSegment(purpose.after)
            manager.startTemplate(editor, template)
        }, *listOfNotNull(file).toTypedArray())
}

/** Names the file a called procedure comes from, so that no other file's procedure of that name can be meant. */
class PvmImportProcedureIntention : PvmEditIntention("Import this procedure") {
    private class Import(val procedure: String, val files: List<String>)

    private fun found(editor: Editor?, file: PsiFile?): Import? {
        val source = file as? PvmFile ?: return null
        val document = source.canonicalDocument() ?: return null
        val identity = PvmSymbolResolver.prakriyaReferenceIdentityAt(document, editor?.caretModel?.offset ?: return null,
            PvmProjectFileIndex.knownOperationStems(source)) ?: return null
        if (!isPvmLexicalRoot(identity.first) || Imports.all(source.text).any { identity.first in it.procedures }) return null
        val files = PvmProjectFileIndex.documentsForIdentity(source, identity).map { it.first }
            .filter { it != source && it.virtualFile?.url != source.virtualFile?.url }.map { it.name.substringBeforeLast('.') }.distinct()
        return files.takeIf { it.isNotEmpty() }?.let { Import(identity.first, it) }
    }

    override fun isAvailable(project: Project, editor: Editor?, file: PsiFile?): Boolean = found(editor, file) != null

    override fun invoke(project: Project, editor: Editor?, file: PsiFile?) {
        val import = found(editor ?: return, file) ?: return
        fun from(name: String) {
            // A file in Latin letters is named by its Devanāgarī stem, which those letters do not settle: ganita is गणित.
            val stem = if (name.any { it in '\u0900'..'\u097F' }) name else Messages.showInputDialog(project, "The Devanāgarī name of $name.pvm:", "Import ${import.procedure}",
                null, "", object : InputValidator {
                    override fun checkInput(input: String) = isPvmLexicalRoot(input.trim()) && Imports.names(input.trim(), name)
                    override fun canClose(input: String) = checkInput(input)
                })?.trim() ?: return
            apply(project, editor, file, familyName, listOf(PvmRefactor.import(editor.document.text, stem, import.procedure)))
        }
        if (import.files.size == 1) from(import.files.single()) else choose(editor, "Import ${import.procedure} from", import.files, { it }, ::from)
    }
}

/** Refactor | Extract Method: the selected sentences become a procedure, and a call stands in their place. */
class PvmRefactoringSupport : RefactoringSupportProvider() {
    override fun isAvailable(context: PsiElement): Boolean = context.containingFile is PvmFile
    override fun getExtractMethodHandler(): RefactoringActionHandler = PvmExtractProcedureHandler()
}

internal class PvmExtractProcedureHandler : RefactoringActionHandler {
    override fun invoke(project: Project, elements: Array<PsiElement>, context: DataContext?) = Unit

    override fun invoke(project: Project, editor: Editor, file: PsiFile, context: DataContext?) = orSay(editor) {
        val document = (file as? PvmFile)?.canonicalDocument() ?: throw CannotEdit("The program has an error to mend first.")
        val selection = editor.selectionModel.let { if (it.hasSelection()) TextRange(it.selectionStart, it.selectionEnd) else TextRange.from(editor.caretModel.offset, 0) }
        val range = PvmRefactor.sentences(file.text, document, selection) ?: throw CannotEdit("Select whole sentences.")
        val name = Messages.showInputDialog(project, "Name of the procedure, one stem without an ending:", "Extract Procedure", null, "", null)?.trim() ?: return
        // The index may still know the name of a procedure that is gone, so the declarations themselves are asked.
        if (PvmProjectFileIndex.documentsForIdentity(file, name to null).any { (other, _) -> other.canonicalDocument()?.items.orEmpty()
                .any { (it as? dev.panini.vyakaranam.ast.Prakriya)?.nameIdentity == name } }) throw CannotEdit("The project already has a procedure '$name'.")
        val available = PvmRefactor.inputs(file.text, document, range)
        val inputs = if (available.isEmpty()) emptyMap() else PvmRefactor.readInputs(Messages.showInputDialog(project,
            "Inputs, each with its kind, or nothing to share the program's values.\nThese sentences use: " +
                available.entries.joinToString { (value, kind) -> "$value ${kind ?: "…"}" }, "Extract Procedure", null, "", null) ?: return)
        apply(project, editor, file, "Extract Procedure", PvmRefactor.extract(file.text, document, range, name, inputs))
    }
}

/** Refactor | Inline: on a call, that call; on the declaration, every call. */
class PvmInlineProcedureHandler : InlineActionHandler() {
    override fun isEnabledForLanguage(language: Language): Boolean = language == PvmLanguage.INSTANCE
    override fun canInlineElement(element: PsiElement): Boolean = element.containingFile is PvmFile

    override fun inlineElement(project: Project, editor: Editor?, element: PsiElement) {
        orSay(editor ?: return) {
            val file = PsiDocumentManager.getInstance(project).getPsiFile(editor.document) as? PvmFile ?: return
            val document = file.canonicalDocument() ?: throw CannotEdit("The program has an error to mend first.")
            val offset = editor.caretModel.offset
            val known = PvmProjectFileIndex.knownOperationStems(file)
            val name = PvmSymbolResolver.prakriyaIdentityAt(document, offset, known)?.first ?: throw CannotEdit("Put the caret on a procedure's name.")
            val declared = document.prakriyaNameSpans.values.any { offset in it.start..it.endExclusive }
            // Other files find a procedure by its name.
            val elsewhere = PvmProjectFileIndex.documents(file).any { (other, _) -> other.virtualFile?.url != file.virtualFile?.url && name in PvmRefactor.words(other.text) }
            apply(project, editor, file, "Inline Procedure", PvmRefactor.inline(file.text, document, name, if (declared) null else offset, elsewhere))
        }
    }
}

/** Rename on a name the program gives a value to. Procedures and their inputs have their own rename. */
class PvmRenameValueHandler : RenameHandler {
    override fun isAvailableOnDataContext(context: DataContext): Boolean = target(context) != null
    override fun isRenaming(context: DataContext): Boolean = isAvailableOnDataContext(context)
    override fun invoke(project: Project, elements: Array<PsiElement>, context: DataContext?) = Unit

    private fun target(context: DataContext): String? {
        val editor = CommonDataKeys.EDITOR.getData(context) ?: return null
        val file = CommonDataKeys.PSI_FILE.getData(context) as? PvmFile ?: return null
        return target(file, editor.caretModel.offset)
    }

    internal fun target(file: PvmFile, offset: Int): String? {
        val document = file.canonicalDocument() ?: return null
        val text = file.text
        val known = PvmProjectFileIndex.knownOperationStems(file)
        return PvmRefactor.valueNames(text, document).firstOrNull { name -> name !in known && PvmRefactor.places(text, name).any { it.containsOffset(offset) } }
            // The input of a procedure is a slot of that procedure alone.
            ?.takeIf { name -> dev.panini.execution.LocalNames.at(text, offset).parameters.none { it.nameStem == name } }
    }

    override fun invoke(project: Project, editor: Editor, file: PsiFile, context: DataContext?) = orSay(editor) {
        val source = file as? PvmFile ?: return
        val name = target(source, editor.caretModel.offset) ?: return
        val to = Messages.showInputDialog(project, "New name for '$name' throughout this file:", "Rename", null, name, null)?.trim() ?: return
        if (to != name) rename(project, editor, source, name, to)
    }

    internal fun rename(project: Project, editor: Editor, file: PvmFile, name: String, to: String) {
        apply(project, editor, file, "Rename", PvmRefactor.rename(file.text, name, to))
        val others = related(file).filter { name in PvmRefactor.words(it.text) }.map { it.name }
        if (others.isNotEmpty()) HintManager.getInstance().showInformationHint(editor, "'$name' also stands in ${others.joinToString()}, which shares procedures with this file and was not changed.")
    }

    /** The files whose procedures this one calls, and those that call its own: a procedure without inputs sees its caller's names. */
    private fun related(file: PvmFile): List<PvmFile> {
        fun declared(document: dev.panini.vyakaranam.ast.ProgramDocument) = document.items.filterIsInstance<dev.panini.vyakaranam.ast.Prakriya>().map { it.nameIdentity }.toSet()
        val own = file.canonicalDocument()?.let(::declared).orEmpty()
        val words = PvmRefactor.words(file.text)
        return PvmProjectFileIndex.documents(file).filter { (other, _) -> other.virtualFile?.url != file.virtualFile?.url }
            .filter { (other, document) -> declared(document).any { it in words } || PvmRefactor.words(other.text).any { it in own } }.map { it.first }
    }
}
