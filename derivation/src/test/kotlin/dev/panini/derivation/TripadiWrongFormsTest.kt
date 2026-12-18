package dev.panini.derivation

import dev.panini.core.*
import dev.panini.dhatupatha.DhatuPatha
import kotlin.test.*

/** Forms the tripādī used to get wrong: 8.2.76, 8.2.38, 8.2.19, 8.3.64, 8.3.67, 8.3.68, 8.3.102, and a doubled avagraha. */
class TripadiWrongFormsTest {
    private val krdanta = KrdantaEngine()
    private val subanta = SubantaEngine()
    private val sandhi = SandhiEngine()
    private fun root(upadesha: String) = DhatuPatha.all.first { it.upadesha == upadesha && it.operations.isEmpty() }

    @Test
    fun `kvip leaves the bare root, with 6_4_21 and 7_1_100 to 7_1_102`() {
        fun stem(dhatu: String) = (krdanta.deriveSourceStem(dhatu, "क्विप्") as KrdantaSourceStem.Productive).surface
        assertEquals("गिर्", stem("गॄ"))
        assertEquals("पुर्", stem("पॄ"))
        assertEquals("धुर्", stem("धुर्वीँ"))
    }

    @Test
    fun `8_2_76 lengthens the ik before a pada-final र् of a kvibanta`() {
        fun form(dhatu: String, vibhakti: Vibhakti, vacana: Vacana): String {
            val stem = krdanta.deriveSourceStem(dhatu, "क्विप्") as KrdantaSourceStem.Productive
            val id = stem.derivation.final.terms.first { it.kind == TermKind.DHATU }.sourceDhatuId
            return subanta.derive(SubantaDerivationRequest(stem.surface, vibhakti, vacana, Linga.STRI,
                sourceDhatuId = id, sourceSuffixUpadeshas = setOf("क्विप्"))).final.surface
        }
        assertEquals("गीः", form("गॄ", Vibhakti.PRATHAMA, Vacana.EKAVACANA))
        assertEquals("गीर्भिः", form("गॄ", Vibhakti.TRTIYA, Vacana.BAHUVACANA))
        assertEquals("गीर्षु", form("गॄ", Vibhakti.SAPTAMI, Vacana.BAHUVACANA))
        assertEquals("गिरौ", form("गॄ", Vibhakti.PRATHAMA, Vacana.DVIVACANA))
        assertEquals("पूः", form("पॄ", Vibhakti.PRATHAMA, Vacana.EKAVACANA))
        assertEquals("धूर्भ्याम्", form("धुर्वीँ", Vibhakti.TRTIYA, Vacana.DVIVACANA))
        // A stem given without its dhātu is never assumed to have one.
        assertEquals("गिरः", subanta.derive(SubantaDerivationRequest("गिर्", Vibhakti.PRATHAMA, Vacana.BAHUVACANA, Linga.STRI)).final.surface)
    }

    @Test
    fun `8_2_38 gives the abhyasa of दध् its भष्`() {
        val engine = TingantaEngine()
        fun form(purusha: Purusha, vacana: Vacana, pada: PadaType, lakara: Lakara = Lakara.LAT) = engine.derive(
            TingantaDerivationRequest(dhatu = "धा", gana = DhatuGana.JUHOTYADI, vacana = vacana, purusha = purusha,
                lakara = lakara, pada = pada)).final.surface
        val p = PadaType.PARASMAIPADA
        val a = PadaType.ATMANEPADA
        assertEquals("धत्तः", form(Purusha.PRATHAMA, Vacana.DVIVACANA, p))
        assertEquals("धत्थः", form(Purusha.MADHYAMA, Vacana.DVIVACANA, p))
        assertEquals("अधत्ताम्", form(Purusha.PRATHAMA, Vacana.DVIVACANA, p, Lakara.LANG))
        assertEquals("धत्ते", form(Purusha.PRATHAMA, Vacana.EKAVACANA, a))
        assertEquals("धत्से", form(Purusha.MADHYAMA, Vacana.EKAVACANA, a))
        assertEquals("धद्ध्वे", form(Purusha.MADHYAMA, Vacana.BAHUVACANA, a))
        // Not before a vowel or व्, म्: दधाति, दध्वः.
        assertEquals("दधाति", form(Purusha.PRATHAMA, Vacana.EKAVACANA, p))
        assertEquals("दध्वः", form(Purusha.UTTAMA, Vacana.DVIVACANA, p))
    }

    @Test
    fun `8_2_19 gives ल् for the र् of an upasarga before अय्`() {
        val ay = root("अयँ")
        assertEquals("पलायते", sandhi.joinPrefix("परा", "अयते", ay))
        assertEquals("प्लायते", sandhi.joinPrefix("प्र", "अयते", ay))
        assertEquals("पल्ययते", sandhi.joinPrefix("परि", "अयते", ay))
        assertEquals("परायते", sandhi.joinPrefix("परा", "अयते"))
    }

    @Test
    fun `8_3_64 8_3_67 8_3_68 and 8_3_102 give ष् after an upasarga`() {
        assertEquals("अभितष्ठौ", sandhi.joinPrefix("अभि", "तस्थौ", root("ष्ठा"), abhyasaLength = 2))
        assertEquals("अभितस्थौ", sandhi.joinPrefix("अभि", "तस्थौ", root("ष्ठा")))
        val stambh = root("स्तन्भुँ")
        assertEquals("अभिष्टभ्नाति", sandhi.joinPrefix("अभि", "स्तभ्नाति", stambh))
        assertEquals("प्रतिष्टभ्नाति", sandhi.joinPrefix("प्रति", "स्तभ्नाति", stambh))
        assertEquals("अवष्टभ्नाति", sandhi.joinPrefix("अव", "स्तभ्नाति", stambh, setOf(DerivationalEnvironment.ALAMBANA_AVIDURYA)))
        assertEquals("अवस्तभ्नाति", sandhi.joinPrefix("अव", "स्तभ्नाति", stambh))
        val tap = root("तपँ")
        assertEquals("निष्टपति", sandhi.joinPrefix("निस्", "तपति", tap))
        assertEquals("निस्तपति", sandhi.joinPrefix("निस्", "तपति", tap, setOf(DerivationalEnvironment.ASEVANA)))
    }

    @Test
    fun `two avagrahas at one place are both kept`() {
        assertEquals("स्थाऽऽदिष्वभ्यासेन", sandhi.render(sandhi.join("स्थाऽऽदिषु", "अभ्यासेन")))
        assertEquals("मालाऽऽदीनाञ्च", sandhi.render(sandhi.join("मालाऽऽदीनाम्", "च")))
    }
}
