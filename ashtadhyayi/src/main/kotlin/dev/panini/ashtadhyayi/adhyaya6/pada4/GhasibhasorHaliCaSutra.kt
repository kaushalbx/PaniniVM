package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.100 घसिभसोर्हलि च: सग्धिश्च मे, बब्धां ते हरी धानाः; बप्सति. */
object GhasibhasorHaliCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.100", text = "घसिभसोर्हलि च",
    hindiExplanation = "वेद में हलादि और अजादि कित्, ङित् परे घस्, भस् की उपधा का लोप होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640100,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.98"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.verbalRoot()?.takeIf { root -> root.varnas in setOf("घस्".toVarnas(), "भस्".toVarnas()) &&
        (root.varnas.first() == Vyanjana.GHA || context.terms.any { it.id == "abhyasa" }) && context.followingAffix(root)?.let { it.affix.varnas.firstOrNull() !in setOf(Vyanjana.JHA) && !it.affix.itProcessingPending && context.isKngit(it.affix) } == true }

    override fun matches(context: DerivationState) = "2.4.39" !in context.appliedSutras && sutra !in context.appliedSutras && "6.4.98" !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(root(context)).id, 1, 1, sutra), "6.4.100 drops the अ of घस् or भस् in the Veda.")
}
