package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.189 अभ्यस्तानामादिः: before a vowel-initial लसार्वधातुक without इट् a doubled stem is accented on its first vowel: दद॑ति, दध॑तु, जाग्र॑ति (Kāśikā).
 */
object AbhyastanamAdihSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.189",
    text = "अभ्यस्तानामादिः",
    hindiExplanation = "अजादि अनिट् लसार्वधातुक परे रहते अभ्यस्त का आदि उदात्त होता है: ददति, जाग्रति।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610189,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.ABHYASTA_AJADI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.189 accents the word with ${step.name}.")
    }
}
