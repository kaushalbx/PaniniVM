package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.58 न पदान्तद्विर्वचनवरेयलोपस्वरसवर्णानुस्वारदीर्घजश्चर्विधिषु: not for a rule on the end of a word, doubling, the affix वर, the loss of य्, accent, a like nasal, anusvāra, lengthening, जश् or चर्: कौ स्तः, दद्ध्यत्र, यायावरः, शिण्ढि, प्रतिदीव्ना, जक्षतुः. */
object NaPadantadvirvacanaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.58", text = "न पदान्तद्विर्वचनवरेयलोपस्वरसवर्णानुस्वारदीर्घजश्चर्विधिषु",
    hindiExplanation = "पदान्त, द्विर्वचन, वरे, यलोप, स्वर, सवर्ण, अनुस्वार, दीर्घ, जश् और चर् के विधान में नहीं।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 1, optional = false, kramaValue = 110058,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    enum class Vidhi { PADANTA, DVIRVACANA, VARE, YALOPA, SVARA, SAVARNA, ANUSVARA, DIRGHA, JASH, CAR, OTHER }

    /** The substitute does not count as its original there. */
    fun bars(vidhi: Vidhi) = vidhi != Vidhi.OTHER

    /** 1.1.57 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.58 acts through 1.1.57.")
}
