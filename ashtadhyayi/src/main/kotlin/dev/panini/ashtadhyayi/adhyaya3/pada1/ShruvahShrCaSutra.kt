package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.74 श्रुवः शृ च: शृणोति, शृणुतः, शृण्वन्ति (Kāśikā).
 */
object ShruvahShrCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.74",
    text = "श्रुवः शृ च",
    hindiExplanation = "श्रु के बाद श्नु प्रत्यय होता है और श्रु को शृ आदेश होता है: शृणोति।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310074,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.68", "7.3.84"),
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.hasSanadyantaDhatu() || context.hasArdhadhatukaTing() || context.isBhavaKarman()) return null
        if (context.terms.last().sourceTingAffix == null && context.terms.last().upadesha !in setOf("शतृँ", "शानच्")) return null
        if (context.allEffectiveTerms.any { it.upadesha == "श्नु" || it.upadesha == "शप्" }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1092" && it.varnas == "श्रु".toVarnas() }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val shnu = DerivationTerm("shnu", "श्नु", TermKind.PRATYAYA, upadesha = "श्नु", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.R), emptyMap(), sutra).insertBeforeTingOrLingAugment(shnu),
            "3.1.74 introduces श्नु after श्रु, which becomes शृ.")
    }
}
