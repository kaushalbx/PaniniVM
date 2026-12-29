package dev.panini.plugin.run

import com.intellij.execution.filters.Filter
import com.intellij.execution.filters.OpenFileHyperlinkInfo
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.LocalFileSystem
import dev.panini.execution.ErrorGuide
import dev.panini.plugin.PvmErrorHelp
import java.io.File

/** Makes "Line 12 Error: …" in the console a link to that line of the program that ran, and a code (`PURPOSE_UNMET: cli --explain …`) one to what it means. */
class PvmErrorLineFilter(private val project: Project, private val script: File) : Filter {
    override fun applyFilter(line: String, entireLength: Int): Filter.Result? {
        code(line)?.let { (range, code) ->
            val from = entireLength - line.length
            return Filter.Result(from + range.first, from + range.last + 1) { project ->
                FileEditorManager.getInstance(project).selectedTextEditor?.let { PvmErrorHelp.show(code, it) }
            }
        }
        val found = place(line) ?: return null
        val file = LocalFileSystem.getInstance().findFileByIoFile(script) ?: return null
        val start = entireLength - line.length
        return Filter.Result(start + found.first.first, start + found.first.last + 1, OpenFileHyperlinkInfo(project, file, found.second - 1))
    }

    companion object {
        private val PLACE = Regex("^\\s*(Line (\\d+))\\b")

        private val CODE = Regex("\\(([A-Z][A-Z_]+): cli --explain ")

        /** The code named by the hint under an error, with its place, if the error reference has it. */
        internal fun code(text: String): Pair<IntRange, String>? = CODE.find(text)?.groups?.get(1)
            ?.takeIf { ErrorGuide.entry(it.value) != null }?.let { it.range to it.value }

        /** The characters to link and the line they name (from 1). */
        internal fun place(text: String): Pair<IntRange, Int>? = PLACE.find(text)?.let { found ->
            val number = found.groupValues[2].toIntOrNull()?.takeIf { it > 0 } ?: return null
            found.groups[1]!!.range to number
        }
    }
}
