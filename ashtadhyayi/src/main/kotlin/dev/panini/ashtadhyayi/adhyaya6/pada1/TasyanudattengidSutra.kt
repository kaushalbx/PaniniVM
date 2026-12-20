package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.186 तास्यनुदात्तेन्ङिददुपदेशाल्लसार्वधातुकमनुदात्तमह्न्विङोः: a लसार्वधातुक is anudātta after तास्, after a root with an anudātta it-vowel or
 * ङ् for an it, and after what is taught ending in अ: क॒र्तारौ॑, आस्ते॑, पच॑तः, तु॒दतः॑; not after ह्नुङ् and इङ्: ह्नु॒ते (Kāśikā). The roots taught only
 * ātmanepada are those with such an it.
 */
object TasyanudattengidSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.186",
    text = "तास्यनुदात्तेन्ङिददुपदेशाल्लसार्वधातुकमनुदात्तमह्न्विङोः",
    hindiExplanation = "तासि, अनुदात्तेत्, ङित् तथा अकारान्तोपदेश से परे लसार्वधातुक अनुदात्त होता है: पचतः, कर्तारौ, आस्ते।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610186,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.LASARVADHATUKA_ANUDATTA in context.context.svaraStep?.marks.orEmpty()

    // The accent already placed stays where it is.
    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.186 leaves ${context.context.svaraStep?.name} anudātta.")
}
