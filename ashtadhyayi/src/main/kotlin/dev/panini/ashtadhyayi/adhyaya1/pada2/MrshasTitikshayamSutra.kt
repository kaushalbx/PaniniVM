package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.20 मृषस्तितिक्षायाम्: मर्षितः, मर्षितवान्; elsewhere अपमृषितं वाक्यम्. */
object MrshasTitikshayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.20", text = "मृषस्तितिक्षायाम्",
    hindiExplanation = "क्षमा अर्थ में मृष् से पर सेट् निष्ठा कित् नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 2, optional = false, kramaValue = 120020,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(root: DerivationTerm, context: DerivationState) = root.taughtVarnas().toDevanagari() == "मृष्" && context.says(DerivationalEnvironment.TITIKSHA)

    /** the rules that ask for a kit affix asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.20 acts through the rules that ask for a kit affix.")
}
