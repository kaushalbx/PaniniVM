package dev.panini.plugin

import com.intellij.lang.ASTNode
import com.intellij.lang.folding.FoldingBuilderEx
import com.intellij.lang.folding.FoldingDescriptor
import com.intellij.openapi.editor.Document
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import dev.panini.vyakaranam.ast.Prakriya

/** Folds what takes several lines: a procedure, a sentence such as a यावत् loop or a यदि, and a run of comments. */
class PvmFoldingBuilder : FoldingBuilderEx() {
    override fun buildFoldRegions(root: PsiElement, document: Document, quick: Boolean): Array<FoldingDescriptor> {
        fun severalLines(range: TextRange) = range.endOffset <= document.textLength && !range.isEmpty &&
            document.getLineNumber(range.endOffset - 1) > document.getLineNumber(range.startOffset)
        val items = PsiTreeUtil.collectElementsOfType(root, PvmPsiElement::class.java)
            .filter { it.node.elementType in FOLDED && severalLines(it.textRange) }
            .map { FoldingDescriptor(it.node, it.textRange) }
        return (items + comments(root, document)).toTypedArray()
    }

    /** Runs of two or more comment lines, each folded from its first. */
    private fun comments(root: PsiElement, document: Document): List<FoldingDescriptor> {
        val runs = mutableListOf<IntRange>()
        for (line in 0 until document.lineCount) {
            val text = document.charsSequence.subSequence(document.getLineStartOffset(line), document.getLineEndOffset(line))
            if (!text.trimStart().startsWith("#")) continue
            if (runs.lastOrNull()?.last == line - 1) runs[runs.lastIndex] = runs.last().first..line else runs += line..line
        }
        return runs.filter { it.last > it.first }.mapNotNull { run ->
            val range = TextRange(document.getLineStartOffset(run.first), document.getLineEndOffset(run.last))
            val first = root.findElementAt(range.startOffset) ?: return@mapNotNull null
            FoldingDescriptor(first.node, range, null, document.getText(TextRange(range.startOffset, document.getLineEndOffset(run.first))).trim() + " …")
        }
    }

    override fun getPlaceholderText(node: ASTNode): String {
        if (node.elementType != PvmTokenTypes.PRAKRIYA_DECLARATION) {
            val words = node.text.lineSequence().first().trim()
            return if (words.length <= SHOWN) "$words …" else words.take(SHOWN).substringBeforeLast(' ') + " …"
        }
        val file = node.psi.containingFile as? PvmFile
        val prakriya = file?.canonicalItemAt(node.startOffset) as? Prakriya
        return prakriya?.let { "प्रक्रिया ${it.nameIdentity} …" } ?: "प्रक्रिया …"
    }

    override fun isCollapsedByDefault(node: ASTNode): Boolean = false

    private companion object {
        const val SHOWN = 60
        val FOLDED = setOf(PvmTokenTypes.PRAKRIYA_DECLARATION, PvmTokenTypes.UKTI)
    }
}
