package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.54 सनि मीमाघुरभलभशकपतपदामच इस्: before a स्-initial सन् the vowel of मी (both मीञ् and मिञ्), मा (मा, माङ्, मेङ्), the घु roots, रभ्, लभ्,
 * शक्, पत् and पद् is इस्, and by 7.4.58 अत्र लोपोऽभ्यासस्य the abhyāsa is dropped: मित्सति, दित्सति, धित्सति, रिप्सते, लिप्सते, शिक्षति,
 * पित्सति, पित्सते (Kāśikā). With इट् the सन् does not begin with स्: पिपतिषति.
 *
 * Vārttika: `RadhoHimsayamVartika`.
 */
object SaniMiMaGhuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.54",
    text = "सनि मीमाघुरभलभशकपतपदामच इस्",
    hindiExplanation = "सकारादि सन् परे रहते मी, मा, घु, रभ्, लभ्, शक्, पत्, पद् के अच् को इस् होता है और अभ्यास का लोप होता है: दित्सति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740054,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    /** 7.4.58 अत्र लोपोऽभ्यासस्य: a stem of 7.4.54–7.4.57 has no abhyāsa. */
    internal fun DerivationState.withoutAbhyasa(): Boolean = appliedSutras.any { it == "7.4.54" || it == "vartika:7.4.54:radho-himsayam" || it == "7.4.55" || it == "7.4.56" || it == "7.4.57" }

    private val roots = setOf("09.0004", "05.0004", "02.0057", "03.0007", "04.0037", "01.1116", // मी, मा
        "01.1079", "01.1117", "03.0010", "04.0043", "03.0011", "01.1050", // घु
        "01.1129", "01.1130", "05.0017", "04.0084", "01.0979", "04.0065")

    private fun root(context: DerivationState) = rootBeforeSan(context, roots)

    /** One of [roots] after its abhyāsa and before a सन् that begins with स्. */
    internal fun rootBeforeSan(context: DerivationState, roots: Set<String>): DerivationTerm? {
        if (context.terms.none { it.id == "abhyasa" }) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in roots }
        val san = context.terms.getOrNull(index + 1) ?: return null
        return context.terms.getOrNull(index)?.takeIf { san.upadesha == "सन्" && san.varnas.firstOrNull() == Vyanjana.SA && !san.itProcessingPending &&
            !dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = isFor(context, requireNotNull(root(context)), sutra)

    internal fun isFor(context: DerivationState, root: DerivationTerm, sutra: String): DerivationChange {
        val at = root.varnas.indexOfLast { it is Svara }
        val replaced = context.replaceTermVarnaRange(root.id, at, 1, listOf(Svara.I, Vyanjana.SA), emptyMap(), sutra)
        return DerivationChange(AtraLopobhyasasyaSutra.drop(replaced),
            "$sutra puts इस् for the vowel of ${root.surface} before सन्, and 7.4.58 drops the abhyāsa.")
    }
}
