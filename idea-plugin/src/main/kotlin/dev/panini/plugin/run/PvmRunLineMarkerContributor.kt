package dev.panini.plugin.run

import com.intellij.execution.Executor
import com.intellij.execution.executors.DefaultDebugExecutor
import com.intellij.execution.executors.DefaultRunExecutor
import com.intellij.execution.lineMarker.RunLineMarkerContributor
import com.intellij.icons.AllIcons
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.psi.PsiElement
import com.intellij.psi.util.CachedValueProvider
import com.intellij.psi.util.CachedValuesManager
import com.intellij.psi.util.PsiTreeUtil
import dev.panini.execution.ShouldStatement
import dev.panini.plugin.PvmFile
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.relationSpan
import java.io.File
import javax.swing.Icon

/** Run at the top of a program, and a test mark beside each of its भवेत् checks. */
class PvmRunLineMarkerContributor : RunLineMarkerContributor() {
    override fun getInfo(element: PsiElement): Info? {
        // Markers belong to leaves, so each stands once.
        if (element.firstChild != null) return null
        val file = element.containingFile as? PvmFile ?: return null
        val start = element.textRange.startOffset
        val checks = checkStarts(file)
        if (start == 0 && PsiTreeUtil.prevLeaf(element) == null) return Info(AllIcons.Actions.Execute, listOfNotNull(
            Launch("Run", AllIcons.Actions.Execute, file, PvmRunMode.VM),
            Launch("Debug", AllIcons.Actions.StartDebugger, file, PvmRunMode.VM, DefaultDebugExecutor.getDebugExecutorInstance()),
            Launch("Run in a Separate Process", AllIcons.Actions.Execute, file, PvmRunMode.CLI),
            Launch("Run Compiled", AllIcons.Actions.Compile, file, PvmRunMode.COMPILED),
            if (checks.isEmpty()) null else Launch("Run Tests", AllIcons.RunConfigurations.TestState.Run, file, PvmRunMode.TEST),
        ).toTypedArray()) { "Run program" }
        if (start !in checks) return null
        val path = file.virtualFile?.path ?: return null
        val line = file.viewProvider.document?.getLineNumber(start)?.plus(1) ?: return null
        // The mark shows how the check went the last time it was run.
        return Info(getTestStateIcon(PvmTestReport.url(File(path), line), file.project, false),
            arrayOf(Launch("Run This Program's Tests", AllIcons.RunConfigurations.TestState.Run, file, PvmRunMode.TEST))) { "Run tests" }
    }

    private class Launch(text: String, icon: Icon, private val file: PvmFile, private val mode: PvmRunMode,
        private val executor: Executor = DefaultRunExecutor.getRunExecutorInstance()) : AnAction(text, null, icon) {
        override fun actionPerformed(event: AnActionEvent) {
            val project = event.project ?: return
            file.virtualFile?.let { PvmLauncher.launch(project, it.path, mode, executor) }
        }
    }

    internal companion object {
        /** Where each check of the program itself begins. */
        fun checkStarts(file: PvmFile): Set<Int> = CachedValuesManager.getCachedValue(file) {
            CachedValueProvider.Result.create(file.canonicalDocument()?.items.orEmpty().mapNotNullTo(mutableSetOf()) { item ->
                ((item as? Ukti)?.body as? Invocation)?.takeIf { ShouldStatement.condition(it) != null }?.relationSpan()?.start
            }, file)
        }
    }
}
