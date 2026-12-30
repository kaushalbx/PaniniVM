package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.46 श्लिष आलिङ्गने: आश्लिक्षत् कन्यां देवदत्तः; elsewhere समाश्लिषज्जतु काष्ठम्. */
object ShlishaAlinganeSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.46", text = "श्लिष आलिङ्गने",
    hindiExplanation = "गले लगाने अर्थ में श्लिष् से पर च्लि को क्स होता है।",
    type = SutraType.APAVADA, chapter = 3, pada = 1, optional = false, kramaValue = 310046,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45", "3.1.48", "3.1.55", "3.1.57", "3.1.66"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id == "04.0083" && context.says(DerivationalEnvironment.ALINGANA) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "क्स", sutra), "$number puts क्स for च्लि.")
}
