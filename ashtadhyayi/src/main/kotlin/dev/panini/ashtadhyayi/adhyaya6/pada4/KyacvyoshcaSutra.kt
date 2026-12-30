package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.152 क्यच्व्योश्च: वात्सीयति, गार्गायते, गार्गीभूतः; but सांकाश्यायते, whose य् names no descent. */
object KyacvyoshcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.152", text = "क्यच्व्योश्च",
    hindiExplanation = "क्य और च्वि परे हल् के बाद के अपत्य-य का लोप होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640152,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.25", "7.4.33", "7.4.32"),
), DerivationSutra {
    /** The speaker says that the stem names a descendant (GOTRA). */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) -> stem.kind == TermKind.PRATIPADIKA && affix.upadesha in setOf("क्यच्", "क्यङ्", "च्वि") && !affix.itProcessingPending &&
        stem.varnas.takeLast(2) == listOf(Vyanjana.YA, Svara.A) && stem.varnas.getOrNull(stem.varnas.size - 3) is Vyanjana }?.first

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.GOTRA) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.deleteTermVarnas(it.id, it.varnas.size - 2, 1, sutra) }, "6.4.152 drops the य् that names descent.")
}
