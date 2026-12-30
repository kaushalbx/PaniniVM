package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.5 समुच्चये सामान्यवचनस्य: with the लोट् of 3.4.3 the finite verb is a common one: ओदनं भुङ्क्ष्व सक्तून् पिब धानाः खादेत्येवायमभ्यवहरति. */
object SamuccayeSamanyavacanasyaSutra : LakaraChoiceSutra("3.4.5", "समुच्चये सामान्यवचनस्य", "३.४.३ के लोट् के साथ सामान्यवाचक धातु का अनुप्रयोग होता है।",
    dev.panini.sutra.SutraType.NITYA, false, SutraRole.Niyama, SutraAction.NIYAMA) {
    val follows = Anuprayoga.COMMON_VERB

    override fun matches(context: LakaraAsk) = context.means(LakaraArtha.SAMUCCAYA)

    override fun apply(context: LakaraAsk) = LakaraGift(emptySet(), anuprayoga = follows)
}
