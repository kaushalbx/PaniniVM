package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.45 नित्यं समासेऽनुत्तरपदस्थस्य — in a compound, the visarga of an इस्/उस् word that is not in
 * an uttarapada becomes ष् before ku/pu without option: सर्पिष्कुण्डिका, धनुष्कपालम्. Where the स् is
 * not the इस्/उस् affix, 8.3.41 gives the same fixed ष्, so the form needs no guess of the affix.
 */
object NityamSamaseSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.45",
    text = "नित्यं समासेऽनुत्तरपदस्थस्य",
    hindiExplanation = "समास में उत्तरपद में न स्थित इस्-उस् के विसर्ग को कवर्ग-पवर्ग परे नित्य षकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830045,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.34", "8.3.37"),
), DerivationSutra {
    private fun target(state: DerivationState) = if (!state.isPurvapadaBoundary()) null else
        state.ownSVisargaBeforeKupu()?.takeIf { !dev.panini.ashtadhyayi.vartika.adhyaya8.pada3.PumMuhusohPratishedhaVartika.forbids(it) && it.varnas.getOrNull(it.varnas.lastIndex - 1) in setOf(Svara.I, Svara.U) }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.replaceVisarga(left, Vyanjana.SSA, sutra),
            "8.3.45 replaces the visarga of the pūrvapada ${left.surface} with ष् before ku/pu.")
    }
}
