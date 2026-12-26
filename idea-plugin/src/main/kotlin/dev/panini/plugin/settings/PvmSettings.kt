package dev.panini.plugin.settings

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.options.BoundConfigurable
import com.intellij.openapi.ui.DialogPanel
import com.intellij.ui.dsl.builder.bindSelected
import com.intellij.ui.dsl.builder.panel

/** What the user chose for the PVM editor, kept with the IDE. */
@State(name = "PaniniVmSettings", storages = [Storage("paniniVm.xml")])
class PvmSettings : PersistentStateComponent<PvmSettings.Values> {
    data class Values(
        var surfaceHints: Boolean = true,
        var roleHints: Boolean = true,
        var romanTyping: Boolean = false,
    )

    private var values = Values()
    override fun getState(): Values = values
    override fun loadState(state: Values) { values = state }

    companion object {
        fun current(): Values = ApplicationManager.getApplication().getService(PvmSettings::class.java).state
    }
}

/** Settings | Languages & Frameworks | PaniniVM. */
class PvmSettingsConfigurable : BoundConfigurable("PaniniVM") {
    override fun createPanel(): DialogPanel = panel {
        val values = PvmSettings.current()
        group("Hints in the Editor") {
            row { checkBox("Show each sentence as it is spoken, after its daṇḍa").bindSelected(values::surfaceHints) }
            row { checkBox("Show the role of each word: क्रिया, कर्ता, कर्म and procedure inputs").bindSelected(values::roleHints) }
        }
        group("Typing") {
            row {
                checkBox("Type Devanāgarī with Roman letters").bindSelected(values::romanTyping)
                    .comment("rAma gives राम, su~ gives सुँ, | gives ।. Lines that start with # stay as typed.")
            }
        }
    }

    override fun apply() {
        super.apply()
        dev.panini.plugin.PvmEditorInlayListener.refreshAll()
    }
}
