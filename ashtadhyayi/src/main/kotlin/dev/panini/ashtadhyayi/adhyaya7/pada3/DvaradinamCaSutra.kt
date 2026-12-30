package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.4 द्वारादीनां च: दौवारिक, सौवर, शौवस्तिक. */
object DvaradinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.4", text = "द्वारादीनां च",
    hindiExplanation = "द्वारादि को भी वृद्धि नहीं होती, य्, व् से पूर्व ऐ, औ आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730004,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { (it.stem.inGana(244) || ShvaderInyiSutra.names(it.stem)) && !ShvaderInyiSutra.forbids(it.stem, it.affix) && !SvagatadinamCaSutra.forbids(it.stem) && NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && sutra !in state.appliedSutras &&
        it.stem.varnas.takeWhile { sound -> sound !is Svara }.any { sound -> sound == Vyanjana.YA || sound == Vyanjana.VA } }

    override fun matches(context: DerivationState) = sutra !in context.blockedSutras && target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(run {
            val vowel = at.stem.varnas.indexOfFirst { it is Svara }
            val glide = at.stem.varnas.take(vowel).indexOfLast { it == Vyanjana.YA || it == Vyanjana.VA }
            require(glide >= 0)
            context.replaceTermVarna(at.stem.id, glide, listOf(if (at.stem.varnas[glide] == Vyanjana.YA) Svara.AI else Svara.AU, at.stem.varnas[glide]), sutra)
        }, "7.3.4 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
