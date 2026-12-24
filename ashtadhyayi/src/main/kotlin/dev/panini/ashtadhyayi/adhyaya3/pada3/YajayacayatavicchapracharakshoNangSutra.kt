package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.3.90 यजयाचयतविच्छप्रच्छरक्षो नङ्: these six roots take नङ् in the sense of the action: यज्ञः, याच्ञा, यत्नः, विश्नः, प्रश्नः, रक्ष्णः (Kāśikā).
 */
object YajayacayatavicchapracharakshoNangSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.3.90",
    text = "यजयाचयतविच्छप्रच्छरक्षो नङ्",
    hindiExplanation = "यज्, याच्, यत्, विच्छ्, प्रच्छ् और रक्ष् धातु से भाव में नङ् प्रत्यय होता है: यज्ञ, याच्ञा, यत्न, विश्न, प्रश्न, रक्ष्ण।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 3,
    optional = false,
    kramaValue = 330090,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val roots = setOf("यजँ", "टुयाचृँ", "यतीँ", "विछँ", "प्रछँ", "रक्षँ")

    override fun matches(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL && context.stage != DerivationStage.PRATYAYA_SELECTED) return false
        if (context.samjnas.none { it.samjna == Samjna.NANG_PRATYAYA }) return false
        if (context.terms.none { it.kind == TermKind.DHATU && it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } in roots }) return false
        return context.terms.none { it.kind == TermKind.PRATYAYA }
    }

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.addTerm(KrtAffix.NANG.rawTerm("nang", sutra)), "3.3.90 introduces नङ्; its ङ् keeps guṇa away.")
}
