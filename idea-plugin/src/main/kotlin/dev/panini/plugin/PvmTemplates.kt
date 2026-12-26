package dev.panini.plugin

import com.intellij.codeInsight.template.TemplateActionContext
import com.intellij.codeInsight.template.TemplateContextType
import com.intellij.ide.actions.CreateFileFromTemplateAction
import com.intellij.ide.actions.CreateFileFromTemplateDialog
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiDirectory

/** Where the templates of PaniniVM.xml may be used: anywhere in a program but its comments. */
class PvmTemplateContext : TemplateContextType("PaniniVM") {
    override fun isInContext(context: TemplateActionContext): Boolean {
        if (context.file !is PvmFile) return false
        val before = context.file.text.take(context.startOffset).substringAfterLast('\n')
        return !before.trimStart().startsWith("#")
    }
}

/** New | PaniniVM Program. */
class PvmCreateFileAction : CreateFileFromTemplateAction("PaniniVM Program", "Creates a .pvm program", PvmIcons.FILE), DumbAware {
    override fun buildDialog(project: Project, directory: PsiDirectory, builder: CreateFileFromTemplateDialog.Builder) {
        builder.setTitle("New PaniniVM Program").addKind("Program", PvmIcons.FILE, "PVM Program").addKind("Program with a procedure", PvmIcons.FILE, "PVM Procedure")
    }

    override fun getActionName(directory: PsiDirectory?, newName: String, templateName: String?): String = "Create PaniniVM Program $newName"
}
