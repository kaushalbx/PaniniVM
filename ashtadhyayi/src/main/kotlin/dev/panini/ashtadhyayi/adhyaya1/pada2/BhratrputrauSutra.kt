package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.68 भ्रातृपुत्रौ स्वसृदुहितृभ्याम्: भ्रातृ stays with स्वसृ, and पुत्र with दुहितृ: भ्रातरौ, पुत्रौ. */
object BhratrputrauSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.68", "भ्रातृपुत्रौ स्वसृदुहितृभ्याम्",
    "स्वसृ के साथ भ्रातृ और दुहितृ के साथ पुत्र शेष रहता है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    private val pairs = mapOf(setOf("भ्रातृ", "स्वसृ") to "भ्रातृ", setOf("पुत्र", "दुहितृ") to "पुत्र")
    private fun stays(said: SahaVacana) = pairs[said.padas.map { it.stem }.toSet()]

    override fun matches(context: SahaVacana) = stays(context) != null

    override fun apply(context: SahaVacana) = Shesha(requireNotNull(stays(context)), Linga.PUMS)
}
