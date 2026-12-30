package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.64 अचोऽन्त्यादि टि: the last vowel and what follows it is the टि: the इत् of अग्निचित्, the आम् of आताम्. */
object AcoAntyadiTiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.64", text = "अचोऽन्त्यादि टि",
    hindiExplanation = "अन्तिम अच् से लेकर शेष भाग टि होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110064,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun index(sounds: List<Varna>) = sounds.indexOfLast { it is Svara }
    fun of(sounds: List<Varna>) = sounds.drop(index(sounds).coerceAtLeast(0))

    /** 6.4.143, 6.4.144, 6.4.155 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.64 acts through 6.4.143, 6.4.144, 6.4.155.")
}
