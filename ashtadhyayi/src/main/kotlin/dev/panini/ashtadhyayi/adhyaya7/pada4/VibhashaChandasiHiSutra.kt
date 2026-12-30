package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.44 विभाषा छन्दसि: in the Veda the हि of 7.4.43 is an option: हित्वा, हात्वा. */
object VibhashaChandasiHiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.44", text = "विभाषा छन्दसि",
    hindiExplanation = "वेद में ओहाक् को क्त्वा परे विकल्प से हि होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 4, optional = true, kramaValue = 740044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.43"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && JahatesCaKtviSutra.matches(context)

    override fun apply(context: DerivationState) = DerivationChange(JahatesCaKtviSutra.apply(context).state.retaining(sutra), "7.4.44 replaces ओहाक् with हि before क्त्वा.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state.retaining(sutra), "7.4.44 is optional."))
}
