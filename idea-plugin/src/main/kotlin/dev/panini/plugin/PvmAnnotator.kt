package dev.panini.plugin

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.util.PsiTreeUtil
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.vyakaranam.ast.SubantaPada

/** Colours each word by what it means in the program. The checks are [PvmExternalAnnotator]'s. */
class PvmAnnotator : Annotator {
    override fun annotate(element: PsiElement, holder: AnnotationHolder) {
        if (element !is PsiFile || element !is PvmFile) return

        val text = element.text
        if (text.isBlank()) return

        val canonicalDocument = element.canonicalDocument()
        if (canonicalDocument != null) {
            highlightSemanticIdentifiers(
                element,
                holder,
                canonicalDocument.items.flatMap { item ->
                    item.canonicalLocatedPadas().filterIsInstance<SubantaPada>().mapNotNull {
                        (it as SourceLocatedNode).sourceSpan
                    }
                },
                PvmSyntaxHighlighter.NOMINAL_STEM,
                setOf(PvmTokenTypes.IDENTIFIER),
            )
            highlightSemanticIdentifiers(
                element, holder, PvmSymbolResolver.prakriyaDeclarationSpans(canonicalDocument),
                PvmSyntaxHighlighter.PRAKRIYA_DECLARATION,
            )
            highlightSemanticIdentifiers(
                element, holder, PvmSymbolResolver.prakriyaReferenceSpans(canonicalDocument),
                PvmSyntaxHighlighter.PRAKRIYA_REFERENCE,
            )
            highlightSemanticIdentifiers(
                element, holder, PvmSymbolResolver.domainDeclarationSpans(canonicalDocument),
                PvmSyntaxHighlighter.DOMAIN_DECLARATION,
            )
            highlightSemanticIdentifiers(
                element, holder, PvmSymbolResolver.domainReferenceSpans(canonicalDocument),
                PvmSyntaxHighlighter.DOMAIN_REFERENCE,
            )
            highlightSemanticIdentifiers(
                element,
                holder,
                PsiTreeUtil.findChildrenOfType(element, PvmPrakriyaParameterPsi::class.java).map {
                    dev.panini.vyakaranam.ast.DocumentSourceSpan(it.textOffset, it.textRange.endOffset)
                },
                PvmSyntaxHighlighter.PRAKRIYA_PARAMETER,
            )
            highlightSemanticIdentifiers(
                element,
                holder,
                PsiTreeUtil.findChildrenOfType(element, PvmInvocationArgumentPsi::class.java)
                    .mapNotNull { argument ->
                        val resolved = argument.resolvedPrakriyaArgument() ?: return@mapNotNull null
                        (resolved.argument.pada as? SourceLocatedNode)?.sourceSpan
                    },
                PvmSyntaxHighlighter.PRAKRIYA_ARGUMENT,
            )
            highlightSemanticIdentifiers(
                element,
                holder,
                PvmPrakriyaCallSemantics.namedParameterReferenceSpans(element) +
                    PvmPrakriyaCallSemantics.bodyParameterReferenceSpans(element),
                PvmSyntaxHighlighter.PRAKRIYA_PARAMETER_REFERENCE,
            )
        }
    }

    private fun highlightSemanticIdentifiers(
        file: PvmFile,
        holder: AnnotationHolder,
        spans: List<dev.panini.vyakaranam.ast.DocumentSourceSpan>,
        attributes: com.intellij.openapi.editor.colors.TextAttributesKey,
        acceptedTokenTypes: Set<com.intellij.psi.tree.IElementType> = PvmTokenTypes.SEMANTIC_SYMBOLS,
    ) {
        spans.forEach { span ->
            var leaf = file.findElementAt(span.start)
            while (leaf != null && leaf.textRange.startOffset < span.endExclusive) {
                if (leaf.node.elementType in acceptedTokenTypes) {
                    val range = leaf.textRange.intersection(TextRange(span.start, span.endExclusive))
                    if (range != null && !range.isEmpty) {
                        holder.newSilentAnnotation(HighlightSeverity.INFORMATION)
                            .range(range)
                            .textAttributes(attributes)
                            .create()
                    }
                }
                leaf = PsiTreeUtil.nextLeaf(leaf)
            }
        }
    }
}
