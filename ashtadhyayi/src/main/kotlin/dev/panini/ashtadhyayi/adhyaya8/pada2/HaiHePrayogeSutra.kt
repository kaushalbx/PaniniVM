package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.85 हैहेप्रयोगे हैहयोः: in calling from afar (anuvṛtti of 8.2.84), when है or हे is used, that है/हे is
 * pluta instead of the sentence's ṭi. Kāśikā: है३ देवदत्त, देवदत्त है३. Being a call from afar, 8.2.107 does not split it.
 */
object HaiHePrayogeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.85", text = "हैहेप्रयोगे हैहयोः",
    hindiExplanation = "दूर से बुलाने में है/हे का प्रयोग होने पर उन्हीं है/हे को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820085,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    override fun matches(context: DerivationState) = haiHeTerm(context) != null
    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(haiHeTerm(context)), "as the है/हे of a call", sutra)
}
