package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.63 दुहश्च: अदोहि गौः स्वयमेव, अदुग्ध गौः स्वयमेव. */
object DuhashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.63", text = "दुहश्च",
    hindiExplanation = "दुह् से कर्मकर्ता में च्लि को विकल्प से चिण् होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310063,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45", "3.1.66", "3.1.60"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cinSite()?.takeIf { sutra !in context.appliedSutras && context.isKarmakartari() && it.id == "02.0004" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "चिण्", sutra), "$number puts चिण् for च्लि.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state.retaining(sutra), "$number declined: no चिण्."))
}
