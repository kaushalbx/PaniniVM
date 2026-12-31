package dev.panini.unadipatha

import dev.panini.dhatupatha.Dhatu
import dev.panini.unadipatha.adhyaya1.UnadiAdhyaya1Registry
import dev.panini.unadipatha.adhyaya2.UnadiAdhyaya2Registry
import dev.panini.unadipatha.adhyaya3.UnadiAdhyaya3Registry
import dev.panini.unadipatha.adhyaya4.UnadiAdhyaya4Registry
import dev.panini.unadipatha.adhyaya5.UnadiAdhyaya5Registry

object UnadiPatha {
    val sourceSutras: List<UnadiPathaEntry> get() = UnadiPathaCatalog.sutras

    /** A rule for every sūtra of the source text, in its order. */
    val modeledSourceSutras: List<UnadiSutra> = listOf(
        UnadiAdhyaya1Registry.modeledSutras,
        UnadiAdhyaya2Registry.modeledSutras,
        UnadiAdhyaya3Registry.modeledSutras,
        UnadiAdhyaya4Registry.modeledSutras,
        UnadiAdhyaya5Registry.modeledSutras,
    ).flatten()

    val sutras: List<UnadiSutra> get() = modeledSourceSutras

    val executableSutras: List<UnadiSutra> get() = modeledSourceSutras

    fun findSamjna(dhatu: Dhatu, pratyaya: String): List<UnadiMatch> = executableSutras.flatMap { it.matchesFor(dhatu, pratyaya) }

    fun findByWord(word: String): List<UnadiMatch> = executableSutras.flatMap { it.matchesOf(word) }
}
