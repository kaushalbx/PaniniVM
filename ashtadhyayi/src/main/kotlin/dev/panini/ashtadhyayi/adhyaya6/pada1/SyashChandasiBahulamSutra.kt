package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.133 स्यश्छन्दसि बहुलम्: in the Veda the सु of स्यः (त्यद्) often goes before a consonant: उत स्य वाजी, एष स्य ते पवते; and it may stay:
 * यत्र स्यो निपतेत्. The word is known by its own derivation, as सः and एषः are for 6.1.132.
 */
object SyashChandasiBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.133",
    text = "स्यश्छन्दसि बहुलम्",
    hindiExplanation = "वेद में हल् परे होने पर स्यः के सु का बहुल करके लोप होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610133,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val sya = listOf(Vyanjana.SA, Vyanjana.YA, Svara.A, Vyanjana.RA)

    private fun target(state: DerivationState) = if (!state.context.has(DerivationalEnvironment.CHANDAS)) null
        else state.terms.zipWithNext().firstOrNull { (word, next) ->
            next.varnas.firstOrNull() is Vyanjana && word.upadesha == "त्यद्" && word.varnas == sya && word.hasRutvaAt(3) }?.first

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(
        DerivationChange(state.deleteTermVarnas(requireNotNull(target(state)).id, 3, 1, sutra),
            "6.1.133 drops the सु of स्यः before a consonant in the Veda."),
        DerivationChange(state, "6.1.133 declined (बहुलम्).", applied = false))
}
