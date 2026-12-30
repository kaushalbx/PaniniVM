package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.73 छन्दस्यपि दृश्यते: सुरुचो वेन आवः, आनक्, आयुनक्. */
object ChandasyapiDrshyateAtSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.73", text = "छन्दस्यपि दृश्यते",
    hindiExplanation = "वेद में हलादि धातु को भी आट् देखा जाता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640073,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.71"),
), DerivationSutra {
    override val appliesByDefault = false


    /** दृश्यते: the roots that the Veda shows with it, वृ, नश् and युज्. */
    private val shown = setOf("05.0008", "04.0091", "07.0007")

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && LunglanglrngksvaduDattaSutra.matches(context) && context.terms.firstOrNull { it.kind == TermKind.DHATU }?.sourceDhatuId in shown

    override fun apply(context: DerivationState) = DerivationChange(introducePastAugment(context, "आट्", sutra).state, "6.4.73 gives आट् before a consonant too, as the Veda shows it.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.73 declined.", applied = false))
}
