package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.97: when one is meant, where 7.2.94–7.2.96 do not give another substitute: त्वाम्, मया, त्वत्, मयि.
 */
object TvamavEkavacaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.97",
    text = "त्वमावेकवचने",
    hindiExplanation = "एकवचन में युष्मद् और अस्मद् के मपर्यन्त भाग को त्व और म आदेश होते हैं: त्वया, मत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720097,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsMaparyanta(sutra) { it in setOf(SupAffix.AM, SupAffix.TA, SupAffix.NGASI, SupAffix.NGI) }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceUpToM(sutra, "त्व", "म", joins = (context.terms.last().sourceSupAffix != SupAffix.NGASI)),
        "7.2.97 puts त्व or म for the pronoun up to its म्.")
}
