package dev.panini.plugin.run

import com.intellij.execution.actions.ConfigurationContext
import com.intellij.execution.actions.LazyRunConfigurationProducer
import com.intellij.execution.configurations.ConfigurationFactory
import com.intellij.execution.configurations.ConfigurationTypeUtil
import com.intellij.openapi.util.Ref
import com.intellij.psi.PsiDirectory
import com.intellij.psi.PsiElement
import dev.panini.plugin.PvmFile

/** Run from the editor or the project view: a program runs, a folder of programs is tested. */
class PvmRunConfigurationProducer : LazyRunConfigurationProducer<PvmRunConfiguration>() {
    override fun getConfigurationFactory(): ConfigurationFactory =
        ConfigurationTypeUtil.findConfigurationType(PvmRunConfigurationType::class.java).configurationFactories.single()

    override fun setupConfigurationFromContext(configuration: PvmRunConfiguration, context: ConfigurationContext,
        sourceElement: Ref<PsiElement>): Boolean {
        val (path, mode) = target(context) ?: return false
        configuration.scriptPath = path
        configuration.mode = mode
        configuration.name = mode.name(path.substringAfterLast('/'))
        return true
    }

    override fun isConfigurationFromContext(configuration: PvmRunConfiguration, context: ConfigurationContext): Boolean =
        target(context) == configuration.scriptPath to configuration.mode

    private fun target(context: ConfigurationContext): Pair<String, PvmRunMode>? = when (val element = context.psiLocation) {
        is PsiDirectory -> element.virtualFile.takeIf { folder -> folder.children.orEmpty().any { it.extension == "pvm" } }?.let { it.path to PvmRunMode.TEST }
        else -> (element?.containingFile as? PvmFile)?.virtualFile?.let { it.path to PvmRunMode.VM }
    }
}
