package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.61 नसत्तनिषत्तानुत्तप्रतूर्तसूर्तगूर्तानि छन्दसि: these niṣṭhās are given as they stand in the Veda. The त stays
 * in नसत्त, निषत्त, अनुत्त, प्रतूर्त and गूर्त (classical सन्न, निषण्ण, अनुन्न, प्रतूर्ण, गूर्ण), and सृ takes ऊर् in सूर्त
 * (classical सृत). 8.2.42 and 8.2.56 come earlier and read [nasattadi]; this sūtra records that the त was kept.
 */
object NasattaNishattaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.61",
    text = "नसत्तनिषत्तानुत्तप्रतूर्तसूर्तगूर्तानि छन्दसि",
    hindiExplanation = "वेद में नसत्त, निषत्त, अनुत्त, प्रतूर्त, सूर्त और गूर्त निपातन से सिद्ध होते हैं।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820061,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun keptTa(context: DerivationState) = context.nisthaSiteRaw()?.takeIf { site ->
        sutra !in site.affix.establishedBySutras && context.nasattadi(site)
    }

    /** सृ before the niṣṭhā, still with its ऋ. */
    private fun sr(context: DerivationState) = context.nisthaSiteRaw()?.takeIf { site ->
        DerivationalEnvironment.CHANDAS in context.context.environments && site.upadesha == "सृ" &&
            site.root.varnas == listOf(Vyanjana.SA, Svara.R)
    }

    override fun matches(context: DerivationState) = keptTa(context) != null || sr(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        keptTa(context)?.let { site ->
            return DerivationChange(context.retainTermVarna(site.affix.id, 0, Vyanjana.TA, sutra), "8.2.61: the niṣṭhā त stays.")
        }
        val site = requireNotNull(sr(context))
        return DerivationChange(context.replaceTermVarnaRange(site.root.id, 1, 1, listOf(Svara.UU, Vyanjana.RA), emptyMap(), sutra),
            "8.2.61: सृ takes ऊर् before the niṣṭhā: सूर्त.")
    }
}
