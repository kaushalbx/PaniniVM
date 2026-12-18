package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** The root डुधाञ्, known by its Dhātupāṭha entry, never by its letters. */
internal fun DerivationTerm.isDhaRoot(): Boolean =
    kind == TermKind.DHATU && id != "abhyasa" &&
        (sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: upadesha) == "डुधाञ्"

/**
 * 8.2.38 दधस्तथोश्च: the reduplicated धा (दध्, with its आ dropped) takes भष् for the बश् of its abhyāsa before त or
 * थ, and by च also before स् and ध्व (from 8.2.37 स्ध्वोः). Kāśikā: धत्तः, धत्थः, धत्से, धद्ध्वे, धद्ध्वम्. Here the
 * abhyāsa still has its ध, since 8.4.54 अभ्यासे चर्च is asiddha to this rule; the भष् it prescribes keeps that ध,
 * and 8.4.54 does not turn it into द. 8.4.55 then gives त for the root's ध before त/थ/स्.
 */
object DadhasTathoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.38",
    text = "दधस्तथोश्च",
    hindiExplanation = "द्वित्व हुए धा (दध्) के अभ्यास में त, थ, स् या ध्व परे होने पर भष् होता है, जैसे धत्तः, धत्से।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820038,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun abhyasa(state: DerivationState): DerivationTerm? {
        val rootIndex = state.terms.indexOfFirst { it.isDhaRoot() }
        if (rootIndex < 1) return null
        val root = state.terms[rootIndex]
        val abhyasa = state.terms[rootIndex - 1].takeIf { it.id == "abhyasa" } ?: return null
        // दध्: the abhyāsa धा shortened to ध (7.4.59), and the root's आ dropped (6.4.112).
        if (abhyasa.varnas != listOf(Vyanjana.DHA, Svara.A) || root.varnas != listOf(Vyanjana.DHA)) return null
        if (sutra in abhyasa.establishedBySutras) return null
        val rest = state.terms.drop(rootIndex + 1).flatMap { it.varnas }
        val next = rest.firstOrNull() ?: return null
        val before = next == Vyanjana.TA || next == Vyanjana.THA || next == Vyanjana.SA ||
            next == Vyanjana.DHA && rest.getOrNull(1) == Vyanjana.VA
        return abhyasa.takeIf { before }
    }

    override fun matches(context: DerivationState) = abhyasa(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(abhyasa(context))
        return DerivationChange(context.retainTermVarna(abhyasa.id, 0, Vyanjana.DHA, sutra),
            "8.2.38 gives भष् ध for the abhyāsa of दध्.")
    }
}
