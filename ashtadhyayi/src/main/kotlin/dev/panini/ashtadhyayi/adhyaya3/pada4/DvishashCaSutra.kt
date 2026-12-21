package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.4.112 द्विषश्च: अद्विषुः; in the view of others अद्विषन् (Kāśikā), which is given first.
 */
object DvishashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.112",
    text = "द्विषश्च",
    hindiExplanation = "शाकटायन के मत में द्विष् के बाद लङ् के झि को जुस् आदेश होता है: अद्विषुः; दूसरों के मत में अद्विषन्।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 4,
    optional = true,
    kramaValue = 340112,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun ending(context: DerivationState): DerivationTerm? {
        if (context.effectiveContext.rupa.lakara != Lakara.LANG || context.isAbhyasta()) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return null
        if (root.sourceDhatuId != "02.0003") return null
        // The root द्विष् itself, not a stem made from it: अद्वेषयन्.
        if (context.terms.any { it.kind == TermKind.PRATYAYA && it.upadesha in setOf("णिच्", "सन्", "यङ्") }) return null
        return context.terms.last().takeIf { it.upadesha == TingAffix.JHI.upadesha && it.varnas.firstOrNull() == Vyanjana.JHA }
    }

    override fun matches(context: DerivationState) = ending(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceWholeAffix(requireNotNull(ending(context)).id, "उस्", sutra,
        WholeAffixDesignationPolicy.Consume), "3.4.112 replaces झि with जुस् (Śākaṭāyana).")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.4.112 declined: झि stays (अन्येषां मते).", applied = false))
}
