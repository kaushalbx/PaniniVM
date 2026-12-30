package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.88 वा छन्दसि: युयोध्यस्मज्जुहुराणमेनः, प्रीणाहि, प्रीणीहि. */
object VaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.88", text = "वा छन्दसि",
    hindiExplanation = "वेद में सि के स्थान का हि विकल्प से अपित् होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 4, optional = true, kramaValue = 340088,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.4.87"),
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && SerHyapicCaSutra.matches(context)

    override fun apply(context: DerivationState) = DerivationChange(SerHyapicCaSutra.hi(context, sutra, apit = false), "3.4.88 puts हि for सि, and in the Veda it may stay पित्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "3.4.88 declined.", applied = false))
}
