package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** Stems given by their name alone, where the tradition teaches how they are made, and the desideratives of roots that are one vowel or begin with one. */
class TaughtStemsTest {
    private val engine = SubantaEngine()

    private fun form(stem: String, vibhakti: Vibhakti, vacana: Vacana, linga: Linga) =
        engine.derive(SubantaDerivationRequest(stem, vibhakti, vacana, linga)).final.surface

    /** stem | gender | first singular, first dual, second plural, third singular, third plural, seventh plural */
    @Test fun `stems known by name`() {
        val wrong = """
            सुधी|PUMS|सुधीः सुधियौ सुधियः सुधिया सुधीभिः सुधीषु
            स्वभू|PUMS|स्वभूः स्वभुवौ स्वभुवः स्वभुवा स्वभूभिः स्वभूषु
            ग्रामणी|PUMS|ग्रामणीः ग्रामण्यौ ग्रामण्यः ग्रामण्या ग्रामणीभिः ग्रामणीषु
            खलपू|PUMS|खलपूः खलप्वौ खलप्वः खलप्वा खलपूभिः खलपूषु
            गोपा|PUMS|गोपाः गोपौ गोपः गोपा गोपाभिः गोपासु
            कर्तृ|PUMS|कर्ता कर्तारौ कर्तॄन् कर्त्रा कर्तृभिः कर्तृषु
            पितृ|PUMS|पिता पितरौ पितॄन् पित्रा पितृभिः पितृषु
            गरीयस्|PUMS|गरीयान् गरीयांसौ गरीयसः गरीयसा गरीयोभिः गरीयःसु
            दिश्|STRI|दिक् दिशौ दिशः दिशा दिग्भिः दिक्षु
            तादृश्|PUMS|तादृक् तादृशौ तादृशः तादृशा तादृग्भिः तादृक्षु
            सम्राज्|PUMS|सम्राट् सम्राजौ सम्राजः सम्राजा सम्राड्भिः सम्राट्सु
            गिर्|STRI|गीः गिरौ गिरः गिरा गीर्भिः गीर्षु
            पुर्|STRI|पूः पुरौ पुरः पुरा पूर्भिः पूर्षु
            अमुमुयच्|PUMS|अमुमुयङ् अमुमुयञ्चौ अमुमुईचः अमुमुईचा अमुमुयग्भिः अमुमुयक्षु
            अदमुयच्|PUMS|अदमुयङ् अदमुयञ्चौ अदमुईचः अदमुईचा अदमुयग्भिः अदमुयक्षु
            अदद्र्यच्|PUMS|अदद्र्यङ् अदद्र्यञ्चौ अदद्रीचः अदद्रीचा अदद्र्यग्भिः अदद्र्यक्षु
        """.trimIndent().lines().filter { it.isNotBlank() }.mapNotNull { row ->
            val (stem, linga, forms) = row.split("|")
            val found = listOf(Vibhakti.PRATHAMA to Vacana.EKAVACANA, Vibhakti.PRATHAMA to Vacana.DVIVACANA, Vibhakti.DVITIYA to Vacana.BAHUVACANA,
                Vibhakti.TRTIYA to Vacana.EKAVACANA, Vibhakti.TRTIYA to Vacana.BAHUVACANA, Vibhakti.SAPTAMI to Vacana.BAHUVACANA)
                .joinToString(" ") { (v, n) -> form(stem, v, n, Linga.valueOf(linga)) }
            if (found == forms) null else "$row -> $found"
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `a stem that may be made in two ways is read in each`() {
        fun nominative(stem: String) = engine.readings(SubantaDerivationRequest(stem, Vibhakti.PRATHAMA, Vacana.EKAVACANA)).map { (affix, result) -> affix to result.final.surface }
        assertEquals(listOf("शतृँ" to "धावन्", "मतुँप्" to "धावान्"), nominative("धावत्"))
        assertEquals(listOf("ईयसुँन्" to "भूयान्", null to "भूयः"), nominative("भूयस्"))
        assertEquals(listOf<Pair<String?, String>>("मतुँप्" to "धनवान्"), nominative("धनवत्"))
        assertEquals(listOf<Pair<String?, String>>("मतुँप्" to "धीमान्"), nominative("धीमत्"))
    }

    @Test fun `7_4_48 gives अप् a त्, and 6_4_11 its length`() {
        fun plural(v: Vibhakti) = form("अप्", v, Vacana.BAHUVACANA, Linga.STRI)
        assertEquals(listOf("आपः", "अपः", "अद्भिः", "अद्भ्यः", "अपाम्", "अप्सु"),
            listOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA, Vibhakti.TRTIYA, Vibhakti.PANCHAMI, Vibhakti.SASTHI, Vibhakti.SAPTAMI).map(::plural))
    }

    @Test fun `6_1_2 doubles the syllable of सन् after उङ् and ईङ्, and the second syllable of अक्ष् and ऋक्षि`() {
        fun desiderative(root: String, gana: DhatuGana, pada: PadaType) = TingantaEngine().forms(TingantaDerivationRequest(root, pada = pada, gana = gana, sanadiPratyayas = listOf("सन्")))
        assertEquals(listOf("ऊषिषते"), desiderative("01.1102", DhatuGana.BHVADI, PadaType.ATMANEPADA))
        assertEquals(listOf("ईषिषते"), desiderative("04.0038", DhatuGana.DIVADI, PadaType.ATMANEPADA))
        assertEquals(setOf("अचिक्षिषति", "अचिक्षति"), desiderative("01.0742", DhatuGana.BHVADI, PadaType.PARASMAIPADA).toSet())
        assertEquals(listOf("ऋचिक्षयिषति"), desiderative("05.0038", DhatuGana.SVADI, PadaType.PARASMAIPADA))
    }
}
