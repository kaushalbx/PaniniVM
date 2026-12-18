package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.99 नाम्रेडितस्यान्त्यस्य तु वा: 6.1.98 does not apply to an āmreḍita; only its final त् optionally takes the
 * following इ as pararūpa, after which 6.1.87 joins अ + इ. Kāśikā: पटत्पटेति; otherwise पटत्पटदिति.
 */
object NamreditasyaAntyasyaTuVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.99",
    text = "नाम्रेडितस्यान्त्यस्य तु वा",
    hindiExplanation = "आम्रेडित अनुकरण के अत् को पररूप नहीं होता, परन्तु अन्त्य त् को विकल्प से पररूप होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610099,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = anukaranaItiBoundary(context, sutra, amredita = true) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, _) = requireNotNull(anukaranaItiBoundary(context, sutra, amredita = true))
        // त् + इ → इ: the substitute is the following इ itself, so only the त् goes.
        val state = context.deleteTermVarnas(left.id, left.varnas.lastIndex, 1, sutra)
        return DerivationChange(state, "6.1.99: pararūpa of the final त् of the āmreḍita ${left.surface} before इति.")
    }
}
