package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.75 बहुलं छन्दस्यमाङ्योगेऽपि: without माङ् none: जनिष्ठा उग्रः, काममूनयीः; with माङ्: मा वः क्षेत्रे परबीजान्यवाप्सुः, मा अभित्थाः. */
object BahulamChandasyamangyogepiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.75", text = "बहुलं छन्दस्यमाङ्योगेऽपि",
    hindiExplanation = "वेद में माङ् के योग में भी अट्, आट् बहुल करके होते हैं, और बिना माङ् के भी नहीं होते।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640075,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.71", "6.4.72", "6.4.73", "6.4.74"),
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && pastLakaraEnvironment(context) &&
        context.appliedSutras.none { it in setOf("6.4.71", "6.4.72", "6.4.73", "6.4.74") } && context.terms.none { it.id == "at-agama" }

    override fun apply(context: DerivationState) = if (!context.saidWithMang()) DerivationChange(context.retaining(sutra), "6.4.75: in the Veda अट् and आट् may be left out.")
        else introducePastAugment(context, if (context.terms.first { it.kind == TermKind.DHATU }.varnas.first() is Svara) "आट्" else "अट्", sutra)

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.75 declined.", applied = false))
}
