package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.88 तपस्तपःकर्मकस्यैव: तप्यते तपस्तापसः, अतप्त तपस्तापसः; but उत्तपति सुवर्णं सुवर्णकारः. */
object TapasTapahkarmakasyaivaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.88", text = "तपस्तपःकर्मकस्यैव",
    hindiExplanation = "तप् का कर्ता तभी कर्मवत् होता है जब कर्म तपस् हो।",
    type = SutraType.ATIDESHA, chapter = 3, pada = 1, optional = false, kramaValue = 310088,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.67", "3.1.68", "3.1.43", "3.1.90"),
), DerivationSutra {
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.terms.last().sourceTingAffix != null && context.says(DerivationalEnvironment.TAPAH_KARMAN) && context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1140" }

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "3.1.88: the agent of तप् with penance as its object is treated as the object.")
}
