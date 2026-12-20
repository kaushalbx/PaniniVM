package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.50 तादौ च निति कृत्यतौ: so does it before a nit kṛt affix that begins with त्: प्रक॑र्तुम्, प्रकृ॑तिः (Kāśikā).
 */
object TadauCaNitiKrtyatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.50",
    text = "तादौ च निति कृत्यतौ",
    hindiExplanation = "तकारादि नित् कृत् परे रहते गति अपना स्वर रखता है: प्रकर्तुम्, प्रकृतिः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620050,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.GATI_TADI_NIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.50 accents the word with ${step.name}.")
    }
}
