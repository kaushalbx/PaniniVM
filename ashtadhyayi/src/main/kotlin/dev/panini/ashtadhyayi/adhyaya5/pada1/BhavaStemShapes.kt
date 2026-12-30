package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.*

private val ik = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR)

/** 5.1.131: the stem ends in an इक्, and a light syllable (1.4.10, 1.4.11) comes before it: शुचि, मुनि, पटु. */
internal fun endsInIkAfterLaghu(stem: DerivationTerm): Boolean {
    val sounds = stem.varnas
    if (sounds.lastOrNull() !in ik) return false
    val before = sounds.dropLast(1).indexOfLast { it is Svara }
    return before >= 0 && sounds.lastIndex - before == 2 && dev.panini.ashtadhyayi.adhyaya1.pada4.HrasvamLaghuSutra.names(sounds, before)
}

/** 5.1.132: य् stands next to the last sound, and the vowel before the last of three or more is heavy: रमणीय. */
internal fun endsLikeRamaniya(stem: DerivationTerm): Boolean {
    val sounds = stem.varnas
    val vowels = sounds.indices.filter { sounds[it] is Svara }
    if (vowels.size < 3 || sounds.last() != Svara.A || sounds[sounds.lastIndex - 1] != Vyanjana.YA) return false
    val upottama = vowels[vowels.size - 2]
    return dev.panini.ashtadhyayi.adhyaya1.pada4.DirghamCaSutra.isGuru(sounds, upottama)
}
