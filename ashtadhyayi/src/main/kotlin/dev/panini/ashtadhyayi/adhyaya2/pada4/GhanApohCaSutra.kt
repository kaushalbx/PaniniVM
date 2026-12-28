package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.38 घञपोश्च: before घञ् and अप् the root अद् becomes घस्लृ: घास, विघस, प्रघस.
 */
object GhanApohCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.38",
    text = "घञपोश्च",
    hindiExplanation = "घञ् और अप् परे अद् के स्थान पर घस्लृ आदेश होता है: घास, विघस।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240038,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val root = context.terms.getOrNull(index) ?: return null
        return root.takeIf { it.sourceDhatuId == "02.0001" && it.varnas == "अद्".toVarnas() && context.terms.getOrNull(index + 1)?.upadesha in setOf("घञ्", "अप्") }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceRootWith(requireNotNull(root(context)), "01.0812", sutra), "2.4.38 replaces अद् with घस्.")
}
