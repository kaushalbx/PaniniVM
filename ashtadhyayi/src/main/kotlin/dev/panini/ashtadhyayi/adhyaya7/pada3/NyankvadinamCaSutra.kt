package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.53 न्यङ्क्वादीनां च: न्यङ्कुः, मद्गुः, भृगुः (the uṇādi sūtras give these with it); दूरेपाकः, फलेपाकः, with a vṛddhi of their own. */
object NyankvadinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.53", text = "न्यङ्क्वादीनां च",
    hindiExplanation = "न्यङ्कु आदि शब्दों में कवर्ग आदेश होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730053,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.116"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.surface == "पच्" && affix.matchesUpadesha("अच्") }
        ?.first?.takeIf { context.says(DerivationalEnvironment.NYANKVADI) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { root -> context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "पाक्".toVarnas(), emptyMap(), sutra) }, "7.3.53 gives पच् its क् and its long vowel.")
}
