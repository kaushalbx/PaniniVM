package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Verb forms the Kāśikā gives, or that follow from its rules, mostly of लिट् and the ārdhadhātuka lakāras. Each row is
 * gaṇa | root | lakāra | ending | sanādi affix | stated senses (CHANDAS, HIMSA, LUK for यङ्लुक्) | forms. The first form is the one
 * [TingantaEngine.derive] gives; the rest are the options of [TingantaEngine.deriveAll], in any order.
 */
class VerbFormTableTest {
    private val rows = """
        KRYADI|बन्ध्|LIT|MAS|||बबन्धिम
        KRYADI|बन्ध्|LIT|SIP|||बबन्ध बबन्धिथ बबन्द्ध
        TUDADI|प्रच्छ्|LIT|VAS|||पप्रच्छिव
        RUDHADI|भिद्|LIT|SIP|||बिभेदिथ
        BHVADI|कृष्|LIT|SIP|||चकर्षिथ
        BHVADI|पच्|LIT|SIP|||पपक्थ पेचिथ
        BHVADI|पच्|LIT|TAS|||पेचतुः
        SVADI|शक्|LIT|SIP|||शशक्थ शेकिथ
        BHVADI|स्मृ|LIT|TAS|||सस्मरतुः
        BHVADI|स्मृ|LIT|VAS|||सस्मरिव
        BHVADI|स्मृ|LIT|SIP|||सस्मर्थ
        BHVADI|स्वृ|LIT|TAS|||सस्वरतुः
        BHVADI|हृ|LIT|VAS|||जह्रिव
        BHVADI|हृ|LIT|TAS|||जह्रतुः
        BHVADI|स्यन्द्|LIT|MAHING|||सस्यन्दिमहे
        BHVADI|रम्|LIT|THAS_A|||रेमिषे
        BHVADI|क्षम्|LIT|THAS_A|||चक्षमिषे
        JUHOTYADI|हु|LIT|SIP|||जुहोथ जुहवाञ्चकर्थ जुहवाम्बभूविथ जुहवामासिथ जुहविथ
        JUHOTYADI|हु|LIT|TIP|||जुहाव जुहवाञ्चकार जुहवाम्बभूव जुहवामास
        JUHOTYADI|भी|LIT|TIP|||बिभाय बिभयाञ्चकार बिभयाम्बभूव बिभयामास
        JUHOTYADI|भृ|LIT|TIP|||बभार बिभराञ्चकार बिभराम्बभूव बिभरामास
        JUHOTYADI|ह्री|LIT|TIP|||जिह्राय जिह्रयाञ्चकार जिह्रयाम्बभूव जिह्रयामास
        BHVADI|ग्लै|LIT|TIP|||जग्लौ
        BHVADI|गै|LIT|TAS|||जगतुः
        BHVADI|त्रै|LIT|TA|||तत्रे
        BHVADI|दे|LIT|TA|||दिग्ये
        BHVADI|दे|LIT|ATAM|||दिग्याते
        BHVADI|दे|LIT|JHA|||दिग्यिरे
        BHVADI|वे|LIT|TIP|||ववौ उवाय
        BHVADI|वे|LIT|TAS|||ववतुः ऊयतुः ऊवतुः
        BHVADI|वे|LIT|SIP|||ववाथ वविथ उवयिथ
        BHVADI|व्ये|LIT|TIP|||विव्याय
        BHVADI|व्ये|LIT|SIP|||विव्ययिथ
        BHVADI|व्ये|LIT|TAS|||विव्यतुः
        BHVADI|ह्वे|LIT|TIP|||जुहाव
        BHVADI|ह्वे|LIT|TAS|||जुहुवतुः
        BHVADI|श्वि|LIT|TIP|||शुशाव शिश्वाय
        BHVADI|श्वि|LIT|TAS|||शुशुवतुः शिश्वियतुः
        BHVADI|प्याय्|LIT|TA|||पिप्ये
        BHVADI|जि|LIT|TIP|||जिगाय
        BHVADI|जि|LIT|TAS|||जिग्यतुः
        KRYADI|ज्या|LIT|TAS|||जिज्यतुः
        SVADI|चि|LIT|TIP|||चिचाय चिकाय
        SVADI|हि|LIT|TIP|||जिघाय
        BHVADI|भज्|LIT|TAS|||भेजतुः
        BHVADI|भज्|LIT|SIP|||बभक्थ भेजिथ
        BHVADI|त्रप्|LIT|TA|||त्रेपे
        BHVADI|तॄ|LIT|TAS|||तेरतुः
        BHVADI|तॄ|LIT|SIP|||तेरिथ
        BHVADI|फल्|LIT|JHI|||फेलुः
        DIVADI|जॄ|LIT|TAS|||जजरतुः जेरतुः
        BHVADI|भ्रम्|LIT|SIP|||बभ्रमिथ भ्रेमिथ
        DIVADI|त्रस्|LIT|TAS|||तत्रसतुः त्रेसतुः
        BHVADI|फण्|LIT|TAS|||पफणतुः फेणतुः
        BHVADI|राज्|LIT|TAS|||रराजतुः रेजतुः
        BHVADI|स्यम्|LIT|SIP|||सस्यमिथ स्येमिथ
        BHVADI|ध्वन्|LIT|TAS|||दध्वनतुः
        SVADI|राध्|LIT|TAS|||रराधतुः
        SVADI|राध्|LIT|SIP|||रराधिथ
        SVADI|राध्|LIT|TAS||HIMSA|रेधतुः
        BHVADI|शस्|LIT|TAS|||शशसतुः
        BHVADI|दद्|LIT|TA|||दददे
        BHVADI|वम्|LIT|TAS|||ववमतुः
        KRYADI|लू|LIT|SIP|||लुलविथ
        KRYADI|लू|LIT|DHVAM|||लुलुविढ्वे लुलुविध्वे
        KRYADI|शॄ|LIT|TAS|||शशरतुः शश्रतुः
        DIVADI|रध्|LIT|TIP|||ररन्ध
        DIVADI|रध्|LIT|TAS|||ररन्धतुः
        DIVADI|रध्|LIT|VAS|||ररन्धिव
        DIVADI|दी|LIT|TA|||दिदीये
        DIVADI|दी|LIT|ATAM|||दिदीयाते
        KRYADI|मी|LIT|TIP|||ममौ
        KRYADI|मी|LIT|TAS|||मिम्यतुः
        DIVADI|ली|LIT|TA|||लिल्ये
        BHVADI|व्यथ्|LIT|TA|||विव्यथे
        ADADI|इ|LIT|TAS|||ईयतुः
        ADADI|इ|LIT|TIP|||इयाय
        ADADI|इ|LIT|SIP|||इयेथ इययिथ
        BHVADI|दृश्|LIT|SIP|||दद्रष्ठ ददर्शिथ
        TUDADI|सृज्|LIT|SIP|||सस्रष्ठ ससर्जिथ
        DIVADI|ऋध्|LIT|TAS|||आनृधतुः
        BHVADI|अंह्|LIT|TA|||आनंहे
        BHVADI|दंश्|LIT|TIP|||ददंश
        BHVADI|दंश्|LIT|TAS|||ददंशतुः
        RUDHADI|हिंस्|LIT|TIP|||जिहिंस
        ADADI|जागृ|LIT|TIP|||जजागार जागराञ्चकार जागराम्बभूव जागरामास
        ADADI|जागृ|LIT|TAS|||जजागरतुः जागराञ्चक्रतुः जागराम्बभूवतुः जागरामासतुः
        ADADI|विद्|LIT|TIP|||विवेद विदाञ्चकार विदाम्बभूव विदामास
        ADADI|विद्|LIT|TAS|||विविदतुः विदाञ्चक्रतुः विदाम्बभूवतुः विदामासतुः
        BHVADI|उष्|LIT|TIP|||उवोष ओषाञ्चकार ओषाम्बभूव ओषामास
        BHVADI|दय्|LIT|TA|||दयाञ्चक्रे दयाम्बभूव दयामास
        ADADI|आस्|LIT|TA|||आसाञ्चक्रे आसाम्बभूव आसामास
        BHVADI|एध्|LIT|THAS_A|||एधाञ्चकृषे एधाम्बभूविथ एधामासिथ
        BHVADI|एध्|LIT|DHVAM|||एधाञ्चकृढ्वे एधाम्बभूव एधामास
        TANADI|कृ|LIT|DHVAM|||चकृढ्वे
        BHVADI|नी|LIT|DHVAM|||निन्यिढ्वे निन्यिध्वे
        BHVADI|भू|LIT|SIP|||बभूविथ
        BHVADI|भू|LIT|SIP||CHANDAS|बभूथ
        SVADI|वृ|LIT|SIP|||ववरिथ
        SVADI|वृ|LIT|SIP||CHANDAS|ववर्थ
        TANADI|तन्|LIT|SIP|||तेनिथ
        TANADI|तन्|LIT|SIP||CHANDAS|ततन्थ
        KRYADI|ग्रह्|LIT|MAS|||जगृहिम
        KRYADI|ग्रह्|LIT|MAS||CHANDAS|जगृभ्म
        KRYADI|ग्रह्|LIT|SIP|||जग्रहिथ
        CURADI|चुर्|LIT|TIP|||चोरयाञ्चकार चोरयाम्बभूव चोरयामास
        TUDADI|मृ|LIT|TIP|||ममार
        TUDADI|मृ|LRT|TIP|||मरिष्यति
        ADADI|अद्|LIT|TIP|||आद जघास
        ADADI|अद्|LIT|TAS|||आदतुः जक्षतुः
        ADADI|अद्|LIT|SIP|||आदिथ जघसिथ
        ADADI|अद्|LUNG|TIP|||अघसत् अघसद्
        ADADI|अद्|LRT|TIP|||अत्स्यति
        ADADI|अद्|LAT|TIP|सन्||जिघत्सति
        ADADI|इ|LAT|TIP|सन्||जिगमिषति
        ADADI|इ|LUNG|TIP|||अगात् अगाद्
        ADADI|अस्|LIT|TIP|||बभूव
        ADADI|अस्|LRT|TIP|||भविष्यति
        ADADI|अस्|LUT|TIP|||भविता
        ADADI|अस्|LUNG|TIP|||अभूत् अभूद्
        ADADI|अस्|LAT|TIP|||अस्ति
        ADADI|ब्रू|LIT|TIP|||उवाच
        ADADI|ब्रू|LIT|TA|||ऊचे
        ADADI|ब्रू|LRT|TA|||वक्ष्यते
        ADADI|ब्रू|LRT|TIP|||वक्ष्यति
        ADADI|चक्ष्|LIT|TA|||चख्ये चचक्षे
        ADADI|चक्ष्|LIT|TIP|||चख्यौ
        ADADI|चक्ष्|LRT|TIP|||ख्यास्यति
        ADADI|चक्ष्|LRT|TA|||ख्यास्यते
        BHVADI|अज्|LIT|TIP|||विवाय
        BHVADI|अज्|LIT|TAS|||विव्यतुः
        BHVADI|अज्|LIT|VAS|||विव्यिव आजिव
        BHVADI|अज्|LRT|TIP|||वेष्यति अजिष्यति
        BHVADI|जभ्|LAT|TA|||जम्भते
        DIVADI|तृप्|LUT|TIP|||तर्पिता तर्प्ता त्रप्ता
        BHVADI|सृप्|LUT|TIP|||सर्प्ता स्रप्ता
        KRYADI|मी|LRT|TIP|||मास्यति
        DIVADI|ली|LRT|TA|||लेष्यते लास्यते
        SVADI|हि|LAT|TIP|सन्||जिघीषति
        SVADI|चि|LAT|TIP|सन्||चिचीषति चिकीषति
        BHVADI|ह्वे|LAT|TIP|सन्||जुहूषति
        BHVADI|ह्वे|LAT|TA|यङ्||जोहूयते
        BHVADI|श्वि|LAT|TA|यङ्||शोशूयते शेश्वीयते
        BHVADI|प्याय्|LAT|TA|यङ्||पेपीयते
        BHVADI|टुभ्राजृँ|LIT|TA|||बभ्राजे भ्रेजे
        ADADI|इङ्|LIT|TA|||जगे
        ADADI|इङ्|LAT|TA|सन्||जिगांसते
        BHVADI|गुप्|LUT|TIP|||गोपिता गोप्ता
        BHVADI|गाह्|LUT|TA|||गाहिता गाढा
        DIVADI|नश्|LUT|TIP|||नशिता नंष्टा
        BHVADI|षिधूँ|LRT|TIP|||सेधिष्यति सेत्स्यति
        SVADI|धू|LRT|TIP|||धविष्यति धोष्यति
        BHVADI|स्वृ|LUT|TIP|||स्वरिता स्वर्ता
        BHVADI|स्वृ|LRT|TIP|||स्वरिष्यति
        BHVADI|वस्|LRT|TIP|||वत्स्यति
        BHVADI|वस्|LAT|TIP|सन्||विवत्सति
        ADADI|आस्|LAT|THAS_A|||आस्से
        ADADI|हन्|LAT|TIP|सन्||जिघांसति
        JUHOTYADI|भृ|LAT|TIP|||बिभर्ति
        TUDADI|कुट्|LIT|SIP|||चुकुटिथ
        TUDADI|कुट्|LIT|TIP|||चुकोट
        TUDADI|कुट्|LIT|MIP|||चुकुट चुकोट
        TUDADI|कुट्|LUT|TIP|||कुटिता
        TUDADI|कुट्|LAT|TIP|||कुटति
        TUDADI|नू|LIT|SIP|||नुनुविथ
        TUDADI|व्यच्|LIT|SIP|||विविचिथ
        ADADI|ऊर्णु|LIT|TIP|||ऊर्णुनाव
        ADADI|ऊर्णु|LIT|TAS|||ऊर्णुनुवतुः
        ADADI|ऊर्णु|LIT|SIP|||ऊर्णुनविथ ऊर्णुनुविथ
        ADADI|ऊर्णु|LUT|TIP|||ऊर्णविता ऊर्णुविता
        BHVADI|ऋत्|LIT|TA|||आनृते
        BHVADI|ह्वे|LIT|SIP|||जुहोथ जुहविथ
        ADADI|दीधी|LIT|IT|||दिदीध्ये
        BHVADI|यम्|LAT|TA|यङ्||यंयम्यते यय्ँयम्यते
        BHVADI|गम्|LAT|TA|यङ्||जङ्गम्यते जंगम्यते
        BHVADI|लप्|LOT|TIP|यङ्|LUK|लालपीतु लालप्तु
        BHVADI|लप्|LOT|TAS|यङ्|LUK|लालप्ताम्
        BHVADI|लप्|LOT|JHI|यङ्|LUK|लालपतु
        BHVADI|लप्|LOT|SIP|यङ्|LUK|लालब्धि
        BHVADI|लप्|LOT|THA|यङ्|LUK|लालप्त
        BHVADI|लप्|LOT|MIP|यङ्|LUK|लालपानि
        BHVADI|लप्|LANG|TIP|यङ्|LUK|अलालपीत् अलालप् अलालपीद् अलालब्
        BHVADI|लप्|LANG|TAS|यङ्|LUK|अलालप्ताम्
        BHVADI|लप्|LANG|JHI|यङ्|LUK|अलालपुः
        BHVADI|लप्|LANG|SIP|यङ्|LUK|अलालपीः अलालप् अलालब्
        BHVADI|लप्|LANG|MIP|यङ्|LUK|अलालपम्
        BHVADI|लप्|LING|TIP|यङ्|LUK|लालप्यात् लालप्याद्
        BHVADI|लप्|LING|JHI|यङ्|LUK|लालप्युः
        BHVADI|भू|LOT|TIP|यङ्|LUK|बोभवीतु बोभोतु
        BHVADI|भू|LOT|SIP|यङ्|LUK|बोभूहि
        BHVADI|भू|LOT|JHI|यङ्|LUK|बोभुवतु
        BHVADI|भू|LANG|TIP|यङ्|LUK|अबोभवीत् अबोभोत् अबोभवीद् अबोभोद्
        BHVADI|भू|LANG|JHI|यङ्|LUK|अबोभवुः
        BHVADI|भू|LING|TIP|यङ्|LUK|बोभूयात् बोभूयाद्
        BHVADI|भू|LAT|TIP|यङ्|LUK|बोभवीति बोभोति
        TANADI|कृ|LOT|SIP|यङ्|LUK|चर्कृहि चरिकृहि चरीकृहि
        JUHOTYADI|मा|LAT|TA|||मिमीते
        JUHOTYADI|मा|LAT|JHA|||मिमते
        JUHOTYADI|मा|LAT|DHVAM|||मिमीध्वे
        JUHOTYADI|ओँहाङ्|LAT|TA|||जिहीते
        JUHOTYADI|ओँहाक्|LAT|TAS|||जहितः जहीतः
        JUHOTYADI|ओँहाक्|LAT|JHI|||जहति
        JUHOTYADI|ओँहाक्|LOT|SIP|||जहाहि जहिहि जहीहि
        JUHOTYADI|ओँहाक्|LING|TIP|||जह्यात् जह्याद्
        JUHOTYADI|भी|LAT|TAS|||बिभीतः बिभितः
        JUHOTYADI|निज्|LAT|TIP|||नेनेक्ति
        JUHOTYADI|निज्|LAT|TAS|||नेनिक्तः
        JUHOTYADI|निज्|LOT|MIP|||नेनिजानि
        JUHOTYADI|निज्|LOT|VAS|||नेनिजाव
        JUHOTYADI|निज्|LIT|TIP|||निनेज
        JUHOTYADI|दा|LOT|MAHING|||ददामहै
        ADADI|जक्ष्|LAT|TIP|||जक्षिति
        ADADI|जक्ष्|LAT|JHI|||जक्षति
        ADADI|जागृ|LAT|JHI|||जाग्रति
        ADADI|जागृ|LOT|JHI|||जाग्रतु
        ADADI|दरिद्रा|LAT|TAS|||दरिद्रितः
        ADADI|दरिद्रा|LAT|JHI|||दरिद्रति
        ADADI|दरिद्रा|LAT|VAS|||दरिद्रिवः
        ADADI|चकास्|LAT|JHI|||चकासति
        ADADI|रुद्|LAT|TIP|||रोदिति
        ADADI|रुद्|LAT|JHI|||रुदन्ति
        ADADI|रुद्|LOT|SIP|||रुदिहि
        ADADI|रुद्|LOT|TAS|||रुदिताम्
        ADADI|रुद्|LANG|TIP|||अरोदीत् अरोदत् अरोदीद् अरोदद्
        ADADI|रुद्|LANG|SIP|||अरोदीः अरोदः
        ADADI|स्वप्|LAT|TIP|||स्वपिति
        ADADI|स्वप्|LOT|SIP|||स्वपिहि
        ADADI|स्वप्|LANG|TIP|||अस्वपीत् अस्वपत् अस्वपीद् अस्वपद्
        ADADI|श्वस्|LAT|TIP|||श्वसिति
        ADADI|अन्|LAT|TAS|||अनितः
        ADADI|विद्|LANG|JHI|||अविदुः
        ADADI|दीधी|LAT|JHA|||दीध्यते
        JUHOTYADI|ऋ|LAT|TIP|||इयर्ति
        JUHOTYADI|ऋ|LAT|TAS|||इयृतः
        JUHOTYADI|ऋ|LAT|JHI|||इय्रति
    """.trimIndent().lines().filter { it.isNotBlank() }

    @Test fun `every row gives exactly its forms`() {
        val engine = TingantaEngine()
        val wrong = rows.parallelStream().map { row ->
            val c = row.split("|"); val ending = TingAffix.valueOf(c[3]); val senses = c[5].split(",").filter(String::isNotEmpty)
            val got = runCatching { engine.forms(TingantaDerivationRequest(c[1], ending.vacana, ending.purusha, Lakara.valueOf(c[2]), pada = ending.pada,
                gana = DhatuGana.valueOf(c[0]), sanadiPratyayas = listOf(c[4]).filter(String::isNotEmpty), chandas = "CHANDAS" in senses, yangLuk = "LUK" in senses,
                environments = (senses - setOf("CHANDAS", "LUK")).map { DerivationalEnvironment.valueOf(it) }.toSet())) }.getOrElse { listOf("${it.message}") }
            val want = c[6].split(" ")
            if (got.toSet() == want.toSet() && got.first() == want.first()) "" else "$row => $got"
        }.toList().filter(String::isNotEmpty)
        assertEquals(emptyList(), wrong)
    }
}
