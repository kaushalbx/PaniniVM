package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.72 येन विधिस्तदन्तस्य: a rule stated of a sound or a word holds of what ends in it: एरच् (3.3.56) gives चयः, जयः, अयः. */
object YenaVidhisTadantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.72", text = "येन विधिस्तदन्तस्य",
    hindiExplanation = "जिस विशेषण से विधि हो वह तदन्त का भी ग्रहण कराता है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 1, optional = false, kramaValue = 110072,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun covers(stem: List<Varna>, stated: List<Varna>) = stated.isNotEmpty() && stem.size >= stated.size && stem.takeLast(stated.size) == stated

    /** 3.3.56, 3.1.125, 1.1.15 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.72 acts through 3.3.56, 3.1.125, 1.1.15.")
}
