package dev.panini.ashtadhyayi.vartika.adhyaya7.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.4.30: in the sense of hurting (HIMSA) हन् becomes घ्नी before यङ्: जेघ्नीयते; else जङ्घन्यते. */
object HanterHimsayamGhniVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.4.30:hanter-himsayam", text = "हन्तेर्हिंसायां यङि घ्नीभावो वक्तव्यः",
    hindiExplanation = "हिंसा अर्थ में यङ् परे हन् को घ्नी होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740030, role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override val source = SutraSource.Vartika("7.4.30", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.4.30.htm")

    private fun root(state: DerivationState): DerivationTerm? {
        if (!state.effectiveContext.has(DerivationalEnvironment.HIMSA)) return null
        val index = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val next = state.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }
        return state.terms.getOrNull(index)?.takeIf { it.sourceDhatuId == "02.0002" && it.varnas == "हन्".toVarnas() && next?.upadesha == "यङ्" && next.varnas.first() == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "घ्नी".toVarnas(), emptyMap(), sutra), "$text: हन् becomes घ्नी before यङ्.")
    }
}
