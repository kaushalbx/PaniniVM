package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.102 तान्येकवचनद्विवचनबहुवचनान्येकशः: and in each three, one by one, the singular, the dual and the plural. */
object TanyEkavacanadvivacanabahuvacananiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.102", text = "तान्येकवचनद्विवचनबहुवचनान्येकशः",
    hindiExplanation = "वे एक एक करके एकवचन, द्विवचन, बहुवचन होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140102,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun vacana(affix: TingAffix) = listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA)[affix.ordinal % 3]

    /** 3.4.78 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.102 acts through 3.4.78.")
}
