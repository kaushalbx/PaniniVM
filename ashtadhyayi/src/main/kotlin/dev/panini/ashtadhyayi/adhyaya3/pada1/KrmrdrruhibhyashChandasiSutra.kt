package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.59 कृमृदृरुहिभ्यश्छन्दसि: अकरत्, अमरत्, अदरत्, आरुहत्; in ordinary speech अकार्षीत्, अमृत, अदारीत्, अरुक्षत्. Vedic use is free (3.1.85), so the other stays possible. */
object KrmrdrruhibhyashChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.59", text = "कृमृदृरुहिभ्यश्छन्दसि",
    hindiExplanation = "वेद में कृ, मृ, दृ, रुह् से पर च्लि को अङ् होता है।",
    type = SutraType.APAVADA, chapter = 3, pada = 1, optional = true, kramaValue = 310059,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { (it.id in setOf("05.0007", "08.0010", "06.0139", "05.0037", "09.0026", "01.0995")) && it.parasmaipada && context.says(DerivationalEnvironment.CHANDAS) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "$number puts अङ् for च्लि.")

    override val appliesByDefault = false

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
