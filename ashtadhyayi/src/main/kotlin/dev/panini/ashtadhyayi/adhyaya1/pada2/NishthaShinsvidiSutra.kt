package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.19 निष्ठा शीङ्स्विदिमिदिक्ष्विदिधृषः: शयितः, प्रस्वेदितः, प्रमेदितः, प्रक्ष्वेदितः, प्रधर्षितः. */
object NishthaShinsvidiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.19", text = "निष्ठा शीङ्स्विदिमिदिक्ष्विदिधृषः",
    hindiExplanation = "शीङ्, स्विद्, मिद्, क्ष्विद्, धृष् से पर सेट् निष्ठा कित् नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 2, optional = false, kramaValue = 120019,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val roots = setOf("शी", "स्विद्", "मिद्", "क्ष्विद्", "धृष्")

    fun names(root: DerivationTerm) = root.taughtVarnas().toDevanagari() in roots

    /** the rules that ask for a kit affix asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.19 acts through the rules that ask for a kit affix.")
}
