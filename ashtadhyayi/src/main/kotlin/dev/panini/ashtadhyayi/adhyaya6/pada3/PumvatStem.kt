package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** What a feminine stem in टाप्, ङीप् or ङीष् was before the affix came: दर्शनीय, पटु (4.1.44), and श्येत, एत (4.1.39). */
internal fun inMasculine(stem: List<Varna>): List<Varna> = when {
    stem.toDevanagari() in colours -> colours.getValue(stem.toDevanagari()).toVarnas()
    stem.lastOrNull() == Svara.AA -> stem.dropLast(1) + Svara.A
    stem.lastOrNull() == Svara.II && stem.getOrNull(stem.size - 2) == Vyanjana.VA && stem.getOrNull(stem.size - 3) is Vyanjana -> stem.dropLast(2) + Svara.U
    stem.lastOrNull() == Svara.II -> stem.dropLast(1) + Svara.A
    else -> stem
}

private val colours = mapOf("एनी" to "एत", "श्येनी" to "श्येत", "हरिणी" to "हरित", "रोहिणी" to "रोहित", "लोहिनी" to "लोहित")
