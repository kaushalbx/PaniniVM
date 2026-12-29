package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.70 अम्नरूधरवरित्युभयथा छन्दसि: in the Veda the final स् of अम्नस्, ऊधस् and अवस् becomes र् as well as रुँ (8.2.66): अम्न एव / अम्नरेव, ऊध एव / ऊधरेव.
 * By a vārttika प्रचेतस् has the same option before राजन्, in speech too: प्रचेता राजन् / प्रचेतो राजन्. The other vārttika (अहर्पतिः) is read by 8.3.15.
 */
object AmnarudharavarityUbhayathaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.70",
    text = "अम्नरूधरवरित्युभयथा छन्दसि",
    hindiExplanation = "छन्द में अम्नस्, ऊधस् और अवस् के पदान्त स् को रुँ या र् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820070,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
    blocks = setOf("8.2.66"),
), DerivationSutra {
    override val hasAlternatives = true
    override val appliesByDefault = false

    private fun target(context: DerivationState): DerivationTerm? = SasajusoRuhSutra.target(context)?.takeIf { it.varnas in words && context.context.has(DerivationalEnvironment.CHANDAS) || it.varnas == pracetas && beforeRajan(context, it) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val word = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.replaceTermVarna(word.id, word.varnas.lastIndex, listOf(Vyanjana.RA), sutra), "8.2.70: the final स् of ${word.surface} becomes र् (the other option)."),
            DerivationChange(state, "8.2.70 declined: 8.2.66 gives रुँ.", applied = false),
        )
    }

    private fun beforeRajan(context: DerivationState, word: DerivationTerm) =
        context.terms.getOrNull(context.terms.indexOf(word) + 1)?.varnas?.take(5) == "राजन्".toVarnas()

    private val words = listOf("अम्नस्", "ऊधस्", "अवस्").map { it.toVarnas() }
    private val pracetas = "प्रचेतस्".toVarnas()
}
