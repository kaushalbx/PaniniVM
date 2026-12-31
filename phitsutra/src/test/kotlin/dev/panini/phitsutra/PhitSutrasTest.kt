package dev.panini.phitsutra

import dev.panini.core.Linga
import dev.panini.phitsutra.PhitArtha.*
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals

/** The examples of the Siddhāntakaumudī, and of the Kāśikā where it cites a Phiṭsūtra. An accent is written as the numbers of its vowels, from 1, with s for svarita and 0 for none. */
class PhitSutrasTest {
    private fun check(expected: String, text: String, vararg arthas: PhitArtha, linga: Linga? = null, chandas: Boolean = false) {
        val results = PhitSutras.accentsOf(PhitWord(text, setOfNotNull(linga), arthas.toSet(), chandas))
        val said = results.joinToString("|") { (svara) -> (svara.udatta.map { "${it + 1}" } + svara.svarita.map { "s${it + 1}" }).ifEmpty { listOf("0") }.joinToString("+") }
        val found = said + " " + results.first().sutra.number
        if (found != expected) wrong += "$text: $expected, not $found"
    }

    private val wrong = mutableListOf<String>()

    @AfterTest fun `nothing is wrong`() = assertEquals(emptyList(), wrong)

    private val f = Linga.STRI
    private val n = Linga.NAPUMSAKA

    @Test fun `every sutra of the text stands in its order`() {
        assertEquals(87, PhitSutras.sutras.size)
        assertEquals(listOf(23, 26, 19, 19), PhitSutras.sutras.groupBy { it.pada }.map { it.value.size })
        assertEquals((1..19).map { "4.$it" }, PhitSutras.sutras.filter { it.pada == 4 }.map { it.number })
    }

    @Test fun `the first pada`() {
        check("2 1.1", "उच्चैस्")
        check("3 1.2", "पाटला", PATALA_APALANKA_AMBA_SAGARA, linga = f)
        check("4 1.2", "आरग्वध", PATALA_APALANKA_AMBA_SAGARA)
        check("3 1.2", "समुद्र", PATALA_APALANKA_AMBA_SAGARA)
        check("2 1.3", "गेह", GEHA, linga = n); check("1 1.3", "शाला", GEHA, linga = f)
        check("2 1.4", "गुद", SVANGA); check("1 2.20", "गुदा", SVANGA, linga = f)
        check("3 1.5", "अन्तर्धा", linga = f); check("2 1.5", "छाया", linga = f); check("2 1.5", "माया", linga = f); check("2 1.5", "जाया", linga = f)
        check("2 3.13", "क्षत्रिय")
        check("2 1.6", "नख", SVANGA); check("2 1.6", "उखा", KRTRIMA, linga = f); check("2 1.6", "सुख", linga = n); check("2 1.6", "दुःख", linga = n)
        check("1 2.6", "मुख", SVANGA, linga = n); check("1 2.20", "शिखा", linga = f)
        check("3 1.7", "बंहिष्ठ"); check("4 1.7", "संवत्सर"); check("3 1.7", "सप्तति", SANKHYA, linga = f); check("4 1.7", "चत्वारिंशत्", SANKHYA, linga = f)
        check("3 1.8", "दक्षिण", SADHU); check("1 2.19", "दक्षिण", SARVANAMAN); check("1 2.19", "दक्षिण")
        check("1|3 1.9", "दक्षिण", SVANGA); check("1|3 1.10", "दक्षिण", chandas = true)
        check("2 1.11", "कृष्ण", VARNA); check("1 2.10", "कृष्ण", VARNA, MRGA); check("2|1 1.12", "कृष्ण", NAMADHEYA)
        check("1|2 1.13", "गौर", VARNA)
        check("3 1.14", "अङ्गुष्ठ", SVANGA, chandas = true); check("2 3.3", "अङ्गुष्ठ", SVANGA); check("1 1.14", "वशा", linga = f); check("2 1.14", "वशा", linga = f, chandas = true)
        check("2|1 1.15", "पृष्ठ", SVANGA, linga = n)
        check("3 1.16", "अर्जुन", TRNA); check("1 2.19", "अर्जुन")
        check("2 1.17", "अर्य", SVAMIN); check("1 3.13", "अर्य")
        check("2 1.18", "आशा", linga = f); check("1 1.18", "आशा", DISH, linga = f)
        check("4 1.19", "अनुराधा", NAKSHATRA, linga = f); check("1 2.20", "कृत्तिका", NAKSHATRA, linga = f)
        check("2 1.21", "घृत", linga = n); check("2 1.21", "अष्टन्", SANKHYA)
        check("2 1.22", "ज्येष्ठ", VAYAS); check("3 1.22", "कनिष्ठ", VAYAS)
        check("s2|2 1.23", "तिष्य", NAKSHATRA)
    }

    @Test fun `the second pada`() {
        check("1 2.26", "तनु", linga = f); check("1 2.20", "मल्लिका", linga = f)
        check("1 2.3", "वन", linga = n); check("2 1.1", "सर्पिस्", linga = n); check("1 2.3", "कुमुद", linga = n)
        check("1 2.4", "कुश", TRNA); check("1 2.23", "माष", DHANYA)
        check("1 2.5", "पञ्चन्", SANKHYA); check("1 2.5", "चतुर्", SANKHYA)
        check("1 2.6", "कर्ण", SVANGA); check("1 2.6", "विश्व", SARVANAMAN)
        check("1 2.7", "काक", PRANIN); check("1 2.7", "वृक", PRANIN)
        check("2 2.8", "कन्दुक", KRTRIMA); check("1 2.9", "वरुण"); check("1 2.26", "स्वसृ"); check("1 2.9", "पीवन्")
        check("1 2.10", "एत", VARNA); check("1 2.26", "शिति", VARNA); check("1 2.10", "हरित्", VARNA)
        check("1 2.26", "मुनि", TACCHILYA)
        check("1 2.12", "अक्ष"); check("2 1.1", "अक्ष", DEVANA)
        check("1 2.13", "अर्ध"); check("2 1.1", "अर्ध", SAMA, linga = n)
        check("1 2.14", "सरल", PITADRU); check("1 2.15", "ग्राम")
        check("1 2.16", "चञ्चा", LUP_UPAMEYA); check("2 1.1", "व्याघ्र", LUP_UPAMEYA); check("2 1.1", "ताल", LUP_UPAMEYA, VRKSHA)
        check("1 2.18", "आङ्ग", RAJAN); check("2 1.1", "अङ्ग", RAJAN)
        check("2 2.19", "कल्याण"); check("2 2.19", "कोलाहल")
        check("1 2.26", "श्येनी", VARNA, linga = f); check("1 2.20", "तरक्षु")
        check("2 2.21", "कुक्कुट", SHAKUNI); check("2 2.21", "तित्तिरि", SHAKUNI)
        check("3 1.1", "वसन्त", RTU); check("4 1.1", "कृकलास", PRANIN)
        check("1 2.23", "राजमाष", DHANYA); check("1 2.24", "केकय", JANAPADA)
        check("3|2 2.25", "पलल"); check("1 2.19", "एकल"); check("2 1.1", "मल्ल")
        check("1 2.26", "कृषि", linga = f)
    }

    @Test fun `the third pada`() {
        check("2 3.3", "ललाट", SVANGA); check("2 2.19", "कपोल", SVANGA)
        check("2 3.13", "मलय"); check("1|2 3.8", "मकर")
        check("2 3.13", "शीतन्या", SHAKA); check("2 3.5", "शतपुष्पा", SHAKA)
        check("2 3.6", "पादप"); check("2 3.6", "आतप"); check("2 3.7", "धमनि", linga = f); check("2 3.7", "विपणि", linga = f); check("2 3.7", "अयुत")
        check("1|2 3.8", "काशी", linga = f); check("1|2 3.10", "कर्दम"); check("1|2 3.10", "गान्धारि")
        check("1|2|4 3.11", "सुगन्धितेजन"); check("1|2 3.12", "राजादनफल", linga = n)
        check("2 3.13", "वलय"); check("2 3.13", "कुलाय")
        check("2|1 3.14", "सनाथ")
        check("3|2 3.15", "उदुम्बर"); check("2|3 3.16", "साङ्काश्य")
        check("1|2 3.17", "हलीषा", linga = f); check("1 3.18", "हृदय", SVANGA, linga = n); check("1 3.18", "हिरण्य", linga = n)
        check("1 3.19", "महिषी", JAYA, linga = f); check("1 3.19", "आषाढा", ISHTAKA, linga = f)
    }

    @Test fun `the fourth pada`() {
        check("1|2|3 4.1", "शकटि", linga = f); check("1|2|3 4.2", "गोष्ठज", NAMADHEYA)
        check("1|2|4 4.3", "पारावत", PRANIN)
        check("2|3|4 4.4", "धूम्रजानु"); check("1|3|4 4.4", "मुञ्जकेश"); check("1|3 4.4", "कालवाल"); check("2|3|4 4.4", "स्थालीपाक")
        check("1|2|3|4 4.5", "हरिकेश", chandas = true)
        check("s1 4.6", "स्वर्"); check("s1 4.7", "न्यर्बुद"); check("s2 4.8", "कन्या", linga = f); check("s3 4.8", "मनुष्य"); check("s2 4.9", "बिल्व", chandas = true)
        check("0 4.10", "सम", SARVANAMAN); check("0 4.10", "सिम", SARVANAMAN); check("2 4.11", "सिम", SARVANAMAN, ATHARVANA)
        check("1 4.12", "स्वाहा", NIPATA); check("1 4.13", "परि", UPASARGA, NIPATA); check("2 1.1", "अभि", UPASARGA, NIPATA)
        check("2 4.14", "सह", NIPATA); check("0 4.16", "च", NIPATA)
        check("0 4.17", "यथा", NIPATA, PADANTA); check("1 4.12", "यथा", NIPATA)
        check("4 4.18", "पटुपटु", PRAKARA); check("1 4.19", "प्रप्र", UPASARGA, DVIRUKTA)
    }
}
