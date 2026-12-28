package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.12 प्रकारे गुणवचनस्य: "somewhat so", of a word for a quality: पटुपटुः, मृदुमृदुः. Vārttikas add order (मूलेमूले), so many and no more (माषंमाषम्), haste (अहिरहिः), the very first (पूर्वंपूर्वम्) and doing to one another (अन्योऽन्यम्). Whether the word is one for a quality is the speaker's to say (Kāśikā). */
object PrakareGunavacanasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.12",
    text = "प्रकारे गुणवचनस्य",
    hindiExplanation = "सादृश्य में गुणवाची शब्द को द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810012,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.sense in setOf(DvirvacanaSense.PRAKARA, DvirvacanaSense.ANUPURVYA, DvirvacanaSense.AVADHARANA, DvirvacanaSense.CAPALA, DvirvacanaSense.ATISHAYA, DvirvacanaSense.KRIYASAMABHIHARA, DvirvacanaSense.SAMPRADHARANA, DvirvacanaSense.KARMAVYATIHARA) } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra).let {
        // अन्योऽन्यम्: the first is in the nominative singular; इतरेतरम् is as in a compound.
        val step = requireNotNull(context.context.dvirvacana)
        if (step.sense != DvirvacanaSense.KARMAVYATIHARA) it else if (step.stem == "अन्य") it.withWord(PURVA, "अन्यः", sutra) else it.purvaAsStem(sutra)
    }, "8.1.12: ${context.terms.single().surface} is said twice.")
}
