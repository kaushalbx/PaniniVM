package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Verb forms the Kāśikā gives, or that follow from its rules, mostly of लिट् and the ārdhadhātuka lakāras. Each row is
 * gaṇa | root or Dhātupāṭha id | lakāra | ending | sanādi affix | stated senses (CHANDAS, HIMSA, LUK for यङ्लुक्) | forms. The first form is the one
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
        BHVADI|गुप्|LUT|TIP|||गोपिता गोपायिता गोप्ता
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
        BHVADI|श्रु|LAT|TIP|||शृणोति
        BHVADI|श्रु|LAT|JHI|||शृण्वन्ति
        BHVADI|श्रु|LOT|SIP|||शृणु
        BHVADI|क्रम्|LAT|TIP|||क्रामति क्राम्यति
        BHVADI|तॄ|LING|TIP|||तरेत् तरेद्
        CURADI|कॄतँ|LAT|TIP|||कीर्तयति
        CURADI|कॄतँ|LUNG|TIP|||अचिकीर्तत् अचिकीर्तद् अचीकृतत् अचीकृतद्
        CURADI|पल्पूल|LUNG|TIP|||अपपल्पूलत् अपपल्पूलद्
        CURADI|कुमार|LUNG|TIP|||अचुकुमारत् अचुकुमारद्
        KRYADI|क्षुभँ|LOT|SIP|||क्षुभान
        SVADI|अशूँ|LING|JHA|||अश्नुवीरन्
        BHVADI|षन्जँ|LAT|TIP|||सजति
        BHVADI|रन्जँ|LAT|TIP|||रजति
        ADADI|ईडँ|LAT|THAS_A|||ईडिषे
        ADADI|ईशँ|LOT|THAS_A|||ईशिष्व
        KRYADI|स्तन्भुँ|LAT|TIP|||स्तभ्नाति स्तभ्नोति
        RUDHADI|रिचिँर्|LAT|SIP|||रिणक्षि
        CURADI|वन्चुँ|LUNG|TA|||अववञ्चत
        ADADI|मृजूँ|LAT|JHI|||मृजन्ति मार्जन्ति
        BHVADI|01.0923|LAT|MIP|||ज्ञामि
        RUDHADI|अन्जूँ|LUNG|TIP|||आञ्जीत् आञ्जीद्
        CURADI|चिञ्|LAT|TIP|||चययति चपयति
        CURADI|नटँ|LAT|TIP|||नाटयति
        CURADI|धूञ्|LUNG|TIP|||अदूधवत् अदूधवद् अधावीत् अधावीद्
        CURADI|च्यु|LUNG|TIP|||अचिच्यवत् अचिच्यवद् अचुच्यवत् अचुच्यवद्
        CURADI|उध्रसँ|LUNG|TIP|||औदिध्रसत् औदिध्रसद्
        TUDADI|मृङ्|LAT|TA|||म्रियते
        TUDADI|दृङ्|LANG|TA|||अद्रियत
        TUDADI|णू|LUNG|TIP|||अनुवीत् अनुवीद्
        CURADI|मृग|LAT|TA|||मृगयते
        CURADI|गृह|LAT|TA|||गृहयते
        CURADI|केत|LUNG|TIP|||अचिकेतत् अचिकेतद्
        RUDHADI|भन्जोँ|LAT|TAS|||भङ्क्तः
        RUDHADI|अन्जूँ|LAT|JHI|||अञ्जन्ति
        RUDHADI|तृहँ|LAT|TIP|||तृणेढि
        RUDHADI|तृहँ|LANG|TIP|||अतृणेट् अतृणेड्
        ADADI|वशँ|LANG|TAS|||औष्टाम्
        ADADI|वशँ|LING|TIP|||उश्यात् उश्याद्
        JUHOTYADI|ऋ|LANG|TIP|||ऐयः
        ADADI|दरिद्रा|LING|TIP||ASHIS|दरिद्र्यात् दरिद्र्याद्
        ADADI|मृजूँ|LAT|TIP|||मार्ष्टि
        ADADI|मृजूँ|LAT|TAS|||मृष्टः
        DIVADI|रन्जँ|LUT|TA|||रङ्क्ता
        DIVADI|णहँ|LUNG|TIP|||अनात्सीत् अनात्सीद्
        TUDADI|ओँविजीँ|LUT|TA|||विजिता
        DIVADI|यसुँ|LAT|TIP|||यस्यति यसति
        SVADI|तृपँ|LAT|TIP|||तृप्नोति
        CURADI|ईरँ|LUNG|TIP|||ऐरिरत् ऐरिरद् ऐरीत् ऐरीद्
        CURADI|छृदीँ|LUNG|TIP|||अचच्छर्दत् अचच्छर्दद् अचिच्छृदत् अचिच्छृदद् अच्छर्दीत् अच्छर्दीद्
        BHVADI|गाङ्|LAT|TA|||गाते
        BHVADI|गाङ्|LAT|JHA|||गाते
        DIVADI|04.0122|LUNG|TIP|||अप्लुषत् अप्लुषद्
        TUDADI|कुट्|LUNG|TIP|||अकुटीत् अकुटीद्
        DIVADI|शो|LAT|TIP|||श्यति
        DIVADI|षो|LING|TIP|||स्येत् स्येद्
        BHVADI|दाण्|LAT|TIP|||यच्छति
        BHVADI|गुहूँ|LUNG|TIP|||अगूहीत् अघुक्षत् अगूहीद् अघुक्षद्
        BHVADI|अक्षूँ|LAT|TIP|||अक्षति अक्ष्णोति
        BHVADI|तक्षूँ|LAT|TIP||TANUKARANA|तक्षति तक्ष्णोति
        BHVADI|तक्षूँ|LAT|TIP|||तक्षति
        DIVADI|क्लमुँ|LAT|TIP|||क्लाम्यति क्लामति
        SVADI|अशूँ|LIT|TA|||आनशे
        CURADI|अर्चँ|LUNG|TIP|||आर्चिचत् आर्चिचद् आर्चीत् आर्चीद्
        TUDADI|कॄ|LING|TIP|||किरेत् किरेद्
        BHVADI|कृविँ|LAT|TIP|||कृणोति
        BHVADI|कृविँ|LAT|JHI|||कृण्वन्ति
        BHVADI|धिविँ|LAT|TIP|||धिनोति
        TUDADI|दृन्फँ|LAT|TIP|||दृम्फति
        TUDADI|शुन्भँ|LAT|TIP|||शुम्भति
        BHVADI|रविँ|LUT|TAS|||रण्वितारौ
        BHVADI|कासृँ|LIT|TA|||कासाञ्चक्रे कासाम्बभूव कासामास
        DIVADI|त्रस्|LAT|TIP|||त्रस्यति त्रसति
        TUDADI|त्रुटँ|LAT|TIP|||त्रुटति त्रुट्यति
        BHVADI|ऋ|LAT|TIP|||ऋच्छति
        BHVADI|सृ|LAT|TIP|||सरति
        BHVADI|सृ|LAT|TIP||VEGA|धावति
        ADADI|पा|LAT|TIP|||पाति
        ADADI|विदँ|LAT|TIP|||वेत्ति वेद
        ADADI|विदँ|LAT|TAS|||वित्तः विदतुः
        ADADI|विदँ|LAT|SIP|||वेत्सि वेत्थ
        ADADI|विदँ|LAT|MAS|||विद्मः विद्म
        ADADI|विदँ|LOT|JHI|||विदन्तु विदाङ्कुर्वन्तु
        ADADI|विदँ|LOT|TIP|||वेत्तु विदाङ्करोतु
        ADADI|द्विष्|LANG|JHI|||अद्विषन् अद्विषुः
        ADADI|या|LANG|JHI|||अयान् अयुः
        ADADI|अदँ|LANG|TIP|||आदत् आदद्
        ADADI|अदँ|LANG|SIP|||आदः
        ADADI|शीङ्|LAT|JHA|||शेरते
        ADADI|शीङ्|LANG|JHA|||अशेरत
        ADADI|षूङ्|LOT|IT|||सुवै
        ADADI|ष्टुञ्|LAT|TIP|||स्तौति स्तवीति
        ADADI|ऊर्णु|LAT|TIP|||ऊर्णौति ऊर्णोति
        ADADI|ऊर्णु|LANG|TIP|||और्णोत् और्णोद्
        ADADI|अस्|LOT|SIP|||एधि
        ADADI|अस्|LANG|TAS|||आस्ताम्
        ADADI|अस्|LANG|JHI|||आसन्
        RUDHADI|हिंस्|LAT|TIP|||हिनस्ति
        RUDHADI|हिंस्|LAT|TAS|||हिंस्तः
        SVADI|षुञ्|LAT|JHI|||सुन्वन्ति
        SVADI|षुञ्|LAT|VAS|||सुनुवः सुन्वः
        TANADI|तन्|LAT|MAS|||तनुमः तन्मः
        BHVADI|चर्|LOT|MIP|||चराणि
        TANADI|कृ|LOT|MIP|||करवाणि
        TUDADI|प्रछँ|LOT|MIP|||पृच्छानि
        KRYADI|पू|LOT|TIP|||पुनातु
        KRYADI|पू|LANG|MIP|||अपुनाम्
        ADADI|वच्|LUNG|TIP|||अवोचत् अवोचद्
        ADADI|ख्या|LUNG|TIP|||अख्यत् अख्यद्
        DIVADI|असुँ|LUNG|TIP|||आस्थत् आस्थद्
        TUDADI|लिपँ|LUNG|TIP|||अलिपत् अलिपद्
        TUDADI|लिपँ|LUNG|TA|||अलिपत अलिप्त
        BHVADI|ह्वे|LUNG|TA|||अह्वत अह्वास्त
        BHVADI|सृ|LUNG|TIP|||असरत् असरद्
        RUDHADI|भिद्|LUNG|TIP|||अभैत्सीत् अभिदत् अभैत्सीद् अभिदद्
        BHVADI|दृश्|LUNG|TIP|||अद्राक्षीत् अदर्शत् अद्राक्षीद् अदर्शद्
        DIVADI|जॄष्|LUNG|TIP|||अजारीत् अजरत् अजारीद् अजरद्
        BHVADI|टुओँश्वि|LUNG|TIP|||अश्वयीत् अश्वत् अशिश्वियत् अश्वयीद् अश्वद् अशिश्वियद्
        BHVADI|धेट्|LUNG|TIP|||अधात् अधासीत् अदधत् अधाद् अधासीद् अदधद्
        BHVADI|घ्रा|LUNG|TIP|||अघ्रात् अघ्रासीत् अघ्राद् अघ्रासीद्
        DIVADI|पदँ|LUNG|TA|||अपादि
        DIVADI|दीपीँ|LUNG|TA|||अदीपिष्ट अदीपि
        DIVADI|जनीँ|LUNG|TA|||अजनिष्ट अजनि
        DIVADI|बुधँ|LUNG|TA|||अबुद्ध अबोधि
        TANADI|तन्|LUNG|TA|||अतनिष्ट अतत
        ADADI|दुहँ|LUNG|TA|||अधुक्षत अदुग्ध
        ADADI|दुहँ|LUNG|JHA|||अधुक्षन्त
        ADADI|दुहँ|LUNG|IT|||अधुक्षि
        TUDADI|कृषँ|LUNG|TIP|||अकृक्षत् अकार्क्षीत् अक्राक्षीत् अकृक्षद् अकार्क्षीद् अक्राक्षीद्
        DIVADI|श्लिषँ|LUNG|TIP||ALINGANA|अश्लिक्षत् अश्लिक्षद्
        ADADI|ष्टुञ्|LUNG|TIP|||अस्तावीत् अस्तावीद्
        BHVADI|पतॢँ|LUNG|TIP|||अपप्तत् अपप्तद्
        BHVADI|वह्|LUNG|TAS|||अवोढाम्
        ADADI|इ|LUNG|JHI|||अगुः
        BHVADI|गदँ|LUNG|TIP|||अगादीत् अगदीत् अगादीद् अगदीद्
        BHVADI|गुपूँ|LAT|TIP|||गोपायति
        BHVADI|गुपूँ|LIT|TIP|||जुगोप गोपायाञ्चकार गोपायाम्बभूव गोपायामास
        BHVADI|पनँ|LAT|TIP|||पनायति
        BHVADI|पणँ|LAT|TA|||पणते
        BHVADI|पणँ|LAT|TIP||STUTI|पणायति
        BHVADI|कमुँ|LAT|TA|||कामयते
        BHVADI|कमुँ|LUT|TA|||कमिता कामयिता
        BHVADI|कमुँ|LUNG|TA|||अचकमत अचीकमत
        BHVADI|ऋत्|LIT|TA|||आनृते ऋतीयाञ्चक्रे ऋतीयाम्बभूव ऋतीयामास
        CURADI|ज्ञपँ|LAT|TIP|||ज्ञपयति
        SVADI|वृञ्|LUNG|TA|||अवरीष्ट अवरिष्ट अवृत
        DIVADI|नृतीँ|LRT|TIP|||नर्तिष्यति नर्त्स्यति
        TUDADI|इषुँ|LUT|TIP|||एषिता एष्टा
        BHVADI|द्युतँ|LIT|TA|||दिद्युते
        ADADI|चकास्|LIT|TIP|||चकासाञ्चकार चकासाम्बभूव चकासामास
        KRYADI|श्रन्थँ|LIT|TAS|||श्रेथतुः
        SVADI|दम्भ्|LIT|TAS|||देभतुः
        JUHOTYADI|पॄ|LING|TIP|||पिपूर्यात् पिपूर्याद्
        BHVADI|लप्|LUT|TIP|यङ्|LUK|लालपिता
        BHVADI|लप्|LRT|TIP|यङ्|LUK|लालपिष्यति
        BHVADI|लप्|LIT|TIP|यङ्|LUK|लालपाञ्चकार लालपाम्बभूव लालपामास
        BHVADI|भू|LUT|TIP|यङ्|LUK|बोभविता
        BHVADI|01.1125|LAT|TA|सन्|NINDA|जुगुप्सते
        BHVADI|01.1125|LUNG|TA|सन्|NINDA|अजुगुप्सिष्ट
        BHVADI|01.1125|LUT|TA|सन्|NINDA|जुगुप्सिता
        BHVADI|01.1126|LAT|TA|सन्|KSHAMA|तितिक्षते
        BHVADI|01.1148|LAT|TIP|सन्|VYADHIPRATIKARA|चिकित्सति
        BHVADI|01.1148|LUNG|TIP|सन्|VYADHIPRATIKARA|अचिकित्सीत् अचिकित्सीद्
        BHVADI|01.1127|LAT|TA|सन्|JIJNASA|मीमांसते
        BHVADI|01.1127|LIT|TA|सन्|JIJNASA|मीमांसाञ्चक्रे मीमांसाम्बभूव मीमांसामास
        BHVADI|01.1128|LAT|TA|सन्|VAIRUPYA|बीभत्सते
        BHVADI|01.1149|LAT|TIP|सन्|ARJAVA|दीदांसति
        BHVADI|01.1150|LUT|TIP|सन्|NISHANA|शीशांसिता
        BHVADI|भू|LOT|TIP||ASHIH|भवतु भवतात् भवताद्
        BHVADI|जीवँ|LOT|SIP||ASHIH|जीव जीवतात् जीवताद्
        ADADI|ब्रू|LOT|SIP||ASHIH|ब्रूहि ब्रूतात् ब्रूताद्
        ADADI|ब्रू|LOT|TIP||ASHIH|ब्रवीतु ब्रूतात् ब्रूताद्
        ADADI|ष्टुञ्|LOT|TIP||ASHIH|स्तौतु स्तुतात् स्तवीतु स्तुवीतात् स्तुताद् स्तुवीताद्
        BHVADI|भू|LOT|TIP|||भवतु
        CURADI|10.0300|LAT|TIP|||बर्हयति बर्हति
        CURADI|10.0300|LIT|TIP|||बर्हयाञ्चकार बर्हयाम्बभूव बर्हयामास बबर्ह
        CURADI|10.0300|LAT|TA|||बर्हयते
        CURADI|10.0379|LAT|TA|||वादयते वदते
        CURADI|10.0345|LUNG|TIP|||अवीवरत् अवीवरद् अवारीत् अवारीद्
        CURADI|10.0279|LAT|TIP|||ग्रासयति ग्रसति
        CURADI|10.0001|LAT|TIP|||चोरयति
        BHVADI|भू|LUNG|TIP|सन्||अबुभूषीत् अबुभूषीद्
        BHVADI|भू|LUT|TIP|सन्||बुभूषिता
        TUDADI|तुद्|LUT|TIP|सन्||तुतुत्सिता
        TUDADI|तुद्|LUNG|TIP|सन्||अतुतुत्सीत् अतुतुत्सीद्
        ADADI|अद्|LUNG|TIP|सन्||अजिघत्सीत् अजिघत्सीद्
        BHVADI|पठ्|LUT|TIP|सन्||पिपठिषिता
        BHVADI|भू|LUT|TA|यङ्||बोभूयिता
        BHVADI|भू|LUNG|TA|यङ्||अबोभूयिष्ट
        TUDADI|तुद्|LUT|TA|यङ्||तोतुद्यिता
        CURADI|10.0278|LAT|TIP|||कल्पयति
        BHVADI|भू|LING|TA|णिच्|ASHIS|भावयिषीष्ट
        DIVADI|04.0103|LING|TA|णिच्|ASHIS|क्षमयिषीष्ट
        BHVADI|01.1061|LAT|TIP|णिच्||क्षपयति
        BHVADI|01.0916|LAT|TIP|णिच्||ज्वलयति ज्वालयति
        BHVADI|01.1051|LAT|TIP|णिच्||ग्लपयति ग्लापयति
        BHVADI|01.0961|LAT|TIP|णिच्||स्वानयति
        BHVADI|01.0932|LAT|TIP|णिच्||स्वनयति
        BHVADI|01.0629|LAT|TIP|णिच्||दलयति
        BHVADI|01.1074|LUNG|TIP|णिच्||अपीप्यत् अपीप्यद्
        BHVADI|01.1101|LAT|JHI|णिच्||गापयन्ति
        BHVADI|01.1101|LAT|ATAM|णिच्||गापयेते
        ADADI|द्विष्|LANG|JHI|णिच्||अद्वेषयन्
    """.trimIndent().lines().filter { it.isNotBlank() }

    @Test fun `every row gives exactly its forms`() {
        val engine = TingantaEngine()
        val wrong = rows.parallelStream().map { row ->
            val c = row.split("|"); val ending = TingAffix.valueOf(c[3]); val senses = c[5].split(",").filter(String::isNotEmpty)
            val got = runCatching { engine.forms(TingantaDerivationRequest(c[1], ending.vacana, ending.purusha, Lakara.valueOf(c[2]), pada = ending.pada,
                gana = DhatuGana.valueOf(c[0]), sanadiPratyayas = listOf(c[4]).filter(String::isNotEmpty), chandas = "CHANDAS" in senses, yangLuk = "LUK" in senses, ashis = "ASHIS" in senses,
                environments = (senses - setOf("CHANDAS", "LUK", "ASHIS")).map { DerivationalEnvironment.valueOf(it) }.toSet())) }.getOrElse { listOf("${it.message}") }
            val want = c[6].split(" ")
            if (got.toSet() == want.toSet() && got.first() == want.first()) "" else "$row => $got"
        }.toList().filter(String::isNotEmpty)
        assertEquals(emptyList(), wrong)
    }
}
