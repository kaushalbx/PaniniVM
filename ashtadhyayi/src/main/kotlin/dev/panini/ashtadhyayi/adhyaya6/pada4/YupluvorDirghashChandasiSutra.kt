package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.58 युप्लुवोर्दीर्घश्छन्दसि: वियूय, परिप्लूय; elsewhere संयुत्य, आप्लुत्य. */
object YupluvorDirghashChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.58", text = "युप्लुवोर्दीर्घश्छन्दसि",
    hindiExplanation = "वेद में ल्यप् परे यु, प्लु को दीर्घ होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640058,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.71"),
), DerivationSutra {
    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.varnas.last() == Svara.U && affix.matchesAffix(KrtAffix.LYAP) && root.varnas in setOf("यु".toVarnas(), "प्लु".toVarnas()) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.UU), sutra) }, "6.4.58 lengthens यु and प्लु before ल्यप्.")
}
