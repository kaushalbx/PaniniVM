package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.40 सिचि च परस्मैपदेषु: प्रावारिष्टाम्, अतारिष्टाम्, अतारिषुः; but प्रावरिष्ट, प्रावरीष्ट. */
object SiciCaParasmaipadeshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.40", text = "सिचि च परस्मैपदेषु",
    hindiExplanation = "परस्मैपदपरक सिच् में वॄ के बाद के इट् को दीर्घ नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720040,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(affix: DerivationTerm?, ending: DerivationTerm) = affix?.upadesha == "सिँच्" && ending.sourceTingAffix?.pada == PadaType.PARASMAIPADA

    /** 7.2.38 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.40 acts through 7.2.38.")
}
