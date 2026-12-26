package dev.panini.plugin.run

import com.intellij.execution.DefaultExecutionResult
import com.intellij.execution.ui.ConsoleView
import dev.panini.execution.ExecutionObserver
import dev.panini.execution.ProgramStopped
import dev.panini.execution.SentenceStop
import java.nio.file.Files
import com.intellij.execution.Executor
import com.intellij.execution.configurations.LocatableConfigurationBase
import com.intellij.execution.configurations.LocatableRunConfigurationOptions
import com.intellij.execution.configurations.RunConfiguration
import com.intellij.execution.configurations.RunProfileState
import com.intellij.execution.filters.TextConsoleBuilderFactory
import com.intellij.execution.process.ProcessHandler
import com.intellij.execution.process.ProcessOutputTypes
import com.intellij.execution.runners.ExecutionEnvironment
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.options.SettingsEditor
import com.intellij.openapi.project.Project
import com.intellij.execution.configurations.RunConfigurationOptions
import com.intellij.execution.configurations.RuntimeConfigurationError
import java.io.File
import java.io.OutputStream
import java.io.PrintStream
import java.nio.charset.StandardCharsets
import java.util.concurrent.atomic.AtomicBoolean

internal class PvmProcessHandler : ProcessHandler() {
    private val consoleIo = PvmConsoleIo()
    private val cancellation = AtomicBoolean(false)
    private val finished = AtomicBoolean(false)
    val input get() = consoleIo.input
    val cancellationRequested: Boolean get() = cancellation.get()
    @Volatile private var childProcess: Process? = null

    override fun destroyProcessImpl() {
        cancellation.set(true)
        childProcess?.destroy()
        consoleIo.close()
        terminate(CANCELLED_EXIT_CODE)
    }

    override fun detachProcessImpl() {
        cancellation.set(true)
        childProcess = null
        consoleIo.close()
        if (finished.compareAndSet(false, true)) notifyProcessDetached()
    }

    override fun detachIsDefault(): Boolean = false
    override fun getProcessInput(): OutputStream = consoleIo.inputSink

    fun terminate(exitCode: Int) {
        childProcess = null
        consoleIo.close()
        if (finished.compareAndSet(false, true)) notifyProcessTerminated(exitCode)
    }

    fun bind(process: Process): Boolean {
        if (cancellationRequested) {
            process.destroy()
            return false
        }
        childProcess = process
        if (cancellationRequested) {
            childProcess = null
            process.destroy()
            return false
        }
        return true
    }

    fun consoleStream(outputType: com.intellij.openapi.util.Key<*>): PrintStream = PrintStream(
        consoleIo.output { notifyTextAvailable(it, outputType) },
        true,
        StandardCharsets.UTF_8,
    )

    companion object {
        const val CANCELLED_EXIT_CODE = 130
    }
}

class PvmRunConfigurationOptions : LocatableRunConfigurationOptions() {
    var scriptPath: String? by string("")
    var runViaVm: Boolean by property(true)
    var runMode: String? by string("")
}

/**
 * PvmRunConfiguration manages interpreter executions for .pvm script files in the IDE.
 */
class PvmRunConfiguration(
    project: Project,
    factory: PvmRunConfigurationFactory,
    name: String
) : LocatableConfigurationBase<PvmRunConfigurationOptions>(project, factory, name) {

    override fun getOptionsClass(): Class<out RunConfigurationOptions> {
        return PvmRunConfigurationOptions::class.java
    }

    override fun getOptions(): PvmRunConfigurationOptions {
        return super.getOptions() as PvmRunConfigurationOptions
    }

    var scriptPath: String?
        get() = options.scriptPath
        set(value) {
            options.scriptPath = value
        }

    var runViaVm: Boolean
        get() = options.runViaVm
        set(value) {
            options.runViaVm = value
        }

    /** A configuration saved before there were modes says only whether it runs inside the IDE. */
    var mode: PvmRunMode
        get() = PvmRunMode.entries.firstOrNull { it.name == options.runMode } ?: if (runViaVm) PvmRunMode.VM else PvmRunMode.CLI
        set(value) {
            options.runMode = value.name
            options.runViaVm = value == PvmRunMode.VM
        }

    override fun getConfigurationEditor(): SettingsEditor<out RunConfiguration> {
        return PvmRunSettingsEditor()
    }

    internal fun resolvedScriptFile(): File? {
        val configured = scriptPath?.trim().orEmpty()
        if (configured.isEmpty()) return null
        val file = File(configured)
        return if (file.isAbsolute) file else project.basePath?.let { File(it, configured) } ?: file
    }

    override fun checkConfiguration() {
        val file = resolvedScriptFile() ?: throw RuntimeConfigurationError("Script path is not specified.")
        if (mode == PvmRunMode.TEST && file.isDirectory) return
        if (!file.extension.equals("pvm", ignoreCase = true)) {
            throw RuntimeConfigurationError("PaniniVM run configurations require a .pvm script.")
        }
        if (!file.exists()) throw RuntimeConfigurationError("Script file does not exist: ${file.path}")
        if (!file.isFile) throw RuntimeConfigurationError("Script path is not a file: ${file.path}")
    }

    override fun getState(executor: Executor, environment: ExecutionEnvironment): RunProfileState =
        if (mode == PvmRunMode.TEST) PvmTestRunState(this, environment) else RunProfileState { _, _ ->
            val processHandler = PvmProcessHandler()
            val consoleView = console()
            consoleView.attachToProcess(processHandler)
            processHandler.startNotify()
            ApplicationManager.getApplication().executeOnPooledThread { run(processHandler) }
            DefaultExecutionResult(consoleView, processHandler)
        }

    /** A console whose errors link to their lines. */
    internal fun console(): ConsoleView = TextConsoleBuilderFactory.getInstance().createBuilder(project).also { builder ->
        resolvedScriptFile()?.let { builder.addFilter(PvmErrorLineFilter(project, it)) }
        builder.addFilter(dev.panini.plugin.PvmSutraConsoleFilter(project))
    }.console

    /** Runs the program to its end on this thread. [observer] watches it where it runs inside the IDE. */
    internal fun run(processHandler: PvmProcessHandler, observer: ExecutionObserver = StopWhenCancelled(processHandler),
        mode: PvmRunMode = this.mode) {
        if (processHandler.cancellationRequested) return
        fun fail(message: String) {
            processHandler.notifyTextAvailable("$message\n", ProcessOutputTypes.STDERR)
            processHandler.terminate(1)
        }
        val file = resolvedScriptFile() ?: return fail("Error: Script path is not specified")
        if (!file.isFile || !file.extension.equals("pvm", ignoreCase = true)) return fail("Error: Invalid PaniniVM script file: ${file.path}")
        try {
            val exitCode = if (mode == PvmRunMode.VM) PvmRunExecutor(observer).execute(file, processHandler.input,
                processHandler.consoleStream(ProcessOutputTypes.STDOUT)) else runProcess(file, processHandler)
            processHandler.terminate(if (processHandler.cancellationRequested) PvmProcessHandler.CANCELLED_EXIT_CODE else exitCode ?: return)
        } catch (failure: Throwable) {
            if (processHandler.cancellationRequested) processHandler.terminate(PvmProcessHandler.CANCELLED_EXIT_CODE)
            else fail("Error during execution: ${failure.message ?: failure::class.java.simpleName}")
        }
    }

    /** The exit code, or null where the run was stopped before its process began. */
    private fun runProcess(file: File, processHandler: PvmProcessHandler): Int? {
        val workingDirectory = project.basePath?.let(::File)?.takeIf(File::isDirectory) ?: file.absoluteFile.parentFile
        val launcher = PvmCliProcessLauncher()
        val classes = if (mode == PvmRunMode.COMPILED) Files.createTempDirectory("pvm-compiled").toFile() else null
        try {
            val process = if (classes == null) launcher.start(file, workingDirectory) else launcher.startCompiled(file, classes, workingDirectory)
            if (!processHandler.bind(process)) return null
            ApplicationManager.getApplication().executeOnPooledThread {
                runCatching { process.outputStream.use { processHandler.input.copyTo(it) } }
            }
            process.inputStream.bufferedReader().forEachLine { processHandler.notifyTextAvailable("$it\n", ProcessOutputTypes.STDOUT) }
            return process.waitFor()
        } finally {
            classes?.deleteRecursively()
        }
    }
}

/** Ends a program that runs inside the IDE when Stop is pressed, even one that would never end by itself. */
internal open class StopWhenCancelled(private val processHandler: PvmProcessHandler) : ExecutionObserver {
    override fun beforeSentence(stop: SentenceStop) {
        if (processHandler.cancellationRequested) throw ProgramStopped()
    }
}
