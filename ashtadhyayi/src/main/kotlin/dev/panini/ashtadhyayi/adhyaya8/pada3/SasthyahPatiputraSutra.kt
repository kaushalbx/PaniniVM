package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Vibhakti
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.53 षष्ठ्याः पतिपुत्रपृष्ठपारपदपयस्पोषेषु: in the Veda the visarga of a genitive becomes स् before these words: वाचस्पतिम्, दिवस्पुत्राय,
 * दिवस्पृष्ठे, तमसस्पारम्, इडस्पदे, दिवस्पयः, रायस्पोषम्; not of another case (मनुः पुत्रेभ्यः). इडायाः has the option of 8.3.54.
 */
object SasthyahPatiputraSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.53",
    text = "षष्ठ्याः पतिपुत्रपृष्ठपारपदपयस्पोषेषु",
    hindiExplanation = "वेद में पति, पुत्र, पृष्ठ, पार, पद, पयस्, पोष परे षष्ठी के विसर्ग को सकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830053,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = kupuVisargaRules + setOf("8.3.49"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.vedicVisarga { (left, right, _) ->
        left.standsIn(Vibhakti.SASTHI) && right.isPatyadi() && !left.isWord(idayah) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = context.vedicSatva(requireNotNull(target(context)), sutra)
}
