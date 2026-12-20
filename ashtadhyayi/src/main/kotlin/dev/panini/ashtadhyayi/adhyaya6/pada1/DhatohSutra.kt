package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.162 धातोः: a dhātu is accented on its last vowel, and so is one that ends in a sanādi affix (3.1.32): पच॑ति, ऊ॒र्णोति॑, गो॒पा॒यति॑ (Kāśikā).
 */
object DhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.162",
    text = "धातोः",
    hindiExplanation = "धातु का अन्त उदात्त होता है: पचति, ऊर्णोति, गोपायति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610162,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.DHATU in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.162 accents the word with ${step.name}.")
    }
}
