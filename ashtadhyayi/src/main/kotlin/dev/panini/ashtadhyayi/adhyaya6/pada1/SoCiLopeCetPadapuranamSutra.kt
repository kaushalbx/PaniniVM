package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.134 सोऽचि लोपे चेत् पादपूरणम्: the सु of सः goes before a vowel too, if the quarter of the verse is filled out by that:
 * सेदु राजा, and in the śloka सैष दाशरथी रामः (the Kāśikā reports teachers who take the śloka in). The metre is stated by the
 * speaker. It comes before the vowel sandhi, which then joins the two words.
 */
object SoCiLopeCetPadapuranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.134",
    text = "सोऽचि लोपे चेत् पादपूरणम्",
    hindiExplanation = "अच् परे होने पर भी 'सः' के सु का लोप होता है, यदि लोप से ही पाद पूरा होता हो।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610134,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = if (DerivationalEnvironment.PADAPURANA !in state.context.environments) null
        else state.terms.zipWithNext().firstOrNull { (word, next) ->
            next.varnas.firstOrNull() is Svara && word.upadesha == "तद्" && EtattadohSulopoKoAnanjparoHaliSutra.isSaOrEsha(word) }?.first

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val word = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(word.id, word.varnas.lastIndex, 1, sutra),
            "6.1.134 drops the सु of सः before a vowel, to fill out the quarter.")
    }
}
