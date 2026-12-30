package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.141 मन्त्रेष्वाङ्यादेरात्मनः: त्मना देवेभ्यः, त्मना सोमेषु; elsewhere आत्मना कृतम्. */
object MantreshvangyaderAtmanahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.141", text = "मन्त्रेष्वाङ्यादेरात्मनः",
    hindiExplanation = "मन्त्र में टा परे आत्मन् के आदि का लोप होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640141,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> stem.upadesha == "आत्मन्" && stem.varnas.first() == Svara.AA && sup.sourceSupAffix == SupAffix.TA && !sup.itProcessingPending }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.MANTRA) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(site(context)).first.id, 0, 1, sutra), "6.4.141 drops the आ of आत्मन् before टा in a mantra.")
}
