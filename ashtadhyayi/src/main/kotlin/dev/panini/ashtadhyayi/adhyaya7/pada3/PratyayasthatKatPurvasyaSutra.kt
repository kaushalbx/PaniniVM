package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.44 प्रत्ययस्थात् कात्पूर्वस्यात इदाप्यसुपः: the अ before the क of an affix becomes इ when आप् follows: शायिका, प्रवाहिका, कारिका.
 */
object PratyayasthatKatPurvasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.44",
    text = "प्रत्ययस्थात् कात्पूर्वस्यात इदाप्यसुपः",
    hindiExplanation = "प्रत्यय के क से पूर्व अ को आप् परे इ होता है: शायिका, प्रवाहिका।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730044,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val aka = setOf("ण्वुल्", "ण्वुच्", "वुञ्", "वुन्")

    /** The क of the noun affixes: सर्विका, मामिका. */
    private val ka = setOf("अकच्", "कन्", "कप्", "क")

    internal fun stem(context: DerivationState): DerivationTerm? {
        val stem = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { it.sourceSuffixUpadeshas.any { affix -> affix in aka || affix in ka } && !NaYasayohSutra.forbids(it) } ?: return null
        return stem.takeIf { it.varnas.takeLast(3) == "अक".toVarnas() && context.terms.getOrNull(context.terms.indexOf(stem) + 1)?.upadesha == "टाप्" }
    }

    override fun matches(context: DerivationState) = sutra !in context.blockedSutras && stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.size - 3, listOf(Svara.I), sutra), "7.3.44 puts इ for the अ before the क of the affix.")
    }
}
