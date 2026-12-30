package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.62 अचः कर्मकर्तरि: अकारि कटः स्वयमेव, अकृत कटः स्वयमेव; अलावि, अलविष्ट केदारः स्वयमेव. */
object AcahKarmakartariSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.62", text = "अचः कर्मकर्तरि",
    hindiExplanation = "अजन्त धातु से कर्मकर्ता में च्लि को विकल्प से चिण् होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310062,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45", "3.1.66", "3.1.60"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cinSite()?.takeIf { sutra !in context.appliedSutras && context.isKarmakartari() && it.root.varnas.lastOrNull() is Svara && !NaDuhasnunamamSutra.names(it.root) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "चिण्", sutra), "$number puts चिण् for च्लि.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state.retaining(sutra), "$number declined: no चिण्."))
}
