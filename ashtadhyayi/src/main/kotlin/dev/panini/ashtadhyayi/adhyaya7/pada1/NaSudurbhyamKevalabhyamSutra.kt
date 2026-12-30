package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.68 न सुदुर्भ्यां केवलाभ्याम्: सुलभम्, दुर्लभम्, सुलाभः, दुर्लाभः; but सुप्रलम्भः, दुष्प्रलम्भः. */
object NaSudurbhyamKevalabhyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.68", text = "न सुदुर्भ्यां केवलाभ्याम्",
    hindiExplanation = "केवल सु, दुर् से पर लभ् को खल्, घञ् परे नुम् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 1, optional = false, kramaValue = 710068,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(upasargas: List<String>) = upasargas.size == 1 && upasargas.single() in setOf("सु", "दुर्", "दुस्")

    /** 7.1.67 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.1.68 acts through 7.1.67.")
}
