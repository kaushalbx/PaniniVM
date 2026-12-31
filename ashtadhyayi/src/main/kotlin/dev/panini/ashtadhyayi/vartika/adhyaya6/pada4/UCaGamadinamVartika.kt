package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.ashtadhyayi.adhyaya6.pada4.rootBeforeKvi
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/** Vārttika on 6.4.40: अग्रेगू, अग्रेभ्रू. */
object UCaGamadinamVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.40:u-ca-gamadinam", text = "ऊ च गमादीनाम्",
    hindiExplanation = "क्वि परे गम् और भ्रम् के अनुनासिक का लोप होता है और अ को ऊ होता है: अग्रेगू, अग्रेभ्रू।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, kramaValue = 640040, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("6.4.40"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.40", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.4.40.htm")

    private fun root(state: DerivationState) = if (sutra in state.appliedSutras || !state.says(DerivationalEnvironment.KVIP_AGRE_UPAPADA)) null
        else state.rootBeforeKvi()?.takeIf { it.varnas in setOf("गम्".toVarnas(), "भ्रम्".toVarnas()) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = requireNotNull(root(context)).let { root ->
        DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.size - 2, 2, listOf(Svara.UU), emptyMap(), sutra), "$text: ऊ stands for the अम् of ${root.surface}.") }
}
