package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 1.2.5: असंयोगाल्लिट् कित्. */
object AsamyogallitKitSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.5",
    text = "असंयोगाल्लिट् कित्",
    hindiExplanation = "संयोगान्त से भिन्न धातु के बाद अपित् लिट् प्रत्यय को कित् माना जाता है।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120005,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LIT) return false
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        val affix = context.terms.lastOrNull()?.takeIf { it.kind == TermKind.PRATYAYA } ?: return false
        val isPit = affix.sourceTingAffix in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)
        // रध् and जभ् end in a conjunct once they have the नुम् of 7.1.61: ररन्धतुः (Kāśikā on 7.1.62).
        if (dev.panini.ashtadhyayi.adhyaya7.pada1.RadhijabhorAciSutra.isNumRoot(dhatu)) return false
        return !endsInConsonantCluster(dhatu.varnas) &&
            affix.sourceTingAffix != null &&
            !isPit &&
            sutra !in affix.establishedBySutras
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        return DerivationChange(
            context.replaceTerm(
                affix.id,
                affix.copy(establishedBySutras = affix.establishedBySutras + sutra),
            ),
            "1.2.5 treats the non-pit LIṬ affix after a non-cluster-final root as kit.",
        )
    }

    // An anusvāra written in the root is its न् or म्: ददंशतुः, जिहिंसतुः.
    private fun endsInConsonantCluster(varnas: List<dev.panini.shiksha.Varna>): Boolean =
        varnas.size >= 2 && varnas.takeLast(2).all { it !is dev.panini.shiksha.Svara }
}
