package dev.panini.plugin

import com.intellij.execution.filters.Filter
import com.intellij.execution.filters.HyperlinkInfo
import com.intellij.navigation.ItemPresentation
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.TextRange
import com.intellij.openapi.wm.ToolWindowManager
import com.intellij.psi.PsiElement
import com.intellij.psi.impl.FakePsiElement
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.plugin.view.PvmSutraView
import javax.swing.Icon

/** The number of a sūtra written in a comment or in a program's output, 6.1.77 or ६.१.७७, leads to its text. */
internal object PvmSutraLinks {
    private val NUMBER = Regex("(?<![\\d०-९.])([1-8१-८])\\.([1-4१-४])\\.([\\d०-९]{1,3})(?![\\d०-९]|\\.[\\d०-९])")

    /** Every sūtra number in [text] that the Aṣṭādhyāyī here has, with its place. */
    fun all(text: String): List<Pair<TextRange, String>> = NUMBER.findAll(text).mapNotNull { found ->
        val number = found.value.map { if (it in '०'..'९') '0' + (it - '०') else it }.joinToString("")
        if (Ashtadhyayi.registry.get(number) == null) null else TextRange(found.range.first, found.range.last + 1) to number
    }.toList()

    /** The number under [offset] of [element]'s file, where it stands in a comment. */
    fun at(element: PsiElement?, offset: Int): PvmSutraElement? {
        val comment = element?.takeIf { it.node?.elementType == PvmTokenTypes.COMMENT } ?: return null
        val number = all(comment.text).firstOrNull { it.first.containsOffset(offset - comment.textRange.startOffset) }?.second ?: return null
        return PvmSutraElement(comment, number)
    }

    fun open(project: Project, number: String) {
        val window = ToolWindowManager.getInstance(project).getToolWindow("PaniniVM") ?: return
        window.activate {
            val content = window.contentManager.contents.firstOrNull { it.getUserData(PvmSutraView.KEY) != null } ?: return@activate
            window.contentManager.setSelectedContent(content)
            content.getUserData(PvmSutraView.KEY)?.show(number)
        }
    }

    fun html(number: String): String? = Ashtadhyayi.registry.get(number)?.let { sutra ->
        "<html><body><h2>${sutra.number} ${sutra.text}</h2><p>${sutra.englishExplanation ?: sutra.hindiExplanation}</p></body></html>"
    }
}

/** A sūtra as something to go to. */
internal class PvmSutraElement(private val comment: PsiElement, val number: String) : FakePsiElement(), ItemPresentation {
    override fun getParent(): PsiElement = comment
    override fun getName(): String = "$number ${Ashtadhyayi.registry.get(number)?.text.orEmpty()}"
    override fun getPresentableText(): String = name
    override fun getIcon(open: Boolean): Icon = PvmIcons.FILE
    override fun navigate(requestFocus: Boolean) = PvmSutraLinks.open(comment.project, number)
    override fun canNavigate(): Boolean = true
    override fun canNavigateToSource(): Boolean = false
}

class PvmSutraConsoleFilter(private val project: Project) : Filter {
    override fun applyFilter(line: String, entireLength: Int): Filter.Result? {
        val start = entireLength - line.length
        return PvmSutraLinks.all(line).map { (range, number) ->
            Filter.ResultItem(start + range.startOffset, start + range.endOffset, HyperlinkInfo { PvmSutraLinks.open(project, number) })
        }.takeIf { it.isNotEmpty() }?.let { Filter.Result(it) }
    }
}
