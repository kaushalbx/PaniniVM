package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.50 गुपेश्छन्दसि: इमान् मे मित्रावरुणौ गृहानजूगुपतं युवम्; अगौप्तम्, अगोपिष्टम्, अगोपायिष्टम् too. */
object GupeshChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.50", text = "गुपेश्छन्दसि",
    hindiExplanation = "वेद में गुप् से पर च्लि को विकल्प से चङ् होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310050,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id == "01.0461" && context.says(DerivationalEnvironment.CHANDAS) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "चङ्", sutra), "$number puts चङ् for च्लि.")

    override val appliesByDefault = false

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
