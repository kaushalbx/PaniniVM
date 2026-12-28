package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.74 आतो मनिन्क्वनिब्वनिपश्च: सुदामन्, सुधीवन्, भूरिदावन्, कीलालपा; which of the four a text has is for the text to say. */
object AtoManinSutra : KrtAffixSutra(
    "3.2.74", "आतो मनिन्क्वनिब्वनिपश्च",
    "छन्द में सुबन्त उपपद रहते आकारान्त से मनिन्, क्वनिप्, वनिप् और विच् होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("मनिँन्", "क्वनिँप्", "वनिँप्", "विच्"), bars = setOf("3.2.3", "3.2.4"),
) {
    override fun applies(it: KrtAsk) = (it.upapada != null || it.pres.isNotEmpty()) && it.says(CHANDAS) && it.endsInA

    /** अश्व + स्था + मनिन्, with त् for स् (Kāśikā). */
    override fun readyForm(ask: KrtAsk): String? = if (ask.up("अश्व") && ask.root("स्था")) "अश्वत्थामन्" else null
}
