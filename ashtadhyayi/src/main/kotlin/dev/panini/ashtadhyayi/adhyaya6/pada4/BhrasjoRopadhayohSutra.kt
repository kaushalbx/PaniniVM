package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.isAshirling
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.47 भ्रस्जो रोपधयो रमन्यतरस्याम् — before an ārdhadhātuka, रम् optionally replaces the र् and the penultimate स्
 * of भ्रस्ज्, standing after its vowel since it is मित् (1.1.47): भर्ज्. भ्रष्टा/भर्ष्टा, भ्रज्जनम्/भर्जनम्. Before a kit or
 * ṅit affix the samprasāraṇa of 6.1.16 prevails (Kāśikā: पूर्वविप्रतिषेधेन; भृष्टः). भ्रस्ज् takes the ṅit श before every
 * sārvadhātuka, so a following affix that is neither kit nor ṅit is ārdhadhātuka.
 */
object BhrasjoRopadhayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.47", text = "भ्रस्जो रोपधयो रमन्यतरस्याम्",
    hindiExplanation = "आर्धधातुक परे भ्रस्ज् के रेफ और उपधा के स्थान में विकल्प से रम् आगम होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = false, kramaValue = 640047,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val bhrasj = "भ्रस्ज्".toVarnas()

    private fun root(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.varnas != bhrasj || sutra in root.establishedBySutras) return null
        // सीयुट्: भ्रक्षीष्ट, भर्क्षीष्ट.
        if (context.terms.getOrNull(context.terms.indexOf(root) + 1)?.let { it.id == "siyut" && !it.itProcessingPending } == true && context.effectiveContext.isAshirling) return root
        val affix = context.followingAffix(root)?.affix ?: return null
        return root.takeIf { !context.isKngit(affix) }
    }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        return listOf(
            DerivationChange(state.retainTermVarna(root.id, 1, Vyanjana.RA, sutra),
                "6.4.47 is optional: भ्रस्ज् keeps its र् and स् (one option)."),
            DerivationChange(state.replaceTermVarnaRange(root.id, 1, 3, listOf(Svara.A, Vyanjana.RA), mapOf(0 to 1), sutra),
                "6.4.47 puts रम् for the र् and the penultimate of भ्रस्ज्: भर्ज् (the other option)."),
        )
    }
}
