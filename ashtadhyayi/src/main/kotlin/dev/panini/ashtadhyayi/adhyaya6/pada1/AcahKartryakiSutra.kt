package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.195 अचः कर्तृयकि: a root taught with a final vowel is optionally accented on its first vowel before the यक् of an object spoken of as the agent: लूय॑ते or
 * लू॒यते॑ केदारः स्वयमेव, and जन्, सन्, खन् with their आ (जाय॑ते); but भि॒द्यते॑, and लू॒यते॑ केदारो देवदत्तेन (Kāśikā). The speaker states which is meant.
 */
object AcahKartryakiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.195",
    text = "अचः कर्तृयकि",
    hindiExplanation = "कर्तृवाची यक् परे रहते उपदेश में अजन्त धातु का आदि विकल्प से उदात्त होता है: लूयते केदारः स्वयमेव।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610195,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.KARTRYAK in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.195 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.195 is optional.", applied = false))
}
