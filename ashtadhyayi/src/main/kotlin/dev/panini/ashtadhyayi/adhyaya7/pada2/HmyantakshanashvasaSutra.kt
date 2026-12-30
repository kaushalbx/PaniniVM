package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.5 ह्म्यन्तक्षणश्वसजागृणिश्व्येदिताम्: अग्रहीत्, अस्यमीत्, अव्ययीत्, अक्षणीत्, अश्वसीत्, अजागरीत्, औनयीत्, अश्वयीत्, अरगीत्, अकखीत्. */
object HmyantakshanashvasaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.5", text = "ह्म्यन्तक्षणश्वसजागृणिश्व्येदिताम्",
    hindiExplanation = "ह्, म्, य् अन्त वाले, क्षण्, श्वस्, जागृ, णि, श्वि और एदित् अङ्गों को इडादि सिच् परे वृद्धि नहीं होती।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720005,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val named = setOf("क्षणुँ", "श्वसँ", "जागृ", "टुओँश्वि")

    fun forbids(dhatu: DerivationTerm): Boolean {
        val upadesha = rootUpadesha(dhatu)
        return upadesha in named || upadesha.endsWith("ेँ") || dhatu.varnas.lastOrNull() in setOf(Vyanjana.HA, Vyanjana.MA, Vyanjana.YA)
    }

    /** 7.2.1 and 7.2.7 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.5 acts through 7.2.1 and 7.2.7.")
}
