package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.48 एच इग्घ्रस्वादेशे: the short of an एच् is an इक्: रै, अतिरि; नौ, अतिनु; गो, उपगु. */
object EcaIgGhrasvadesheSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.48", text = "एच इग्घ्रस्वादेशे",
    hindiExplanation = "एच् को ह्रस्व कहने पर इक् ही होता है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 1, optional = false, kramaValue = 110048,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val ec = setOf(Svara.E, Svara.O, Svara.AI, Svara.AU)

    fun hrasva(vowel: Svara): Svara? = vowel.takeIf { it in ec }?.toHrasva()

    /** 1.2.47, 7.4.1, 7.4.59 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.48 acts through 1.2.47, 7.4.1, 7.4.59.")
}
