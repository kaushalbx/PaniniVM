package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.80 आच्छीनद्योर्नुम्: before शी and a नदी the शतृ after an aṅga in अ or आ takes नुम् by option: तुदन्ती, तुदती; यान्ती, याती; करिष्यन्ती, करिष्यती. Not कुर्वती, सुन्वती, अदती.
 * The aṅga is known from the class sign the stem was made with (श, स्य), or from its root of the second class in आ; never from the spelling.
 */
object AcchinadyorNumSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.80",
    text = "आच्छीनद्योर्नुम्",
    hindiExplanation = "अवर्णान्त अङ्ग के बाद शतृ को शी और नदी परे विकल्प से नुम् होता है: तुदन्ती, तुदती।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 1,
    optional = true,
    kramaValue = 710080,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    /** The शतृ stem that stands before शी (7.1.19) or ङीप्, a नदी by 1.4.3. */
    internal fun participle(state: DerivationState): DerivationTerm? = state.terms.getOrNull(state.terms.size - 2)?.takeIf {
        "शतृँ" in it.sourceSuffixUpadeshas && state.terms.last().upadesha in setOf("शी", "ङीप्") && !NabhyastacChatuhSutra.forbids(it) &&
            state.substitutions.none { change -> change.sutra == "7.1.80" || change.sutra == "7.1.81" } }

    internal fun withNum(state: DerivationState, stem: DerivationTerm, by: String): DerivationState =
        state.insertTermVarnas(stem.id, stem.varnas.indexOfLast { it is Svara } + 1, listOf(Vyanjana.NA), by).copy(stage = DerivationStage.ANGAKARYA)

    private fun stem(state: DerivationState) = participle(state)?.takeIf { stem -> sutra !in state.appliedSutras && !ShapshyanorNityamSutra.governs(stem) &&
        ("श" in stem.sourceSuffixUpadeshas || "स्य" in stem.sourceSuffixUpadeshas || stem.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }?.let {
            it.gana == dev.panini.core.DhatuGana.ADADI && it.derivationalSurface.toVarnas().last() == Svara.AA } == true) }

    override fun matches(context: DerivationState) = stem(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(
        DerivationChange(withNum(state, requireNotNull(stem(state)), sutra), "7.1.80 adds नुम् to शतृ before शी or a नदी."),
        DerivationChange(state, "7.1.80 declined.", applied = false))
}
