package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.12 दीर्घं च: a long vowel is heavy too: ईहांचक्रे (3.1.36). */
object DirghamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.12", text = "दीर्घं च",
    hindiExplanation = "दीर्घ भी गुरु होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140012,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(sounds: List<Varna>, at: Int) = (sounds[at] as? Svara)?.isDirgha == true

    /** Heavy by 1.4.11 or by this. */
    fun isGuru(sounds: List<Varna>, at: Int) = names(sounds, at) || SamyogeGuruSutra.names(sounds, at)

    /** 3.3.103, 3.1.36 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.12 acts through 3.3.103, 3.1.36.")
}
