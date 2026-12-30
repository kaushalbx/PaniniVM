package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.9 वा षपूर्वस्य निगमे: तक्षाणम्, तक्षणम्; ऋभुक्षाणम्, ऋभुक्षणम्. */
object VaShapurvasyaNigameSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.9", text = "वा षपूर्वस्य निगमे",
    hindiExplanation = "वेद में षकार-पूर्व अन् की उपधा का दीर्घ विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640009,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.8"),
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && SarvanamasthaneCasambuddhauSutra.lengthens(context) &&
        context.terms[context.terms.size - 2].varnas.takeLast(3) == listOf(Vyanjana.SSA, Svara.A, Vyanjana.NA)

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "6.4.9 leaves the अ after ष् short in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.9 declined.", applied = false))
}
