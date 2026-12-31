package dev.panini.ashtadhyayi.vartika.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.3.1: वैहीनरि. */
object VahinarasyedVacanamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.3.1:vahinarasya-it", text = "वहीनरस्येद्ववचनं कर्तव्यम्",
    hindiExplanation = "वहीनर के आदि अ को इ होता है, जिसकी वृद्धि ऐ है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, kramaValue = 730001, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra {
    override val source = SutraSource.Vartika("7.3.1", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.3.1.htm")

    private fun stem(state: DerivationState) = state.taddhitaJunction()?.takeIf { it.stem.surface == "वहीनर" && dev.panini.ashtadhyayi.adhyaya7.pada3.NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) }?.stem

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(stem(context)).id, 1, listOf(Svara.I), sutra), "$text: वि for व.")
}
