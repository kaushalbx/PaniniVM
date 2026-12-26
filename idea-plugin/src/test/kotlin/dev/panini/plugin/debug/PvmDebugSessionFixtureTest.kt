package dev.panini.plugin.debug

import com.intellij.execution.executors.DefaultDebugExecutor
import com.intellij.execution.runners.ExecutionEnvironmentBuilder
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.openapi.util.Disposer
import com.intellij.testFramework.PlatformTestUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.xdebugger.XDebugProcess
import com.intellij.xdebugger.XDebugProcessStarter
import com.intellij.xdebugger.XDebugSession
import com.intellij.xdebugger.XDebuggerManager
import com.intellij.xdebugger.XDebuggerUtil
import dev.panini.plugin.run.PvmLauncher
import dev.panini.plugin.run.PvmRunConfiguration
import dev.panini.plugin.run.PvmRunMode
import java.io.File
import kotlin.io.path.createTempDirectory

/** The IDE's own debugger drives a program: a breakpoint holds it, a step moves it, resuming ends it. */
class PvmDebugSessionFixtureTest : BasePlatformTestCase() {
    fun testBreakpointStepAndResume() {
        val folder = createTempDirectory("pvm-session").toFile()
        try {
            val script = File(folder, "p.pvm").apply { writeText("पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nअङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\nअङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।\n") }
            val file = requireNotNull(LocalFileSystem.getInstance().refreshAndFindFileByIoFile(script))
            val type = XDebuggerUtil.getInstance().findBreakpointType(PvmLineBreakpointType::class.java)
            assertTrue(type.canPutAt(file, 1, project))
            val manager = XDebuggerManager.getInstance(project)
            val breakpoint = ApplicationManager.getApplication().runWriteAction<com.intellij.xdebugger.breakpoints.XLineBreakpoint<*>, RuntimeException> {
                manager.breakpointManager.addLineBreakpoint(type, file.url, 1, null)
            }
            breakpoint.setCondition("अङ्क + सुँ पञ्चन् + भिस् सम + सुँ असँ + लट् + तिप्")
            val settings = PvmLauncher.settings(project, file.path, PvmRunMode.VM)
            val environment = ExecutionEnvironmentBuilder.create(DefaultDebugExecutor.getDebugExecutorInstance(), settings).build()
            val session = manager.startSession(environment, object : XDebugProcessStarter() {
                override fun start(session: XDebugSession): XDebugProcess = PvmDebugProcess(session, settings.configuration as PvmRunConfiguration)
            })
            // The IDE does this when it shows the session.
            session.debugProcess.processHandler.startNotify()
            PlatformTestUtil.waitWithEventsDispatching("held at the breakpoint", { session.isSuspended && session.currentPosition?.line == 1 }, 60)
            session.stepOver(false)
            PlatformTestUtil.waitWithEventsDispatching("stepped to the next line", { session.isSuspended && session.currentPosition?.line == 2 }, 60)
            session.resume()
            PlatformTestUtil.waitWithEventsDispatching("ended", { session.isStopped }, 60)
            ApplicationManager.getApplication().runWriteAction { manager.breakpointManager.removeBreakpoint(breakpoint) }
            Disposer.dispose(session.runContentDescriptor)
        } finally { folder.deleteRecursively() }
    }
}
