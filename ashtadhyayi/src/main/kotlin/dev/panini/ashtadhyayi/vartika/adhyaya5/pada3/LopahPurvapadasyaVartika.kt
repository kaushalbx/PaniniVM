package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.PriyanamanOperations
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.toVarnas

/** Vārttika on 5.3.83: दत्तिक, दत्तिल, दत्तिय, दत्तक, of one named देवदत्त. */
object LopahPurvapadasyaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.3.83:lopah-purvapadasya", text = "लोपः पूर्वपदस्य च ठाजादावनजादौ च वक्तव्यः",
    hindiExplanation = "दत्त से अन्त होने वाले नाम के पूर्वपद का लोप भी होता है: दत्तिक, दत्तिल, दत्तिय, दत्तक।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, kramaValue = 530083, optional = true,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("5.3.83"),
), DerivationSutra {
    override val source = SutraSource.Vartika("5.3.83", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.3.83.htm")
    override val appliesByDefault = false

    private fun stem(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> !affix.itProcessingPending && sutra !in state.appliedSutras && stem.endsWith("दत्त") &&
        (affix.createdBySutra in PriyanamanOperations.taught || affix.createdBySutra == "5.3.76" && state.says(DerivationalEnvironment.MANUSHYA_NAMAN)) }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.deleteTermVarnas(stem.id, 0, stem.varnas.size - "दत्त".toVarnas().size, sutra), "$text: of ${stem.surface} the later member stays.") }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
