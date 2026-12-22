package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.41 इट् सनि वा (with वृतः of 7.2.38): सन् after वृङ्, वृञ् and a root in ॠ takes इट् optionally: वुवूर्षते, विवरिषते or विवरीषते; तितीर्षति,
 * तितरिषति or तितरीषति (Kāśikā). कॄ and गॄ always take it (7.2.75).
 */
object ItSaniVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.41",
    text = "इट् सनि वा",
    hindiExplanation = "वृङ्, वृञ् और ॠकारान्त धातु से परे सन् को विकल्प से इट् होता है: तितीर्षति, तितरिषति, तितरीषति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720041,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val hasAlternatives = true

    internal fun names(root: DerivationTerm): Boolean {
        if (root.kind != TermKind.DHATU || root.sourceDhatuId in setOf("06.0145", "06.0146")) return false
        val entry = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) } ?: return false
        return entry.upadesha in setOf("वृङ्", "वृञ्") || entry.derivationalSurface.toVarnas().lastOrNull() == Svara.RR
    }

    private fun san(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        return context.terms.getOrNull(index)?.takeIf { index > 0 && names(context.terms[index - 1]) && SanivantardhaSutra.decided(it) == null }
    }

    override fun matches(context: DerivationState) = san(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val san = requireNotNull(san(state))
        fun marked(mark: String) = state.replaceTerm(san.id, san.copy(establishedBySutras = san.establishedBySutras + mark))
        return listOf(DerivationChange(marked(SanivantardhaSutra.WITHOUT_IT), "7.2.41: this सन् takes no इट् (one option)."),
            DerivationChange(marked(SanivantardhaSutra.WITH_IT), "7.2.41: this सन् takes इट् (the other option)."))
    }
}
