package dev.panini.vyakaranam.parser

import dev.panini.ganapatha.ChadiGana
import dev.panini.ganapatha.SvaradiGana

/** Indeclinables from the Gaṇapāṭha, so a bare word needs no reserved token (1.1.37, 1.4.57). */
internal object GanaAvyaya {
    private val listed = (SvaradiGana.members + ChadiGana.members).map { it.text }.toSet()

    /** 1.1.38 तद्धितश्चासर्वविभक्तिः: these तसिल् forms govern the accusative by the vārttika on 2.3.2. */
    private val taddhita = setOf("परितः", "अभितः", "सर्वतः", "उभयतः")

    /** 1.1.41 अव्ययीभावश्च: यथासङ्ख्यम् (2.1.6, the word of 1.3.10). */
    private val avyayibhava = setOf("यथासङ्ख्यम्")

    /** The gaṇa lists the stem नमस्, उच्चैस्; the written pada ends in visarga. */
    fun isAvyaya(word: String): Boolean = word in listed || word in taddhita || word in avyayibhava ||
        (word.endsWith("ः") && word.dropLast(1) + "स्" in listed)
}
