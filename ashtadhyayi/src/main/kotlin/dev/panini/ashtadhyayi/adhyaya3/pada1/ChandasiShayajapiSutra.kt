package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.84 छन्दसि शायजपि: गृभाय जिह्वया मधु; also शानच्: बधान. The भ् of गृभाय is of the vārttika हृग्रहोर्भश्छन्दसि. */
object ChandasiShayajapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.84", text = "छन्दसि शायजपि",
    hindiExplanation = "वेद में हि परे श्ना को शायच् भी होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310084,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.83", "6.4.112", "6.4.113"),
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && HalahShnahShanajJhauSutra.matches(context)

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.first { it.matchesUpadesha("श्ना") }
        val root = context.terms.first { it.kind == TermKind.DHATU }
        val bha = if (root.sourceDhatuId == "09.0071" && root.varnas.last() == Vyanjana.HA) context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.BHA), sutra) else context
        return DerivationChange(bha.replaceWholeAffix(affix.id, "शायच्", sutra, WholeAffixDesignationPolicy.FreshUpadesha), "3.1.84 puts शायच् for श्ना before हि.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "3.1.84 declined.", applied = false))
}
