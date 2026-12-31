package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.122 तॄफलभजत्रपश्च: तॄ (whose अ is guṇa), फल् and भज् (whose abhyāsa has a substitute) and त्रप् (whose अ is not between
 * single consonants) also take ए and lose the abhyāsa: तेरतुः, तेरिथ, फेलतुः, भेजतुः, त्रेपे (Kāśikā). The vārttika on श्रन्थ्
 * (श्रेथतुः) is read with the ए of 6.4.120 (`EtvabhyasalopaOperations`).
 */
object TrphalabhajatrapashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.122",
    text = "तॄफलभजत्रपश्च",
    hindiExplanation = "तॄ, फल्, भज् और त्रप् को कित् लिट् तथा सेट् थल् परे एत्व और अभ्यासलोप होता है: तेरतुः, भेजे, त्रेपे।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640122,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("तॄ", "फलँ", "ञिफलाँ", "भजँ", "त्रपूँष्")

    private fun root(context: DerivationState) = if (sutra in context.appliedSutras) null
        else context.etvaByVarttika() ?: context.etvaRoot()?.takeIf { it.listedRoot()?.upadesha in roots }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.withEtva(requireNotNull(root(context)), sutra), "6.4.122 gives the root ए and drops the abhyāsa.")
}
