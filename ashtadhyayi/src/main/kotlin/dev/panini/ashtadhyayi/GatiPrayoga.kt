package dev.panini.ashtadhyayi

/** Where a गति or upasarga stands in a sentence: the places of the two words, counted from 0. */
data class GatiPrayoga(val prefixAt: Int, val verbAt: Int, val chandas: Boolean = false)
