package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.41 लोपस्त आत्मनेपदेषु: देवा अदुह्र; दुहामश्विभ्यां पयः (दुग्धाम्); दक्षिणत उपशये (शेते); and not always: आत्मानमनृतं कुरुते. */
object LopastaAtmanepadeshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.41", text = "लोपस्त आत्मनेपदेषु",
    hindiExplanation = "वेद में आत्मनेपद के त का लोप होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710041,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("8.2.32", "8.2.37"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun at(context: DerivationState) = context.terms.last().takeIf { it.sourceTingAffix?.pada == PadaType.ATMANEPADA && !it.itProcessingPending }?.varnas?.indexOf(Vyanjana.TA) ?: -1

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && at(context) >= 0 && context.verbalRoot()?.sourceDhatuId in setOf("02.0004", "02.0026") && ("7.1.8" in context.appliedSutras || context.terms.last().upadesha == "त") && context.appliedSutras.any { it == "2.4.72" || it == "2.4.73" } && context.terms.none { it.upadesha == "शप्" && it.varnas.isNotEmpty() }

    override fun apply(context: DerivationState) = DerivationChange(context.terms.last().let { ending -> context.deleteTermVarnas(ending.id, at(context), if (ending.varnas.getOrNull(at(context) - 1) == Svara.A) 2 else 1, sutra) }, "7.1.41 drops the त् of the ātmanepada ending.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.41 declined.", applied = false))
}
