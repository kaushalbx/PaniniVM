package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.12 इन्हन्पूषार्यम्णां शौ: बहुदण्डीनि, बहुवृत्रहाणि, बहुपूषाणि; but दण्डिनौ, वृत्रहणौ. */
object InhanpushaaryamnamShauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.12", text = "इन्हन्पूषार्यम्णां शौ",
    hindiExplanation = "इन्, हन्, पूषन्, अर्यमन् की उपधा का दीर्घ शि परे ही होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640012,
    role = SutraRole.Niyama, action = SutraAction.NIYAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The stems that may be lengthened only here and by 6.4.13. */
    internal fun names(stem: DerivationTerm) = isInHanPushanAryaman(stem)

    fun lets(affix: DerivationTerm) = affix.upadesha == "शि"

    /** 6.4.8 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.12 acts through 6.4.8.")
}
