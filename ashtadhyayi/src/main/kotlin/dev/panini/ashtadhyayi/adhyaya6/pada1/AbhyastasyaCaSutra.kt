package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.33 अभ्यस्तस्य च: ह्वे that is to be doubled takes samprasāraṇa before it is doubled: जुहाव, जोहूयते, जुहूषति (Kāśikā).
 */
object AbhyastasyaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.33",
    text = "अभ्यस्तस्य च",
    hindiExplanation = "जिस ह्वे का द्वित्व होना है उसे द्वित्व से पहले ही सम्प्रसारण होता है: जुहाव, जोहूयते, जुहूषति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610033,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("01.1163")
        ?.takeIf { sutra !in context.appliedSutras && (context.meansLit || context.meansSan || context.meansYang) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceRootWithForm(requireNotNull(root(context)), "हु", ItStatus.ANIT, sutra), "6.1.33 gives ह्वे samprasāraṇa (with 6.1.108) before it is doubled.")
}
