package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.DhatuGana
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.60 शासिवसिघसीनां च (with 8.3.57 इण्कोः and 8.3.59's षः): the स् of शास्, वस् (bhvādi) and घस् becomes ष्
 * after an इण् sound or a कवर्ग: वस् + क्त → उस् + इत → उषित; in āśīrliṅ उष्यात्.
 */
object ShasivasighasinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.60", text = "शासिवसिघसीनां च",
    hindiExplanation = "इण् अथवा कवर्ग से परे शास्, वस् और घस् के सकार को षकार होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 3, optional = false, kramaValue = 830060,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val inKu: Set<Varna> = setOf(
        Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L, Svara.LL, Svara.E, Svara.AI, Svara.O, Svara.AU,
        Vyanjana.HA, Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA,
        Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA,
    )

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        // वस् may have joined its upasarga already: प्र + उस् + य is प्रोष्य.
        context.terms.firstOrNull { it.id == "upasarga_1" }?.takeIf { context.terms.none { t -> t.kind == TermKind.DHATU && t.varnas.isNotEmpty() } && it.varnas.lastOrNull() == Vyanjana.SA &&
            context.allEffectiveTerms.any { t -> t.sourceDhatuId == "01.1160" } && it.varnas.getOrNull(it.varnas.lastIndex - 1) in inKu }?.let { return it to it.varnas.lastIndex }
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" || // आशिस् is आ + शास् with क्विप्: आशिषौ, मित्रशिषौ.
            it.kind == TermKind.PRATIPADIKA && it.sourceDhatuId in setOf("02.0012", "02.0070") && dev.panini.core.KrtAffix.KVIP.upadesha in it.sourceSuffixUpadeshas } ?: return null
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        val eligible = upadesha == "शासुँ" || upadesha == "घसॢँ" ||
            (upadesha == "वसँ" && root.gana == DhatuGana.BHVADI)
        if (!eligible) return null
        val index = root.varnas.indexOfLast { it == Vyanjana.SA }
        return if (index > 0 && root.varnas[index - 1] in inKu) root to index else null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, index) = requireNotNull(target(context))
        return DerivationChange(
            context.replaceTermVarna(root.id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.60 replaces the root's स् with ष् after इण् or कवर्ग.",
        )
    }
}
