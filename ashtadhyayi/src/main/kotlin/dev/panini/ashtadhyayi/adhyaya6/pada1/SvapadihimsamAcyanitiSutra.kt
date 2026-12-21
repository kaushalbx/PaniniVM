package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.188 स्वपादिहिंसामच्यनिटि: स्वप॑न्ति, स्व॒पन्ति॑; श्वस॑न्ति, श्व॒सन्ति॑; हिंस॑न्ति, हिं॒सन्ति॑ (Kāśikā).
 */
object SvapadihimsamAcyanitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.188",
    text = "स्वपादिहिंसामच्यनिटि",
    hindiExplanation = "स्वप् आदि और हिंस् का आदि, इट्-रहित अजादि ङित् लसार्वधातुक परे, विकल्प से उदात्त होता है: स्वपन्ति।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610188,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SVAPADI_AJADI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.188 accents the word with ${step.name}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.188 is optional.", applied = false))
}
