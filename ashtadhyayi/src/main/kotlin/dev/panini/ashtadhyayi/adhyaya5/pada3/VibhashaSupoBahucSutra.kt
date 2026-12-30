package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.68 विभाषा सुपो बहुच् पुरस्तात्तु: बहुपटु: nearly skilled; the affix stands before the word. */
object VibhashaSupoBahucSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.68", text = "विभाषा सुपो बहुच् पुरस्तात्तु",
    hindiExplanation = "थोड़ी अपूर्णता में शब्द से पहले विकल्प से बहुच् होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530068,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("5.3.67"),
), DerivationSutra {
    /** The affixes of 5.3.67 are the plain way of saying it. */
    override val appliesByDefault: Boolean get() = false

    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf {
        it.kind == TermKind.PRATIPADIKA && state.context.requestedMeaning == DerivationalMeaning.ISHADASAMAPTI && !state.says(DerivationalEnvironment.TINGANTA) }

    override fun matches(context: DerivationState) = stem(context) != null

    /** The affix of this sūtra is no cause of anything in the word after it, so it is given as बहु, its च् noted for the accent alone. */
    override fun apply(context: DerivationState): DerivationChange = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.copy(terms = listOf(DerivationTerm("bahuc", "बहु", TermKind.PRATYAYA, upadesha = "बहुच्", createdBySutra = sutra), stem),
            context = context.context.copy(requestedMeaning = null), stage = DerivationStage.PRATYAYA_SELECTED), "5.3.68 puts बहुच् before ${stem.surface}.")
    }
}
