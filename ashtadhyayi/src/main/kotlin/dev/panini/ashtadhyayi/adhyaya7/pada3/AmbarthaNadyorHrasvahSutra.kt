package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.107 अम्बार्थनद्योर्ह्रस्वः: before the सम्बुद्धि a word for mother and an aṅga called नदी (1.4.3) are shortened: हे अम्ब, हे अक्क, हे अल्ल; हे कुमारि, हे वधु,
 * हे स्त्रि. The vārttika डलकवतीनां प्रतिषेधः leaves out अम्बाडा, अम्बाला and अम्बिका. श्री is no नदी (1.4.4): हे श्रीः.
 */
object AmbarthaNadyorHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.107",
    text = "अम्बार्थनद्योर्ह्रस्वः",
    hindiExplanation = "सम्बुद्धि परे होने पर अम्बा-अर्थक शब्दों और नदी-संज्ञक अङ्ग को ह्रस्व होता है: हे अम्ब, हे नदि, हे वधु।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730107,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    // The सु goes by 6.1.69, after the short vowel, and not by 6.1.68; अम्बा has no ए of 7.3.106.
    blocks = setOf("6.1.68", "7.3.106"),
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    /** The words for mother without ड, ल or क of an affix. */
    private val mothers = setOf("अम्बा", "अक्का", "अल्ला")

    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        val stem = context.terms.getOrNull(context.terms.lastIndex - 1) ?: return false
        val address = context.samjnas.any { it.targetId == context.terms.last().id && it.samjna == Samjna.SAMBUDDHI }
        return address && when (stem.varnas.lastOrNull()) {
            Svara.II, Svara.UU -> context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.NADI }
            Svara.AA -> stem.upadesha in mothers
            else -> false
        }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.lastIndex - 1]
        val short = when (stem.varnas.last()) { Svara.II -> Svara.I; Svara.UU -> Svara.U; else -> Svara.A }
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(short), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.3.107 shortens the last vowel of ${stem.surface} before the सम्बुद्धि.")
    }
}
