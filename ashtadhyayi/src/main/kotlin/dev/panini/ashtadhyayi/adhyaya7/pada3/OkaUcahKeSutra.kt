package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.64 ओक उचः के: न्योकः शकुन्तः, न्योको गृहम्. */
object OkaUcahKeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.64", text = "ओक उचः के",
    hindiExplanation = "क प्रत्यय परे उच् से ओक निपातन है।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730064,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.86"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.surface == "उच्" && affix.matchesUpadesha("क") }?.first

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { root -> context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "ओक्".toVarnas(), emptyMap(), sutra) }, "7.3.64 gives उच् its guṇa and क्.")
}
