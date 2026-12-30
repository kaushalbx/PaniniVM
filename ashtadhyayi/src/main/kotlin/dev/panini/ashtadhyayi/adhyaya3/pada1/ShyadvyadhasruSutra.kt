package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.141 श्याऽऽद्व्यधास्रुसंस्र्वतीणवसाऽवहृलिहश्लिषश्वसश्च: अवश्यायः, दायः, व्याधः, आस्रावः, संस्रावः, अत्यायः, अवसायः, अवहारः, लेहः, श्लेषः, श्वासः. */
object ShyadvyadhasruSutra : KrtAffixSutra(
    "3.1.141", "श्याऽऽद्व्यधास्रुसंस्र्वतीणवसाऽवहृलिहश्लिषश्वसश्च",
    "श्यै, आकारान्त, व्यध्, आस्रु, संस्रु, अति-इ, अव-सो, अव-हृ, लिह्, श्लिष्, श्वस् से ण होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण"), bars = setOf("3.1.136"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && !it.nic && (it.root("श्यै", "व्यध्", "लिह्", "श्लिष्", "श्वस्") || it.endsInA && it.pres.isEmpty() && !it.root("गै") || it.root("स्रु") && it.pre in setOf("आङ्", "सम्") || it.id == "02.0040" && it.pre == "अति" || it.root("सो") && it.pre == "अव" || it.root("हृ") && it.pre == "अव")
}
