package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.11 कर्मधारयवदुत्तरेषु: in what follows the pair is treated as a karmadhāraya: the first loses its ending, is as in the masculine, and the whole is accented at the end: प॒टु॒प॒टुः, प॒टु॒प॒ट्वी, कालककालिका. The words of the vārttikas on 8.1.12 keep both endings (Kāśikā). */
object KarmadharayavadUttareshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.11",
    text = "कर्मधारयवदुत्तरेषु",
    hindiExplanation = "इसके बाद के द्वित्व में कर्मधारय के समान कार्य होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810011,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.isKarmadharayavat() && context.terms.any { it.id == PARA } && sutra !in context.appliedSutras

    override fun apply(context: DerivationState) = DerivationChange(context.purvaAsStem(sutra), "8.1.11: the first stands as its stem and the last vowel is udātta, as in a karmadhāraya.")
}
