package dev.panini.ashtadhyayi.vartika.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.3.107 मातॄणां मातच् पुत्रार्थमर्हते: a son is addressed by his mother's name in praise, and मातृ is मात there: हे गार्गीमात. */
object MatrnamMatajVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.3.107:matrnam-matac", text = "मातृणां मातजादेशो वक्तव्यः संबुद्धौ पुत्राय पुत्रमभिधातुम्",
    hindiExplanation = "माता के नाम से प्रशंसा में पुत्र के सम्बोधन में मातृ को मात होता है: हे गार्गीमात।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730107,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("6.1.68", "7.3.108", "7.3.110", "7.1.94"),
), DerivationSutra {
    override val source = SutraSource.Vartika("7.3.107", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.3.107.htm")
    private fun site(state: DerivationState): DerivationTerm? {
        val (stem, sup) = state.terms.takeLast(2).takeIf { it.size == 2 } ?: return null
        return stem.takeIf { state.says(DerivationalEnvironment.PRASHAMSA) && state.context.rupa.linga == dev.panini.core.Linga.PUMS && stem.endsWith("मातृ") &&
            state.samjnas.any { it.targetId == sup.id && it.samjna == Samjna.SAMBUDDHI } }
    }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = requireNotNull(site(context)).let {
        DerivationChange(context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.A), sutra).copy(stage = DerivationStage.ANGAKARYA), "$text: ${it.surface} ends in मात.") }
}
