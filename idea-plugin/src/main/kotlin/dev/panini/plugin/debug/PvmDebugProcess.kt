package dev.panini.plugin.debug

import com.intellij.execution.configurations.RunProfile
import com.intellij.execution.configurations.RunProfileState
import com.intellij.execution.configurations.RunnerSettings
import com.intellij.execution.executors.DefaultDebugExecutor
import com.intellij.execution.executors.DefaultRunExecutor
import com.intellij.execution.process.ProcessHandler
import com.intellij.execution.runners.AsyncProgramRunner
import com.intellij.execution.runners.ExecutionEnvironment
import com.intellij.execution.runners.showRunContent
import com.intellij.execution.ui.ExecutionConsole
import com.intellij.execution.ui.RunContentDescriptor
import com.intellij.icons.AllIcons
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.editor.Document
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.openapi.fileTypes.FileType
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.TextRange
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.openapi.vfs.VfsUtilCore
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.PsiDocumentManager
import com.intellij.psi.PsiFileFactory
import com.intellij.ui.ColoredTextContainer
import com.intellij.ui.SimpleTextAttributes
import com.intellij.xdebugger.XDebugProcess
import com.intellij.xdebugger.XDebugProcessStarter
import com.intellij.xdebugger.XDebugSession
import com.intellij.xdebugger.XDebuggerManager
import com.intellij.xdebugger.XDebuggerUtil
import com.intellij.xdebugger.XSourcePosition
import com.intellij.xdebugger.breakpoints.XBreakpointHandler
import com.intellij.xdebugger.breakpoints.XBreakpointProperties
import com.intellij.xdebugger.breakpoints.XLineBreakpoint
import com.intellij.xdebugger.breakpoints.XLineBreakpointType
import com.intellij.xdebugger.evaluation.EvaluationMode
import com.intellij.xdebugger.evaluation.XDebuggerEditorsProvider
import com.intellij.xdebugger.evaluation.XDebuggerEvaluator
import com.intellij.xdebugger.frame.XCompositeNode
import com.intellij.xdebugger.frame.XExecutionStack
import com.intellij.xdebugger.frame.XNamedValue
import com.intellij.xdebugger.frame.XStackFrame
import com.intellij.xdebugger.frame.XSuspendContext
import com.intellij.xdebugger.frame.XInlineDebuggerDataCallback
import com.intellij.xdebugger.frame.XValueChildrenList
import com.intellij.xdebugger.frame.XValueModifier
import com.intellij.xdebugger.XExpression
import com.intellij.util.ThreeState
import com.intellij.openapi.ui.MessageType
import com.intellij.xdebugger.frame.XValueNode
import com.intellij.xdebugger.frame.XValuePlace
import dev.panini.execution.HeldProgram
import dev.panini.execution.JudgedCondition
import dev.panini.execution.SanskritValue
import dev.panini.execution.SentenceStop
import dev.panini.plugin.PvmFileType
import dev.panini.plugin.edit.PvmRefactor
import dev.panini.plugin.run.PvmProcessHandler
import dev.panini.plugin.run.PvmRunConfiguration
import dev.panini.plugin.run.PvmRunMode
import org.jetbrains.concurrency.Promise
import org.jetbrains.concurrency.resolvedPromise
import java.io.File
import java.util.concurrent.ConcurrentHashMap

/** Debugs a program with the interpreter inside the IDE, whichever way its configuration runs it otherwise. */
class PvmDebugRunner : AsyncProgramRunner<RunnerSettings>() {
    override fun getRunnerId(): String = "PvmDebugRunner"
    override fun canRun(executorId: String, profile: RunProfile): Boolean =
        executorId == DefaultDebugExecutor.EXECUTOR_ID && profile is PvmRunConfiguration && profile.mode != PvmRunMode.TEST

    override fun execute(environment: ExecutionEnvironment, state: RunProfileState): Promise<RunContentDescriptor?> {
        FileDocumentManager.getInstance().saveAllDocuments()
        val configuration = environment.runProfile as PvmRunConfiguration
        val session = XDebuggerManager.getInstance(environment.project).startSession(environment, object : XDebugProcessStarter() {
            override fun start(session: XDebugSession): XDebugProcess = PvmDebugProcess(session, configuration)
        })
        return resolvedPromise(session.runContentDescriptor)
    }
}

/** Runs PVM configurations in every IDE of the platform, also those without a runner of their own for them. */
class PvmProgramRunner : AsyncProgramRunner<RunnerSettings>() {
    override fun getRunnerId(): String = "PvmProgramRunner"
    override fun canRun(executorId: String, profile: RunProfile): Boolean = executorId == DefaultRunExecutor.EXECUTOR_ID && profile is PvmRunConfiguration

    override fun execute(environment: ExecutionEnvironment, state: RunProfileState): Promise<RunContentDescriptor?> {
        FileDocumentManager.getInstance().saveAllDocuments()
        return resolvedPromise(showRunContent(state.execute(environment.executor, this), environment))
    }
}

/** A breakpoint holds the program before the sentence on its line. */
class PvmLineBreakpointType : XLineBreakpointType<XBreakpointProperties<*>>("pvm-line", "PaniniVM Line Breakpoints") {
    override fun createBreakpointProperties(file: VirtualFile, line: Int): XBreakpointProperties<*>? = null

    /** A breakpoint may have a condition, written as after यदि. */
    override fun getEditorsProvider(breakpoint: XLineBreakpoint<XBreakpointProperties<*>>, project: Project): XDebuggerEditorsProvider = PvmEditorsProvider

    override fun canPutAt(file: VirtualFile, line: Int, project: Project): Boolean {
        if (file.fileType != PvmFileType.INSTANCE) return false
        val document = FileDocumentManager.getInstance().getDocument(file) ?: return false
        if (line !in 0 until document.lineCount) return false
        val text = document.getText(TextRange(document.getLineStartOffset(line), document.getLineEndOffset(line))).trim()
        return text.isNotEmpty() && !text.startsWith("#")
    }
}

internal class PvmDebugProcess(session: XDebugSession, private val configuration: PvmRunConfiguration) : XDebugProcess(session) {
    private val handler = PvmProcessHandler()
    private val console = configuration.console()
    private val known = ConcurrentHashMap<PvmDebugController.Line, XLineBreakpoint<XBreakpointProperties<*>>>()
    private val held = HeldProgram()
    private val controller = PvmDebugController(configuration.resolvedScriptFile() ?: File(""), ::holdsAt) { pause ->
        val context = PvmSuspendContext(pause, held)
        val breakpoint = pause.breakpoint?.let(known::get)
        if (breakpoint == null) session.positionReached(context)
        // The session says no where the breakpoint only logs.
        else if (!session.breakpointReached(breakpoint, logged(breakpoint, pause), context)) session.resume()
    }

    private fun holdsAt(line: PvmDebugController.Line, stop: SentenceStop): Boolean {
        val condition = known[line]?.conditionExpression?.expression?.takeIf(String::isNotBlank) ?: return true
        return held.holds(condition, stop.values).getOrElse { failure ->
            // A condition that cannot be judged holds the program, so that it is seen.
            session.reportMessage("The breakpoint's condition cannot be judged: ${failure.message}", MessageType.ERROR)
            true
        }
    }

    private fun logged(breakpoint: XLineBreakpoint<*>, pause: PvmDebugController.Pause): String? {
        val expression = breakpoint.logExpressionObject?.expression?.takeIf(String::isNotBlank) ?: return null
        return held.value(expression, pause.frames.first().values).fold({ it.toDisplayText() }, { "${it.message}" })
    }

    private val breakpoints = object : XBreakpointHandler<XLineBreakpoint<XBreakpointProperties<*>>>(PvmLineBreakpointType::class.java) {
        override fun registerBreakpoint(breakpoint: XLineBreakpoint<XBreakpointProperties<*>>) {
            val line = lineOf(breakpoint) ?: return
            known[line] = breakpoint
            controller.addBreakpoint(line)
        }

        override fun unregisterBreakpoint(breakpoint: XLineBreakpoint<XBreakpointProperties<*>>, temporary: Boolean) {
            val line = lineOf(breakpoint) ?: return
            known.remove(line)
            controller.removeBreakpoint(line)
        }

        private fun lineOf(breakpoint: XLineBreakpoint<*>): PvmDebugController.Line? =
            VfsUtilCore.urlToPath(breakpoint.fileUrl).takeIf(String::isNotEmpty)?.let { PvmDebugController.Line(File(it).absoluteFile, breakpoint.line) }
    }

    override fun getBreakpointHandlers(): Array<XBreakpointHandler<*>> = arrayOf(breakpoints)
    override fun getEditorsProvider(): XDebuggerEditorsProvider = PvmEditorsProvider
    override fun doGetProcessHandler(): ProcessHandler = handler
    override fun createConsole(): ExecutionConsole = console.also { it.attachToProcess(handler) }

    override fun sessionInitialized() {
        ApplicationManager.getApplication().executeOnPooledThread { configuration.run(handler, controller, PvmRunMode.VM) }
    }

    override fun resume(context: XSuspendContext?) = controller.resume(PvmDebugController.Step.RUN)
    override fun startStepOver(context: XSuspendContext?) = controller.resume(PvmDebugController.Step.OVER)
    override fun startStepInto(context: XSuspendContext?) = controller.resume(PvmDebugController.Step.INTO)
    override fun startStepOut(context: XSuspendContext?) = controller.resume(PvmDebugController.Step.OUT)
    override fun startPausing() = controller.pause()
    override fun runToPosition(position: XSourcePosition, context: XSuspendContext?) = controller.resume(PvmDebugController.Step.RUN,
        PvmDebugController.Line(File(position.file.path).absoluteFile, position.line))

    override fun stop() {
        controller.stop()
        handler.destroyProcess()
    }
}

private class PvmSuspendContext(pause: PvmDebugController.Pause, held: HeldProgram) : XSuspendContext() {
    private val stack = object : XExecutionStack("Program") {
        private val frames = pause.frames.map { PvmStackFrame(it, held) }
        override fun getTopFrame(): XStackFrame? = frames.firstOrNull()
        override fun computeStackFrames(firstFrameIndex: Int, container: XStackFrameContainer) = container.addStackFrames(frames.drop(firstFrameIndex), true)
    }

    override fun getActiveExecutionStack(): XExecutionStack = stack
}

private class PvmStackFrame(private val frame: PvmDebugController.Frame, private val held: HeldProgram) : XStackFrame() {
    override fun getSourcePosition(): XSourcePosition? = frame.place?.let { place ->
        LocalFileSystem.getInstance().findFileByIoFile(place.file)?.let { XDebuggerUtil.getInstance().createPosition(it, place.line) }
    }

    override fun customizePresentation(component: ColoredTextContainer) {
        component.append(frame.name ?: "Program", SimpleTextAttributes.REGULAR_ATTRIBUTES)
        frame.place?.let { component.append("  ${it.file.name}:${it.line + 1}", SimpleTextAttributes.GRAYED_ATTRIBUTES) }
        component.setIcon(AllIcons.Debugger.Frame)
    }

    override fun computeChildren(node: XCompositeNode) =
        node.addChildren(XValueChildrenList().apply {
            frame.condition?.let { add(PvmDebugCondition(it)) }
            frame.values.forEach { (name, value) -> add(PvmDebugValue(name, value, frame, held)) }
        }, true)

    override fun getEvaluator(): XDebuggerEvaluator = object : XDebuggerEvaluator() {
        override fun evaluate(expression: String, callback: XEvaluationCallback, position: XSourcePosition?) {
            // A name is asked for by its stem, with or without its ending: अङ्क + अम् is अङ्क. A sentence is worked out, or judged.
            held.value(expression, frame.values).recoverCatching { failure ->
                held.holds(expression, frame.values).map { SanskritValue.Satya(it) }.getOrElse { throw failure }
            }.fold({ callback.evaluated(PvmDebugValue(expression.trim(), it)) }, { callback.errorOccurred(it.message.orEmpty()) })
        }

        override fun getExpressionRangeAtOffset(project: Project, document: Document, offset: Int, sideEffectsAllowed: Boolean): TextRange? {
            val text = document.charsSequence
            fun inName(at: Int) = text.getOrNull(at)?.let { !it.isWhitespace() && it !in "+।॥()" } == true
            if (!inName(offset)) return null
            val range = TextRange(generateSequence(offset) { it - 1 }.takeWhile(::inName).last(), generateSequence(offset) { it + 1 }.first { !inName(it) })
            return range.takeIf { document.getText(it) in frame.values }
        }
    }
}

/** Whether the condition judged just before this sentence held. */
private class PvmDebugCondition(private val condition: JudgedCondition) : XNamedValue("condition") {
    override fun computePresentation(node: XValueNode, place: XValuePlace) =
        node.setPresentation(AllIcons.Debugger.Watch, null, "${if (condition.held) "held" else "did not hold"}: ${condition.text}", false)
}

/** A value under its name; one that stands in [frame] itself, and not within another, can be changed and is shown beside the code. */
private class PvmDebugValue(name: String, private val value: SanskritValue, private val frame: PvmDebugController.Frame? = null,
    private val held: HeldProgram? = null) : XNamedValue(name) {
    override fun getModifier(): XValueModifier? = if (frame == null || held == null || name == "फल") null else object : XValueModifier() {
        override fun getInitialValueEditorText(): String = when (value) {
            is SanskritValue.Sankhya -> "${value.value}"
            else -> value.toDisplayText()
        }

        override fun setValue(expression: XExpression, callback: XModificationCallback) = held.value(expression.expression, frame.values).fold(
            { if (frame.change(name, it)) callback.valueModified() else callback.errorOccurred("'$name' was given by its loop or call and cannot be changed here.") },
            { callback.errorOccurred(it.message.orEmpty()) })
    }

    override fun computeInlineDebuggerData(callback: XInlineDebuggerDataCallback): ThreeState {
        val place = frame?.place ?: return ThreeState.NO
        val file = LocalFileSystem.getInstance().findFileByIoFile(place.file) ?: return ThreeState.NO
        PvmDebugLines.of(runCatching { place.file.readText() }.getOrDefault(""), place.line, name)
            .forEach { line -> XDebuggerUtil.getInstance().createPosition(file, line)?.let(callback::computed) }
        return ThreeState.YES
    }

    private val members: List<Pair<String, SanskritValue>> = when (value) {
        is SanskritValue.Suchi -> value.items.mapIndexed { index, item -> "${index + 1}" to item }
        is SanskritValue.Gana -> value.elements.mapIndexed { index, item -> "${index + 1}" to item }
        is SanskritValue.Rupa -> value.fields.toList()
        else -> emptyList()
    }

    override fun computePresentation(node: XValueNode, place: XValuePlace) =
        node.setPresentation(if (members.isEmpty()) AllIcons.Debugger.Value else AllIcons.Debugger.Db_array, null, shown(value), members.isNotEmpty())

    override fun computeChildren(node: XCompositeNode) =
        node.addChildren(XValueChildrenList().apply { members.forEach { (name, value) -> add(PvmDebugValue(name, value)) } }, true)

    /** A number is shown in digits beside its word. */
    private fun shown(value: SanskritValue): String = when (value) {
        is SanskritValue.Sankhya -> "${value.value} (${value.toDisplayText()})"
        is SanskritValue.MahaSankhya -> "${value.value}"
        else -> value.toDisplayText()
    }
}

/** The lines near the one the program stands at that have a name in them. */
internal object PvmDebugLines {
    private const val NEAR = 12

    fun of(text: String, line: Int, name: String): List<Int> = text.split('\n').withIndex().toList()
        .filter { it.index in line - NEAR..line && name in PvmRefactor.words(it.value) }.map { it.index }
}

private object PvmEditorsProvider : XDebuggerEditorsProvider() {
    override fun getFileType(): FileType = PvmFileType.INSTANCE
    @Suppress("OVERRIDE_DEPRECATION")
    override fun createDocument(project: Project, expression: String, sourcePosition: XSourcePosition?, mode: EvaluationMode): Document {
        val file = PsiFileFactory.getInstance(project).createFileFromText("expression.pvm", PvmFileType.INSTANCE, expression, 0, true)
        return requireNotNull(PsiDocumentManager.getInstance(project).getDocument(file))
    }
}
