package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.26 च्वौ च: before च्वि a final short vowel is lengthened: शुचीकरोति, पटूकरोति. A final अ takes ई by 7.4.32 and a final ऋ री by
 * 7.4.27.
 */
object CvauCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.26",
    text = "च्वौ च",
    hindiExplanation = "च्वि परे रहते अजन्त अङ्ग को दीर्घ होता है, जैसे शुचीकरोति, पटूकरोति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740026,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? =
        context.terms.lastOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { stem ->
            context.terms.lastOrNull()?.upadesha == "च्वि" && stem.varnas.lastOrNull() in setOf(Svara.I, Svara.U) }

    override fun matches(context: DerivationState): Boolean = "7.4.32" !in context.appliedSutras && stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(if (stem.varnas.last() == Svara.I) Svara.II else Svara.UU), sutra),
            "7.4.26 lengthens the final vowel before च्वि.")
    }
}
