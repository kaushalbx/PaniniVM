package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.35 आर्धधातुके: the substitutions up to 2.4.57 hold where an ārdhadhātuka affix is meant (विषयसप्तमी, so before it is added): भव्यम्, प्रवेयम्. */
object ArdhadhatukeSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.35", text = "आर्धधातुके",
    hindiExplanation = "यहाँ से 2.4.57 तक के आदेश आर्धधातुक प्रत्यय की विवक्षा में होते हैं।",
    type = SutraType.ADHIKARA, chapter = 2, pada = 4, optional = false, kramaValue = 240035,
    role = SutraRole.Adhikara(endKrama = 240057), action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = sutra !in context.activeAdhikaras &&
        // बहुलम् of 2.4.39 reaches a sārvadhātuka in the Veda too: अघस्ताम्.
        (context.ardhadhatukaVishaya() || context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LANG && context.terms.firstOrNull { it.kind == TermKind.DHATU }?.sourceDhatuId == "02.0001") &&
        context.terms.firstOrNull { it.kind == TermKind.DHATU }?.sourceDhatuId in roots

    override fun apply(context: DerivationState) = DerivationChange(context.activateAdhikara(sutra), "2.4.35: an ārdhadhātuka affix is meant.")

    /** अद्, हन्, इण्, इङ्, अस्, ब्रू, चक्ष्, अज्: the roots of 2.4.36–2.4.57. */
    private val roots = setOf("02.0001", "02.0002", "02.0040", "02.0041", "02.0042", "02.0060", "02.0039", "02.0007", "01.0262", "01.1161")
}
