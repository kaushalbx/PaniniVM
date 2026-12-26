package dev.panini.plugin.run

import com.intellij.openapi.fileChooser.FileChooserDescriptor
import com.intellij.openapi.options.SettingsEditor
import com.intellij.openapi.ui.ComboBox
import com.intellij.openapi.ui.TextBrowseFolderListener
import com.intellij.openapi.ui.TextFieldWithBrowseButton
import com.intellij.util.ui.FormBuilder
import javax.swing.JComponent
import javax.swing.JPanel

class PvmRunSettingsEditor : SettingsEditor<PvmRunConfiguration>() {
    private val scriptPathField = TextFieldWithBrowseButton().apply {
        val descriptor = FileChooserDescriptor(true, true, false, false, false, false).withFileFilter { it.extension == "pvm" }
        descriptor.title = "PaniniVM Program or Test Folder"
        addBrowseFolderListener(TextBrowseFolderListener(descriptor))
    }
    private val modeComboBox = ComboBox(PvmRunMode.entries.toTypedArray())
    private val panel: JPanel = FormBuilder.createFormBuilder()
        .addLabeledComponent("Script or folder:", scriptPathField)
        .addLabeledComponent("Run with:", modeComboBox)
        .panel

    override fun resetEditorFrom(configuration: PvmRunConfiguration) {
        scriptPathField.text = configuration.scriptPath.orEmpty()
        modeComboBox.selectedItem = configuration.mode
    }

    override fun applyEditorTo(configuration: PvmRunConfiguration) {
        configuration.scriptPath = scriptPathField.text
        configuration.mode = modeComboBox.selectedItem as PvmRunMode
    }

    override fun createEditor(): JComponent = panel
}
