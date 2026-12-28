package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.54 इडाया वा: in the Veda the genitive इडायाः takes स् before पति and the rest only optionally: इडायास्पदम् / इडायाः पदम्, इडायास्पुत्रः /
 * इडायाः पुत्रः.
 */
object IdayaVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.54",
    text = "इडाया वा",
    hindiExplanation = "वेद में पति आदि परे इडायाः के षष्ठी विसर्ग को विकल्प से सकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830054,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = kupuVisargaRules + setOf("8.3.49"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.vedicVisarga { (left, right, _) ->
        left.standsIn(Vibhakti.SASTHI) && right.isPatyadi() && left.isWord(idayah) }

    override fun matches(context: DerivationState) = target(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val at = requireNotNull(target(state))
        return listOf(state.vedicSatva(at, sutra), state.vedicVisargaKept(at, sutra))
    }
}
