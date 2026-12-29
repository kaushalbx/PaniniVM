package dev.panini.vyakaranam.parser

import dev.panini.ganapatha.ChadiGana
import dev.panini.ganapatha.SvaradiGana

/** Indeclinables from the Gaṇapāṭha, so a bare word needs no reserved token (1.1.37, 1.4.57). */
internal object GanaAvyaya {
    private val listed = (SvaradiGana.members + ChadiGana.members).map { it.text }.toSet()

    /** 1.1.38 तद्धितश्चासर्वविभक्तिः: these तसिल् forms govern the accusative by the vārttika on 2.3.2. */
    private val taddhita = setOf("परितः", "अभितः", "सर्वतः", "उभयतः",
        // 5.3.7–5.3.15: places and times in त्रल्, ह, अत् and दा that the gaṇas do not list.
        "अत्र", "यत्र", "तत्र", "कुत्र", "सर्वत्र", "अन्यत्र", "एकत्र", "बहुत्र", "उभयत्र", "इह", "क्व", "यतः", "ततः", "कुतः", "अतः", "इतः",
        "सर्वदा", "एकदा", "अन्यदा", "कदा", "यदा", "तदा")

    /** 1.1.41 अव्ययीभावश्च: यथासङ्ख्यम् (2.1.6, the word of 1.3.10). */
    private val avyayibhava = setOf("यथासङ्ख्यम्")

    /** The gaṇa lists the stem नमस्, उच्चैस्; the written pada ends in visarga. */
    fun isAvyaya(word: String): Boolean = word in listed || word in taddhita || word in avyayibhava ||
        (word.endsWith("ः") && word.dropLast(1) + "स्" in listed)
}
