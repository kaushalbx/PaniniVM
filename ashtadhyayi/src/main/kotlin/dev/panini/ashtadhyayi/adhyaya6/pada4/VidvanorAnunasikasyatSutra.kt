package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.41 विड्वनोरनुनासिकस्यात्: a root in a nasal has आ for its last sound before विट् and वन्: अब्जा, गोषा, विजावन्, अग्रेगावन्.
 */
object VidvanorAnunasikasyatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.41",
    text = "विड्वनोरनुनासिकस्यात्",
    hindiExplanation = "विट् और वन् परे अनुनासिकान्त अङ्ग को आ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640041,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val affix = context.terms.indexOfFirst { it.id == "krt" && it.upadesha in setOf("विट्", "वनिँप्") }
        return context.terms.getOrNull(affix - 1)?.takeIf { it.kind == TermKind.DHATU && it.varnas.lastOrNull() in setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra), "6.4.41 puts आ for the nasal of ${root.surface}.")
    }}
