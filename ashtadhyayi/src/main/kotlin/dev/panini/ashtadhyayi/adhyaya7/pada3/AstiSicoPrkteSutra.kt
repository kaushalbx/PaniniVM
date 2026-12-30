package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya2.pada4.GatisthaghupabhubhyahSicahParasmaipadesuSutra
import dev.panini.core.DhatuGana
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.96 अस्तिसिचोऽपृक्ते: after the root अस् and after सिच्, an apṛkta (single-sound, 1.2.41) sārvadhātuka ending
 * takes the augment ईट् at its beginning (ṭit, 1.1.46): अपठीत्, अकार्षीत्, आसीत्. It precedes 6.1.68, which would
 * otherwise delete that ending.
 */
object AstiSicoPrkteSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.96", text = "अस्तिसिचोऽपृक्ते",
    hindiExplanation = "अस् धातु और सिच् से परे अपृक्त सार्वधातुक को ईट् आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false,
    kramaValue = 730096, role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
    blocks = setOf("6.1.68"),
), DerivationSutra {
    fun target(context: DerivationState): DerivationTerm? {
        if (context.terms.size < 2) return null
        val ending = context.terms.last()
        val before = context.terms[context.terms.size - 2]
        if (ending.sourceTingAffix == null || ending.varnas.size != 1 || ending.varnas.single() !is Vyanjana) return null
        if (sutra in context.appliedSutras || "7.3.97" in context.appliedSutras) return null
        val isSic = before.upadesha == "सिँच्" && before.varnas.isNotEmpty()
        val isAs = before.kind == TermKind.DHATU && before.upadesha == "असँ" && before.gana == DhatuGana.ADADI
        if (!isSic && !isAs) return null
        // सिच् that 2.4.77 is about to remove is not the locus: अभूत्, अदात्.
        if (isSic && GatisthaghupabhubhyahSicahParasmaipadesuSutra.matches(context)) return null
        return ending
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ending = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(ending.id, 0, listOf(Svara.II, ending.varnas.first()), sutra),
            "7.3.96 adds ईट् to the apṛkta ending after ${context.terms[context.terms.size - 2].upadesha}.")
    }
}
