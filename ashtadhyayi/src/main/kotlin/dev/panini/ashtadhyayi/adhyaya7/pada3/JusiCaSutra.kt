package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.83 जुसि च: अजुहवुः, अबिभयुः, अबिभरुः; but चिनुयुः, where the यासुट् is ṅit. */
object JusiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.83", text = "जुसि च",
    hindiExplanation = "जुस् परे इगन्त अङ्ग को गुण होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730083,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun gives(stem: DerivationTerm, ending: DerivationTerm?) = ending?.upadesha == TingAffix.JHI.upadesha && (stem.gana == DhatuGana.JUHOTYADI || stem.sourceDhatuId == "02.0067")

    /** 7.3.84 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.83 acts through 7.3.84.")
}
