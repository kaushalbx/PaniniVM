package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.35 स्वमज्ञातिधनाख्यायाम्: स्व, one's own: स्वे पुत्राः, स्वाः पुत्राः; as a kinsman or wealth it is never a sarvanāma: स्वाः. */
object SvamAjnyatidhanakhyayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.35", text = "स्वमज्ञातिधनाख्यायाम्",
    hindiExplanation = "ज्ञाति और धन से भिन्न अर्थ में स्व भी।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110035,
    role = SutraRole.Samjna, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeJas()?.takeIf { (it.upadesha == "स्व") && context.hasSamjna(it, Samjna.SARVANAMA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "1.1.35 leaves the stem a noun before जस्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.1.35 declined.", applied = false))
}
