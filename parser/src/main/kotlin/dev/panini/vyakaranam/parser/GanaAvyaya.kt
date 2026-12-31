package dev.panini.vyakaranam.parser

import dev.panini.ganapatha.ChadiGana
import dev.panini.ganapatha.SvaradiGana

/** Indeclinables from the Gaṇapāṭha, so a bare word needs no reserved token (1.1.37, 1.4.57). */
internal object GanaAvyaya {
    private val listed = (SvaradiGana.members + ChadiGana.members).map { it.text }.toSet()

    /** 1.1.38 तद्धितश्चासर्वविभक्तिः: these तसिल् forms govern the accusative by the vārttika on 2.3.2. */
    private val taddhita = setOf("परितः", "अभितः", "सर्वतः", "उभयतः",
        // 8.1.7 उपर्यध्यधसः सामीप्ये, which the same vārttika names.
        "उपर्युपरि", "अध्यधि", "अधोऽधः",
        // 5.3.7–5.3.15: places and times in त्रल्, ह, अत् and दा that the gaṇas do not list.
        "अत्र", "यत्र", "तत्र", "कुत्र", "सर्वत्र", "अन्यत्र", "एकत्र", "बहुत्र", "उभयत्र", "इह", "क्व", "यतः", "ततः", "कुतः", "अतः", "इतः",
        "सर्वदा", "एकदा", "अन्यदा", "कदा", "यदा", "तदा") +
        // 5.3.27–5.3.41: quarters, places and times in अस्ताति, अतसुच्, आति, एनप् and the forms the sūtras give whole (उपर्युपरिष्टात्, पश्चात्, पूर्वाधरावराणामसि पुरधवश्चैषाम्).
        setOf("उपरि", "उपरिष्टात्", "पश्चात्", "पुरः", "अधः", "अवः", "पुरस्तात्", "अधस्तात्", "अवस्तात्", "अवरस्तात्", "परस्तात्", "दक्षिणतः", "उत्तरतः", "परतः", "अवरतः",
            "दक्षिणात्", "उत्तरात्", "अधरात्", "दक्षिणेन", "उत्तरेण", "अधरेण", "दक्षिणा", "उत्तरा", "दक्षिणाहि", "उत्तराहि") +
        // Nipātas the sūtras name (8.1.48 किंवृत्तं च चिदुत्तरम्, 8.1.57 चनचिदिव…): कः चित्, कः चन "someone".
        setOf("चित्", "चन")

    /**
     * 1.1.41 अव्ययीभावश्च, for the compounds of 2.1.6 in everyday use: यथासङ्ख्यम् (the word of 1.3.10), यथाशक्ति "as far as one can", and प्रति- for
     * each of a kind (वीप्सा). A word in अ ends in अम् (2.4.83), रात्रि and शक्ति keep their short इ, and अहन् gives प्रत्यहम् (5.4.109, 6.4.144).
     */
    private val avyayibhava = setOf("यथासङ्ख्यम्", "यथाशक्ति", "यथाविधि", "यथाक्रमम्", "यथाकालम्", "यथासुखम्",
        "प्रतिदिनम्", "प्रतिदिवसम्", "प्रत्यहम्", "प्रतिरात्रि", "प्रतिक्षणम्", "प्रतिमासम्", "प्रतिपक्षम्", "प्रतिवर्षम्", "प्रतिसंवत्सरम्", "प्रतिगृहम्", "प्रतिपदम्")

    /** The gaṇa lists the stem नमस्, उच्चैस्; the written pada ends in visarga. */
    fun isAvyaya(word: String): Boolean = word in listed || word in taddhita || word in avyayibhava ||
        // कुतस् is the word as 5.3.7 gives it, before its स् becomes a visarga.
        (word.endsWith("स्") && word.dropLast(2) + "ः" in taddhita) ||
        (word.endsWith("ः") && word.dropLast(1) + "स्" in listed)
}
