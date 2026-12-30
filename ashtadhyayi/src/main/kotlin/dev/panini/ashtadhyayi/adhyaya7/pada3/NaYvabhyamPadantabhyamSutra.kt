package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.ItMarker
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.3 न य्वाभ्यां पदान्ताभ्यां पूर्वौ तु ताभ्यामैच्: after a य् or व् that ends a pada the first vowel takes no vṛddhi, and ऐ or औ comes before it: वैयाकरण, नैयायिक, सौवश्व. That a pada ends there (वि + आकरण) is stated by the speaker. */
object NaYvabhyamPadantabhyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.3", text = "न य्वाभ्यां पदान्ताभ्यां पूर्वौ तु ताभ्यामैच्",
    hindiExplanation = "पदान्त य्, व् के बाद आदि अच् को वृद्धि नहीं होती, उनसे पूर्व ऐ, औ आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730003,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra {
    internal fun vrddhiAffix(affix: DerivationTerm) =
        listOf(ItMarker.NYIT, ItMarker.NIT, ItMarker.KIT).any(affix::hasEffectiveMarker)

    /** Words whose यण् ends the upasarga वि or नि: वैयाकरण, नैयायिक, वैयासकि. */
    private val known = setOf("व्याकरण", "न्याय", "व्यास", "व्यासक", "व्यसन", "व्युष्ट")

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { !NaKarmavyatihareSutra.forbids(state) && !SvagatadinamCaSutra.forbids(it.stem) && (state.says(DerivationalEnvironment.PADANTA_YAN) || it.stem.surface in known) && vrddhiAffix(it.affix) && sutra !in state.appliedSutras &&
        it.stem.varnas.takeWhile { sound -> sound !is Svara }.any { sound -> sound == Vyanjana.YA || sound == Vyanjana.VA } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(run {
            val vowel = at.stem.varnas.indexOfFirst { it is Svara }
            val glide = at.stem.varnas.take(vowel).indexOfLast { it == Vyanjana.YA || it == Vyanjana.VA }
            require(glide >= 0)
            context.replaceTermVarna(at.stem.id, glide, listOf(if (at.stem.varnas[glide] == Vyanjana.YA) Svara.AI else Svara.AU, at.stem.varnas[glide]), sutra)
        }, "7.3.3 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
