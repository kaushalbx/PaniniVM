package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.49 छन्दसि वाऽप्राम्रेडितयोः: in the Veda a visarga before ku/pu optionally becomes स्: अयस्पात्रम् / अयःपात्रम्, विश्वतस्पात्रम् / विश्वतः पात्रम्,
 * उरु णस्कारः / उरु णः कारः; not before प्र (अग्निः प्रविद्वान्) nor before an āmreḍita (परुषः परुषः परि).
 */
object ChandasiVapramreditayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.49",
    text = "छन्दसि वाऽप्राम्रेडितयोः",
    hindiExplanation = "वेद में प्र और आम्रेडित को छोड़कर कवर्ग-पवर्ग परे विसर्ग को विकल्प से सकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830049,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = kupuVisargaRules,
), DerivationSutra {
    private fun target(state: DerivationState) = state.vedicVisarga { (left, right, _) ->
        right.varnas.take(2) != listOf(Vyanjana.PA, Vyanjana.RA) || right.varnas.getOrNull(2) !in setOf(Svara.A, Svara.AA) }
        ?.takeUnless { (left, right, _) -> right.isWord(setOf(left.varnas)) }

    override fun matches(context: DerivationState) = target(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val at = requireNotNull(target(state))
        return listOf(state.vedicSatva(at, sutra), state.vedicVisargaKept(at, sutra))
    }
}
