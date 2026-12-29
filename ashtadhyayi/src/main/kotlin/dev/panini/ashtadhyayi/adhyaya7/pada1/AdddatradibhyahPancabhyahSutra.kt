package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.25: after डतर, डतम, अन्य, अन्यतर and इतर the neuter सु and अम् are अद्ड्, whose ड् drops the अ of the stem (6.4.143): अन्यत्, कतरत्.
 * एकतर is left out by a vārttika (एकतरम्).
 */
object AdddatradibhyahPancabhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.25",
    text = "अद्ड्डतरादिभ्यः पञ्चभ्यः",
    hindiExplanation = "डतर, डतम, अन्य, अन्यतर और इतर के बाद नपुंसक सु और अम् को अद्ड् आदेश होता है: अन्यत्, कतरत्।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710025,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.1.23", "7.1.24"),
), DerivationSutra {
    // डतर and डतम are after यद्, तद् and किम् (5.3.92, 5.3.93); डतम and डतर after एक are एकतर, left out, and एकतम (5.3.94).
    private val stems = setOf("अन्य", "अन्यतर", "इतर", "कतर", "यतर", "ततर", "कतम", "यतम", "ततम", "एकतम")

    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras || !HasMorphosyntax(linga = Linga.NAPUMSAKA).matches(context)) return false
        val stem = context.terms.getOrNull(context.terms.lastIndex - 1)?.takeIf { it.kind == TermKind.PRATIPADIKA && it.upadesha in stems && it.varnas.lastOrNull() == Svara.A } ?: return false
        val affix = context.terms.last()
        return stem.compoundHeadUpadesha == null && affix.itProcessingPhase == ItProcessingPhase.PROCESSED && affix.sourceSupAffix in setOf(SupAffix.SU, SupAffix.AM) &&
            sutra !in affix.establishedBySutras &&
            // The mark of Vedic इतरम् (7.1.26).
            !(stem.upadesha == "इतर" && context.context.has(DerivationalEnvironment.CHANDAS))
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.lastIndex - 1]
        val affix = context.terms.last()
        val replaced = context.replaceWholeAffix(affix.id, listOf(Svara.A, Vyanjana.DA), sutra, WholeAffixDesignationPolicy.Consume, upadesha = "अद्ड्")
        val current = replaced.terms.last()
        return DerivationChange(replaced.replaceTerm(current.id, current.copy(establishedBySutras = current.establishedBySutras + sutra))
            .deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, "6.4.143").concatenateFollowingTerm(stem.id, affix.id, sutra)
            .copy(stage = DerivationStage.PADA_FORMED), "7.1.25 puts अद्ड् for the neuter ending; its ड् drops the अ of ${stem.surface} (6.4.143).")
    }
}
