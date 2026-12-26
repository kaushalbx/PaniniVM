package dev.panini.plugin

import com.intellij.formatting.FormattingRangesInfo
import com.intellij.formatting.service.AbstractDocumentFormattingService
import com.intellij.formatting.service.FormattingService
import com.intellij.lang.ImportOptimizer
import com.intellij.openapi.editor.Document
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiFile
import com.intellij.psi.codeStyle.CodeStyleManager
import dev.panini.Formatter

/** Reformat Code writes exactly what `cli --format` writes, so a file does not change back and forth between the two. */
class PvmFormattingService : AbstractDocumentFormattingService() {
    override fun getFeatures(): Set<FormattingService.Feature> = emptySet()
    override fun canFormat(file: PsiFile): Boolean = file is PvmFile

    override fun formatDocument(document: Document, formattingRanges: List<TextRange>, formattingContext: com.intellij.formatting.FormattingContext,
        canChangeWhiteSpaceOnly: Boolean, quickFormat: Boolean) {
        val written = document.text
        val formatted = Formatter.format(written).let { if (written.endsWith("\n")) it else it.removeSuffix("\n") }
        if (formatted != written && Formatter.sameStatements(written, formatted)) document.setText(formatted)
    }
}
