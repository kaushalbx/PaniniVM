package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.33 क्यचि च: ई for the last अ of the stem before क्यच्: पुत्रीयति.
 */
object KyaciCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.33",
    text = "क्यचि च",
    hindiExplanation = "क्यच् परे अवर्णान्त अङ्ग को ई होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740033,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun stem(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) ->
        affix.upadesha == "क्यच्" && affix.varnas.firstOrNull() == Vyanjana.YA && stem.varnas.lastOrNull() in setOf(Svara.A, Svara.AA) &&
            (!context.context.has(DerivationalEnvironment.CHANDAS) || !NaChandasyaputrasyaSutra.governs(context, stem))
    }?.first

    // The nipātas of 7.4.34 and 7.4.36–7.4.38 keep their आ.
    override fun matches(context: DerivationState) = context.appliedSutras.none { it in setOf("7.4.34", "7.4.36", "7.4.37", "7.4.38") } && stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.II), sutra), "7.4.33 puts ई for the last अ of ${stem.surface}.")
    }}
