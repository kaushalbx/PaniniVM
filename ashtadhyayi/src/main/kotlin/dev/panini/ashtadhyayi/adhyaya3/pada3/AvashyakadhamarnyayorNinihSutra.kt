package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.170 आवश्यकाधमर्ण्ययोर्णिनिः: अवश्यंकारी, शतंदायी. */
object AvashyakadhamarnyayorNinihSutra : KrtAffixSutra(
    "3.3.170", "आवश्यकाधमर्ण्ययोर्णिनिः",
    "आवश्यक और ऋण अर्थ में कर्ता में णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("णिनिँ"), bars = setOf("*"),
) {
    override fun applies(it: KrtAsk) = (it.says(DerivationalEnvironment.AVASHYAKA) || it.says(DerivationalEnvironment.ADHAMARNYA))
    /** मयूरव्यंसकादि (2.1.72): the word before it keeps its म्. */
    override fun upapadaForm(ask: KrtAsk) = ask.upapada?.let { if (ask.karman) it + "म्" else it }
}
