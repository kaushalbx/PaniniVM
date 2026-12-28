package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.50 कःकरत्करतिकृधिकृतेष्वनदितेः: in the Veda a visarga becomes स् before कः, करत्, करति, कृधि and कृत: विश्वतस्कः, विश्वतस्करत्, पयस्करति,
 * उरु णस्कृधि, सदस्कृतम्; not the visarga of अदिति (अदितिः करत्).
 */
object KahKaratKaratiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.50",
    text = "कःकरत्करतिकृधिकृतेष्वनदितेः",
    hindiExplanation = "वेद में कः, करत्, करति, कृधि, कृत परे अदिति से भिन्न शब्द के विसर्ग को सकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830050,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = kupuVisargaRules + setOf("8.3.49"),
), DerivationSutra {
    private val words = wordForms("कः", "करत्", "करति", "कृधि")
    private val krta = aStemForms("कृत")
    private val aditi = "अदित्".toVarnas()

    private fun target(state: DerivationState) = state.vedicVisarga { (left, right, _) ->
        (right.isWord(words) || right.isFormOf("कृत", krta)) && left.upadesha != "अदिति" && left.varnas.take(aditi.size) != aditi }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = context.vedicSatva(requireNotNull(target(context)), sutra)
}
