package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya7.pada3.NyankvadinamCaSutra
import dev.panini.shiksha.LexicalUse
import dev.panini.core.*
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * What the sūtras of the aṅga (6.4–7.4) make of nouns, kṛdantas, taddhitas and verbs, as the Kāśikā gives it. The kinds of row:
 * `N|stem, with the root and the kṛt affix it was made from|liṅga|ending|environments`, `K|root|saṃjñā|upasarga|sanādi and environments`, `S|root|upapada and relation|upasargas|sense, environments, +affix`,
 * `T|stem|meaning|environments, +affix`, `V|` and the cells of [VerbSensesTest]. A `~` marks a sūtra that acts through another one, which asks it.
 */
class AngaFormsTest {
    /** sūtra|kind|cells …|all the forms */
    private val table = """
        6.4.5|N|त्रि|STRI|AM_6|CHANDAS|तिसृणाम् तिसॄणाम्
        6.4.9|N|तक्षन्|PUMS|AM|CHANDAS|तक्षाणम् तक्षणम्
        6.4.12~|N|दण्डिन्|NAPUMSAKA|JAS||दण्डीनि
        6.4.12~|N|दण्डिन्|PUMS|AU||दण्डिनौ
        6.4.12~|N|वृत्रहन्|PUMS|AU||वृत्रहणौ
        6.4.12~|N|पूषन्|PUMS|AU||पूषणौ
        6.4.13~|N|दण्डिन्|PUMS|SU||दण्डी
        6.4.13~|N|वृत्रहन्|PUMS|SU||वृत्रहा
        6.4.13~|N|अर्यमन्|PUMS|SU||अर्यमा
        6.4.28|K|01.0865|GHAN||JAVA|स्यद
        ~|K|01.0865|GHAN|||स्यन्द
        6.4.29|K|07.0020|GHAN|अव||अवोद
        6.4.29|K|07.0011|GHAN|||एध
        6.4.29|K|09.0046|GHAN|प्र||प्रश्रथ
        6.4.29|S|07.0020|||KARTR CHANDAS +मनिँन्|ओद्मन्
        6.4.30~|V|01.0215||TIP|LING||ASHIS PUJA|अञ्च्यात्
        6.4.31~|K|01.1134|KTVA|||स्कन्त्वा स्कन्त्त्वा
        6.4.31~|K|01.0865|KTVA|||स्यन्त्वा स्यन्त्त्वा स्यन्दित्वा
        6.4.32~|K|01.1154|KTVA|||रङ्क्त्वा रक्त्वा
        6.4.32~|K|07.0016|KTVA|||भङ्क्त्वा भक्त्वा
        6.4.32~|K|04.0091|KTVA|||नंष्ट्वा नष्ट्वा नशित्वा
        6.4.33|V|07.0016||TA|LUNG||KARMANI|अभाजि अभञ्जि
        6.4.44|V|08.0001||TA|LAT||KARMANI|तायते तन्यते
        6.4.45|S|08.0002|||KARTR ASHIH SAMJNA +क्तिच्|साति सन्ति सति
        6.4.39~|S|01.1139|||KARTR ASHIH SAMJNA +क्तिच्|यन्ति
        6.4.52|K|08.0010|KTA||णिच्|कारित
        6.4.52|K|गण|KTAVATU|||गणितवत्
        6.4.53|K|03.0025|TRC||णिच् MANTRA|जनितृ
        ~|K|03.0025|TRC||णिच्|जनयितृ
        6.4.54|K|04.0098|TRC||णिच् YAJNAKARMA|शमितृ
        ~|K|04.0098|TRC||णिच्|शमयितृ
        6.4.57|K|05.0016|KTVA|प्र|णिच्|प्रापय्य प्राप्य
        6.4.58|K|09.0011|KTVA|वि|CHANDAS|वियूय वियुत्वा
        6.4.58|K|01.1112|KTVA|परि|CHANDAS|परिप्लूय परिप्लुत्वा
        ~|K|01.1112|KTVA|आ||आप्लुत्य
        6.4.59|K|01.0269|KTVA|प्र||प्रक्षीय
        6.4.61|K|01.0269|KTA||AKROSHA|क्षित क्षीण
        6.4.61|K|01.0269|KTA||DAINYA|क्षित क्षीण
        6.4.69~|K|01.1077|KTVA|प्र||प्रस्थाय
        6.4.70|K|01.1116|KTVA|अप||अपमित्य अपमाय
        6.4.73|V|07.0007||TIP|LANG||CHANDAS|आयुनक् अयुनक् युनक्
        6.4.75|V|01.0001||TIP|LUNG||CHANDAS MANG_YOGA|भूत् अभूत्
        6.4.75|V|01.0001||JHI|LANG||CHANDAS|भवन् अभवन्
        6.4.76|V|03.0011||JHA|LIT||CHANDAS|दध्रे दधिरे
        6.4.84|N|वर्षाभू 01.0001 क्विप्|STRI|AU||वर्षाभ्वौ
        6.4.84|N|पुनर्भू 01.0001 क्विप्|STRI|AU||पुनर्भ्वौ
        6.4.86|N|विभू 01.0001 क्विप्|PUMS|AM|CHANDAS|विभ्वम् विभुवम्
        6.4.86|N|सुधी 01.1055 क्विप्|PUMS|JAS|CHANDAS|सुध्यः सुधियः
        6.4.87~|V|03.0001||JHI|LAT|||जुह्वति
        6.4.87~|V|05.0001||JHI|LAT|||सुन्वन्ति
        6.4.87~|V|05.0016||JHI|LAT|||आप्नुवन्ति
        6.4.95|K|01.0027|KTA|प्र||प्रह्लन्न
        6.4.96|S|10.0370 णिच्||प्र|KARANA_ARTHA SAMJNA +घ|प्रच्छद
        6.4.97|K|10.0370|KVIP|||छद्
        6.4.99|V|08.0001||JHA|LIT||CHANDAS|तत्निरे तेनिरे
        6.4.99|V|01.0979||MAS|LIT||CHANDAS|पप्तिम पेतिम
        6.4.100|V|03.0019||JHI|LAT||CHANDAS|बप्सति
        6.4.100|V|03.0019||TAS|LOT||CHANDAS|बब्धाम्
        6.4.102|V|01.1092||SIP|LOT||CHANDAS|शृणुधि शृणोधि श्रुधि
        6.4.102|V|03.0004||SIP|LOT||CHANDAS|पिपूर्हि पिपर्हि पिपर्धि पूर्धि पर्हि पर्धि
        6.4.102|V|08.0010||SIP|LOT||CHANDAS|कृधि कुरु करोहि कुरुहि
        6.4.102|V|05.0008||SIP|LOT||CHANDAS|वृधि वृणु वृणोहि वृणुहि
        6.4.103|V|02.0027||SIP|LOT||CHANDAS|युहि यौहि यौधि युयुहि युयोहि युयोधि
        6.4.103|V|01.1139||SIP|LOT||CHANDAS|यन्धि यच्छ यहि यंहि
        6.4.109~|V|08.0010||TIP|LING|||कुर्यात्
        6.4.128|N|मघवन्|PUMS|SU||मघवान् मघवा
        6.4.128|N|मघवन्|PUMS|AU||मघवन्तौ मघवानौ
        6.4.128|N|मघवन्|PUMS|SAS||मघवतः मघोनः
        6.4.135|T|उक्षन्|APATYA|+अण्|औक्ष्ण
        6.4.135|T|तक्षन्|TASYEDAM|+अण्|ताक्ष्ण
        6.4.135|T|भ्रूणहन्|APATYA|+अण्|भ्रौणघ्न
        6.4.135|T|धृतराजन्|APATYA|+अण्|धार्तराज्ञ
        ~|T|वेमन्|TASYEDAM|+अण्|वैमन
        6.4.137~|N|पर्वन्|NAPUMSAKA|TA||पर्वणा
        6.4.137~|N|अथर्वन्|PUMS|TA||अथर्वणा
        6.4.137~|N|चर्मन्|NAPUMSAKA|TA||चर्मणा
        6.4.137~|N|तक्षन्|PUMS|TA||तक्ष्णा
        6.4.141|N|आत्मन्|PUMS|TA|MANTRA CHANDAS|त्मना
        ~|N|आत्मन्|PUMS|TA||आत्मना
        6.4.152|V|गार्ग्य||TA|LAT||=ACARA GOTRA|गार्गायते
        6.4.152|V|वात्स्य||TIP|LAT||=ACARA UPAMANA_KARMAN GOTRA|वात्सीयति
        6.4.153|T|बिल्वकीय|TATRA_BHAVA|+अण्|बैल्वक
        6.4.153|T|वेणुकीय|TATRA_BHAVA|+अण्|वैणुक
        6.4.154|T|कर्तृ|ATISHAYANA|CHANDAS +तृच्|करिष्ठ कर्तृतम
        6.4.162|T|ऋजु|ATISHAYANA|CHANDAS GUNA_VACANA|रजिष्ठ ऋजिष्ठ ऋजुतम
        6.4.165|T|गाथिन्|APATYA|+अण्|गाथिन
        6.4.165|T|केशिन्|APATYA|+अण्|कैशिन
        6.4.165|T|पणिन्|APATYA|+अण्|पाणिन
        6.4.166|T|शङ्खिन्|APATYA|+अण्|शाङ्खिन
        6.4.166|T|वज्रिन्|APATYA|+अण्|वाज्रिण
        6.4.170~|T|सुषामन्|APATYA|+अण्|सौषाम
        6.4.170~|T|चक्रवर्मन्|APATYA|+अण्|चाक्रवर्मण
        6.4.170~|T|सुत्वन्|APATYA|+अण्|सौत्वन
        6.4.171~|T|ब्रह्मन्|TASYEDAM|+अण्|ब्राह्म
        6.4.171~|T|ब्रह्मन्|APATYA|JATI +अण्|ब्राह्मण
        6.4.172|T|कर्मन्|SHILA|+ण|कार्म
        6.4.173~|T|उक्षन्|TASYEDAM|+अण्|औक्ष
        6.4.175|T|ऋतु|TATRA_BHAVA|CHANDAS +यत्|ऋत्व्य
        6.4.175|T|वास्तु|TATRA_BHAVA|CHANDAS +यत्|वास्त्व्य
        6.4.175|T|वस्तु|TASYEDAM|CHANDAS +अण्|वास्त्व
        6.4.175|T|हिरण्य|VIKARA|CHANDAS +मयट्|हिरण्यय हैरण्य
        3.4.117|V|01.0863||JHI|LOT|णिच्|CHANDAS|वर्धन्तु वर्धयन्तु
        3.4.117|V|05.0001||JHA|LIT||CHANDAS|सुन्विरे सुषुविरे
        7.1.7|V|02.0059||JHA|LAT||^सम्|विदते विद्रते
        7.1.7|V|02.0059||JHA|LOT||^सम्|विदताम् विद्रताम्
        7.1.7|V|02.0059||JHA|LANG||^सम्|अविदत अविद्रत
        7.1.8|V|02.0004||JHA|LANG||CHANDAS|अदुहत अदुह्र अदुह्रत दुहत दुह्र दुह्रत
        7.1.10|N|देव|PUMS|BHIS|CHANDAS|देवेभिः देवैः
        7.1.10|N|नदी|STRI|BHIS|CHANDAS|नद्यैः नदीभिः
        ~|N|देव|PUMS|BHIS||देवैः
        7.1.16|N|पूर्व RELATIVE_POSITION|PUMS|NGASI||पूर्वस्मात् पूर्वात्
        7.1.16|N|पूर्व RELATIVE_POSITION|PUMS|NGI||पूर्वस्मिन् पूर्वे
        7.1.16|N|उत्तर RELATIVE_POSITION|NAPUMSAKA|NGI||उत्तरस्मिन् उत्तरे
        7.1.16|N|स्व|PUMS|NGASI||स्वस्मात् स्वात्
        7.1.16|N|अन्तर EXTERIOR_ASSOCIATION|PUMS|NGI||अन्तरस्मिन् अन्तरे
        ~|N|सर्व|PUMS|NGI||सर्वस्मिन्
        7.1.26~|N|इतर|NAPUMSAKA|SU|CHANDAS|इतरम्
        ~|N|इतर|NAPUMSAKA|SU||इतरत्
        7.1.36|K|02.0059|SHATRU|||विद्वस् विदत्
        7.1.38|K|03.0011|KTVA|परि|णिच् CHANDAS|परिधापयित्वा परिधाप्य
        7.1.38|K|01.0232|KTVA||CHANDAS|अर्च्य अर्चित्वा
        7.1.39|N|चर्मन्|NAPUMSAKA|NGI|CHANDAS|चर्मन् चर्मणि
        7.1.39|N|मति|STRI|TA|CHANDAS|मती मत्या
        7.1.39|N|यन्तृ तृच्|PUMS|AU|CHANDAS|यन्तारा यन्तारौ
        7.1.39|N|ब्राह्मण|PUMS|SAS|CHANDAS|ब्राह्मणात् ब्राह्मणान्
        7.1.39|N|युष्मद्|PUMS|JAS|CHANDAS|युष्मे यूयम्
        7.1.39|N|अस्मद्|PUMS|JAS|CHANDAS|अस्मे वयम्
        7.1.39|N|उरु|PUMS|TA|CHANDAS|उरुया उरुणा
        7.1.39|N|धृष्णु|PUMS|TA|CHANDAS|धृष्णुया धृष्णुना
        7.1.39|N|नाभि|STRI|NGI|CHANDAS|नाभा नाभौ नाभ्याम्
        7.1.39|N|अनुष्टुभ्|STRI|TA|CHANDAS|अनुष्ट्या अनुष्टुभा
        7.1.39|N|साधु|NAPUMSAKA|AM|CHANDAS|साधुया साधु
        7.1.39|N|वसन्त|PUMS|NGI|CHANDAS|वसन्ता वसन्ते
        7.1.40|V|01.0545||MIP|LUNG||CHANDAS|क्रमीम् क्रमिषम् अक्रमीम् अक्रमिषम्
        7.1.41|V|02.0026||TA|LAT||CHANDAS|शये शयते शेते
        7.1.41|V|02.0004||TA|LOT||CHANDAS|दुहाम् दुग्धाम्
        7.1.42|V|01.1157||DHVAM|LOT||CHANDAS|यजध्वात् यजध्वम्
        7.1.44|V|05.0001||THA|LOT||CHANDAS|सुनुतात् सुनोत सुनोतन सुनुतन सुनुथन सुनुत
        7.1.45|V|03.0011||THA|LOT||CHANDAS|धत्तात् दधात दधातन धत्तन धत्थन धत्त धात धातात् धातन धाथन
        7.1.46|V|01.1160||MAS|LAT||CHANDAS|वसामसि वसामः
        7.1.47|K|03.0010|KTVA||CHANDAS|दत्त्वाय दत्त्वा
        7.1.48|K|01.1157|KTVA||CHANDAS|इष्ट्वीनम् इष्ट्वा
        7.1.49|K|02.0047|KTVA||CHANDAS|स्नात्वी स्नात्वा
        7.1.49|K|01.1074|KTVA||CHANDAS|पीत्वी पीत्वीनम् पीत्वा
        7.1.50|N|ब्राह्मण|PUMS|JAS|CHANDAS|ब्राह्मणासः ब्राह्मणाः
        7.1.50|N|पूर्व RELATIVE_POSITION|PUMS|JAS|CHANDAS|पूर्वासः पूर्वे पूर्वाः
        7.1.51|V|अश्व||TIP|LAT|क्यच्|ATMAPRITI|अश्वस्यति
        7.1.51|V|लवण||TIP|LAT|क्यच्|ATMAPRITI|लवणस्यति
        ~|V|अश्व||TIP|LAT|क्यच्||अश्वीयति
        7.1.56|N|श्री|STRI|AM_6|CHANDAS|श्रीणाम्
        7.1.56|N|ग्रामणी 01.1049 क्विप्|PUMS|AM_6|CHANDAS|ग्रामणीनाम्
        ~|N|ग्रामणी 01.1049 क्विप्|PUMS|AM_6||ग्रामण्याम्
        7.1.57|N|गो|PUMS|AM_6|RK_PADANTA CHANDAS|गोनाम् गवाम्
        ~|N|गो|PUMS|AM_6||गवाम्
        7.1.58~|V|01.0303||TA|LUT|||कुण्डिता
        7.1.68~|S|01.1130||सु|KRCCHRAKRCCHRA|सुलभ
        7.1.68~|S|01.1130||दुर्|KRCCHRAKRCCHRA|दुर्लभ
        7.1.68~|S|01.1130||सु|BHAVA|सुलाभ
        7.1.71|N|युज् 07.0007 क्विन्|PUMS|SU||युङ्
        7.1.71|N|युज् 07.0007 क्विन्|PUMS|AU||युञ्जौ
        7.1.71|N|युज् 07.0007 क्विन्|PUMS|JAS||युञ्जः
        ~|N|अश्वयुज् 07.0007 क्विप्|PUMS|SU||अश्वयुक्
        ~|N|अश्वयुज् 07.0007 क्विप्|PUMS|AU||अश्वयुजौ
        7.1.76|N|अक्षि|NAPUMSAKA|BHIS|CHANDAS|अक्षभिः अक्षिभिः
        7.1.76|N|अस्थि|NAPUMSAKA|JAS|CHANDAS|अस्थानि अस्थीनि अस्था
        7.1.77|N|अक्षि|NAPUMSAKA|AU|CHANDAS|अक्षी अक्षिणी
        7.1.77|N|अक्षि|NAPUMSAKA|BHYAM_3|CHANDAS|अक्षीभ्याम् अक्षिभ्याम्
        7.1.83|N|ईदृश् 01.1143 क्विन्|PUMS|SU|CHANDAS|ईदृङ्
        7.1.83|N|सदृश् 01.1143 क्विन्|PUMS|SU|CHANDAS|सदृङ्
        ~|N|ईदृश् 01.1143 क्विन्|PUMS|SU||ईदृक्
        7.1.83|N|स्ववस्|PUMS|SU|CHANDAS|स्ववान्
        7.1.83|N|स्वतवस्|PUMS|SU|CHANDAS|स्वतवान्
        7.2.4~|V|04.0001||TIP|LUNG|||अदेवीत्
        7.2.4~|V|09.0054||TIP|LUNG|||अकोषीत्
        7.2.5~|V|09.0071||TIP|LUNG|||अग्रहीत्
        7.2.5~|V|01.0984||TIP|LUNG|||अवमीत्
        7.2.5~|V|08.0003||TIP|LUNG|||अक्षणीत्
        7.2.5~|V|02.0064||TIP|LUNG|||अश्वसीत्
        7.2.5~|V|02.0067||TIP|LUNG|||अजागरीत्
        7.2.6|V|02.0034||TIP|LUNG|||और्णवीत् और्णावीत् और्णुवीत्
        7.2.10~|K|08.0010|TRC|||कर्तृ
        7.2.10~|K|01.1151|TRC|||पक्तृ
        7.2.11~|K|01.1044|KTA|||श्रित
        7.2.11~|K|01.1044|TRC|||श्रयितृ
        7.2.11~|K|02.0027|KTA|||युत
        7.2.11~|K|09.0016|KTA|||लून
        7.2.12~|V|09.0071||TIP|LAT|सन्||जिघृक्षति
        7.2.12~|V|01.1043||TIP|LAT|सन्||जुघुक्षति
        7.2.12~|V|02.0028||TIP|LAT|सन्||रुरूषति
        7.2.14~|K|01.1165|KTA|||शून
        7.2.14~|K|06.0010|KTA|||लग्न
        7.2.14~|K|06.0009|KTA|उद्||उद्विग्न
        7.2.14~|K|04.0045|KTA|||दीप्त
        7.2.15~|K|05.0010|KTA|वि||विधूत
        7.2.15~|K|01.1043|KTA|||गूढ
        7.2.15~|K|01.0863|KTA|||वृद्ध
        7.2.16~|K|04.0158|KTA|||मिन्न
        7.2.16~|K|04.0085|KTA|||स्विन्न
        7.2.17|K|04.0158|KTA||BHAVADIKARMAN|मिन्न मेदित
        7.2.17|K|04.0158|KTA|प्र|BHAVADIKARMAN|प्रमिन्न प्रमेदित
        7.2.18|K|01.0854|KTA||MANTHA|क्षुब्ध
        ~|K|01.0854|KTA|||क्षुभित
        7.2.18|K|01.0932|KTA||MANAS_ARTHA|स्वान्त
        ~|K|01.0932|KTA|||स्वनित
        7.2.18|K|01.0928|KTA||TAMAS_ARTHA|ध्वान्त
        ~|K|01.0928|KTA|||ध्वनित
        7.2.18|K|01.0895|KTA||SAKTA|लग्न
        ~|K|01.0895|KTA|||लगित
        7.2.18|K|01.0233|KTA||AVISPASHTA|म्लिष्ट
        ~|K|01.0233|KTA|||म्लेच्छित
        7.2.18|K|01.0447|KTA|वि|SVARA_ARTHA|विरिब्ध
        ~|K|01.0447|KTA|वि||विरेभित
        7.2.18|K|01.0955|KTA||ANAYASA|फाण्ट
        ~|K|01.0955|KTA|||फणित
        7.2.18|K|01.0732|KTA||BHRSHA_ARTHA|बाढ
        ~|K|01.0732|KTA|||बाहित
        7.2.19|K|05.0025|KTA||VAIYATYA|धृष्ट
        ~|K|05.0025|KTA|||धर्षित
        1.2.7~|K|09.0054|KTVA|||कुषित्वा
        1.2.18~|K|04.0001|KTVA|||देवित्वा द्यूत्वा
        1.2.19~|K|02.0026|KTA|||शयित
        1.2.20~|K|04.0060|KTA||TITIKSHA|मर्षित
        ~|K|04.0060|KTA|||मृषित
        1.2.21|K|01.0842|KTA||BHAVADIKARMAN|द्युतित द्योतित
        1.2.21|K|01.0016|KTA||BHAVADIKARMAN|मुदित मोदित
        ~|K|01.0016|KTA|||मुदित
        1.2.22~|K|01.1121|KTA|||पवित पूत
        1.2.23|K|09.0049|KTVA|||ग्रथित्वा ग्रन्थित्वा
        1.2.23|K|06.0043|KTVA|||गुफित्वा गुम्फित्वा
        1.2.24|K|01.0216|KTVA|||वचित्वा वञ्चित्वा वक्त्वा
        1.2.24|K|01.0214|KTVA|||लुचित्वा लुञ्चित्वा
        1.2.25|K|04.0141|KTVA|||तृषित्वा तर्षित्वा
        1.2.25|K|04.0060|KTVA|||मृषित्वा मर्षित्वा
        1.2.25|K|04.0140|KTVA|||कृशित्वा कर्शित्वा
        1.2.26~|K|06.0092|KTVA|||लिखित्वा लेखित्वा
        7.2.19|K|01.0828|KTA|वि|VAIYATYA|विशस्त
        ~|K|01.0828|KTA|वि||विशसित
        7.2.20|K|01.0835|KTA||STHULA_BALAVAT|दृढ
        7.2.20|K|01.0834|KTA||STHULA_BALAVAT|दृढ
        ~|K|01.0835|KTA|||दृंहित
        ~|K|01.0834|KTA|||दृहित
        7.2.21|K|01.0877|KTA|परि|PRABHU_ARTHA|परिवृढ
        ~|K|01.0877|KTA|परि||परिवृंहित
        ~|K|01.0852|KTA|परि||परिवृहित
        7.2.22|K|01.0781|KTA||KRCCHRA_GAHANA|कष्ट
        ~|K|01.0781|KTA|||कषित
        7.2.23|K|01.0741|KTA||AVISHABDANA|घुष्ट
        ~|K|01.0741|KTA|अव||अवघुषित
        7.2.24|K|01.0057|KTA|सम्||समर्ण समर्ण्ण
        7.2.24|K|01.0057|KTA|नि||न्यर्ण
        7.2.24|K|01.0057|KTA|वि||व्यर्ण
        ~|K|01.0057|KTA|||अर्दित
        7.2.25|K|01.0057|KTA|अभि|AVIDURYA|अभ्यर्ण
        ~|K|01.0057|KTA|अभि||अभ्यर्दित
        7.2.26|K|01.0862|KTA||णिच् ADHYAYANA_ARTHA|वृत्त
        ~|K|01.0862|KTA||णिच्|वर्तित
        7.2.27|K|04.0100|KTA||णिच्|दान्त दमित
        7.2.27|K|04.0098|KTA||णिच्|शान्त शमित
        7.2.27|K|04.0046|KTA||णिच्|पूर्ण पूरित
        7.2.27|K|04.0110|KTA||णिच्|दस्त दासित
        7.2.27|K|01.1032|KTA||णिच्|स्पष्ट स्पाशित
        7.2.27|K|10.0370|KTA|||छन्न छादित
        7.2.27|K|10.0118|KTA|||ज्ञप्त ज्ञपित
        7.2.29|K|04.0142|KTA||LOMAN_ARTHA|हृष्ट हृषित
        7.2.29|K|01.0806|KTA||LOMAN_ARTHA|हृष्ट हृषित
        7.2.30|K|01.1023|KTA|अप||अपचित अपचायित
        7.2.31|K|01.1080|KTA||CHANDAS|ह्रुत
        ~|K|01.1080|KTA|||ह्वृत
        7.2.32|K|01.1080|KTA|परि|CHANDAS NAN_PURVA|परिह्वृत
        7.2.33|K|01.1080|KTA||CHANDAS SOMA_ARTHA|ह्वरित
        7.2.34|K|01.0717|KTA||CHANDAS|ग्रसित ग्रस्त
        ~|K|01.0717|KTA|||ग्रस्त
        7.2.34|K|09.0007|KTA||CHANDAS|स्तभित स्तब्ध
        7.2.34|K|01.1003|KTA||CHANDAS|चत्त चतित
        ~|K|01.1003|KTA|||चतित
        7.2.34|K|01.0996|KTA|वि|CHANDAS|विकस्त विकसित
        7.2.34|K|01.0828|TRC|वि|CHANDAS|विशस्तृ विशसितृ
        7.2.34|K|01.0829|TRC||CHANDAS|शंस्तृ शंसितृ
        7.2.34|K|02.0070|TRC|प्र|CHANDAS|प्रशास्तृ प्रशासितृ
        ~|K|02.0070|TRC|प्र||प्रशासितृ
        7.2.34|K|01.1124|TRC||CHANDAS|तरुतृ तरूतृ तरितृ तरीतृ
        7.2.34|K|09.0045|TRC||CHANDAS|वरुतृ वरूतृ वरितृ वरीतृ
        7.2.34|V|01.0986||TIP|LAT||CHANDAS|क्षरिति क्षरति
        7.2.34|V|01.0984||TIP|LAT||CHANDAS|वमिति वमति
        7.2.39~|V|09.0045||TA|LING||ASHIS|वरिषीष्ट वृषीष्ट
        7.2.40~|V|01.1124||TAS|LUNG|||अतारिष्टाम्
        7.2.46|K|09.0054|TRC|निस्||निष्कोष्टृ निष्कोषितृ
        ~|K|09.0054|TRC|||कोषितृ
        7.2.47|K|09.0054|KTA|निस्||निष्कुषित
        7.2.50|K|09.0058|KTVA|||क्लिष्ट्वा क्लिशित्वा
        7.2.50|K|04.0057|KTA|||क्लिष्ट क्लिशित
        7.2.53|K|01.0215|KTA||PUJA|अञ्चित
        7.2.53|K|01.0215|KTVA||PUJA|अञ्चित्वा
        ~|K|01.0215|KTA|||अक्न
        7.2.54|K|06.0025|KTA|वि||विलुभित
        7.2.54|K|06.0025|KTVA|||लुभित्वा लोभित्वा
        ~|K|04.0153|KTA|||लुब्ध
        7.2.61~|V|02.0044||SIP|LIT|||ययाथ ययिथ
        7.2.61~|V|05.0005||SIP|LIT|||चिचेथ चिचयिथ चिकेथ चिकयिथ
        7.2.62~|V|01.1151||SIP|LIT|||पपक्थ पेचिथ
        7.2.62~|V|05.0017||SIP|LIT|||शशक्थ शेकिथ
        7.3.1|T|देविका|TATRA_BHAVA||दाविक
        7.3.1|T|शिंशपा|VIKARA||शांशप शिंशपामय
        7.3.1|T|दीर्घसत्र|TATRA_BHAVA||दार्घसत्र
        7.3.1|T|श्रेयस्|TASYEDAM||श्रायस
        7.3.2|T|केकय|APATYA|JANAPADA_KSHATRIYA|कैकेय
        7.3.2|T|प्रलय|TATAH_AGATA||प्रालेय
        7.3.5|T|न्यग्रोध|VIKARA||नैयग्रोध न्यग्रोधमय
        ~|T|न्यग्रोधमूल|TATRA_BHAVA||न्याग्रोधमूल
        7.3.7~|T|स्वागत|CARATI||स्वागतिक
        7.3.7~|T|स्वध्वर|CARATI||स्वाध्वरिक
        7.3.7~|T|स्वङ्ग|APATYA||स्वाङ्गि
        7.3.7~|T|व्यवहार|CARATI||व्यावहारिक
        7.3.8~|T|श्वभस्त्र|APATYA||श्वाभस्त्रि
        7.3.8~|T|श्वगण|CARATI||श्वागणिक श्वगणिक
        7.3.9|T|श्वपद|TASYEDAM||श्वापद शौवापद
        7.3.11|T|पूर्ववर्षा|TATRA_BHAVA|AVAYAVA_VACANA|पूर्ववार्षिक
        7.3.11|T|अपरवर्षा|TATRA_BHAVA|AVAYAVA_VACANA|अपरवार्षिक
        7.3.11|T|पूर्वहेमन्त|TATRA_BHAVA|AVAYAVA_VACANA|पूर्वहैमन पूर्वहैमन्त
        7.3.12|T|सुपञ्चाल|TATRA_BHAVA|JANAPADA_DESHA BAHUVACANA_VISHAYA|सुपाञ्चालक
        7.3.12|T|सर्वपञ्चाल|TATRA_BHAVA|JANAPADA_DESHA BAHUVACANA_VISHAYA|सर्वपाञ्चालक
        7.3.13|T|पूर्वपञ्चाल|TATRA_BHAVA|JANAPADA_DESHA BAHUVACANA_VISHAYA DIK_PURVA|पूर्वपाञ्चालक
        ~|T|पूर्वपञ्चाल|TATRA_BHAVA|JANAPADA_DESHA BAHUVACANA_VISHAYA|पौर्वपञ्चालक
        7.3.14|T|पूर्वेषुकामशमी|TATRA_BHAVA|PRACYA_DESHA DIK_PURVA|पूर्वैषुकामशम
        7.3.14|T|पूर्वकृष्णमृत्तिका|TATRA_BHAVA|PRACYA_DESHA DIK_PURVA|पूर्वकार्ष्णमृत्तिक
        7.3.18|T|प्रोष्ठपदा|JATA||प्रोष्ठपाद
        ~|T|प्रोष्ठपदा|TATRA_BHAVA||प्रौष्ठपद
        7.3.21|T|अग्नामरुत्|DEVATA|DEVATA_DVANDVA|आग्निमारुत
        6.3.28~|T|अग्नीवरुण|DEVATA|DEVATA_DVANDVA|आग्निवारुण
        6.3.28~|T|अग्नामरुत्|DEVATA|DEVATA_DVANDVA|आग्निमारुत
        7.3.21|T|अग्नाविष्णु|DEVATA|DEVATA_DVANDVA|आग्नावैष्णव
        ~|T|स्कन्दविशाख|DEVATA|DEVATA_DVANDVA|स्कान्दविशाख
        7.3.22~|T|सोमेन्द्र|DEVATA|DEVATA_DVANDVA|सौमेन्द्र
        7.3.23~|T|इन्द्रावरुण|DEVATA|DEVATA_DVANDVA|ऐन्द्रावरुण
        7.3.23~|T|मित्रावरुण|DEVATA|DEVATA_DVANDVA|मैत्रावरुण
        7.3.24|T|सुह्मनगर|TATRA_BHAVA|PRACYA_DESHA|सौह्मनागर
        ~|T|मद्रनगर|TATRA_BHAVA||माद्रनगर
        7.3.25|T|कुरुजङ्गल|TATRA_BHAVA||कौरुजङ्गल कौरुजाङ्गल
        7.3.25|T|विश्वधेनु|TATRA_BHAVA||वैश्वधेनव वैश्वधैनव
        7.3.25|T|सुवर्णवलज|TATRA_BHAVA||सौवर्णवलज सौवर्णवालज
        7.3.26|T|अर्धद्रोण|KRITA||आर्धद्रौणिक अर्धद्रौणिक
        7.3.26|T|अर्धकुडव|KRITA||आर्धकौडविक अर्धकौडविक
        7.3.27|T|अर्धप्रस्थ|KRITA||अर्धप्रस्थिक आर्धप्रस्थिक
        7.3.28|T|प्रवाहण|APATYA||प्रावाहणेय प्रवाहणेय
        7.3.29|T|प्रवाहणेय|APATYA||प्रावाहणेयि प्रवाहणेयि
        7.3.30|T|अशुचि|TASYA_BHAVA||आशौच अशौच अशुचित्व अशुचिता
        7.3.31|T|अयथातथ|TASYA_BHAVA||आयथातथ्य अयाथातथ्य अयथातथत्व अयथातथता
        7.3.44|F|कारक|ण्वुल्||कारिका
        7.3.44|F|सर्वक|अकच्||सर्विका
        7.3.45~|F|यक|अकच्||यका
        7.3.46|F|इभ्यक|कन्|AT_STHANIKA|इभ्यका इभ्यिका
        7.3.46|F|मूषिकक|कन्|AT_STHANIKA|मूषिकका मूषिकिका
        ~|F|सांकाश्यक|वुञ्||साङ्काश्यिका
        7.3.47|F|भस्त्रक|कन्|AT_STHANIKA|भस्त्रका भस्त्रिका
        7.3.47|F|अजक|कन्|AT_STHANIKA|अजका अजिका
        7.3.48|F|खट्वक|कन्|AT_STHANIKA ABHASHITAPUMSKA|खट्वका खट्विका खट्वाका
        7.3.49|F|खट्वक|कन्|AT_STHANIKA ABHASHITAPUMSKA|खट्वका खट्विका खट्वाका
        7.3.61~|K|07.0017|GHAN||PANI_ARTHA|भुज
        ~|K|07.0017|GHAN|||भोग
        7.3.61~|K|06.0023|GHAN|नि|UPATAPA_ARTHA|न्युब्ज
        7.3.62~|K|01.1157|GHAN|प्र|YAJNANGA|प्रयाज
        7.3.62~|K|01.1157|GHAN|अनु|YAJNANGA|अनुयाज
        ~|K|01.1157|GHAN|प्र||प्रयाग
        7.3.63~|K|01.0216|NYAT||GATI_ARTHA|वञ्च्य
        ~|K|01.0216|GHAN|||वङ्क
        7.3.64|K|04.0135|KA|नि||न्योक
        7.3.65~|K|01.1151|NYAT||AVASHYAKA|पाच्य
        7.3.65~|K|07.0004|NYAT||AVASHYAKA|रेच्य
        ~|K|07.0004|NYAT|||रेक्य
        7.3.68~|K|07.0007|NYAT|प्र|SHAKYA_ARTHA|प्रयोज्य
        ~|K|07.0007|NYAT|प्र||प्रयोग्य
        7.3.68~|K|07.0007|NYAT|नि|SHAKYA_ARTHA|नियोज्य
        7.3.69~|K|07.0017|NYAT||BHAKSHYA_ARTHA|भोज्य
        ~|K|07.0017|NYAT|||भोग्य
        7.3.81|V|09.0004||JHI|LAT||CHANDAS|मिनन्ति
        ~|V|09.0004||JHI|LAT|||मीनन्ति
        7.3.83~|V|03.0001||JHI|LANG|||अजुहवुः
        7.3.83~|V|03.0002||JHI|LANG|||अबिभयुः
        ~|V|05.0001||JHI|LING|||सुनुयुः
        7.3.88~|V|01.0001||TIP|LUNG|||अभूत्
        7.3.88~|V|02.0025||IT|LOT|||सुवै
        1.2.13~|V|01.1137||TA|LUNG||^सम्|अगंस्त अगत
        1.2.13~|V|01.1137||TA|LING||^सम् ASHIS|गंसीष्ट गसीष्ट
        1.2.15~|V|01.1139||TA|LUNG||^उद् ^आङ् GANDHANA|अयत
        1.2.16~|V|01.1139||TA|LUNG||^उप SVAKARANA|अयंस्त अयत
        7.3.97|V|01.0986||TIP|LUNG||CHANDAS|अक्षाः अक्षारीत् क्षाः क्षारीत्
        7.3.97|V|01.0635||TIP|LUNG||CHANDAS|अत्साः अत्सारीत् त्साः त्सारीत्
        7.3.97|V|02.0060||TIP|LANG||CHANDAS|आः आसीत् अः असीत्
        7.3.99|V|02.0062||TIP|LANG|||अरोदत् अरोदीत्
        7.3.99|V|02.0063||SIP|LANG|||अस्वपः अस्वपीः
        7.2.69|K|01.0535|KVASU||CHANDAS SANIM_PURVA|ससनिवस्
        ~|K|01.0535|KVASU||CHANDAS|सेनिवस्
        7.2.101|N|जरा टाप्|STRI|TA||जरसा जरया
        7.2.101|N|जरा टाप्|STRI|AU||जरसौ जरे
        7.2.101|N|जरा टाप्|STRI|NGE||जरसे जरायै
        7.2.101|N|जरा टाप्|STRI|AM_6||जरसाम् जराणाम्
        ~|N|जरा टाप्|STRI|BHIS||जराभिः
        5.2.32|T|नि|NASIKA_NATA||निबिड निबिरीस चिकिन चिपिट चिक्क
        5.2.33|T|नि|NASIKA_NATA||निबिड निबिरीस चिकिन चिपिट चिक्क
        6.1.1~|V|02.0067||TIP|LIT|||जजागार जागरामास
        6.1.5~|V|03.0010||JHI|LAT|||ददति
        6.1.7|V|01.1047||TIP|LIT||CHANDAS|दाधार दधार
        6.1.7|V|02.0029||TIP|LIT||CHANDAS|तूताव तुताव
        6.1.12|K|01.1025|KVASU|||दाश्वस्
        6.1.12|K|01.0988|KVASU|||साह्वस्
        6.1.12|K|01.1147|KVASU|||मीढ्वस्
        6.1.25|K|01.1118|KTA|प्रति||प्रतिशीन
        6.1.26|K|01.1118|KTA|अभि||अभिशीन अभिश्यान
        6.1.26|K|01.1118|KTA|अव||अवशीन अवश्यान
        6.1.27|K|02.0048|KTA||KSHIRA_HAVIS|शृत
        ~|K|02.0048|KTA|||श्राण
        6.1.35|V|01.1023||JHI|LIT||CHANDAS|चिक्युः चचायुः
        6.1.36|V|01.0003||ATHAM|LANG||CHANDAS|अपस्पृधेथाम् पस्पृधेथाम् अस्पर्धेथाम् स्पर्धेथाम्
        6.1.36|V|01.0232||JHI|LIT||CHANDAS|आनृचुः आनर्चुः
        6.1.36|V|01.0841||JHI|LIT||CHANDAS|आनृहुः आनर्हुः
        6.1.36|V|01.1108||THAS_A|LIT||CHANDAS|चिच्युषे चुच्युविषे
        6.1.36|K|09.0003|KTA||CHANDAS|श्रात श्रित श्रीत
        6.1.36|K|09.0003|KTA|आङ्|CHANDAS|आशीर्त आश्रीत
        6.1.37~|K|04.0078|KTA|||विद्ध
        6.1.38~|V|01.1161||TAS|LIT|||ऊयतुः ऊवतुः ववतुः
        6.1.43~|K|01.1162|KTVA|प्र||प्रव्याय
        6.1.44|K|01.1162|KTVA|परि||परिव्याय परिवीय
        6.1.48|V|09.0001||TIP|LAT|णिच्||क्रापयति
        6.1.48|V|01.1096||TIP|LAT|णिच्||जापयति
        6.1.52|V|06.0172||TIP|LIT||CHANDAS|चखाद चिखेद
        6.1.53|K|06.0131|NAMUL|अप||अपगारम् अपगोरम्
        6.1.60|N|शीर्षन्|NAPUMSAKA|NGAS|CHANDAS|शीर्ष्णः
        6.1.61|T|शिरस्|TATRA_BHAVA|SHARIRAVAYAVA|शीर्षण्य
        6.1.61|T|शिरस्|TATRA_BHAVA|SHARIRAVAYAVA KESHA|शीर्षण्य शिरस्य
        6.1.62|T|स्थूलशिरस्|TASYEDAM|+अण्|स्थौलशीर्ष
        6.1.63|N|पाद|PUMS|TA||पदा पादेन
        6.1.63|N|दन्त|PUMS|NGAS||दतः दन्तस्य
        6.1.63|N|हृदय|NAPUMSAKA|NGI||हृदि हृदये
        6.1.63|N|निशा टाप्|STRI|NGI||निशि निशायाम्
        6.1.63|N|यकृत्|NAPUMSAKA|TA||यक्ना यकृता
        6.1.63|N|उदक|NAPUMSAKA|TA||उद्ना उदकेन
        6.1.63|N|आस्य|NAPUMSAKA|TA||आस्ना आस्येन
        6.1.70|N|क्षेत्र|NAPUMSAKA|JAS|CHANDAS|क्षेत्रा क्षेत्राणि
        7.3.85|K|02.0067|NAMUL|||जागरम्
        7.4.2~|V|01.0005||TIP|LUNG|णिच्||अबबाधत्
        7.4.2~|V|02.0070||TIP|LUNG|णिच्||अशशासत्
        7.4.12~|V|09.0015||TAS|LIT|||शश्रतुः शशरतुः
        7.4.23|V|01.0735||TA|LAT||KARMANI ^सम्|उह्यते
        ~|V|01.0735||TA|LAT||KARMANI|ऊह्यते
        7.4.23|K|01.0735|KTVA|सम्||समुह्य
        7.4.24|V|02.0040||TIP|LING||ASHIS ^उद्|इयात्
        ~|V|02.0040||TIP|LING||ASHIS|ईयात्
        7.4.34|V|अशन||TIP|LAT|क्यच्|BUBHUKSHA|अशनायति
        7.4.34|V|उदक||TIP|LAT|क्यच्|PIPASA|उदन्यति
        7.4.34|V|धन||TIP|LAT|क्यच्|GARDHA|धनायति
        ~|V|धन||TIP|LAT|क्यच्||धनीयति
        7.4.36|V|वृष||TIP|LAT|क्यच्|CHANDAS|वृषण्यति
        7.4.36|V|रिष्ट||TIP|LAT|क्यच्|CHANDAS|रिषण्यति
        7.4.37|V|अश्व||TIP|LAT|क्यच्|CHANDAS|अश्वायति
        7.4.38|V|देव||TIP|LAT|क्यच्|CHANDAS YAJUSH KATHAKA|देवायति
        7.4.39|V|पृतना||TIP|LAT|क्यच्|CHANDAS RCI|पृतन्यति
        7.4.39|V|कवि||TIP|LAT|क्यच्|CHANDAS RCI|कव्यति
        7.4.41|K|04.0040|KTA|नि||निशित निशात
        7.4.41|K|04.0041|KTA|अव||अवच्छित अवच्छात
        7.4.44|K|03.0009|KTVA||CHANDAS|हित्वा हात्वा
        ~|K|03.0009|KTVA|||हित्वा
        7.4.45|K|03.0011|KTA|सु|CHANDAS|सुधित
        7.4.45|V|03.0011||THAS_A|LOT||CHANDAS|धिष्व धत्स्व धास्व
        7.4.45|V|03.0011||IT|LING||CHANDAS ASHIS|धिषीय
        7.4.51|V|08.0010||TAS|LUT|||कर्तारौ
        7.4.58~|V|05.0016||TIP|LAT|सन्||ईप्सति
        7.4.74|V|02.0025||TIP|LIT||CHANDAS|ससूव
        7.4.89|K|01.0640|KTIN|||चूर्ति
        7.4.89|K|01.0594|KTIN|प्र||प्रफुल्ति
        8.2.33~|K|04.0095|KTA|||मूढ मुग्ध
    """.trimIndent().lines().filter { it.isNotBlank() }

    private fun environments(said: List<String>) = said.filter { it[0].code < 0x80 && it[0] != '+' }.map(DerivationalEnvironment::valueOf).toSet()
    private fun affixes(said: List<String>) = said.filter { it[0] == '+' }.map { it.drop(1) }

    /** The word with its upasarga joined: वि + अर्ण → व्यर्ण. */
    private fun joined(cells: List<String>, result: DerivationResult): List<DerivationResult> = if (cells[2].isEmpty()) listOf(result) else
        KrdantaEngine().joinedWords(cells[0], listOf(cells[2]), null, "", result.final).take(1).map { (word, _) ->
            result.copy(final = result.final.copy(terms = listOf(DerivationTerm(word, word, TermKind.PRATIPADIKA, upadesha = word)))) }

    /** The derivations of the [row]: its kind and the cells after it. */
    internal fun results(row: String): List<DerivationResult> {
        val kind = row.substringBefore("|")
        val cells = row.substringAfter("|").split("|")
        val said = if (kind == "V") emptyList() else cells.last().split(" ").filter { it.isNotEmpty() }
        return when (kind) {
            "V" -> VerbSensesTest().results("|" + row.substringAfter("|"))
            "N" -> SupAffix.valueOf(cells[2]).let { cells[0].split(" ").let { stem -> SubantaEngine().deriveAll(SubantaDerivationRequest(stem[0], it.vibhakti, it.vacana, Linga.valueOf(cells[1]), environments = environments(said),
                sourceDhatuId = stem.firstOrNull { cell -> cell[0].isDigit() }, sourceSuffixUpadeshas = setOfNotNull(stem.drop(1).firstOrNull { cell -> cell[0].code >= 0x80 }),
                lexicalUses = stem.filter { cell -> cell[0] in 'A'..'Z' }.map(LexicalUse::valueOf).toSet())) } }
            "K" -> KrdantaEngine().deriveAll(KrdantaDerivationRequest(cells[0], Samjna.valueOf(cells[1]), cells[2].ifEmpty { null }, said.filter { it[0].code >= 0x80 }, environments = environments(said)))
                .flatMap { result -> joined(cells, result) }
            "S" -> KrtSenseEngine().deriveAll(KrtSenseRequest(cells[0].substringBefore(" "), DerivationalMeaning.valueOf(said.first()), cells[1].substringBefore(" ").ifEmpty { null },
                cells[1].substringAfter(" ", "").ifEmpty { null }?.let(UpapadaRelation::valueOf), cells[2].split(" ").filter { it.isNotEmpty() }, cells[0].endsWith("णिच्"), environments(said.drop(1)),
                affix = affixes(said).firstOrNull())).map { it.derivation.copy(final = it.derivation.final) }
            "F" -> StriPratyayaEngine().deriveAll(StriPratyayaRequest(cells[0], Samjna.TAP, sourceSuffixUpadeshas = setOf(cells[1]), environments = environments(said)))
            else -> TaddhitaEngine().deriveAll(TaddhitaDerivationRequest(cells[0], DerivationalMeaning.valueOf(cells[1]), environments(said), affixes(said).toSet()))
        }
    }

    /** 8.4.56: before a pause either sound may stand. */
    private val pause = mapOf("द्" to "त्", "ग्" to "क्")

    @Test
    fun `each sutra gives the forms of the Kashika`() {
        val wrong = table.parallelStream().map { row ->
            val sutra = row.substringBefore("|")
            val wanted = row.substringAfterLast("|").split(" ").toSet()
            val got = runCatching { results(row.substringAfter("|").substringBeforeLast("|")) }.getOrElse { return@map "$row ! ${it.message?.take(200)}" }
            // The doubled and nasal spellings of 8.4.46–8.4.57 are options of every word, and are left out.
            val plain = got.filter { result -> result.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.57", "8.4.59") } }.ifEmpty { got }
            val forms = plain.map { it.final.surface }.map { form -> if (form in wanted) form else pause.entries.firstOrNull { form.endsWith(it.key) }?.let { form.dropLast(2) + it.value } ?: form }.toSet()
            val acted = sutra.endsWith("~") || got.any { result -> result.applications.any { it.sutra == sutra } }
            if (forms == wanted && acted) null else "$row -> $forms${if (forms == wanted) " by " + got.first().applications.map { it.sutra }.distinct() else ""}"
        }.toList().filterNotNull()
        assertEquals("", wrong.joinToString("\n"), "\n" + wrong.joinToString("\n") + "\nEND")
    }

    /** 7.1.43 is said of two words, 7.1.96 of a stem on its way to its feminine. */
    @Test
    fun `yajadhvainam and kroshtri`() {
        fun word(it: String) = SandhiEngine.Pada(DerivationTerm(it, it, TermKind.PRATIPADIKA, upadesha = it))
        fun joined(vararg said: DerivationalEnvironment) = SandhiEngine().join(word("यजध्वम्"), word("एनम्"), environments = said.toSet()).final.surface.replace(" ", "")
        assertEquals("यजध्वैनम्", joined(DerivationalEnvironment.CHANDAS))
        assertEquals("यजध्वमेनम्", joined())
        assertEquals("क्रोष्ट्री", StriPratyayaEngine().derive(StriPratyayaRequest("क्रोष्टु", Samjna.NIP)).final.surface)
    }

    /** दूरेपाक has the अच् of 3.1.134, which no request names. */
    @Test
    fun `7_3_53 gives the paka of durepaka`() {
        val root = DerivationTerm("dhatu", "पच्", TermKind.DHATU, upadesha = "डुपचँष्")
        val state = DerivationState(listOf(root, DerivationTerm("krt", "अच्", TermKind.PRATYAYA, upadesha = "अच्")), context = DerivationalContext(environments = setOf(DerivationalEnvironment.NYANKVADI)))
        assertEquals("पाक्", NyankvadinamCaSutra.apply(state).state.terms.first().surface)
        assertEquals(false, NyankvadinamCaSutra.matches(DerivationState(state.terms)))
    }

    /** 7.3.70 in the लेट् of the घु roots: सोमो ददद् गन्धर्वाय. */
    @Test
    fun `7_3_70 may drop the final of a ghu root in let`() {
        fun forms(root: String) = TingantaEngine().deriveAll(TingantaDerivationRequest(root, Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LET, pada = PadaType.PARASMAIPADA, letAugment = LetAugment.AT))
        assertEquals(listOf("ददत्", "ददात्"), forms("03.0010").map { it.final.surface }.filter { it.endsWith("त्") }.distinct().sorted())
        assertEquals(listOf("दधत्", "दधात्"), forms("03.0011").map { it.final.surface }.filter { it.endsWith("त्") }.distinct().sorted())
    }
}
