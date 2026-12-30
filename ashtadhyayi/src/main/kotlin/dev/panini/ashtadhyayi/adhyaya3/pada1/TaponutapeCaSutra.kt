package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.65 तपोऽनुतापे च: अतप्त तपस्तापसः; अन्ववातप्त पापेन कर्मणा. */
object TaponutapeCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.65", text = "तपोऽनुतापे च",
    hindiExplanation = "तप् से कर्मकर्ता और पश्चात्ताप में चिण् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 3, pada = 1, optional = false, kramaValue = 310065,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45", "3.1.66", "3.1.60"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cinSite()?.takeIf { sutra !in context.appliedSutras && it.id == "01.1140" && (context.isKarmakartari() || context.says(DerivationalEnvironment.ANUTAPA)) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "$number: no चिण् here.")
}
