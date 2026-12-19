package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.4.66 उदात्तादनुदात्तस्य स्वरितः: an anudātta after an udātta becomes svarita: पच॑ति; not before an udātta or svarita
 * (8.4.67 नोदात्तस्वरितोदयम्). It acts only on words whose accents the speaker gave (a joined pair, [SvaraJunction]).
 */
object UdattadAnudattasyaSvaritahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.66",
    text = "उदात्तादनुदात्तस्य स्वरितः",
    hindiExplanation = "उदात्त से परे अनुदात्त को स्वरित होता है, जैसे पचति।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840066,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun sites(context: DerivationState): List<Int> {
        if (sutra in context.appliedSutras || !context.context.has(DerivationalEnvironment.STATED_SVARA)) return emptyList()
        val accents = context.svaraAssignments.associate { it.vowelIndex to it.accent }
        return accents.keys.filter { i -> accents[i] == AccentType.ANUDATTA && accents[i - 1] == AccentType.UDATTA &&
            accents[i + 1] !in setOf(AccentType.UDATTA, AccentType.SVARITA) }
    }
    override fun matches(context: DerivationState) = sites(context).isNotEmpty()
    override fun apply(context: DerivationState) = DerivationChange(
        sites(context).fold(context) { state, i -> state.reassignSvara(i, AccentType.SVARITA, sutra) },
        "8.4.66 makes the anudātta after an udātta svarita.")
}
