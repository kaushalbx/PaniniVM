package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.64 न रुधः: अन्ववारुद्ध गौः स्वयमेव; but अन्ववारोधि गौर्गोपालकेन. */
object NaRudhahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.64", text = "न रुधः",
    hindiExplanation = "रुध् से कर्मकर्ता में चिण् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 3, pada = 1, optional = false, kramaValue = 310064,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45", "3.1.66", "3.1.60"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.cinSite()?.takeIf { sutra !in context.appliedSutras && context.isKarmakartari() && it.id == "07.0001" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "$number: no चिण् here.")
}
