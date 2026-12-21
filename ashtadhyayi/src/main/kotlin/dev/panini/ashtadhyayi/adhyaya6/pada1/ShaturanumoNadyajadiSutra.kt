package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.173 शतुरनुमो नद्यजादी: तु॒द॒ता, लु॒न॒ता, तु॒द॒ती; but तु॒दन्ती॑ with नुम्, तु॒दद्भिः॑ before a consonant, and दध॑तः, whose stem is accented at the start (Kāśikā).
 * The vārttika adds बृहत् and महत्: बृ॒ह॒ता, म॒ह॒ता.
 */
object ShaturanumoNadyajadiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.173",
    text = "शतुरनुमो नद्यजादी",
    hindiExplanation = "जिस अन्तोदात्त शतृ-शब्द में नुम् नहीं, उसके बाद नदी और अजादि असर्वनामस्थान विभक्ति उदात्त होती है: तुदता।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610173,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SHATR_AJADI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.173 accents the word with ${step.name}.")
    }
}
