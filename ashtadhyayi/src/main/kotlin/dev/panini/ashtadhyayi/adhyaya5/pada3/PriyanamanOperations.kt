package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Svara

/** The affixes of 5.3.78–5.3.80, before which a name is cut short. */
internal object PriyanamanOperations {
    val taught = setOf("5.3.78", "5.3.79", "5.3.80")
}

/** How many sounds of a name stay when it is cut after its [nth] vowel; a second vowel that is a diphthong goes too (vārttika: उपेन्द्रदत्त, उपड). */
internal fun DerivationTerm.keptBefore(nth: Int): Int {
    val at = varnas.withIndex().filter { it.value is Svara }.getOrNull(nth - 1)?.index ?: return varnas.size
    return if (varnas[at] in setOf(Svara.E, Svara.AI, Svara.O, Svara.AU)) at else at + 1
}
