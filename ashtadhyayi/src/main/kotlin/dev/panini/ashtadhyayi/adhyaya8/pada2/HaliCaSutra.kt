package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.77 हलि च: the इ or उ before the final र् or व् of a root lengthens before a consonant: दीव्यति, सीव्यति, शीर्ण.
 * 8.2.79 न भकुर्छुराम् keeps the कुर् of कृ and छुर् short (कुर्मः).
 */
object HaliCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.77",
    text = "हलि च",
    hindiExplanation = "हल् परे होने पर र्-व्-अन्त धातु की उपधा के इक् को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820077,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val long = mapOf<Varna, Svara>(Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun target(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        val at = root.varnas.lastIndex
        if (at < 1 || root.varnas[at] !in setOf<Varna>(Vyanjana.RA, Vyanjana.VA) || root.varnas[at - 1] !in long) return null
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        // 8.2.79 न भकुर्छुराम्: not कुर् (कृ with उ, कुर्मः) nor छुर्; कृ's इर् (चिकीर्षति) is lengthened.
        if (upadesha == "छुरँ" || upadesha in setOf("डुकृञ्", "कृञ्") && root.varnas[at - 1] == dev.panini.shiksha.Svara.U) return null
        val next = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return null
        if (next.itProcessingPending || next.kind == TermKind.PRATYAYA && next.upadesha in setOf("लँट्", "लिँट्", "लुँट्", "लृँट्", "लोँट्", "लँङ्", "लिँङ्", "लुँङ्", "लृँङ्")) return null
        return root.takeIf { next.varnas.first() is Vyanjana }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        val at = root.varnas.lastIndex - 1
        return DerivationChange(context.replaceTermVarna(root.id, at, listOf(long.getValue(root.varnas[at])), sutra),
            "8.2.77 lengthens the vowel before the root-final र्/व् before a consonant.")
    }
}
