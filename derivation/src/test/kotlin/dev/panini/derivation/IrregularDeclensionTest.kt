package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.SupAffix
import kotlin.test.Test
import kotlin.test.assertEquals

/** Whole declensions of the words that have sūtras of their own, against the forms of the Kāśikā and the Siddhāntakaumudī. */
class IrregularDeclensionTest {
    private val engine = SubantaEngine()

    /** The 21 forms in the order of 4.1.2, one line for each case; a hyphen where the word has no such number. */
    private fun check(word: String, linga: Linga, table: String) {
        val expected = table.trimIndent().lines().flatMap { it.trim().split(Regex("\\s+")) }
        assertEquals(21, expected.size, word)
        val wrong = SupAffix.entries.zip(expected).filter { (_, form) -> form != "-" }.mapNotNull { (sup, form) ->
            val got = runCatching { engine.derive(SubantaDerivationRequest(word, sup.vibhakti, sup.vacana, linga)).final.surface }.getOrElse { "${it.message}" }
            if (got == form) null else "$word + ${sup.upadesha}: $got, not $form"
        }
        assertEquals(emptyList(), wrong)
    }

    @Test fun `asmad and yushmad are the same in every gender`() = Linga.entries.forEach { linga ->
        check("अस्मद्", linga, """
            अहम् आवाम् वयम्
            माम् आवाम् अस्मान्
            मया आवाभ्याम् अस्माभिः
            मह्यम् आवाभ्याम् अस्मभ्यम्
            मत् आवाभ्याम् अस्मत्
            मम आवयोः अस्माकम्
            मयि आवयोः अस्मासु""")
        check("युष्मद्", linga, """
            त्वम् युवाम् यूयम्
            त्वाम् युवाम् युष्मान्
            त्वया युवाभ्याम् युष्माभिः
            तुभ्यम् युवाभ्याम् युष्मभ्यम्
            त्वत् युवाभ्याम् युष्मत्
            तव युवयोः युष्माकम्
            त्वयि युवयोः युष्मासु""")
    }

    @Test fun `bhis is ais after the pronouns but not after idam and adas`() {
        for ((word, form) in listOf("तद्" to "तैः", "त्यद्" to "त्यैः", "यद्" to "यैः", "एतद्" to "एतैः", "किम्" to "कैः", "सर्व" to "सर्वैः", "इदम्" to "एभिः", "अदस्" to "अमीभिः"))
            assertEquals(form, engine.derive(SubantaDerivationRequest(word, SupAffix.BHIS.vibhakti, SupAffix.BHIS.vacana)).final.surface)
        check("अदस्", Linga.PUMS, """
            असौ अमू अमी
            अमुम् अमू अमून्
            अमुना अमूभ्याम् अमीभिः
            अमुष्मै अमूभ्याम् अमीभ्यः
            अमुष्मात् अमूभ्याम् अमीभ्यः
            अमुष्य अमुयोः अमीषाम्
            अमुष्मिन् अमुयोः अमीषु""")
        for ((word, form) in listOf("अन्य" to "अन्यत्", "इतर" to "इतरत्", "कतर" to "कतरत्", "एकतर" to "एकतरम्", "सर्व" to "सर्वम्")) for (sup in listOf(SupAffix.SU, SupAffix.AM))
            assertEquals(form, engine.derive(SubantaDerivationRequest(word, sup.vibhakti, sup.vacana, Linga.NAPUMSAKA)).final.surface)
    }

    @Test fun `sakhi pati and krostu`() {
        check("सखि", Linga.PUMS, """
            सखा सखायौ सखायः
            सखायम् सखायौ सखीन्
            सख्या सखिभ्याम् सखिभिः
            सख्ये सखिभ्याम् सखिभ्यः
            सख्युः सखिभ्याम् सखिभ्यः
            सख्युः सख्योः सखीनाम्
            सख्यौ सख्योः सखिषु""")
        check("पति", Linga.PUMS, """
            पतिः पती पतयः
            पतिम् पती पतीन्
            पत्या पतिभ्याम् पतिभिः
            पत्ये पतिभ्याम् पतिभ्यः
            पत्युः पतिभ्याम् पतिभ्यः
            पत्युः पत्योः पतीनाम्
            पत्यौ पत्योः पतिषु""")
        // 7.1.97 is optional: क्रोष्टुना or क्रोष्ट्रा.
        check("क्रोष्टु", Linga.PUMS, """
            क्रोष्टा क्रोष्टारौ क्रोष्टारः
            क्रोष्टारम् क्रोष्टारौ क्रोष्टून्
            - क्रोष्टुभ्याम् क्रोष्टुभिः
            - क्रोष्टुभ्याम् क्रोष्टुभ्यः
            - क्रोष्टुभ्याम् क्रोष्टुभ्यः
            - - क्रोष्टूनाम्
            - - क्रोष्टुषु""")
        val either = engine.deriveAll(SubantaDerivationRequest("क्रोष्टु", SupAffix.TA.vibhakti, SupAffix.TA.vacana)).map { it.final.surface }
        assertEquals(true, either.containsAll(listOf("क्रोष्ट्रा", "क्रोष्टुना")), "$either")
    }

    @Test fun `stems in n with rules of their own`() {
        check("पथिन्", Linga.PUMS, """
            पन्थाः पन्थानौ पन्थानः
            पन्थानम् पन्थानौ पथः
            पथा पथिभ्याम् पथिभिः
            पथे पथिभ्याम् पथिभ्यः
            पथः पथिभ्याम् पथिभ्यः
            पथः पथोः पथाम्
            पथि पथोः पथिषु""")
        check("ऋभुक्षिन्", Linga.PUMS, """
            ऋभुक्षाः ऋभुक्षाणौ ऋभुक्षाणः
            ऋभुक्षाणम् ऋभुक्षाणौ ऋभुक्षः
            ऋभुक्षा ऋभुक्षिभ्याम् ऋभुक्षिभिः
            ऋभुक्षे ऋभुक्षिभ्याम् ऋभुक्षिभ्यः
            ऋभुक्षः ऋभुक्षिभ्याम् ऋभुक्षिभ्यः
            ऋभुक्षः ऋभुक्षोः ऋभुक्षाम्
            ऋभुक्षि ऋभुक्षोः ऋभुक्षिषु""")
        check("युवन्", Linga.PUMS, """
            युवा युवानौ युवानः
            युवानम् युवानौ यूनः
            यूना युवभ्याम् युवभिः
            यूने युवभ्याम् युवभ्यः
            यूनः युवभ्याम् युवभ्यः
            यूनः यूनोः यूनाम्
            यूनि यूनोः युवसु""")
        check("श्वन्", Linga.PUMS, """
            श्वा श्वानौ श्वानः
            श्वानम् श्वानौ शुनः
            शुना श्वभ्याम् श्वभिः
            शुने श्वभ्याम् श्वभ्यः
            शुनः श्वभ्याम् श्वभ्यः
            शुनः शुनोः शुनाम्
            शुनि शुनोः श्वसु""")
        check("मघवन्", Linga.PUMS, """
            मघवा मघवानौ मघवानः
            मघवानम् मघवानौ मघोनः
            मघोना मघवभ्याम् मघवभिः
            मघोने मघवभ्याम् मघवभ्यः
            मघोनः मघवभ्याम् मघवभ्यः
            मघोनः मघोनोः मघोनाम्
            मघोनि मघोनोः मघवसु""")
        check("अर्वन्", Linga.PUMS, """
            अर्वा अर्वन्तौ अर्वन्तः
            अर्वन्तम् अर्वन्तौ अर्वतः
            अर्वता अर्वद्भ्याम् अर्वद्भिः
            अर्वते अर्वद्भ्याम् अर्वद्भ्यः
            अर्वतः अर्वद्भ्याम् अर्वद्भ्यः
            अर्वतः अर्वतोः अर्वताम्
            अर्वति अर्वतोः अर्वत्सु""")
        // 6.4.136 is optional before ङि: वृत्रघ्नि or वृत्रहणि.
        check("वृत्रहन्", Linga.PUMS, """
            वृत्रहा वृत्रहणौ वृत्रहणः
            वृत्रहणम् वृत्रहणौ वृत्रघ्नः
            वृत्रघ्ना वृत्रहभ्याम् वृत्रहभिः
            वृत्रघ्ने वृत्रहभ्याम् वृत्रहभ्यः
            वृत्रघ्नः वृत्रहभ्याम् वृत्रहभ्यः
            वृत्रघ्नः वृत्रघ्नोः वृत्रघ्नाम्
            - वृत्रघ्नोः वृत्रहसु""")
    }

    @Test fun `stems in ai au o v h and s`() {
        check("रै", Linga.PUMS, """
            राः रायौ रायः
            रायम् रायौ रायः
            राया राभ्याम् राभिः
            राये राभ्याम् राभ्यः
            रायः राभ्याम् राभ्यः
            रायः रायोः रायाम्
            रायि रायोः रासु""")
        check("गो", Linga.PUMS, """
            गौः गावौ गावः
            गाम् गावौ गाः
            गवा गोभ्याम् गोभिः
            गवे गोभ्याम् गोभ्यः
            गोः गोभ्याम् गोभ्यः
            गोः गवोः गवाम्
            गवि गवोः गोषु""")
        check("नौ", Linga.STRI, """
            नौः नावौ नावः
            नावम् नावौ नावः
            नावा नौभ्याम् नौभिः
            नावे नौभ्याम् नौभ्यः
            नावः नौभ्याम् नौभ्यः
            नावः नावोः नावाम्
            नावि नावोः नौषु""")
        check("दिव्", Linga.STRI, """
            द्यौः दिवौ दिवः
            दिवम् दिवौ दिवः
            दिवा द्युभ्याम् द्युभिः
            दिवे द्युभ्याम् द्युभ्यः
            दिवः द्युभ्याम् द्युभ्यः
            दिवः दिवोः दिवाम्
            दिवि दिवोः द्युषु""")
        check("अनडुह्", Linga.PUMS, """
            अनड्वान् अनड्वाहौ अनड्वाहः
            अनड्वाहम् अनड्वाहौ अनडुहः
            अनडुहा अनडुद्भ्याम् अनडुद्भिः
            अनडुहे अनडुद्भ्याम् अनडुद्भ्यः
            अनडुहः अनडुद्भ्याम् अनडुद्भ्यः
            अनडुहः अनडुहोः अनडुहाम्
            अनडुहि अनडुहोः अनडुत्सु""")
        check("दोस्", Linga.PUMS, """
            दोः दोषौ दोषः
            दोषम् दोषौ दोषः
            दोषा दोर्भ्याम् दोर्भिः
            दोषे दोर्भ्याम् दोर्भ्यः
            दोषः दोर्भ्याम् दोर्भ्यः
            दोषः दोषोः दोषाम्
            दोषि दोषोः -""")
        check("मास्", Linga.PUMS, """
            माः मासौ मासः
            मासम् मासौ मासः
            मासा माभ्याम् माभिः
            मासे माभ्याम् माभ्यः
            मासः माभ्याम् माभ्यः
            मासः मासोः मासाम्
            मासि मासोः -""")
    }

    @Test fun `roots that are nouns take iyang and uvang`() {
        // 1.4.6 and 1.4.5 are optional: श्रियै or श्रिये, श्रीणाम् or श्रियाम्.
        for ((word, ii, long) in listOf(Triple("श्री", "श्रिय", "श्री"), Triple("धी", "धिय", "धी"), Triple("ह्री", "ह्रिय", "ह्री"), Triple("भू", "भुव", "भू"), Triple("भ्रू", "भ्रुव", "भ्रू"))) check(word, Linga.STRI, """
            ${long}ः ${ii}ौ ${ii}ः
            ${ii}म् ${ii}ौ ${ii}ः
            ${ii}ा ${long}भ्याम् ${long}भिः
            - ${long}भ्याम् ${long}भ्यः
            - ${long}भ्याम् ${long}भ्यः
            - ${ii}ोः -
            - ${ii}ोः ${long}षु""")
        val either = engine.deriveAll(SubantaDerivationRequest("श्री", SupAffix.NGE.vibhakti, SupAffix.NGE.vacana, Linga.STRI)).map { it.final.surface }
        assertEquals(true, either.containsAll(listOf("श्रियै", "श्रिये")), "$either")
    }

    @Test fun `neuter mahat and ahan, and kati`() {
        check("महत्", Linga.NAPUMSAKA, """
            महत् महती महान्ति
            महत् महती महान्ति
            महता महद्भ्याम् महद्भिः
            महते महद्भ्याम् महद्भ्यः
            महतः महद्भ्याम् महद्भ्यः
            महतः महतोः महताम्
            महति महतोः महत्सु""")
        fun form(word: String, sup: SupAffix, linga: Linga) = engine.derive(SubantaDerivationRequest(word, sup.vibhakti, sup.vacana, linga)).final.surface
        assertEquals("अहःसु", form("अहन्", SupAffix.SUP, Linga.NAPUMSAKA))
        assertEquals(listOf("कति", "कति"), listOf(SupAffix.JAS, SupAffix.SAS).map { form("कति", it, Linga.PUMS) })
    }

    @Test fun `address does not take the forms of sakhi and krostu`() {
        for ((word, form) in listOf("सखि" to "सखे", "क्रोष्टु" to "क्रोष्टो", "पथिन्" to "पन्थाः"))
            assertEquals(form, engine.derive(SubantaDerivationRequest(word, SupAffix.SU.vibhakti, SupAffix.SU.vacana, sambodhana = true)).final.surface)
    }
}
