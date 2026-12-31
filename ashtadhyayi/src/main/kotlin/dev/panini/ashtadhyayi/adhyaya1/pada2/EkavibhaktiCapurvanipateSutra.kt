package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.44 एकविभक्ति चापूर्वनिपाते: a member that keeps one case, whatever the case of the whole, is an उपसर्जन, though it does not come first: निष्कौशाम्बिः, अतिमालः. */
object EkavibhaktiCapurvanipateSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.44", text = "एकविभक्ति चापूर्वनिपाते",
    hindiExplanation = "विग्रह में एक ही विभक्ति वाला पद उपसर्जन होता है, पर पहले नहीं रखा जाता।",
    type = SutraType.SAMJNA, chapter = 1, pada = 2, optional = false, kramaValue = 120044,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The last member of a compound with प्र and the like, which stays in its own case: निष्क्रान्तः कौशाम्ब्याः. */
    fun names(context: dev.panini.analysis.SamasaRuleContext) = context.samasaType == SamasaType.TATPURUSA && context.padas.size == 2 && context.uttaraPada.vibhakti != Vibhakti.PRATHAMA &&
        Upasarga.entries.any { it.upadesha == context.purvaPada.upadesha } || dev.panini.ashtadhyayi.vartika.adhyaya2.pada4.DvigupraptapannaPratishedhaVartika.names(context)

    /** 1.2.48 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.44 acts through 1.2.48.")
}
