package dev.panini.plugin.run

import com.intellij.execution.Executor
import com.intellij.execution.RunManager
import com.intellij.execution.RunnerAndConfigurationSettings
import com.intellij.execution.configurations.ConfigurationTypeUtil
import com.intellij.execution.runners.ExecutionUtil
import com.intellij.openapi.project.Project
import java.io.File

/** Runs a file in a mode with the configuration it already has for that, and makes one only where there is none. */
internal object PvmLauncher {
    fun settings(project: Project, path: String, mode: PvmRunMode): RunnerAndConfigurationSettings {
        val manager = RunManager.getInstance(project)
        val type = ConfigurationTypeUtil.findConfigurationType(PvmRunConfigurationType::class.java)
        manager.getConfigurationSettingsList(type).firstOrNull { settings ->
            val known = settings.configuration as? PvmRunConfiguration
            known != null && known.mode == mode && (known.scriptPath == path || known.resolvedScriptFile()?.absoluteFile == File(path).absoluteFile)
        }?.let { return it }
        return manager.createConfiguration(mode.name(File(path).name), type.configurationFactories.single()).also { settings ->
            (settings.configuration as PvmRunConfiguration).also { it.scriptPath = path; it.mode = mode }
            manager.setTemporaryConfiguration(settings)
        }
    }

    fun launch(project: Project, path: String, mode: PvmRunMode, executor: Executor) {
        val settings = settings(project, path, mode)
        RunManager.getInstance(project).selectedConfiguration = settings
        ExecutionUtil.runConfiguration(settings, executor)
    }
}
