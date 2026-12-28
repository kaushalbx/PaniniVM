package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.125 आलजाटचौ बहुभाषिणि: वाचाल, वाचाट. */
object AlajatacauBahubhashiniSutra : TaddhitaAffixSutra(
    "5.2.125", "आलजाटचौ बहुभाषिणि",
    "वाच् से बहुत (बुरा) बोलने वाला अर्थ में आलच् और आटच् होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("आलच्", "आटच्"), blocks = setOf("5.2.124"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वाच्") && state.says(DerivationalEnvironment.KUTSITA_BAHUBHASHIN)
}
