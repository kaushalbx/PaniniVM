package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.99 लः परस्मैपदम्: what stands for a ल is परस्मैपद: तिप् to मस्, शतृ, क्वसु. */
object LahParasmaipadamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.99", text = "लः परस्मैपदम्",
    hindiExplanation = "ल के आदेश परस्मैपद होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140099,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(affix: TingAffix) = !TanganavAtmanepadamSutra.names(affix)
    fun names(affix: KrtAffix) = affix in setOf(KrtAffix.SHATR, KrtAffix.KVASU)

    /** 3.4.78 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.99 acts through 3.4.78.")
}
