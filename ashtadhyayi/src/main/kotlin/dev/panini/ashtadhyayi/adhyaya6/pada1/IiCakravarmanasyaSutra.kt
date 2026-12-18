package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.130 ई३ चाक्रवर्मणस्य: in Cākravarmaṇa's view a pluta ई before a vowel is optionally as if not pluta, before
 * the upasthita इति and elsewhere alike. Kāśikā: अस्तु हीत्यब्रूताम् / अस्तु ही३ इत्यब्रूताम्; चिनु हीदम् / चिनु ही३ इदम्.
 * The Kāśikā adds ईकारादन्यत्र अप्ययम् अप्लुतवद्भाव इष्यते: other plutas too, as वशा३ इयम् / वशेयम्. Before इति a
 * non-ई pluta is already as if not pluta by 6.1.129, so the option covers it only before other vowels.
 */
object IiCakravarmanasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.130",
    text = "ई३ चाक्रवर्मणस्य",
    hindiExplanation = "चाक्रवर्मण के मत में अच् परे होने पर प्लुत ई विकल्प से अप्लुत के समान होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610130,
    role = SutraRole.Atidesha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(state: DerivationState) = plutaBoundary(state) { left, right -> left.varnas.lastOrNull() == Svara.II || right.surface != "इति" }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.asNonPluta(left), "6.1.130: ${left.surface}३ is optionally as if not pluta (Cākravarmaṇa).")
    }
}
