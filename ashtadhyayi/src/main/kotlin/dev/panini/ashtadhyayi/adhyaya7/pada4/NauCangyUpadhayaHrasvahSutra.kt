package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.adhyaya3.pada1.hasAyaStem
import dev.panini.ashtadhyayi.adhyaya7.pada2.AcoNnitiSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.AtaUpadhayahSutra
import dev.panini.ashtadhyayi.adhyaya7.pada3.PugantalaghupadhasyaCaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada3.SarvadhatukardhadhatukayohSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.1 णौ चङ्युपधाया ह्रस्वः: before णि followed by चङ्, the upadhā vowel of the aṅga is shortened (1.1.48 for the
 * एच्): कारि → करि (अचीकरत्), भावि → भवि (अबीभवत्), चोरि → चुरि (अचूचुरत्), पाठि → पठि (अपीपठत्).
 * 7.4.2 नाग्लोपिशास्वृदिताम् excepts शास् and the ऋदित् roots: अलुलोकत्, अशशासत्.
 */
object NauCangyUpadhayaHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.1",
    text = "णौ चङ्युपधाया ह्रस्वः",
    hindiExplanation = "चङ्परक णि परे होने पर अङ्ग की उपधा को ह्रस्व होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740001,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val short: Map<Varna, Varna> = mapOf(Svara.AA to Svara.A, Svara.II to Svara.I, Svara.UU to Svara.U,
        Svara.RR to Svara.R, Svara.E to Svara.I, Svara.AI to Svara.I, Svara.O to Svara.U, Svara.AU to Svara.U)

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        // 7.4.2 अग्लोपि: a stem that has lost its अ is not shortened: अचिकेतत्.
        if ("6.4.48" in context.appliedSutras || context.hasAyaStem()) return null
        if (sutra in context.appliedSutras || BhrajadiSutra.sutra in context.appliedSutras) return null
        val site = shorteningSite(context) ?: return null
        val upadesha = rootUpadeshaOf(site.first)
        if (upadesha.endsWith("ृँ") || upadesha == "शासुँ" || upadesha == "पेबृ") return null // 7.4.2
        return site
    }

    /** The upadhā (or final ऐ/औ) that 7.4.1 would shorten, ignoring 7.4.2 and 7.4.3. */
    internal fun shorteningSite(context: DerivationState): Pair<DerivationTerm, Int>? {
        val root = context.cangNicRoot() ?: return null
        if (context.terms.none { it.matchesAffix(SanadiAffix.NIC) }) return null
        // The vṛddhi of 7.2.115–116 and the guṇa of 7.3.84–86 come first; this rule shortens their result.
        if (listOf(AcoNnitiSutra, AtaUpadhayahSutra,
                PugantalaghupadhasyaCaSutra,
                SarvadhatukardhadhatukayohSutra).any { it.matches(context) }) return null
        val v = root.varnas
        // A root ending in ऐ or औ before the vowel of णि is आय् or आव् (6.1.78): भावि → भवि (अबीभवत्).
        if (v.lastOrNull() in setOf(Svara.AI, Svara.AU)) return root to v.lastIndex
        if (v.size < 2 || v.last() !is Vyanjana) return null
        val index = v.size - 2
        return if (v[index] in short) root to index else null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange = shorten(context, requireNotNull(target(context)), sutra)

    internal fun shorten(context: DerivationState, site: Pair<DerivationTerm, Int>, sutra: String): DerivationChange {
        val (root, index) = site
        if (root.varnas[index] in setOf(Svara.AI, Svara.AU)) return DerivationChange(
            context.replaceTermVarnaRange(root.id, index, 1,
                listOf(Svara.A, if (root.varnas[index] == Svara.AI) Vyanjana.YA else Vyanjana.VA), emptyMap(), sutra)
                .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "6.1.78 makes the final vṛddhi vowel आय्/आव् before णि, and 7.4.1 shortens its आ.",
        )
        return DerivationChange(
            context.replaceTermVarna(root.id, index, listOf(short.getValue(root.varnas[index])), sutra)
                .copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "$sutra shortens the upadhā of the aṅga before णि followed by चङ्.",
        )
    }
}
