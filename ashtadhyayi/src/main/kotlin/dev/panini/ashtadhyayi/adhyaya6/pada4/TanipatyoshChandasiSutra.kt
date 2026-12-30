package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.99 तनिपत्योश्छन्दसि: वितत्निरे कवयः, शकुना इव पप्तिम; elsewhere वितेनिरे, पेतिम. */
object TanipatyoshChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.99", text = "तनिपत्योश्छन्दसि",
    hindiExplanation = "वेद में अजादि कित्, ङित् परे तन्, पत् की उपधा का लोप होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640099,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.120"),
), DerivationSutra {
    override val appliesByDefault = false

    /** 6.4.120 waits until the ending has its vowel or its इट्: तत्निरे, पप्तिम. */
    internal fun awaits(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && context.verbalRoot()?.takeIf { it.sourceDhatuId in setOf("08.0001", "01.0979") }
        ?.let { root -> context.terms.last().let { it.itProcessingPending || it.upadesha == "झ" && it.varnas != "इरे".toVarnas() } || context.followingAffix(root)?.firstVarna !is Svara } == true

    private fun root(context: DerivationState) = context.verbalRoot()?.takeIf { root -> root.sourceDhatuId in setOf("08.0001", "01.0979") && root.varnas.size == 3 && root.varnas[1] == Svara.A &&
        context.terms.any { it.id == "abhyasa" } && context.followingAffix(root)?.let { it.firstVarna is Svara && context.isKngit(it.affix) } == true }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && "6.4.120" !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(root(context)).id, 1, 1, sutra), "6.4.99 drops the अ of तन् or पत् in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.99 declined.", applied = false))
}
