package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.4.45: apādāne cāhīyaruhoḥ.
 * तसि after a word in the ablative of apādāna: ग्रामतः, चोरतः, अध्ययनतः, भूमितः; not for what one falls behind (हीयते) or climbs down from (रुह्), which the
 * speaker says by not asking for it. किम्, the pronouns and बहु have तसिल् (5.3.2, 5.3.7).
 */
object ApadaneCahiyaruhohSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.45",
    text = "अपादाने चाहीयरुहोः",
    hindiExplanation = "अपादान में विहित पञ्चमी के बाद तसि प्रत्यय होता है, यदि वह अपादान हा (हीयते) और रुह् धातु का न हो: ग्रामतः, चोरतः, अध्ययनतः।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540045,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = takes(context)

    internal fun takes(context: DerivationState): Boolean {
        if (context.context.requestedMeaning != DerivationalMeaning.APADANA) return false
        val stem = context.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA } ?: return false
        return stem.upadesha !in setOf("किम्", "बहु") && !dev.panini.ganapatha.SarvadiGana.contains(stem.upadesha ?: stem.surface)
    }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(context.addTerm(DerivationTerm(
        "tasi", "तसिँ", TermKind.PRATYAYA, upadesha = "तसिँ", createdBySutra = number, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
        sourceTaddhitaAffix = TaddhitaAffix.TASI)), "5.4.45 prescribes तसि after the ablative of apādāna.")
}
