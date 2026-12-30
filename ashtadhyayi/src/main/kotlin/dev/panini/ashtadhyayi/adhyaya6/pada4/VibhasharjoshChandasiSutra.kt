package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.162 विभाषर्जोश्छन्दसि: रजिष्ठमनु नेषि पन्थाम्; त्वमृजिष्ठः. */
object VibhasharjoshChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.162", text = "विभाषर्जोश्छन्दसि",
    hindiExplanation = "वेद में ऋजु के ऋ को विकल्प से र होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640162,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.155"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas && it.stem.upadesha == "ऋजु" && it.stem.varnas.first() == Svara.R }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { context.replaceTermVarna(it.stem.id, 0, listOf(Vyanjana.RA, Svara.A), sutra) }, "6.4.162 puts र for the ऋ of ऋजु.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.162 declined.", applied = false))
}
