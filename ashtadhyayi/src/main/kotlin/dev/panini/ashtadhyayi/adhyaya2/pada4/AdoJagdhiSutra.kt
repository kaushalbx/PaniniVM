package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.DhatuGana
import dev.panini.shiksha.ItStatus
import dev.panini.core.KrtAffix
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/**
 * 2.4.36 अदो जग्धिर्ल्यप्ति किति (in 2.4.35 आर्धधातुके): अद् becomes जग्धि before ल्यप् and before a त-initial kit
 * affix. The इ of जग्धि is only for pronunciation, so the root is जग्ध्: जग्धः, जग्ध्वा, प्रजग्ध्य.
 */
object AdoJagdhiSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.36", text = "अदो जग्धिर्ल्यप्ति किति",
    hindiExplanation = "ल्यप् और तकारादि कित् आर्धधातुक प्रत्यय परे होने पर अद् को जग्धि आदेश होता है।",
    type = SutraType.NITYA, chapter = 2, pada = 4, optional = false, kramaValue = 240036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val jagdh = listOf<dev.panini.shiksha.Varna>(Vyanjana.JA, Svara.A, Vyanjana.GA, Vyanjana.DHA)

    private fun target(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        val gana = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.gana } ?: root.gana
        if (upadesha != "अदँ" || gana != DhatuGana.ADADI) return null
        val affix = context.terms.drop(index + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return null
        return root.takeIf {
            affix.matchesAffix(KrtAffix.LYAP) || affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA, KrtAffix.KTIN)
        }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        val replaced = context.replaceTermVarnaRange(root.id, 0, root.varnas.size, jagdh, emptyMap(), sutra)
        val term = replaced.terms.single { it.id == root.id }
        return DerivationChange(
            replaced.replaceTerm(root.id, term.copy(upadesha = "जग्धि", itStatus = ItStatus.ANIT)),
            "2.4.36 replaces अद् with जग्धि (जग्ध्) before a त-initial kit affix or ल्यप्.",
        )
    }
}
