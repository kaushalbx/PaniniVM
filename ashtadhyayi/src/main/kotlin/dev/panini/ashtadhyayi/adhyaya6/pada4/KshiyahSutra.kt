package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.59 क्षियः: प्रक्षीय. */
object KshiyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.59", text = "क्षियः",
    hindiExplanation = "ल्यप् परे क्षि को दीर्घ होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640059,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.71"),
), DerivationSutra {
    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.varnas == "क्षि".toVarnas() && affix.matchesAffix(KrtAffix.LYAP) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.II), sutra) }, "6.4.59 lengthens क्षि before ल्यप्.")
}
