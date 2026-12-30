package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.84 तृतीयासप्तम्योर्बहुलम्: for the third and seventh cases the अम् of 2.4.83 is free: उपकुम्भेन or उपकुम्भम्, उपकुम्भे or उपकुम्भम्. */
object TrtiyasaptamyorBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.84", text = "तृतीयासप्तम्योर्बहुलम्",
    hindiExplanation = "अदन्त अव्ययीभाव के बाद तृतीया और सप्तमी को अम् बहुल करके होता है।",
    type = SutraType.VIBHASHA, chapter = 2, pada = 4, optional = true, kramaValue = 240084,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("2.4.83"),
), DerivationSutra {
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.context.rupa.vibhakti in setOf(Vibhakti.TRTIYA, Vibhakti.SAPTAMI) &&
        NavyayibhavadAtoAmtvapancamyahSutra.matches(context)

    override fun apply(context: DerivationState) = NavyayibhavadAtoAmtvapancamyahSutra.apply(context)

    override fun applyAll(state: DerivationState) = listOf(apply(state),
        DerivationChange(state.retaining(sutra), "2.4.84 declined: the ending stays."))
}
