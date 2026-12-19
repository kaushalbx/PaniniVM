package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.67 वस्वेकाजाद्घसाम्: before क्वसु only a root that has one vowel once doubled, an आ-final root and घस् take इट्:
 * पेचिवान्, ययिवान्, तस्थिवान्, जक्षिवान्; not बिभिद्वान्, बभूवान् (Kāśikā).
 */
object VasvekajadghasamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.67",
    text = "वस्वेकाजाद्घसाम्",
    hindiExplanation = "वसु परे रहते द्वित्व के बाद एकाच्, आकारान्त और घस् धातु को ही इट् होता है, जैसे पेचिवान्, ययिवान्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720067,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun index(context: DerivationState): Int? {
        val index = context.kvasuAwaitingIt() ?: return null
        val root = context.terms[index - 1]
        val ekac = "6.4.120" in context.appliedSutras && context.terms.none { it.id == "abhyasa" }
        return index.takeIf { ekac || root.varnas.lastOrNull() == Svara.AA || root.upadesha in setOf("घसॢँ", "घस्") }
    }
    override fun matches(context: DerivationState) = index(context) != null
    override fun apply(context: DerivationState) = DerivationChange(context.insertKvasuIt(requireNotNull(index(context)), sutra), "7.2.67 gives क्वसु इट्.")
}
