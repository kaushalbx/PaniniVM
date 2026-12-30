package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.46 निरः कुषः: निष्कोष्टा, निष्कोषिता; निष्कोष्टुम्, निष्कोषितुम्; without निर् only कोषिता. */
object NirahKushahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.46", text = "निरः कुषः",
    hindiExplanation = "निर्, निस् से पर कुष् के वलादि आर्धधातुक को विकल्प से इट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = false, kramaValue = 720046,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, stage = SutraStage.IT_PROCESSING, scope = SutraScope.PRATYAYA, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.35"),
), DerivationSutra {
    private fun index(context: DerivationState) = SvaratisutisuyatiSutra.valadiIndex(context)?.takeIf { context.terms[it - 1].sourceDhatuId == "09.0054" && context.terms[it - 1].itStatus != ItStatus.ANIT &&
        (context.effectiveContext.upasargas + context.terms.map { term -> term.upadesha.orEmpty() }).any { word -> word == "निस्" || word == "निर्" } }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val index = requireNotNull(index(state))
        return listOf(DerivationChange(state.insertKvasuIt(index, sutra), "7.2.46 gives the affix its optional इट्."),
            DerivationChange(state.replaceTerm(state.terms[index - 1].id, state.terms[index - 1].copy(itStatus = ItStatus.ANIT)), "7.2.46: the affix stays without इट्."))
    }
}
