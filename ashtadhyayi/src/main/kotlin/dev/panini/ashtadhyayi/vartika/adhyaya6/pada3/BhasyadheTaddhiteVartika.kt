package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.3.35: हास्तिक, a herd of cow elephants. */
object BhasyadheTaddhiteVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.3.35:bhasyadhe-taddhite", text = "भस्याढे तद्धिते पुंवद्भावो वक्तव्यः",
    hindiExplanation = "ढ से भिन्न तद्धित परे भसंज्ञक स्त्री-शब्द को पुंवद्भाव होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, kramaValue = 630035, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148", "7.2.118", "7.3.50", "7.3.51"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.3.35", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.3.35.htm")

    private fun stem(state: DerivationState) = state.taddhitaJunction()?.takeIf { it.stem.surface == "हस्तिनी" && it.affix.upadesha in setOf("ठक्") }?.stem

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "हस्तिन्".toVarnas(), emptyMap(), sutra), "$text: हस्तिनी is as in the masculine.")
    }
}
