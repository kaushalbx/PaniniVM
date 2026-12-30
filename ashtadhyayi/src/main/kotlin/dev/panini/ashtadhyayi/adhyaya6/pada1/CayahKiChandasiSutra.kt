package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.35 चायः की: in the Veda की stands freely for चाय्: चिक्युः. */
object CayahKiChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.35", text = "चायः की",
    hindiExplanation = "वेद में चाय् को बहुल करके की आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610035,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.8"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("01.1023")?.takeIf { context.meansLit }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceRootWithForm(requireNotNull(root(context)), "की", ItStatus.ANIT, sutra), "6.1.35 puts की for चाय् in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.35 declined.", applied = false))
}
