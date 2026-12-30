package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.103 अङितश्च: सोम रारन्धि, प्र यन्धि, युयोधि: the हि is पित् by 3.4.88 and so not ṅit. */
object AngitashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.103", text = "अङितश्च",
    hindiExplanation = "वेद में अङित् हि को भी धि होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640103,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.105", "6.4.106", "6.4.101"),
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && "6.4.102" !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && "3.4.88" in context.appliedSutras && context.effectiveContext.rupa.lakara == Lakara.LOT && context.hiAngaSettled() && context.terms.last().varnas == listOf(Vyanjana.HA, Svara.I) && context.terms.dropLast(1).lastOrNull { it.varnas.isNotEmpty() }?.takeIf { it.kind == TermKind.DHATU }?.varnas?.last().let { it is Vyanjana || it is Svara && it != Svara.A }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 0, listOf(Vyanjana.DHA), sutra), "6.4.103 puts धि for the हि that is not ṅit.")

    /** प्रीणाहि beside युयोधि. */
    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.103 declined.", applied = false))
}
