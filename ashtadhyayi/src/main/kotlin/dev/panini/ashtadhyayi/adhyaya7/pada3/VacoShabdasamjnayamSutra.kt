package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.67 वचोऽशब्दसंज्ञायाम्: before ण्यत् the च् of वच् stays, unless the word names a stretch of speech: वाच्यम्, but वाक्यम् (Kāśikā). The
 * request does not say which is meant, so both are given, वाक्य first.
 */
object VacoShabdasamjnayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.67",
    text = "वचोऽशब्दसंज्ञायाम्",
    hindiExplanation = "शब्दसंज्ञा न हो तो ण्यत् परे रहते वच् के च् को कवर्ग नहीं होता: वाच्यम्, पर वाक्यम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730067,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val hasAlternatives = true

    internal fun declined(root: DerivationTerm): Boolean = "7.3.67:c" in root.establishedBySutras

    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && root.sourceDhatuId == "02.0058" && affix.matchesAffix(KrtAffix.NYAT) &&
            root.establishedBySutras.none { it.startsWith("7.3.67:") } }?.first?.takeIf { it.varnas.lastOrNull() == Vyanjana.CA }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        fun marked(mark: String) = state.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + mark))
        return listOf(DerivationChange(marked("7.3.67:k"), "7.3.67: the word names a stretch of speech, so 7.3.52 acts (वाक्य)."),
            DerivationChange(marked("7.3.67:c"), "7.3.67 keeps the च् of वच् (वाच्य)."))
    }
}
