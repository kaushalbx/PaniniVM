package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.32 अस्य च्वौ: before च्वि a final अ or आ becomes ई: शुक्लीभवति, खट्वीकरोति.
 */
object AsyaCvauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.32",
    text = "अस्य च्वौ",
    hindiExplanation = "च्वि परे रहते अवर्णान्त अङ्ग को ईकार आदेश होता है, जैसे शुक्लीभवति, खट्वीकरोति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740032,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? =
        context.terms.lastOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { stem ->
            context.terms.lastOrNull()?.upadesha == "च्वि" && stem.varnas.lastOrNull() in setOf(Svara.A, Svara.AA) }

    override fun matches(context: DerivationState): Boolean = "7.4.32" !in context.appliedSutras && stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.II), sutra),
            "7.4.32 makes the final अ ई before च्वि.")
    }
}
