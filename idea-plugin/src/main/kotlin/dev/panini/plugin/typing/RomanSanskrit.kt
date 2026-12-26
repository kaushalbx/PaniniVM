package dev.panini.plugin.typing

/**
 * Sanskrit between Roman letters and Devanāgarī. Typing follows Harvard-Kyoto (rAma, kRSNa, saMskRta), and the letters of IAST are
 * read as well (rāma, kṛṣṇa). ~ is the nasal mark of an upadeśa (su~ सुँ), | a daṇḍa and || a double one.
 */
object RomanSanskrit {
    private const val VIRAMA = '्'

    // Independent letter and the sign it takes after a consonant.
    private val vowels = linkedMapOf(
        "a" to ("अ" to ""), "A" to ("आ" to "ा"), "i" to ("इ" to "ि"), "I" to ("ई" to "ी"), "u" to ("उ" to "ु"), "U" to ("ऊ" to "ू"),
        "R" to ("ऋ" to "ृ"), "RR" to ("ॠ" to "ॄ"), "lR" to ("ऌ" to "ॢ"), "e" to ("ए" to "े"), "ai" to ("ऐ" to "ै"), "o" to ("ओ" to "ो"), "au" to ("औ" to "ौ"),
    )
    private val consonants = linkedMapOf(
        "k" to "क", "kh" to "ख", "g" to "ग", "gh" to "घ", "G" to "ङ", "c" to "च", "ch" to "छ", "j" to "ज", "jh" to "झ", "J" to "ञ",
        "T" to "ट", "Th" to "ठ", "D" to "ड", "Dh" to "ढ", "N" to "ण", "t" to "त", "th" to "थ", "d" to "द", "dh" to "ध", "n" to "न",
        "p" to "प", "ph" to "फ", "b" to "ब", "bh" to "भ", "m" to "म", "y" to "य", "r" to "र", "l" to "ल", "v" to "व",
        "z" to "श", "S" to "ष", "s" to "स", "h" to "ह", "L" to "ळ",
    )
    private val marks = mapOf("M" to "ं", "H" to "ः", "~" to "ँ", "'" to "ऽ", "||" to "॥", "|" to "।")

    private val iast = linkedMapOf(
        "ā" to "A", "ī" to "I", "ū" to "U", "ṝ" to "RR", "ṛ" to "R", "ḷ" to "lR", "ṅ" to "G", "ñ" to "J", "ṭ" to "T", "ḍ" to "D", "ṇ" to "N",
        "ś" to "z", "ṣ" to "S", "ṃ" to "M", "ṁ" to "M", "ḥ" to "H",
    )

    /** Whether typing [char] belongs to a Roman word. */
    fun isRoman(char: Char): Boolean = char in 'a'..'z' || char in 'A'..'Z' || char == '~' || char == '|'

    fun toDevanagari(roman: String): String = buildString {
        val text = iast.entries.fold(roman) { done, (from, to) -> done.replace(from, to) }
        var at = 0
        var afterConsonant = false
        while (at < text.length) {
            val vowel = longest(text, at, vowels.keys)
            // lR is a vowel, but l alone is not, so the longer of the two readings is taken.
            val consonant = longest(text, at, consonants.keys)
            when {
                vowel != null && vowel.length >= (consonant?.length ?: 0) -> {
                    val (letter, sign) = vowels.getValue(vowel)
                    if (afterConsonant) { deleteAt(length - 1); append(sign) } else append(letter)
                    afterConsonant = false
                    at += vowel.length
                }
                consonant != null -> {
                    append(consonants.getValue(consonant)).append(VIRAMA)
                    afterConsonant = true
                    at += consonant.length
                }
                else -> {
                    val mark = longest(text, at, marks.keys)
                    append(mark?.let(marks::getValue) ?: text[at].toString())
                    afterConsonant = false
                    at += mark?.length ?: 1
                }
            }
        }
    }

    private fun longest(text: String, at: Int, keys: Collection<String>): String? =
        keys.filter { text.startsWith(it, at) }.maxByOrNull(String::length)

    /** What was typed to give the bare consonant [letter], so that a vowel typed after it joins it. */
    fun consonantKey(letter: Char): String? = consonants.entries.firstOrNull { it.value == letter.toString() }?.key

    /** [devanagari] in IAST; anything else stays as it is. */
    fun toIast(devanagari: String): String = buildString {
        devanagari.forEachIndexed { index, char ->
            val letter = char.toString()
            consonants.entries.firstOrNull { it.value == letter }?.let { (key, _) ->
                append(iastOf(key))
                val next = devanagari.getOrNull(index + 1)
                if (next != VIRAMA && vowels.values.none { it.second == next?.toString() }) append('a')
                return@forEachIndexed
            }
            vowels.entries.firstOrNull { it.value.first == letter || it.value.second == letter }?.let { append(iastOf(it.key)); return@forEachIndexed }
            when (char) {
                VIRAMA -> Unit
                'ं' -> append('ṃ')
                'ः' -> append('ḥ')
                'ँ' -> append('̐')
                'ऽ' -> append('\'')
                in '०'..'९' -> append('0' + (char - '०'))
                else -> append(char)
            }
        }
    }

    private fun iastOf(key: String): String = when (key) {
        "Th" -> "ṭh"
        "Dh" -> "ḍh"
        "L" -> "ḻ"
        else -> iast.entries.firstOrNull { it.value == key }?.key ?: key
    }

    /** [devanagari] in plain Latin letters, to search by: क्षेत्र is found by ksetra. */
    fun toPlainLatin(devanagari: String): String = java.text.Normalizer.normalize(toIast(devanagari), java.text.Normalizer.Form.NFD)
        .filter { it.code < 128 }
}
