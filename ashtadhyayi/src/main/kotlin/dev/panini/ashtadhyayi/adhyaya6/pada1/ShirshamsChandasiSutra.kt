package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.60 शीर्षंश्छन्दसि: in the Veda शीर्षन् is a word of its own beside शिरस्: शीर्ष्णः, शीर्ष्णा. */
object ShirshamsChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.60", text = "शीर्षंश्छन्दसि",
    hindiExplanation = "वेद में शिरस् के अर्थ में शीर्षन् शब्द है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610060,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && context.terms.firstOrNull()?.varnas == "शीर्षन्".toVarnas()

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "6.1.60 teaches शीर्षन् in the Veda.")
}
