package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.13 सौ च: दण्डी, वृत्रहा, पूषा, अर्यमा; but हे दण्डिन्. */
object SauCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.13", text = "सौ च",
    hindiExplanation = "इन्, हन्, पूषन्, अर्यमन् की उपधा का दीर्घ सम्बुद्धि से भिन्न सु परे भी होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640013,
    role = SutraRole.Niyama, action = SutraAction.NIYAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun lets(affix: DerivationTerm) = affix.sourceSupAffix == SupAffix.SU

    /** 6.4.8 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.13 acts through 6.4.8.")
}
