package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.55 ऋचः शे: पाद, of a verse, is पद् before शस्: पच्छो गायत्रीं शंसति; but पादशः of coins. */
object RcahSheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.55", text = "ऋचः शे",
    hindiExplanation = "ऋचा से सम्बद्ध पाद शब्द को शस् परे पद् आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630055,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun stem(context: DerivationState) = context.terms.takeIf { it.size == 2 && it[1].upadesha == "शस्" && it[1].kind == TermKind.PRATYAYA }?.first()
        ?.takeIf { it.surface == "पाद" && context.says(DerivationalEnvironment.RC) }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceTermVarnaRange(requireNotNull(stem(context)).id, 0, 4, "पद्".toVarnas(), emptyMap(), sutra), "6.3.55 puts पद् for पाद.")
}
