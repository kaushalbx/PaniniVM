package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.34 द्वितीयाटौस्स्वेनः: in repeated mention इदम् and एतद् give एन before the second case, टा and ओस्: एनम्, एनेन, एनयोः; and by the vārttika एनत् in the neuter singular. The substitute is held as एनद्, which 7.2.102 brings to एन as it does एतद् to एत. */
object DvitiyataussvenahSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.34", text = "द्वितीयाटौस्स्वेनः",
    hindiExplanation = "अन्वादेश में द्वितीया, टा और ओस् परे इदम् और एतद् के स्थान पर एन होता है।",
    type = SutraType.APAVADA, chapter = 2, pada = 4, optional = false, kramaValue = 240034,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("2.4.32", "7.1.23", "7.2.102", "7.2.108", "7.2.109", "7.2.112", "7.2.113"),
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? {
        if (!context.says(DerivationalEnvironment.ANVADESHA) || context.context.rupa.vibhakti == null) return null
        val stem = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
        return stem.takeIf { context.terms.size == 2 && stem.varnas == stem.upadeshaVarnas && stem.upadesha in setOf("इदम्", "एतद्") && takesEna(context) && sutra !in context.appliedSutras }
    }

    internal fun takesEna(context: DerivationState) = context.context.rupa.let {
        it.vibhakti == Vibhakti.DVITIYA || it.vibhakti == Vibhakti.TRTIYA && it.vacana == Vacana.EKAVACANA ||
            it.vibhakti in setOf(Vibhakti.SASTHI, Vibhakti.SAPTAMI) && it.vacana == Vacana.DVIVACANA }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        val replaced = context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "एनद्".toVarnas(), emptyMap(), sutra)
        return DerivationChange(replaced.replaceTerm(stem.id, replaced.terms.single { it.id == stem.id }.copy(upadesha = "एतद्")), "2.4.34 puts एन for ${stem.surface} in repeated mention.")
    }
}
