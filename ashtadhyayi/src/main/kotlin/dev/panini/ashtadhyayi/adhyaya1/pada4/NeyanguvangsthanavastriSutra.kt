package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.4 नेयङुवङ्स्थानावस्त्री: an ई or ऊ that takes इयङ् or उवङ् is no नदी, but स्त्री is: हे श्रीः, हे भ्रूः; हे स्त्रि. */
object NeyanguvangsthanavastriSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.4", text = "नेयङुवङ्स्थानावस्त्री",
    hindiExplanation = "इयङ् और उवङ् वाले ई, ऊ की नदी संज्ञा नहीं होती, स्त्री शब्द को छोड़कर।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 4, optional = false, kramaValue = 140004,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(term: DerivationTerm) = term.upadesha != "स्त्री" && with(dev.panini.ashtadhyayi.adhyaya6.pada4.IyangUvang) { sthana(term) }

    /** 1.4.3 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.4 acts through 1.4.3.")
}
