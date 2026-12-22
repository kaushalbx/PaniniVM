package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.3 भ्राजभासभाषदीपजीवमीलपीडामन्यतरस्याम्: the 7.4.1 shortening is optional for these roots. For the ऋदित्
 * भ्राज् and भास्, which 7.4.2 would bar, the rule grants it: अबिभ्रजत् / अबभ्राजत्, अबीभसत् / अबभासत्. For the
 * others it may withhold it: अदिदीपत् / अदीदिपत्, अपिपीडत् / अपीपिडत्, अजिजीवत् / अजीजिवत्, अमिमीलत् / अमीमिलत्,
 * अबभाषत् / अबीभषत्. Taking the option shortens the first pair and keeps the others long; declining it leaves
 * 7.4.1 and 7.4.2 to act as usual.
 */
object BhrajadiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.3",
    text = "भ्राजभासभाषदीपजीवमीलपीडामन्यतरस्याम्",
    hindiExplanation = "भ्राज्, भास्, भाष्, दीप्, जीव्, मील् और पीड् की उपधा को चङ्परक णि में विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = true,
    kramaValue = 740003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.4.1"),
), DerivationSutra {
    private val rdit = setOf("भ्राजृँ", "टुभ्राजृँ", "भासृँ")
    private val others = setOf("भाषँ", "दीपीँ", "जीवँ", "मीलँ", "पीडँ")

    /** काण्यादीनां वा (vārttika; the Kāśikā gives कण् and वण्, the Mahābhāṣya also श्रण्, भण्, हेठ् and लुप्): अचीकणत्, अचकाणत्. */
    private val kanyadi = setOf("01.0517", "10.0240", "01.0514", "10.0063", "01.0515", "09.0069", "04.0150")

    private fun site(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (sutra in context.appliedSutras || NauCangyUpadhayaHrasvahSutra.sutra in context.appliedSutras) return null
        val site = NauCangyUpadhayaHrasvahSutra.shorteningSite(context) ?: return null
        return site.takeIf { rootUpadeshaOf(it.first) in rdit + others || it.first.sourceDhatuId in kanyadi }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        if (rootUpadeshaOf(site.first) in rdit) return NauCangyUpadhayaHrasvahSutra.shorten(context, site, sutra)
        val root = site.first
        return DerivationChange(context.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + sutra)),
            "7.4.3 withholds the 7.4.1 shortening.")
    }
}
