package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.4.46 कषादिषु यथाविध्यनुप्रयोगः: with the णमुल् of 3.4.34–3.4.45 the finite verb beside it is of the same root: निमूलकाषं कषति, जीवनाशं नश्यति, उदपेषं पिनष्टि.
 */
object KashadishuSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.46", text = "कषादिषु यथाविध्यनुप्रयोगः",
    hindiExplanation = "कष् आदि (३.४.३४–४५) के णमुल् के साथ उसी धातु का अनुप्रयोग होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 4, optional = false, kramaValue = 340046,
    role = SutraRole.Niyama, action = SutraAction.NIYAMA, scope = SutraScope.VAKYA,
), DerivationSutra {
    /** The root of the finite verb, when [sutra] gave the णमुल् of [root]. */
    fun followedBy(sutra: String, root: String): String? = root.takeIf { sutra.startsWith("3.4.") && sutra.substringAfterLast('.').toInt() in 34..45 }

    /** It is about the verb of the sentence, which the kṛt word is told with. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "3.4.46 has the same root follow.")
}
