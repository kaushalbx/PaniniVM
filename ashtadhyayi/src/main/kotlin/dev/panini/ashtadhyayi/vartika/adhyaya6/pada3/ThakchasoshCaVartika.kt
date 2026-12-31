package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.3.35: भावत्क, भवदीय, of a lady addressed as भवती. */
object ThakchasoshCaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.3.35:thakchasoh", text = "ठक्छसोश्च पुंवद्भावो वक्तव्यः",
    hindiExplanation = "ठक् और छस् परे भवती को पुंवद्भाव होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, kramaValue = 630035, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148", "7.2.118", "7.3.50", "7.3.51"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.3.35", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.3.35.htm")

    private fun stem(state: DerivationState) = state.taddhitaJunction()?.takeIf { it.stem.surface == "भवती" && it.affix.upadesha in setOf("ठक्", "छस्") }?.stem

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "भवत्".toVarnas(), emptyMap(), sutra), "$text: भवती is as in the masculine.")
    }
}
