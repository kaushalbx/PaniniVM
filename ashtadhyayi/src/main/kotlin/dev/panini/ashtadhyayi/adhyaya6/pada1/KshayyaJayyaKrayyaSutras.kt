package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** The dhātu's guṇa ए made before यत् itself (7.3.84), with यत् directly after: the tannimitta of 6.1.80. */
private fun guneBeforeYat(state: DerivationState, roots: Set<String>, meaning: DerivationalMeaning): DerivationTerm? {
    if (state.effectiveContext.requestedMeaning != meaning) return null
    val index = state.terms.indexOfFirst { it.kind == TermKind.DHATU }
    val dhatu = state.terms.getOrNull(index) ?: return null
    val affix = state.terms.getOrNull(index + 1) ?: return null
    if (dhatu.upadesha !in roots || dhatu.varnas.lastOrNull() != Svara.E) return null
    if (affix.upadesha != "यत्" || affix.varnas.firstOrNull() != Vyanjana.YA) return null
    val caused = state.substitutions.any { it.targetId == dhatu.id && it.sourceVarnaIndex == dhatu.varnas.lastIndex && it.sutra == "7.3.84" }
    return dhatu.takeIf { caused }
}

private fun DerivationState.ayAdesha(dhatu: DerivationTerm, sutra: String) =
    replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(Svara.A, Vyanjana.YA), sutra)

/**
 * 6.1.81 क्षय्यजय्यौ शक्यार्थे (अयादेश from 6.1.78 एचोऽयवायावः, यि प्रत्यये from 6.1.79): क्षि and जि before यत्
 * meaning "able to be" take अय्. Kāśikā: क्षेतुं शक्यं क्षय्यम्, जेतुं शक्यं जय्यम्; otherwise क्षेयं पापम्, जेयो वृषलः.
 */
object KshayyaJayyauShakyartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.81", text = "क्षय्यजय्यौ शक्यार्थे",
    hindiExplanation = "शक्य अर्थ में क्षि और जि धातु के एकार को यत् परे होने पर अय् आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610081,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = guneBeforeYat(state, setOf("क्षि", "जि"), DerivationalMeaning.SHAKYA)
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(target(context))
        return DerivationChange(context.ayAdesha(dhatu, sutra), "6.1.81: अय् for the ए of ${dhatu.upadesha} before यत् in the śakya sense.")
    }
}

/**
 * 6.1.82 क्रय्यस्तदर्थे: क्री before यत् takes अय् when the thing is for that, set out for purchase. Kāśikā:
 * क्रय्यो गौः, क्रय्यः कम्बलः; otherwise क्रेयं नो धान्यं न चास्ति प्रसारितम्.
 */
object KrayyastadartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.82", text = "क्रय्यस्तदर्थे",
    hindiExplanation = "क्रय के लिए प्रसारित अर्थ में क्री धातु के एकार को यत् परे होने पर अय् आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610082,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = guneBeforeYat(state, setOf("क्री"), DerivationalMeaning.KRAYARTHA)
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(target(context))
        return DerivationChange(context.ayAdesha(dhatu, sutra), "6.1.82: अय् for the ए of क्री before यत्, set out for purchase.")
    }
}
