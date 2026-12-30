package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.101 तिङस्त्रीणि त्रीणि प्रथममध्यमोत्तमाः: each three of the tiṅ are the third, second and first person. */
object TingasTriniTriniSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.101", text = "तिङस्त्रीणि त्रीणि प्रथममध्यमोत्तमाः",
    hindiExplanation = "तिङ् के तीन तीन प्रथम, मध्यम, उत्तम होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140101,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun purusha(affix: TingAffix) = listOf(Purusha.PRATHAMA, Purusha.MADHYAMA, Purusha.UTTAMA)[affix.ordinal % 9 / 3]

    /** 3.4.78 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.101 acts through 3.4.78.")
}
