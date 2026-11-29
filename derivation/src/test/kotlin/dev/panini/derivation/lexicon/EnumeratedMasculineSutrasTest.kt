package dev.panini.linganushasanam

import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.core.Linga
import dev.panini.linganushasanam.sutras.DhvajaGajaMunjaPunjaSutra
import dev.panini.linganushasanam.sutras.HastaKuntaAntaVataVrataDutaSutra
import dev.panini.linganushasanam.sutras.HradaKandaKundaBudbudaSabdaSutra
import dev.panini.linganushasanam.sutras.PallavaPalvalaKapharephaSutra
import dev.panini.linganushasanam.sutras.RsiRasiDrtiGranthiKrimiDhvaniSutra
import dev.panini.linganushasanam.sutras.SandaMandaKarandaSutra
import dev.panini.linganushasanam.sutras.VamsaAmsaPurodasaSutra
import dev.panini.linganushasanam.sutras.ArghaPathiMathiRbhuksiSutra
import dev.panini.linganushasanam.sutras.SarathiAtithiKuksiSutra
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class EnumeratedMasculineSutrasTest {
    @Test
    fun `canonical enumerations assign masculine with exact rule provenance`() {
        val expected = mapOf(
            "ऋषि" to "109", "राशि" to "109", "दृति" to "109", "ग्रन्थि" to "109",
            "क्रिमि" to "109", "ध्वनि" to "109", "बलि" to "109", "कौलि" to "109",
            "मौलि" to "109", "रवि" to "109", "कवि" to "109", "कपि" to "109", "मुनि" to "109",
            "ध्वज" to "110", "गज" to "110", "मुञ्ज" to "110", "पुञ्ज" to "110",
            "हस्त" to "111", "कुन्त" to "111", "अन्त" to "111", "वात" to "111",
            "व्रात" to "111", "दूत" to "111", "धूत" to "111", "सूत" to "111",
            "चूत" to "111", "मुहूर्त" to "111",
            "षण्ड" to "112", "मण्ड" to "183", "करण्ड" to "112", "भरण्ड" to "112",
            "वरण्ड" to "112", "तुण्ड" to "112", "गण्ड" to "112", "मुण्ड" to "112",
            "पाषण्ड" to "112", "शिखण्ड" to "112",
            "वंश" to "113", "अंश" to "113", "पुरोडाश" to "113",
            "हृद" to "114", "कन्द" to "114", "कुन्द" to "114", "बुद्बुद" to "114", "शब्द" to "114",
            "अर्ध" to "115", "पथि" to "115", "मथि" to "115", "ऋभुक्षि" to "115",
            "स्तम्ब" to "115", "नितम्ब" to "115", "पूग" to "115",
            "पल्लव" to "116", "पल्वल" to "116", "कफ" to "116", "रेफ" to "116",
            "कटाह" to "116", "निर्व्यूह" to "116", "मठ" to "116", "मणि" to "116",
            "तरङ्ग" to "116", "तुरङ्ग" to "116", "गन्ध" to "116",
            "मृदङ्ग" to "116", "सङ्ग" to "116", "समुद्ग" to "116", "पुङ्ख" to "116",
            "सारथि" to "117", "अतिक्षि" to "117", "कुक्षि" to "117", "वस्ति" to "117",
            "पाणि" to "117", "अञ्जलि" to "117",
            "भृत्र" to "156", "अमित्र" to "156", "छात्र" to "156", "पुत्र" to "156",
            "मन्त्र" to "156", "वृत्र" to "156", "मेढ" to "156", "उष्ट्र" to "156",
        )
        for ((stem, rule) in expected) {
            val entry = PaninianPratipadikaLexicon.findPratipadika(stem)!!
            val expectedLingas = when (stem) {
                "मण्ड" -> setOf(Linga.PUMS, Linga.NAPUMSAKA)
                "मणि", "वस्ति" -> setOf(Linga.STRI, Linga.PUMS)
                else -> setOf(Linga.PUMS)
            }
            assertEquals(expectedLingas, entry.linga, stem)
            val expectedRule = when (stem) {
                "मण्ड" -> "181"
                "मणि", "वस्ति" -> "172"
                else -> rule
            }
            assertEquals(setOf(expectedRule), entry.lingaRuleIds, stem)
        }
    }

    @Test
    fun `enumerated rules reject similar but unlisted stems`() {
        val rules = listOf(
            RsiRasiDrtiGranthiKrimiDhvaniSutra,
            DhvajaGajaMunjaPunjaSutra,
            HastaKuntaAntaVataVrataDutaSutra,
            SandaMandaKarandaSutra,
            VamsaAmsaPurodasaSutra,
            HradaKandaKundaBudbudaSabdaSutra,
            ArghaPathiMathiRbhuksiSutra,
            PallavaPalvalaKapharephaSutra,
            SarathiAtithiKuksiSutra,
        )
        for (stem in listOf("गजक", "कविता", "शब्दिन्", "सङ्गत", "अंशक", "अतिथिका")) {
            assertFalse(rules.any { it.matches(LingaRuleContext(stem)) }, stem)
        }
    }
}
