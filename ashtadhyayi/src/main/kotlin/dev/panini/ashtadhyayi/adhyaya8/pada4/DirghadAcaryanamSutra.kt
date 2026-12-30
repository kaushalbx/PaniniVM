package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.4.52 दीर्घादाचार्याणाम्: in the view of the teachers nothing is doubled after a long vowel: दात्रम्, सूत्रम्. */
object DirghadAcaryanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.52", text = "दीर्घादाचार्याणाम्",
    hindiExplanation = "आचार्यों के मत में दीर्घ के बाद द्वित्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840052,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(context: DerivationState, sounds: List<Varna>, at: Int) = context.says(DerivationalEnvironment.ACARYA_MATA) &&
        sounds.take(at).lastOrNull { it is Svara } in setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.E, Svara.AI, Svara.O, Svara.AU)

    /** 8.4.46, 8.4.47 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.52 acts through 8.4.46, 8.4.47.")
}
