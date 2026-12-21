package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.4.111 लङः शाकटायनस्यैव, with आतः from 3.4.110: अयुः, अवुः; in the view of others अयान्, अवान् (Kāśikā), which is given first.
 */
object LanSakatayanasyaIvaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.111",
    text = "लङः शाकटायनस्यैव",
    hindiExplanation = "शाकटायन के मत में आकारान्त धातु के बाद लङ् के झि को जुस् आदेश होता है: अयुः; दूसरों के मत में अयान्।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 4,
    optional = true,
    kramaValue = 340111,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun ending(context: DerivationState): DerivationTerm? {
        if (context.effectiveContext.rupa.lakara != Lakara.LANG || context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return null
        if (root.gana != DhatuGana.ADADI || root.varnas.lastOrNull() != Svara.AA) return null
        return context.terms.last().takeIf { it.upadesha == TingAffix.JHI.upadesha && it.varnas.firstOrNull() == Vyanjana.JHA }
    }

    override fun matches(context: DerivationState) = ending(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceWholeAffix(requireNotNull(ending(context)).id, "उस्", sutra,
        WholeAffixDesignationPolicy.Consume), "3.4.111 replaces झि with जुस् (Śākaṭāyana).")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.4.111 declined: झि stays (अन्येषां मते).", applied = false))
}
