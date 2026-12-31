package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.35 न च्छन्दस्यपुत्रस्य: in the Veda neither ई (7.4.33) nor length (7.4.25) before क्यच्, except for पुत्र: मित्रयु, सुम्नयु.
 */
object NaChandasyaputrasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.35",
    text = "न च्छन्दस्यपुत्रस्य",
    hindiExplanation = "छन्द में पुत्र को छोड़कर क्यच् परे दीर्घ और ई नहीं होते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740035,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The stem that keeps its short अ. */
    internal fun governs(context: DerivationState, stem: DerivationTerm) =
        context.context.has(DerivationalEnvironment.CHANDAS) && "क्यच्" in context.context.requestedSanadi && stem.upadesha != "पुत्र" && !(stem.upadesha == "जन" && dev.panini.ashtadhyayi.vartika.VartikaSetting.on)

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.terms.zipWithNext().any { (stem, affix) ->
        affix.upadesha == "क्यच्" && affix.varnas.firstOrNull() == Vyanjana.YA && stem.varnas.lastOrNull() == Svara.A && governs(context, stem)
    }

    override fun apply(context: DerivationState) = DerivationChange(context.blockSutra("7.4.25", sutra), "7.4.35 keeps the short अ before क्यच् in the Veda.")}
