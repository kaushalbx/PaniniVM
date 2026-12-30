package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.4.51 अरुर्मनश्चक्षुश्चेतोरहोरजसां लोपश्च: अरूकरोति, उन्मनीकरोति, विरजीकरोति: with च्वि the last sound of these stems goes. */
object ArurmanashcakshushSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.51", text = "अरुर्मनश्चक्षुश्चेतोरहोरजसां लोपश्च",
    hindiExplanation = "अरुस्, मनस्, चक्षुस्, चेतस्, रहस्, रजस् के अन्त्य का च्वि के साथ लोप होता है।",
    type = SutraType.APAVADA, chapter = 5, pada = 4, optional = false, kramaValue = 540051,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("1.4.17", "8.2.66"),
), DerivationSutra {
    private val ends = listOf("अरुस्", "मनस्", "चक्षुस्", "चेतस्", "रहस्", "रजस्")

    private fun stem(state: DerivationState) = state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { stem ->
        state.samjnas.any { it.samjna == Samjna.CVI } && ends.any { stem.isIn(it) || stem.endsWith(it) } }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, sutra), "5.4.51 drops the last sound of ${stem.surface} for च्वि.")
    }
}
