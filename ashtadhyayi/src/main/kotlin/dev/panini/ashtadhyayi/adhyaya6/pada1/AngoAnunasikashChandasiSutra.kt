package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.126 आङोऽनुनासिकश्छन्दसि: in the Veda आङ् becomes nasal before a vowel and stays apart: अभ्र आँ अपः. The Kāśikā reports teachers who
 * add बहुलम्, for इन्द्रो बाहुभ्यामातरत् (आ अतरत्), so the ordinary join is the other option. आङ् is known by its upadeśa.
 */
object AngoAnunasikashChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.126",
    text = "आङोऽनुनासिकश्छन्दसि",
    hindiExplanation = "वेद में अच् परे होने पर आङ् को अनुनासिक आदेश होता है और वह प्रकृति से रहता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610126,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = vowelSandhis + setOf("6.1.89", "6.1.90", "6.1.91", "6.1.94", "6.1.95"),
), DerivationSutra {
    private fun target(state: DerivationState) = if (!state.context.has(DerivationalEnvironment.CHANDAS)) null
        else state.terms.zipWithNext().firstOrNull { (left, right) ->
            left.upadesha == "आङ्" && left.varnas == listOf(Svara.AA) && right.varnas.firstOrNull() is Svara &&
                !state.isBlockedAtBoundary(sutra, left.id, right.id) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val pair = requireNotNull(target(state))
        val nasal = state.replaceTermVarna(pair.first.id, 0, listOf(Svara.AA), sutra, nasalizedReplacement = true)
        return listOf(
            DerivationChange(nasal.keepBoundary(pair, vowelSandhis + upasargaSandhis + sutra, sutra),
                "6.1.126 nasalises आङ् before a vowel in the Veda, and it stays apart."),
            DerivationChange(state, "6.1.126 declined (बहुलम्).", applied = false))
    }

    /** 6.1.89–6.1.94 join an upasarga to its verb in their own way. */
    private val upasargaSandhis = setOf("6.1.89", "6.1.90", "6.1.91", "6.1.94", "6.1.95")
}
