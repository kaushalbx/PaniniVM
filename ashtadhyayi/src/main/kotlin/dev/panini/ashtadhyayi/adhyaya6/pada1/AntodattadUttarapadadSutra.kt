package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.169 अन्तोदात्तादुत्तरपदादन्यतरस्यामनित्यसमासे: after a compound whose last member has one vowel, the accented one, the endings from the third case on
 * are optionally udātta: प॒र॒म॒वा॒चा or प॒र॒म॒वाचा॑. Not after a compound formed by a नित्य rule (अ॒ग्नि॒चिता॑, 2.2.19), nor after गो, श्वन् and the rest of 6.1.182:
 * सु॒गुना॑ (Kāśikā).
 */
object AntodattadUttarapadadSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.169",
    text = "अन्तोदात्तादुत्तरपदादन्यतरस्यामनित्यसमासे",
    hindiExplanation = "अनित्य समास में एकाच् अन्तोदात्त उत्तरपद से परे तृतीयादि विभक्ति विकल्प से उदात्त होती है: परमवाचा।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610169,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.ANITYASAMASA_EKAC in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.169 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.169 is optional.", applied = false))
}
