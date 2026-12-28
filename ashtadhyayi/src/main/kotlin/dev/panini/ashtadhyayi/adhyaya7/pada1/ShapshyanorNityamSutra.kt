package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.81 शप्श्यनोर्नित्यम्: after शप् and श्यन् the नुम् of 7.1.80 is not optional: पचन्ती, दीव्यन्ती, चोरयन्ती.
 */
object ShapshyanorNityamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.81",
    text = "शप्श्यनोर्नित्यम्",
    hindiExplanation = "शप् और श्यन् के बाद शतृ को शी और नदी परे नित्य नुम् होता है: पचन्ती, दीव्यन्ती।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710081,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    internal fun governs(stem: DerivationTerm) = stem.sourceSuffixUpadeshas.any { it == "शप्" || it == "श्यन्" }

    private fun stem(state: DerivationState) = AcchinadyorNumSutra.participle(state)?.takeIf(::governs)

    override fun matches(context: DerivationState) = stem(context) != null
    override fun apply(context: DerivationState) =
        DerivationChange(AcchinadyorNumSutra.withNum(context, requireNotNull(stem(context)), sutra), "7.1.81 adds नुम् to शतृ after शप् or श्यन्.")
}
