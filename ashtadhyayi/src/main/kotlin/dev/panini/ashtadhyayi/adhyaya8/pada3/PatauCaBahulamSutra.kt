package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.52 पातौ च बहुलम्: in the Veda the visarga of an ablative often becomes स् before a form of पा (पाति, to protect): दिवस्पातु,
 * राज्ञस्पातु; not in परिषदः पातु. The verb is known by its root.
 */
object PatauCaBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.52",
    text = "पातौ च बहुलम्",
    hindiExplanation = "वेद में पा (रक्षणे) धातु के परे पञ्चमी के विसर्ग को बहुल करके सकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830052,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = kupuVisargaRules + setOf("8.3.49"),
), DerivationSutra {
    /** पा रक्षणे of the second gaṇa, which पाति names; not पा पाने (पिबति). */
    private const val PATI = "02.0051"

    private fun target(state: DerivationState) = state.vedicVisarga { (left, right, _) ->
        left.standsIn(Vibhakti.PANCHAMI) && right.sourceDhatuId == PATI }

    override fun matches(context: DerivationState) = target(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val at = requireNotNull(target(state))
        return listOf(state.vedicSatva(at, sutra), state.vedicVisargaKept(at, sutra))
    }
}
