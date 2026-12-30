package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.4 यथाविध्यनुप्रयोगः पूर्वस्मिन्: with the लोट् of 3.4.2 the finite verb is of the same root: लुनीहि लुनीहीत्येवायं लुनाति, not छिनत्ति. */
object YathavidhyanuprayogahSutra : LakaraChoiceSutra("3.4.4", "यथाविध्यनुप्रयोगः पूर्वस्मिन्", "३.४.२ के लोट् के साथ उसी धातु का अनुप्रयोग होता है।",
    dev.panini.sutra.SutraType.NITYA, false, SutraRole.Niyama, SutraAction.NIYAMA) {
    val follows = Anuprayoga.SAME_ROOT

    override fun matches(context: LakaraAsk) = context.means(LakaraArtha.SAMABHIHARA)

    override fun apply(context: LakaraAsk) = LakaraGift(emptySet(), anuprayoga = follows)
}
