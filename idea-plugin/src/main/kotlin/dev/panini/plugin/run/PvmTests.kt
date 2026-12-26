package dev.panini.plugin.run

import com.intellij.execution.DefaultExecutionResult
import com.intellij.execution.ExecutionResult
import com.intellij.execution.Executor
import com.intellij.execution.Location
import com.intellij.execution.PsiLocation
import com.intellij.execution.configurations.RunProfileState
import com.intellij.execution.process.ProcessOutputTypes
import com.intellij.execution.runners.ExecutionEnvironment
import com.intellij.execution.runners.ProgramRunner
import com.intellij.execution.testframework.sm.ServiceMessageBuilder
import com.intellij.execution.testframework.sm.SMTestRunnerConnectionUtil
import com.intellij.execution.testframework.sm.runner.SMTRunnerConsoleProperties
import com.intellij.execution.testframework.sm.runner.SMTestLocator
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.io.FileUtil
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.psi.PsiDocumentManager
import com.intellij.psi.PsiManager
import com.intellij.psi.search.GlobalSearchScope
import dev.panini.execution.ProgramChecks
import dev.panini.execution.ProgramStopped
import java.io.File

/** Runs the भवेत् checks of a file or folder and shows them in the IDE's test panel: a suite for each program, a test for each check. */
internal class PvmTestRunState(private val configuration: PvmRunConfiguration, private val environment: ExecutionEnvironment) : RunProfileState {
    override fun execute(executor: Executor?, runner: ProgramRunner<*>): ExecutionResult {
        val handler = PvmProcessHandler()
        val properties = PvmTestConsoleProperties(configuration, executor ?: environment.executor)
        val console = SMTestRunnerConnectionUtil.createAndAttachConsole("PaniniVM", handler, properties)
        handler.startNotify()
        ApplicationManager.getApplication().executeOnPooledThread {
            val failed = runCatching {
                val root = requireNotNull(configuration.resolvedScriptFile()) { "Script path is not specified." }
                PvmTestReport.run(root, { handler.cancellationRequested }, configuration.project.service<PvmCoverage>()::show) { handler.notifyTextAvailable("$it\n", ProcessOutputTypes.STDOUT) }
            }.getOrElse { failure ->
                if (failure !is ProgramStopped) handler.notifyTextAvailable("${failure.message}\n", ProcessOutputTypes.STDERR)
                true
            }
            handler.terminate(if (handler.cancellationRequested) PvmProcessHandler.CANCELLED_EXIT_CODE else if (failed) 1 else 0)
        }
        return DefaultExecutionResult(console, handler)
    }
}

internal class PvmTestConsoleProperties(configuration: PvmRunConfiguration, executor: Executor) :
    SMTRunnerConsoleProperties(configuration, "PaniniVM", executor) {
    override fun getTestLocator(): SMTestLocator = PvmTestLocator
}

/** The messages the test panel reads. */
internal object PvmTestReport {
    const val PROTOCOL = "pvm"

    /** Runs every program under [root]; true where any failed. */
    fun run(root: File, stopRequested: () -> Boolean, covered: (List<PvmFileCoverage>) -> Unit = {}, send: (String) -> Unit): Boolean {
        val coverage = PvmCoverageRecord()
        val files = if (root.isDirectory) root.walkTopDown().filter { it.isFile && it.extension == "pvm" }.sortedBy { it.path }.toList() else listOf(root)
        send(ServiceMessageBuilder("enteredTheMatrix").toString())
        var failed = false
        for (file in files) {
            // A program without a check has nothing to say in a folder of tests, unless it was asked for by itself.
            if (root.isDirectory && ProgramChecks.written(file.readText()).isEmpty()) continue
            val suite = if (root.isDirectory) file.relativeTo(root).invariantSeparatorsPath else file.name
            send(ServiceMessageBuilder.testSuiteStarted(suite).addAttribute("locationHint", url(file, 1)).toString())
            val started = System.nanoTime()
            val report = ProgramChecks.run(file, reached = { coverage.reached(file, it) }, stopRequested = stopRequested)
            val millis = (System.nanoTime() - started) / 1_000_000
            failed = failed || !report.passed
            report.checks.forEachIndexed { index, check ->
                val name = "${check.line}: ${check.text}"
                send(ServiceMessageBuilder.testStarted(name).addAttribute("locationHint", url(file, check.line)).toString())
                when (check.outcome) {
                    ProgramChecks.Outcome.HELD -> Unit
                    ProgramChecks.Outcome.FAILED -> send(ServiceMessageBuilder.testFailed(name)
                        .addAttribute("message", check.message.orEmpty()).addAttribute("details", "Line ${check.line}").toString())
                    ProgramChecks.Outcome.NOT_REACHED -> send(ServiceMessageBuilder.testIgnored(name)
                        .addAttribute("message", "The program did not reach this check.").toString())
                }
                // The program runs once for all its checks; its time is shown on the first.
                send(ServiceMessageBuilder.testFinished(name).addAttribute("duration", if (index == 0) "$millis" else "0").toString())
            }
            report.error?.let { error ->
                val name = "runs to its end"
                send(ServiceMessageBuilder.testStarted(name).addAttribute("locationHint", url(file, 1)).toString())
                send(ServiceMessageBuilder.testFailed(name).addAttribute("message", error).toString())
                send(ServiceMessageBuilder.testFinished(name).toString())
            }
            send(ServiceMessageBuilder.testSuiteFinished(suite).toString())
        }
        val touched = coverage.files()
        touched.forEach { send(it.summary()) }
        covered(touched)
        return failed
    }

    fun url(file: File, line: Int): String = "$PROTOCOL://${FileUtil.toSystemIndependentName(file.absolutePath)}:$line"
}

/** From a test in the panel to its line. */
internal object PvmTestLocator : SMTestLocator {
    override fun getLocation(protocol: String, path: String, project: Project, scope: GlobalSearchScope): List<Location<*>> {
        if (protocol != PvmTestReport.PROTOCOL) return emptyList()
        val line = path.substringAfterLast(':').toIntOrNull() ?: return emptyList()
        val file = LocalFileSystem.getInstance().findFileByPath(path.substringBeforeLast(':')) ?: return emptyList()
        val psi = PsiManager.getInstance(project).findFile(file) ?: return emptyList()
        val document = PsiDocumentManager.getInstance(project).getDocument(psi) ?: return emptyList()
        if (line !in 1..document.lineCount) return emptyList()
        return listOf(PsiLocation.fromPsiElement(psi.findElementAt(document.getLineStartOffset(line - 1)) ?: psi))
    }
}
