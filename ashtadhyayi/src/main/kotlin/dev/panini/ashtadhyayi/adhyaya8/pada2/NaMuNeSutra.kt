package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.3 न मु ने: the मु of 8.2.80 (अदस्) is not asiddha when ना is to replace it: अमुना.
 */
object NaMuNeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.3",
    text = "न मु ने",
    hindiExplanation = "अदस् के द् के स्थान पर आए मु (8.2.80) को ना आदेश करते समय असिद्ध नहीं माना जाता, जैसे अमुना।",
    type = SutraType.PARIBHASHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    blocks = setOf("6.1.87", "6.1.101", "7.1.12"),
), DerivationSutra {
    /** अदस् without the क of अकच्, once 7.2.102 has made it अद. */
    fun named(stem: DerivationTerm) = stem.kind == TermKind.PRATIPADIKA && stem.upadesha == "अदस्" && Vyanjana.KA !in stem.varnas

    /**
     * The उ and म् of 8.2.80 do count for the ना of 7.3.120 (Kāśikā): अमु is घि, so टा is ना, and the अ is not lengthened before it (7.3.102): अमुना.
     */
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return named(stem) && stem.varnas == listOf(Svara.A, Vyanjana.DA, Svara.A) && sup.sourceSupAffix == SupAffix.TA && sup.varnas == listOf(Svara.AA) &&
            context.effectiveContext.rupa.linga != Linga.STRI
    }

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceWholeAffix(context.terms.last().id, listOf(Vyanjana.NA, Svara.AA), sutra, WholeAffixDesignationPolicy.Consume, upadesha = "ना"),
        "8.2.3 lets 7.3.120 see the मु of 8.2.80, so टा becomes ना: अमुना.")
}
