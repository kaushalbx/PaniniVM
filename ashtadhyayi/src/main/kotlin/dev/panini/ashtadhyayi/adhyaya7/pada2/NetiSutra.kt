package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.4 नेटि: अदेवीत्, असेवीत्, अकोषीत्, अमोषीत्; but अलावीत्. */
object NetiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.4", text = "नेटि",
    hindiExplanation = "इडादि सिच् परे हलन्त अङ्ग को वृद्धि नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720004,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(dhatu: DerivationTerm, withIt: Boolean) = withIt && dhatu.varnas.lastOrNull() is Vyanjana

    /** 7.2.3 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.4 acts through 7.2.3.")
}
