package dev.panini.plugin

import com.intellij.navigation.ChooseByNameContributorEx
import com.intellij.navigation.ItemPresentation
import com.intellij.navigation.NavigationItem
import com.intellij.openapi.fileEditor.OpenFileDescriptor
import com.intellij.openapi.progress.ProgressManager
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiManager
import com.intellij.psi.search.FileTypeIndex
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.util.Processor
import com.intellij.util.indexing.FindSymbolParameters
import com.intellij.util.indexing.IdFilter
import dev.panini.plugin.typing.RomanSanskrit
import dev.panini.vyakaranam.ast.Prakriya
import javax.swing.Icon

/** Go to Symbol finds every procedure of the project, by its name or by that name in Latin letters: गणन by "ganana". */
class PvmGotoSymbolContributor : ChooseByNameContributorEx {
    override fun processNames(processor: Processor<in String>, scope: GlobalSearchScope, filter: IdFilter?) {
        val project = scope.project ?: return
        procedures(project, scope).flatMap { listOf(it.shown, it.latin) }.distinct().all(processor::process)
    }

    override fun processElementsWithName(name: String, processor: Processor<in NavigationItem>, parameters: FindSymbolParameters) {
        procedures(parameters.project, parameters.searchScope).filter { it.shown == name || it.latin == name }
            // The item answers to the name it was found by.
            .map { if (it.latin == name) it.foundAs(name) else it }.all(processor::process)
    }

    private fun procedures(project: Project, scope: GlobalSearchScope): List<PvmProcedureItem> =
        FileTypeIndex.getFiles(PvmFileType.INSTANCE, scope).flatMap { file ->
            ProgressManager.checkCanceled()
            val document = (PsiManager.getInstance(project).findFile(file) as? PvmFile)?.canonicalDocument() ?: return@flatMap emptyList()
            document.items.mapIndexedNotNull { index, item ->
                if (item !is Prakriya) return@mapIndexedNotNull null
                val start = document.prakriyaNameSpans[index]?.start ?: document.itemSpans[index].start
                PvmProcedureItem(OpenFileDescriptor(project, file, start), item.nameIdentity, item.domainIdentity)
            }
        }
}

internal class PvmProcedureItem(private val target: OpenFileDescriptor, val shown: String, private val domain: String?, private val found: String = shown) :
    NavigationItem, ItemPresentation {
    val latin: String = RomanSanskrit.toPlainLatin(shown)
    fun foundAs(name: String) = PvmProcedureItem(target, shown, domain, name)
    override fun getName(): String = found
    override fun getPresentation(): ItemPresentation = this
    override fun getPresentableText(): String = if (found == shown) shown else "$found ($shown)"
    override fun getLocationString(): String = listOfNotNull(domain, target.file.name).joinToString(", ")
    override fun getIcon(unused: Boolean): Icon = PvmIcons.FILE
    override fun navigate(requestFocus: Boolean) = target.navigate(requestFocus)
    override fun canNavigate(): Boolean = target.canNavigate()
    override fun canNavigateToSource(): Boolean = target.canNavigateToSource()
}
