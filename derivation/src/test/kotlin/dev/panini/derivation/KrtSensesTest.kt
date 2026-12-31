package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals

/** 3.2 and 3.3: the speaker states the root, the words before it and the sense; the sūtras pick the affix. The examples are the Kāśikā's.
 * Where 8.4.45 and 8.4.63 are optional after उद् both spellings are listed: उन्नाय, उद्नाय. */
class KrtSensesTest {
    /** sūtra | root, णिच् or another affix of 3.1.5–3.1.31 | upapada, its relation | upasargas, or <the word before the upapada | sense, circumstances | forms */
    private val table = """
        3.2.108|सद्||उप|KARTR_BHUTA +क्वसुँ|उपसेदिवस्
        3.2.108|श्रु||उप|KARTR_BHUTA +क्वसुँ|उपशुश्रुवस्
        3.2.125|पच्|||KARTR SAMBODHANA|पचत् पचमान
        3.3.170|कृ|अवश्यम् SUP||KARTR AVASHYAKA|अवश्यङ्कारिन्
        3.3.170|03.0010|शत KARMAN||KARTR ADHAMARNYA|शतन्दायिन्
        3.3.174|भू|||KARTR ASHIH SAMJNA|भूति
        3.3.174|तन्|||KARTR ASHIH SAMJNA|तन्ति
        3.3.174|03.0010|देव KARTR||KARTR ASHIH SAMJNA|देवदत्त
        3.3.10|भुज्|||TUMARTHA KRIYARTHA|भोक्तुम् भोजक
        3.3.11|पच्|||TUMARTHA KRIYARTHA +घञ्|पाक
        3.3.11|भू|||TUMARTHA KRIYARTHA +क्तिन्|भूति
        3.3.12|लू|काण्ड KARMAN||TUMARTHA KRIYARTHA|काण्डलाव
        3.3.12|03.0010|गो KARMAN||TUMARTHA KRIYARTHA|गोदाय
        3.4.9|वच्|||TUMARTHA CHANDAS +से|वक्षे
        3.4.9|02.0040|||TUMARTHA CHANDAS +सेन्|एषे
        3.4.9|जीव्|||TUMARTHA CHANDAS +असे|जीवसे
        3.4.9|02.0040||प्र|TUMARTHA CHANDAS +क्से|प्रेषे
        3.4.9|श्रि|||TUMARTHA CHANDAS +कसेन्|श्रियसे
        3.4.9|चर्||उप आङ्|TUMARTHA CHANDAS +अध्यै|उपाचरध्यै
        3.4.9|हु||आङ्|TUMARTHA CHANDAS +कध्यै|आहुवध्यै
        3.4.9|श्रि|||TUMARTHA CHANDAS +कध्यैन्|श्रियध्यै
        3.4.9|01.1074|||TUMARTHA CHANDAS +शध्यै|पिबध्यै
        3.4.9|10.0229 णिच्|||TUMARTHA CHANDAS +शध्यैन्|मादयध्यै
        3.4.9|01.1074|||TUMARTHA CHANDAS +तवै|पातवै
        3.4.9|02.0025|||TUMARTHA CHANDAS +तवेङ्|सूतवे
        3.4.9|गम्|||TUMARTHA CHANDAS +तवेन्|गन्तवे
        3.4.9|कृ|||TUMARTHA CHANDAS +तवेन्|कर्तवे
        3.4.10|या||प्र|TUMARTHA CHANDAS|प्रयै
        3.4.11|दृश्|||TUMARTHA CHANDAS|दृशे
        3.4.12|भज्||वि|TUMARTHA CHANDAS SHAKTI +णमुल्|विभाजम्
        3.4.12|06.0167||अप|TUMARTHA CHANDAS SHAKTI +कमुल्|अपलुपम्
        3.4.13|चर्||अभि|TUMARTHA CHANDAS ISHVARA_YOGA +तोसुन्|अभिचरितोः
        3.4.13|लिख्||वि|TUMARTHA CHANDAS ISHVARA_YOGA +कसुन्|विलिखः
        3.4.13|तृद्||वि|TUMARTHA CHANDAS ISHVARA_YOGA +कसुन्|वितृदः
        3.4.14|02.0040||अनु|KRTYA CHANDAS +तवै|अन्वेतवै
        3.4.14|गाह्||अव|KRTYA CHANDAS +केन्|अवगाहे
        3.4.14|दृश् सन्|||KRTYA CHANDAS +केन्य|दिदृक्षेण्य
        3.4.14|श्रु सन्|||KRTYA CHANDAS +केन्य|शुश्रूषेण्य
        3.4.14|कृ|||KRTYA CHANDAS +त्वन्|कर्त्व
        3.4.15|चक्ष्||अव|KRTYA CHANDAS|अवचक्षे
        3.4.16|स्था||सम्|TUMARTHA CHANDAS BHAVA_LAKSHANA|संस्थातोः
        3.4.16|02.0040||उद्|TUMARTHA CHANDAS BHAVA_LAKSHANA|उदेतोः
        3.4.16|कृ||अप आङ्|TUMARTHA CHANDAS BHAVA_LAKSHANA|अपाकर्तोः
        3.4.16|वद्||प्र|TUMARTHA CHANDAS BHAVA_LAKSHANA|प्रवदितोः
        3.4.16|हु|||TUMARTHA CHANDAS BHAVA_LAKSHANA|होतोः
        3.4.16|जन्||वि|TUMARTHA CHANDAS BHAVA_LAKSHANA|विजनितोः
        3.4.17|सृप्||वि|TUMARTHA CHANDAS BHAVA_LAKSHANA|विसृपः
        3.4.17|तृद्||आङ्|TUMARTHA CHANDAS BHAVA_LAKSHANA|आतृदः
        3.4.66|भुज्|||TUMARTHA ALAMARTHA|भोक्तुम्
        3.4.18|कृ|अलम् SUP||SAHAKRIYA|अलङ्_कृत्वा
        3.4.18|कृ|खलु SUP||SAHAKRIYA|खलु_कृत्वा
        3.4.19|01.1116||अप|SAHAKRIYA VYATIHARA|अपमित्य अपमाय
        3.4.20|क्रम्||अति|SAHAKRIYA PARAVARA|अतिक्रम्य
        3.4.24|भुज्|अग्रे SUP||SAHAKRIYA|अग्रे_भोजम् अग्रे_भुक्त्वा
        3.4.22|भुज्|||SAHAKRIYA ABHIKSHNYA|भोजम् भुक्त्वा
        3.4.21|भुज्|||SAHAKRIYA|भुक्त्वा
        3.4.25|कृ|चोर KARMAN||SAHAKRIYA AKROSHA|चोरङ्कारम्
        3.4.26|कृ|स्वादु SUP||SAHAKRIYA|स्वादुङ्कारम्
        3.4.27|कृ|अन्यथा SUP||SAHAKRIYA|अन्यथाकारम्
        3.4.27|कृ|कथम् SUP||SAHAKRIYA|कथङ्कारम्
        3.4.28|कृ|यथा SUP||SAHAKRIYA ASUYA|यथाकारम्
        3.4.29|दृश्|कन्या KARMAN||SAHAKRIYA|कन्यादर्शम्
        3.4.29|विद्|ब्राह्मण KARMAN||SAHAKRIYA|ब्राह्मणवेदम्
        3.4.30|06.0168|यावत् SUP||SAHAKRIYA|यावद्वेदम्
        3.4.30|जीव्|यावत् SUP||SAHAKRIYA|यावज्जीवम्
        3.4.31|पूर् णिच्|चर्म KARMAN||SAHAKRIYA|चर्मपूरम्
        3.4.31|पूर् णिच्|उदर KARMAN||SAHAKRIYA|उदरपूरम्
        3.4.32|पूर् णिच्|गोष्पद KARMAN||SAHAKRIYA|गोष्पदपूरम् गोष्पदप्रम्
        3.4.33|क्नूय् णिच्|चेल KARMAN||SAHAKRIYA|चेलक्नोपम्
        3.4.34|कष्|निमूल KARMAN||SAHAKRIYA|निमूलकाषम्
        3.4.35|पिष्|शुष्क KARMAN||SAHAKRIYA|शुष्कपेषम्
        3.4.36|हन्|समूल KARMAN||SAHAKRIYA|समूलघातम्
        3.4.36|कृ|अकृत KARMAN||SAHAKRIYA|अकृतकारम्
        3.4.36|ग्रह्|जीव KARMAN||SAHAKRIYA|जीवग्राहम्
        3.4.37|हन्|पाणि KARANA||SAHAKRIYA|पाणिघातम्
        3.4.38|पिष्|उदक KARANA||SAHAKRIYA|उदपेषम्
        3.4.38|पिष्|तैल KARANA||SAHAKRIYA|तैलपेषम्
        3.4.39|वृत् णिच्|हस्त KARANA||SAHAKRIYA|हस्तवर्तम्
        3.4.39|ग्रह्|हस्त KARANA||SAHAKRIYA|हस्तग्राहम्
        3.4.40|पुष्|स्व KARANA||SAHAKRIYA|स्वपोषम्
        3.4.40|पुष्|गो KARANA||SAHAKRIYA|गोपोषम्
        3.4.41|09.0044|चक्र ADHIKARANA||SAHAKRIYA|चक्रबन्धम्
        3.4.42|09.0044|क्रौञ्च SUP||SAHAKRIYA SAMJNA|क्रौञ्चबन्धम्
        3.4.43|नश्|जीव KARTR||SAHAKRIYA|जीवनाशम्
        3.4.43|वह्|पुरुष KARTR||SAHAKRIYA|पुरुषवाहम्
        3.4.44|शुष्|ऊर्ध्व KARTR||SAHAKRIYA|ऊर्ध्वशोषम्
        3.4.44|04.0046|ऊर्ध्व KARTR||SAHAKRIYA|ऊर्ध्वपूरम्
        3.4.45|धा|घृत UPAMANA|नि|SAHAKRIYA|घृतनिधायम्
        3.4.45|नश्|अजक UPAMANA||SAHAKRIYA|अजकनाशम्
        3.4.47|दंश्|मूलक KARANA|उप|SAHAKRIYA|मूलकोपदंशम्
        3.4.48|हन्|दण्ड KARANA|उप|SAHAKRIYA|दण्डोपघातम्
        3.4.49|पीड् णिच्|पार्श्व ADHIKARANA|उप|SAHAKRIYA|पार्श्वोपपीडम्
        3.4.49|07.0001|व्रज ADHIKARANA|उप|SAHAKRIYA|व्रजोपरोधम्
        3.4.49|कृष्|पाणि ADHIKARANA|उप|SAHAKRIYA|पाण्युपकर्षम्
        3.4.50|ग्रह्|केश ADHIKARANA||SAHAKRIYA YUDDHA|केशग्राहम्
        3.4.51|कृष्|द्व्यङ्गुल ADHIKARANA|उद्|SAHAKRIYA PRAMANE|द्व्यङ्गुलोत्कर्षम्
        3.4.52|स्था|शय्या APADANA|उद्|SAHAKRIYA|शय्योत्थायम्
        3.4.53|ग्रह्|यष्टि KARMAN||SAHAKRIYA|यष्टिग्राहम्
        3.4.54|क्षिप्|भ्रू KARMAN|वि|SAHAKRIYA SVANGA|भ्रूविक्षेपम्
        3.4.54|01.0517|अक्षि KARMAN|नि|SAHAKRIYA SVANGA|अक्षिनिकाणम्
        3.4.55|पिष्|उरस् KARMAN|प्रति|SAHAKRIYA|उरᳶप्रतिपेषम्
        3.4.56|विश्|गेह KARMAN|अनु प्र|SAHAKRIYA|गेहानुप्रवेशम्
        3.4.56|पद्|गेह KARMAN|अनु प्र|SAHAKRIYA|गेहानुप्रपादम्
        3.4.56|स्कन्द्|गेह KARMAN|अव|SAHAKRIYA|गेहावस्कन्दम्
        3.4.57|04.0106|द्व्यह KARMAN|अति|SAHAKRIYA|द्व्यहात्यासम्
        3.4.57|तृष्|द्व्यह KARMAN||SAHAKRIYA|द्व्यहतर्षम्
        3.4.58|दिश्|नामन् KARMAN|आङ्|SAHAKRIYA|नामादेशम्
        3.4.58|ग्रह्|नामन् KARMAN||SAHAKRIYA|नामग्राहम्
        3.4.59|कृ|नीचैस् SUP||SAHAKRIYA|नीचैᳵकृत्य नीचैᳵ_कृत्वा नीचैᳵकारम्
        3.4.60|कृ|तिर्यक् SUP||SAHAKRIYA APAVARGA|तिर्यक्कृत्य तिर्यक्_कृत्वा तिर्यक्कारम्
        3.4.61|भू|मुखतस् SUP||SAHAKRIYA SVANGA|मुखतोभूय मुखतो_भूत्वा मुखतोभावम्
        3.4.62|कृ|नाना SUP||SAHAKRIYA CVYARTHA|नानाकृत्य नाना_कृत्वा नानाकारम्
        3.4.63|भू|तूष्णीम् SUP||SAHAKRIYA|तूष्णीम्भूय तूष्णीम्_भूत्वा तूष्णीम्भावम्
        3.4.64|भू|अन्वक् SUP||SAHAKRIYA ANULOMYA|अन्वग्भूय अन्वग्_भूत्वा अन्वग्भावम्
        3.4.68|भू|||KARTR +यत्|भव्य
        3.4.68|गै|||KARTR +यत्|गेय
        3.4.68|वच्||प्र|KARTR +अनीयर्|प्रवचनीय
        3.4.68|स्था||उप|KARTR +अनीयर्|उपस्थानीय
        3.4.68|जन्|||KARTR +यत्|जन्य
        3.4.68|प्लु||आङ्|KARTR +ण्यत्|आप्लाव्य
        3.4.68|पत्||आङ्|KARTR +ण्यत्|आपात्य
        3.4.71|कृ||प्र|KARTR_BHUTA ADIKARMAN|प्रकृत
        3.4.72|गम्|||KARTR_BHUTA +क्त|गत
        3.4.72|शी||उप|KARTR_BHUTA +क्त|उपशयित
        3.4.72|रुह्||आङ्|KARTR_BHUTA +क्त|आरूढ
        3.4.72|ग्लै|||KARTR_BHUTA AKARMAKA +क्त|ग्लान
        3.4.73|दाश्|||SAMPRADANA_ARTHA|दाश
        3.4.73|हन्|गो KARMAN||SAMPRADANA_ARTHA|गोघ्न
        3.4.76|आस्|||ADHIKARANA_ARTHA +क्त|आसित
        3.4.76|07.0017|||ADHIKARANA_ARTHA +क्त|भुक्त
        3.1.97|जि|||KRTYA|जेय
        3.1.97|दा|||KRTYA|देय
        3.1.97|भू||प्र|KRTYA|प्रभव्य
        3.1.124|पच्|||KRTYA|पाक्य पचेलिम
        3.1.124|हृ|||KRTYA|हार्य
        3.1.96|कृ|||KRTYA +तव्यत्|कर्तव्य
        3.1.96|कृ|||KRTYA +अनीयर्|करणीय
        3.1.98|लभ्|||KRTYA|लभ्य
        3.1.98|शप्|||KRTYA|शप्य
        3.1.124|कुप्|||KRTYA|कोप्य
        3.1.124|आप्|||KRTYA|आप्य
        3.1.99|शक्|||KRTYA|शक्य
        3.1.99|सह्|||KRTYA|सह्य
        3.1.100|गद्|||KRTYA|गद्य
        3.1.100|मद्|||KRTYA|मद्य
        3.1.100|चर्|||KRTYA|चर्य
        3.1.100|यम्|||KRTYA|यम्य
        3.1.124|मद्||प्र|KRTYA|प्रमाद्य
        3.1.100|चर्||आङ्|KRTYA DESHA|आचर्य
        3.1.124|चर्||आङ्|KRTYA|आचार्य
        3.1.101|वद्|नञ् SUP||KRTYA GARHYA|अवद्य
        3.1.101|पण्|||KRTYA PANITAVYA|पण्य
        3.1.124|पण्|||KRTYA|पाण्य
        3.1.101|09.0045|||KRTYA ANIRODHA|वर्य
        3.1.102|वह्|||KARANA_ARTHA|वह्य वहन
        3.1.124|वह्|||KRTYA|वाह्य
        3.1.103|ऋ|||KRTYA SVAMI_VAISHYA|अर्य
        3.1.124|ऋ|||KRTYA|आर्य
        3.1.104|सृ||उप|KRTYA PRAJANA|उपसर्य
        3.1.124|सृ||उप|KRTYA|उपसार्य
        3.1.105|जॄ|नञ् SUP||KARTR SANGATA|अजर्य
        3.1.106|वद्|ब्रह्मन् SUP||KRTYA|ब्रह्मोद्य ब्रह्मवद्य
        3.1.106|वद्|सत्य SUP||KRTYA|सत्योद्य सत्यवद्य
        3.1.124|वद्||प्र|KRTYA|प्रवाद्य
        3.1.107|भू|ब्रह्मन् SUP||BHAVA|ब्रह्मभूय
        3.1.107|भू|देव SUP||BHAVA|देवभूय
        3.1.108|हन्|ब्रह्मन् SUP||STRI_BHAVA|ब्रह्महत्या
        3.1.108|हन्|अश्व SUP||STRI_BHAVA|अश्वहत्या
        3.1.109|02.0040|||KRTYA|इत्य
        3.1.109|स्तु|||KRTYA|स्तुत्य
        3.1.109|शास्|||KRTYA|शिष्य
        3.1.109|05.0008|||KRTYA|वृत्य
        3.1.124|09.0045|||KRTYA|वार्य
        3.1.109|06.0147||आङ्|KRTYA|आदृत्य
        3.1.109|जुष्|||KRTYA|जुष्य
        3.1.110|वृत्|||KRTYA|वृत्य
        3.1.110|वृध्|||KRTYA|वृध्य
        3.1.124|चृत्|||KRTYA|चर्त्य
        3.1.124|सृज्|पाणि SUP||KRTYA|पाणिसर्ग्य
        3.1.111|खन्|||KRTYA|खेय
        3.1.112|भृ|||KRTYA|भृत्य
        3.1.124|भृ|||KRTYA SAMJNA|भार्य
        3.1.112|भृ||सम्|KRTYA|सम्भृत्य सम्भार्य
        3.1.113|मृज्||परि|KRTYA|परिमृज्य परिमार्ग्य
        3.1.114|05.0001|राजन् SUP||KRTYA|राजसूय
        3.1.114|सृ|||KARTR DEVATA_KARTR|सूर्य
        3.1.114|वद्|मृषा SUP||KRTYA|मृषोद्य
        3.1.114|गुप्|||KRTYA SAMJNA|कुप्य
        3.1.114|पच्|कृष्ट ADHIKARANA||KARTR|कृष्टपच्य
        3.1.114|व्यथ्|नञ् SUP||KARTR|अव्यथ्य
        3.1.115|भिद्|||KARTR NADI|भिद्य
        3.1.115|उज्झ्|||KARTR NADI|उद्ध्य
        3.1.116|04.0079|||ADHIKARANA_ARTHA NAKSHATRA|पुष्य
        3.1.116|सिध्|||ADHIKARANA_ARTHA NAKSHATRA|सिध्य
        3.1.117|पू||वि|KRTYA MUNJADI|विपूय
        3.1.97|पू||वि|KRTYA|विपव्य
        3.1.117|नी||वि|KRTYA MUNJADI|विनीय
        3.1.97|नी||वि|KRTYA|विनेय
        3.1.117|जि|||KRTYA MUNJADI|जित्य
        3.1.118|ग्रह्||प्रति|KRTYA CHANDAS|प्रतिगृह्य
        3.1.124|ग्रह्||प्रति|KRTYA|प्रतिग्राह्य
        3.1.119|ग्रह्||प्र|KRTYA PADA_ASVAIRIN|प्रगृह्य
        3.1.119|ग्रह्|ग्राम SUP||KRTYA PADA_ASVAIRIN|ग्रामगृह्य
        3.1.120|कृ|||KRTYA|कृत्य कार्य
        3.1.120|वृष्|||KRTYA|वृष्य वर्ष्य
        3.1.121|07.0007|||KRTYA PATTRA|युग्य
        3.1.124|07.0007|||KRTYA|योग्य
        3.1.122|वस्|अमा SUP||ADHIKARANA_ARTHA|अमावास्या अमावस्या
        3.1.123|खन्|||KRTYA CHANDAS|खन्य खान्य
        3.1.123|यज्|देव SUP||KRTYA CHANDAS|देवयज्या
        3.1.123|कृत्||निस्|KRTYA CHANDAS|निष्टर्क्य
        3.1.125|लू|||KRTYA AVASHYAKA|लाव्य
        3.1.97|लू|||KRTYA|लव्य
        3.1.125|पू|||KRTYA AVASHYAKA|पाव्य
        3.1.126|05.0001||आङ्|KRTYA|आसाव्य
        3.1.126|02.0027|||KRTYA|याव्य
        3.1.126|वप्|||KRTYA|वाप्य
        3.1.126|लप्|||KRTYA|लाप्य
        3.1.126|त्रप्|||KRTYA|त्राप्य
        3.1.126|चम्||आङ्|KRTYA|आचाम्य
        3.1.127|नी||आङ्|KRTYA ANITYA|आनाय्य
        3.1.97|नी||आङ्|KRTYA|आनेय
        3.1.128|नी||प्र|KRTYA ASAMMATI|प्रणाय्य
        3.1.97|नी||प्र|KRTYA|प्रणेय
        3.1.129|मा|||KRTYA MANA|पाय्य
        3.1.129|नी||सम्|KRTYA HAVIS|सांनाय्य
        3.1.129|चि||नि|KRTYA NIVASA_CITI_SHARIRA|निकाय्य
        3.1.129|धा|||KRTYA SAMIDHENI|धाय्या
        3.1.130|01.1074|कुण्ड KARANA||ADHIKARANA_ARTHA YAJNA_VISHAYA|कुण्डपाय्य
        3.1.131|चि||परि|KRTYA AGNI_AKHYA|परिचाय्य
        3.1.131|वह्||सम्|KRTYA AGNI_AKHYA|समूह्य
        3.1.132|चि|||KRTYA AGNI_AKHYA|चित्य
        3.1.132|चि|अग्नि KARMAN||STRI_BHAVA|अग्निचित्या
        3.1.136|स्था||प्र|KARTR|प्रस्थ
        3.1.136|ग्लै||सु|KARTR|सुग्ल
        3.1.137|01.1074||उद्|KARTR|उत्पिब
        3.1.137|घ्रा||वि|KARTR|विजिघ्र
        3.1.137|ध्मा||वि|KARTR|विधम
        3.1.137|धे||वि|KARTR|विधय
        3.1.137|दृश्||वि|KARTR|विपश्य
        3.1.137|दृश्|||KARTR|पश्य
        3.1.138|लिप्|||KARTR|लिम्प
        3.1.138|06.0168|||KARTR|विन्द
        3.1.138|धृ णिच्|||KARTR|धारय
        3.1.138|विद् णिच्|||KARTR|वेदय
        3.1.138|चित् णिच्|||KARTR|चेतय
        3.1.138|सह् णिच्|||KARTR|साहय
        3.1.139|03.0010|||KARTR|दद दाय
        3.1.139|03.0011|||KARTR|दध धाय
        3.1.136|03.0010||प्र|KARTR|प्रद
        3.1.140|01.0965|||KARTR|ज्वाल ज्वल
        3.1.140|चल्|||KARTR|चाल चल चलाचल
        3.1.140|तन्||अव|KARTR|अवतान
        3.1.141|श्यै||अव|KARTR|अवश्याय
        3.1.141|व्यध्|||KARTR|व्याध
        3.1.141|स्रु||आङ्|KARTR|आस्राव
        3.1.141|स्रु||सम्|KARTR|संस्राव
        3.1.141|02.0040||अति|KARTR|अत्याय
        3.1.141|सो||अव|KARTR|अवसाय
        3.1.141|हृ||अव|KARTR|अवहार
        3.1.141|लिह्|||KARTR|लेह
        3.1.141|श्लिष्|||KARTR|श्लेष
        3.1.141|श्वस्|||KARTR|श्वास
        3.1.142|दु|||KARTR|दाव
        3.1.142|नी|||KARTR|नाय
        3.1.143|ग्रह्|||KARTR|ग्राह ग्रह
        3.1.143|ग्रह्|||KARTR JALA|ग्राह
        3.1.143|ग्रह्|||KARTR NAKSHATRA|ग्रह
        3.1.143|भू|||KARTR|भाव भव
        3.1.144|ग्रह्|||KARTR GEHA|गृह
        3.1.145|नृत्|||KARTR SHILPIN|नर्तक
        3.1.145|खन्|||KARTR SHILPIN|खनक
        3.1.145|रञ्ज्|||KARTR SHILPIN|रजक
        3.1.146|गै|||KARTR SHILPIN|गाथक गायन
        3.1.147|गै|||KARTR SHILPIN|गाथक गायन
        3.1.148|03.0009|||KARTR VRIHI_KALA|हायन
        3.1.149|प्रु|||KARTR SADHUKARIN|प्रवक
        3.1.149|सृ|||KARTR SADHUKARIN|सरक
        3.1.149|लू|||KARTR SADHUKARIN|लवक
        3.1.150|जीव्|||KARTR ASHIH|जीवक
        3.1.150|नन्द्|||KARTR ASHIH|नन्दक
        3.3.2|वृत्|||UNADI_BHUTA|वर्त्मन्
        3.3.2|चर्|||UNADI_BHUTA|चर्मन्
        3.3.2|भस्|||UNADI_BHUTA|भस्मन्
        3.2.75|कृ||सु|KARTR +मनिँन्|सुकर्मन्
        3.2.75|यज्|||KARTR +वनिँप्|यज्वन्
        3.3.113|दा|||SAMPRADANA_ARTHA|दानीय
        3.3.113|पत्||प्र|APADANA_ARTHA|प्रपतन
        3.3.113|हृ|पाद APADANA||KARMAN_ARTHA|पादहारक
        3.3.113|चुप् णिच्|गले ADHIKARANA||KARMAN_ARTHA|गलेचोपक
        3.3.113|दा|||SAMPRADANA_ARTHA +यत्|देय
        3.3.113|शी|||ADHIKARANA_ARTHA +अनीयर्|शयनीय
        3.3.94|नी||उद्|STRI_BHAVA|उन्नीति उद्नीति
        3.3.94|श्रि||सम् उद्|STRI_BHAVA|समुच्छ्रिति समुच्श्रिति
        3.2.74|स्था|अश्व SUP||KARTR CHANDAS|अश्वत्थामन्
        3.2.27|वन्|ब्रह्मन् KARMAN||KARTR CHANDAS|ब्रह्मवनि
        3.2.27|सन्|गो KARMAN||KARTR CHANDAS|गोसनि गोषा
        3.2.27|रक्ष्|पथिन् KARMAN||KARTR CHANDAS|पथिरक्षि
        3.2.27|मथ्|हविस् KARMAN||KARTR CHANDAS|हविर्मथि
        3.2.63|सह्|तुर SUP||KARTR CHANDAS|तुरासाह्
        3.2.64|वह्|प्रष्ठ SUP||KARTR CHANDAS|प्रष्ठवाह्
        3.2.64|वह्|दित्य SUP||KARTR CHANDAS|दित्यवाह्
        3.2.65|वह्|कव्य SUP||KARTR CHANDAS|कव्यवाहन
        3.2.65|वह्|पुरीष SUP||KARTR CHANDAS AHITA|पुरीषवाहण
        3.2.65|वह्|पुरीष्य SUP||KARTR CHANDAS|पुरीष्यवाहन
        3.2.66|वह्|हव्य SUP||KARTR CHANDAS|हव्यवाहन
        3.2.64|वह्|हव्य SUP||KARTR CHANDAS ANTAHPADA|हव्यवाह्
        3.2.67|जन्|अप् SUP||KARTR CHANDAS|अब्जा
        3.2.67|जन्|गो SUP||KARTR CHANDAS|गोजा
        3.2.67|सन्|गो KARMAN||KARTR CHANDAS|गोसनि गोषा
        3.2.67|खन्|कूप KARMAN||KARTR CHANDAS|कूपखा
        3.2.67|क्रम्|दधि SUP||KARTR CHANDAS|दधिक्रा
        3.2.67|गम्|अग्रे SUP||KARTR CHANDAS|अग्रेगा अग्रेगावन्
        3.2.70|दुह्|काम KARMAN||KARTR|कामदुघ
        3.2.70|दुह्|घर्म KARMAN||KARTR|घर्मदुघ
        3.2.71|वह्|श्वेत KARTR||KARMAN_ARTHA MANTRA|श्वेतवाह्
        3.2.71|शंस्|उक्थ KARMAN||KARTR MANTRA|उक्थशास्
        3.2.71|दाश्|पुरस् SUP||KARMAN_ARTHA MANTRA|पुरोडाश्
        3.2.72|यज्||अव|KARTR MANTRA|अवयाज्
        3.2.73|यज्||उप|KARTR CHANDAS|उपयज्
        3.2.74|दा||सु|KARTR CHANDAS|सुद सुदामन् सुदीवन् सुदावन् सुदा
        3.2.74|पा|घृत KARMAN||KARTR CHANDAS|घृतपामन् घृतपीवन् घृतपावन् घृतपा
        3.2.75|शॄ||सु|KARTR|सुशर्मन्
        3.2.75|02.0040|प्रातर् SUP||KARTR|प्रातरित्वन्
        3.2.75|जन्||वि|KARTR|विजावन्
        3.2.75|गम्|अग्रे SUP||KARTR|अग्रेगावन्
        3.2.75|रिष्|||KARTR|रेष्
        3.2.75|धा|||KARTR +क्वनिँप्|धीवन्
        3.2.75|पा|||KARTR +क्वनिँप्|पीवन्
        3.2.88|हन्|मातृ KARMAN||KARTR_BHUTA CHANDAS|मातृहन् मातृघात
        3.2.88|हन्|पितृ KARMAN||KARTR_BHUTA CHANDAS|पितृहन् पितृघात
        3.2.104|04.0025|||KARTR_BHUTA|जरत्
        3.2.109|02.0040||उप|KARTR_BHUTA|उपेयिवस्
        3.2.109|02.0040|||KARTR_BHUTA|ईयिवस्
        3.2.109|02.0040||सम्|KARTR_BHUTA|समीयिवस्
        3.2.109|09.0059|नञ् SUP||KARTR_BHUTA|अनाश्वस्
        3.2.109|वच्||अनु|KARTR_BHUTA|अनूचान
        3.2.128|01.1121|||KARTR VARTAMANA|पवमान
        3.2.128|यज्|||KARTR VARTAMANA|यजमान
        3.2.129|भूष् णिच्|||TACCHILYA VARTAMANA|भूषयमाण भूषण
        3.2.129|वह्|||KARTR VARTAMANA VAYAS|वहमान
        3.2.129|पच्|||KARTR VARTAMANA SHAKTI|पचमान
        3.2.130|02.0041||अधि|KARTR AKRCCHRIN|अधीयत्
        3.2.130|धृ णिच्|||KARTR AKRCCHRIN|धारय धारयत्
        3.2.131|द्विष्|||KARTR AMITRA|द्विषत्
        3.2.132|05.0001|||KARTR YAJNA_SAMYOGA|सुन्वत्
        3.2.133|अर्ह्|||KARTR STUTI_KARTR|अर्हत्
        3.2.137|धृ णिच्|||TACCHILYA CHANDAS|धारयिष्णु
        3.2.137|पॄ णिच्|||TACCHILYA CHANDAS|पारयिष्णु
        3.2.156|जु||प्र|TACCHILYA|प्रजविन्
        3.2.166|यज् यङ्|||TACCHILYA|यायजूक
        3.2.166|जप् यङ्|||TACCHILYA|जञ्जपूक
        3.2.166|दंश् यङ्|||TACCHILYA|दन्दशूक
        3.2.170|मित्र क्यच्|||TACCHILYA CHANDAS|मित्रयु
        3.2.170|सुम्न क्यच्|||TACCHILYA CHANDAS|सुम्नयु
        3.2.171|पा|||TACCHILYA CHANDAS|पपि
        3.2.171|दा|||TACCHILYA CHANDAS|दारु ददि
        3.2.171|तॄ|||TACCHILYA CHANDAS|ततुरि
        3.2.171|गॄ|||TACCHILYA CHANDAS|जगुरि
        3.2.171|हन्|||TACCHILYA CHANDAS|जघ्नि
        3.2.171|धा|||TACCHILYA|दधि धातृ
        3.2.171|कृ|||TACCHILYA|कर्तृ चक्रि
        3.2.171|सृ|||TACCHILYA|सरण सृत्वर सृमर सस्रि
        3.2.171|जन्|||TACCHILYA|जज्ञि जनितृ
        3.2.171|गम्|||TACCHILYA|गत्वर जग्मि
        3.2.171|नम्|||TACCHILYA|नम्र नेमि
        3.2.171|सह् यङ्|||TACCHILYA|सासहि
        3.2.171|चल् यङ्|||TACCHILYA|चाचलि
        3.2.171|पत् यङ्|||TACCHILYA|पापति
        3.2.176|या यङ्|||TACCHILYA|यायावर
        3.2.187|ञिमिदाँ|||VARTAMANA_KTA|मिन्न
        3.2.187|ञिधृषाँ|||VARTAMANA_KTA VAIYATYA|धृष्ट
        3.2.188|04.0073|||VARTAMANA_KTA|मत
        3.2.188|06.0078|||VARTAMANA_KTA|इष्ट
        3.2.188|04.0068|||VARTAMANA_KTA|बुद्ध
        3.2.188|09.0043|||VARTAMANA_KTA|ज्ञात
        3.2.188|पूज् णिच्|||VARTAMANA_KTA|पूजित
        3.2.188|अर्च् णिच्|||VARTAMANA_KTA|अर्चित
        3.2.188|रक्ष्|||VARTAMANA_KTA|रक्षित
        3.3.34|स्तॄ||वि|KARAKA_SAMJNA CHANDONAMA|विष्टार
        3.3.43|क्रुश्||वि अव|KARMA_VYATIHARA|व्यावक्रोशी
        3.3.43|हस्||वि अव|KARMA_VYATIHARA|व्यावहासी
        3.3.43|लिख्||वि अव|KARMA_VYATIHARA|व्यावलेखी
        3.3.44|रु||सम्|ABHIVIDHI_BHAVA|सांराविण
        3.3.44|कूट्||सम्|ABHIVIDHI_BHAVA|साङ्कूटिन
        3.3.96|वृष्|||STRI_BHAVA MANTRA|वृष्टि
        3.3.96|06.0078|||STRI_BHAVA MANTRA|इष्टि
        3.3.96|पच्|||STRI_BHAVA MANTRA|पक्ति
        3.3.96|मन्|||STRI_BHAVA MANTRA|मति
        3.3.96|भू|||STRI_BHAVA MANTRA|भूति
        3.3.96|वी|||STRI_BHAVA MANTRA|वीति
        3.3.96|रा|||STRI_BHAVA MANTRA|राति
        3.3.102|कृ सन्|||STRI_BHAVA|चिकीर्षा
        3.3.102|हृ सन्|||STRI_BHAVA|जिहीर्षा
        3.3.102|पा सन्|||STRI_BHAVA|पिपासा
        3.3.102|लू यङ्|||STRI_BHAVA|लोलूया
        3.3.102|पुत्र क्यच्|||STRI_BHAVA|पुत्रीया
        3.3.102|पुत्र काम्यच्|||STRI_BHAVA|पुत्रकाम्या
        3.3.102|कण्डू यक्|||STRI_BHAVA|कण्डूया
        3.3.113|स्ना|||KARANA_ARTHA|स्नानीय स्नान
        3.3.113|07.0017|राजन् KARTR||KARMAN_ARTHA|राजभोजन
        3.3.127|भू|आढ्य KARTR|<ईषत्|KRCCHRAKRCCHRA|ईषदाढ्यम्भव
        3.3.127|भू|आढ्य KARTR|<दुस्|KRCCHRAKRCCHRA|दुराढ्यम्भव
        3.3.127|कृ|आढ्य KARMAN|<ईषत्|KRCCHRAKRCCHRA|ईषदाढ्यङ्कर
        3.3.127|कृ|आढ्य KARMAN|<सु|KRCCHRAKRCCHRA|स्वाढ्यङ्कर
        3.3.129|सद्||सु उप|KRCCHRAKRCCHRA CHANDAS|सूपसदन
        3.3.130|दुह्||सु|KRCCHRAKRCCHRA CHANDAS|सुदोहन
        3.3.130|विद्||सु|KRCCHRAKRCCHRA CHANDAS|सुवेदन
        3.3.130|शास्||दुस्|KRCCHRAKRCCHRA|दुःशासन
        3.3.130|युध्||दुस्|KRCCHRAKRCCHRA|दुर्योधन
        3.3.130|दृश्||दुस्|KRCCHRAKRCCHRA|दुर्दर्शन
        3.3.130|धृष्||दुस्|KRCCHRAKRCCHRA|दुर्धर्षण
        3.3.130|मृष्||दुस्|KRCCHRAKRCCHRA|दुर्मर्षण
        3.2.168|कृ सन्|||TACCHILYA|चिकीर्षु
        3.2.168|हृ सन्|||TACCHILYA|जिहीर्षु
        3.2.168|शंस्||आङ्|TACCHILYA|आशंसु
        3.2.168|भिक्ष्|||TACCHILYA|भिक्षाक भिक्षु
        3.2.150|जु|||TACCHILYA|जवन जू
        3.2.177|जु|||TACCHILYA|जवन जू
        3.2.177|10.0023|||TACCHILYA|ऊर्ज्
        3.3.97|जु|||STRI_BHAVA|जूति
        3.3.97|कॄत् णिच्|||STRI_BHAVA|कीर्ति कीर्तना
        3.2.37|मद्|इरा KARANA||KARTR|इरम्मद
        3.2.59|स्निह्||उद्|KARTR|उष्णिह्
        3.2.59|क्रुञ्च्|||KARTR|क्रुञ्च्
        3.2.6|दा|सर्व KARMAN|प्र|KARTR|सर्वप्रद
        3.2.6|ज्ञा|पथिन् KARMAN|प्र|KARTR|पथिप्रज्ञ
        3.2.7|ख्या|गो KARMAN|सम्|KARTR|गोसङ्ख्य
        3.2.22|कृ|कर्मन् KARMAN||KARTR BHRTI|कर्मकर
        3.2.1|कृ|कर्मन् KARMAN||KARTR|कर्मकार
        3.2.23|कृ|शब्द KARMAN||KARTR HETU_SHILA_ANULOMYA|शब्दकार
        3.2.23|कृ|श्लोक KARMAN||KARTR HETU_SHILA_ANULOMYA|श्लोककार
        3.2.23|कृ|कलह KARMAN||KARTR HETU_SHILA_ANULOMYA|कलहकार
        3.2.23|कृ|गाथा KARMAN||KARTR HETU_SHILA_ANULOMYA|गाथाकार
        3.2.23|कृ|वैर KARMAN||KARTR HETU_SHILA_ANULOMYA|वैरकार
        3.2.23|कृ|चाटु KARMAN||KARTR HETU_SHILA_ANULOMYA|चाटुकार
        3.2.23|कृ|सूत्र KARMAN||KARTR HETU_SHILA_ANULOMYA|सूत्रकार
        3.2.23|कृ|मन्त्र KARMAN||KARTR HETU_SHILA_ANULOMYA|मन्त्रकार
        3.2.23|कृ|पद KARMAN||KARTR HETU_SHILA_ANULOMYA|पदकार
        3.2.24|कृ|स्तम्ब KARMAN||KARTR|स्तम्बकरि
        3.2.24|कृ|शकृत् KARMAN||KARTR|शकृत्करि
        3.2.25|हृ|दृति KARMAN||KARTR PASHU|दृतिहरि
        3.2.25|हृ|नाथ KARMAN||KARTR PASHU|नाथहरि
        3.2.26|ग्रह्|फल KARMAN||KARTR|फलेग्रहि
        3.2.26|भृ|आत्मन् KARMAN||KARTR|आत्मम्भरि
        3.2.37|दृश्|उग्र KARMAN||KARTR|उग्रम्पश्य
        3.2.37|ध्मा|पाणि KARMAN||KARTR|पाणिन्धम
        3.2.55|हन्|पाणि KARMAN||KARTR SHILPIN|पाणिघ
        3.2.55|हन्|ताड KARMAN||KARTR SHILPIN|ताडघ
        3.2.59|यज्|ऋतु SUP||KARTR|ऋत्विज्
        3.2.59|धृष्|||KARTR|दधृष्
        3.2.59|युज्|||KARTR|युज्
        3.2.59|सृज्|||KARMAN_ARTHA|स्रज्
        3.2.59|दिश्|||KARMAN_ARTHA|दिश्
        3.2.69|अद्|क्रव्य KARMAN||KARTR|क्रव्याद्
        3.2.92|चि|श्येन KARMAN||KARMAN_ARTHA AGNI_AKHYA|श्येनचित्
        3.2.92|चि|कङ्क KARMAN||KARMAN_ARTHA AGNI_AKHYA|कङ्कचित्
        3.2.103|05.0001|||KARTR_BHUTA|सुत्वन्
        3.2.103|यज्|||KARTR_BHUTA|यज्वन्
        3.2.152|क्नूय्|||TACCHILYA|क्नूयितृ
        3.2.152|क्ष्माय्|||TACCHILYA|क्ष्मायितृ
        3.2.153|सूद्|||TACCHILYA|सूदितृ
        3.2.153|दीप्|||TACCHILYA|दीपितृ दीप्र
        3.2.153|दीक्ष्|||TACCHILYA|दीक्षितृ
        3.2.177|भ्राज्||वि|TACCHILYA|विभ्राज्
        3.2.177|भास्|||TACCHILYA|भासुर भास्वर भास्
        3.2.177|धुर्व्|||TACCHILYA|धुर्
        3.2.177|द्युत्||वि|TACCHILYA|विद्युत्
        3.2.177|पॄ|||TACCHILYA|पुर्
        3.2.177|स्तु|ग्रावन् KARMAN||TACCHILYA|ग्रावस्तुत्
        3.2.179|भू||वि|KARTR SAMJNA|विभू
        3.2.179|भू||प्रति|KARTR ANTARA|प्रतिभू
        3.2.180|भू||वि|KARTR|विभु
        3.2.180|भू||प्र|KARTR|प्रभु
        3.2.180|भू||सम्|KARTR|सम्भु
        3.2.186|पू|||KARANA_ARTHA RSHI|पवित्र
        3.2.186|पू|||KARTR DEVATA_KARTR|पवित्र
        3.3.32|स्तॄ||प्र|BHAVA|प्रस्तार
        3.3.42|चि||नि|BHAVA SANGHA|निकाय
        3.3.46|ग्रह्||प्र|BHAVA LIPSA|प्रग्राह
        3.3.47|ग्रह्||परि|BHAVA YAJNA_VISHAYA|परिग्राह
        3.3.48|वृ||नि|KARAKA_SAMJNA DHANYA|नीवार
        3.3.51|ग्रह्||अव|BHAVA VARSHA_PRATIBANDHA|अवग्राह अवग्रह
        3.3.52|ग्रह्||प्र|BHAVA VANIJ|प्रग्राह प्रग्रह
        3.3.53|ग्रह्||प्र|BHAVA RASHMI|प्रग्राह प्रग्रह
        3.3.54|वृ||प्र|BHAVA ACCHADANA_VISHESHA|प्रावार प्रवर
        3.3.55|भू||परि|BHAVA AVAJNANA|परिभाव परिभव
        3.3.71|सृ||उप|BHAVA PRAJANA|उपसर
        3.3.72|ह्वे||नि|BHAVA|निहव
        3.3.72|ह्वे||अभि|BHAVA|अभिहव
        3.3.72|ह्वे||उप|BHAVA|उपहव
        3.3.72|ह्वे||वि|BHAVA|विहव
        3.3.73|ह्वे||आङ्|KARAKA_SAMJNA YUDDHA|आहव
        3.3.18|ह्वे||आङ्|BHAVA|आह्वाय
        3.3.74|ह्वे||आङ्|KARAKA_SAMJNA NIPANA|आहाव
        3.3.78|हन्|अन्तर् SUP||KARAKA_SAMJNA DESHA|अन्तर्घन
        3.3.79|हन्||प्र|KARAKA_SAMJNA AGARA_EKADESHA|प्रघण प्रघाण
        3.3.80|हन्||उद्|KARAKA_SAMJNA ATYADHANA|उद्घन
        3.3.81|हन्||अप|KARAKA_SAMJNA ANGA_VISHESHA|अपघन
        3.3.83|हन्|स्तम्ब KARMAN||KARANA_ARTHA|स्तम्बघ्न स्तम्बघन
        3.3.86|हन्||सम्|KARAKA_SAMJNA GANA_PRASHAMSA|सङ्घ
        3.3.86|हन्||उद्|KARAKA_SAMJNA GANA_PRASHAMSA|उद्घ
        3.3.97|अव्|||STRI_BHAVA|ऊति
        3.3.97|यु|||STRI_BHAVA|यूति
        3.3.97|सो|||STRI_BHAVA|साति
        3.3.97|हन्|||STRI_BHAVA|हेति
        3.3.123|अञ्च्||उद्|KARANA_ARTHA ANUDAKA|उदङ्क
        3.3.124|नी||आङ्|KARANA_ARTHA JALA|आनाय
        3.2.1|कृ|कुम्भ KARMAN||KARTR|कुम्भकार
        3.2.1|कृ|नगर KARMAN||KARTR|नगरकार
        3.2.1|लू|काण्ड KARMAN||KARTR|काण्डलाव
        3.2.1|लू|शर KARMAN||KARTR|शरलाव
        3.2.1|हृ|भार KARMAN||KARTR|भारहार
        3.2.2|ह्वे|स्वर्ग KARMAN||KARTR|स्वर्गह्वाय
        3.2.2|वे|तन्तु KARMAN||KARTR|तन्तुवाय
        3.2.2|मा|धान्य KARMAN||KARTR|धान्यमाय
        3.2.3|दा|गो KARMAN||KARTR|गोद
        3.2.3|दा|कम्बल KARMAN||KARTR|कम्बलद
        3.2.3|त्रै|पार्ष्णि KARMAN||KARTR|पार्ष्णित्र
        3.2.1|दा|गो KARMAN|सम्|KARTR|गोसन्दाय
        3.2.4|स्था|सम SUP||KARTR|समस्थ
        3.2.4|स्था|विषम SUP||KARTR|विषमस्थ
        3.2.4|पा|द्वि SUP||KARTR|द्विप
        3.2.4|पा|पाद SUP||KARTR|पादप
        3.2.4|पा|कच्छ SUP||KARTR|कच्छप
        3.2.5|मृज्|तुन्द KARMAN|परि|KARTR|तुन्दपरिमृज
        3.2.5|नुद्|शोक KARMAN|अप|KARTR|शोकापनुद
        3.2.8|गै|सामन् KARMAN||KARTR|सामग
        3.2.8|गै|शक्र KARMAN||KARTR|शक्रग
        3.2.8|पा|सुरा KARMAN||KARTR|सुराप
        3.2.3|पा|क्षीर KARMAN||KARTR|क्षीरप
        3.2.9|हृ|अंश KARMAN||KARTR ANUDYAMANA|अंशहर
        3.2.9|हृ|रिक्थ KARMAN||KARTR ANUDYAMANA|रिक्थहर
        3.2.10|हृ|अस्थि KARMAN||KARTR VAYAS|अस्थिहर
        3.2.10|हृ|कवच KARMAN||KARTR VAYAS|कवचहर
        3.2.11|हृ|पुष्प KARMAN|आङ्|TACCHILYA|पुष्पाहर
        3.2.11|हृ|फल KARMAN|आङ्|TACCHILYA|फलाहर
        3.2.12|अर्ह्|पूजा KARMAN||KARTR|पूजार्ह
        3.2.12|अर्ह्|गन्ध KARMAN||KARTR|गन्धार्ह
        3.2.13|रम्|स्तम्ब SUP||KARTR|स्तम्बेरम
        3.2.13|जप्|कर्ण SUP||KARTR|कर्णेजप
        3.2.14|कृ|शम् SUP||KARTR SAMJNA|शङ्कर
        3.2.14|भू|शम् SUP||KARTR SAMJNA|शम्भव
        3.2.14|वद्|शम् SUP||KARTR SAMJNA|शंवद
        3.2.15|शी|ख ADHIKARANA||KARTR|खशय
        3.2.15|शी|गर्त ADHIKARANA||KARTR|गर्तशय
        3.2.16|चर्|कुरु ADHIKARANA||KARTR|कुरुचर
        3.2.16|चर्|मद्र ADHIKARANA||KARTR|मद्रचर
        3.2.17|चर्|भिक्षा SUP||KARTR|भिक्षाचर
        3.2.17|चर्|सेना SUP||KARTR|सेनाचर
        3.2.17|चर्|आदाय SUP||KARTR|आदायचर
        3.2.18|सृ|पुरस् SUP||KARTR|पुरःसर
        3.2.18|सृ|अग्रतस् SUP||KARTR|अग्रतःसर
        3.2.18|सृ|अग्रे SUP||KARTR|अग्रेसर
        3.2.19|सृ|पूर्व KARTR||KARTR|पूर्वसर
        3.2.1|सृ|पूर्व KARMAN||KARTR|पूर्वसार
        3.2.20|कृ|शोक KARMAN||KARTR HETU_SHILA_ANULOMYA|शोककर
        3.2.20|कृ|श्राद्ध KARMAN||KARTR HETU_SHILA_ANULOMYA|श्राद्धकर
        3.2.20|08.0010|यशस् KARMAN||KARTR HETU_SHILA_ANULOMYA|यशस्कर
        3.2.21|कृ|दिवा SUP||KARTR|दिवाकर
        3.2.21|कृ|विभा KARMAN||KARTR|विभाकर
        3.2.21|कृ|निशा KARMAN||KARTR|निशाकर
        3.2.21|कृ|प्रभा KARMAN||KARTR|प्रभाकर
        3.2.21|कृ|आदि KARMAN||KARTR|आदिकर
        3.2.21|कृ|बहु KARMAN||KARTR|बहुकर
        3.2.21|कृ|चित्र KARMAN||KARTR|चित्रकर
        3.2.21|कृ|बलि KARMAN||KARTR|बलिकर
        3.2.28|एज् णिच्|जन KARMAN||KARTR|जनमेजय
        3.2.28|एज् णिच्|अङ्ग KARMAN||KARTR|अङ्गमेजय
        3.2.29|धे|स्तन KARMAN||KARTR|स्तनन्धय
        3.2.29|ध्मा|नासिका KARMAN||KARTR|नासिकन्धम
        3.2.29|धे|नासिका KARMAN||KARTR|नासिकन्धय
        3.2.30|ध्मा|नाडी KARMAN||KARTR|नाडिन्धम
        3.2.30|धे|नाडी KARMAN||KARTR|नाडिन्धय
        3.2.30|ध्मा|मुष्टि KARMAN||KARTR|मुष्टिन्धम
        3.2.31|रुज्|कूल KARMAN|उद्|KARTR|कूलमुद्रुज
        3.2.31|वह्|कूल KARMAN|उद्|KARTR|कूलमुद्वह
        3.2.32|लिह्|वह KARMAN||KARTR|वहंलिह
        3.2.32|लिह्|अभ्र KARMAN||KARTR|अभ्रंलिह
        3.2.33|पच्|प्रस्थ KARMAN||KARTR PARIMANA_VACANA|प्रस्थम्पच
        3.2.33|पच्|द्रोण KARMAN||KARTR PARIMANA_VACANA|द्रोणम्पच
        3.2.34|पच्|मित KARMAN||KARTR|मितम्पच
        3.2.34|पच्|नख KARMAN||KARTR|नखम्पच
        3.2.35|तुद्|विधु KARMAN||KARTR|विधुन्तुद
        3.2.35|तुद्|अरुस् KARMAN||KARTR|अरुन्तुद
        3.2.36|दृश्|असूर्य KARMAN||KARTR|असूर्यम्पश्य
        3.2.36|तप्|ललाट KARMAN||KARTR|ललाटन्तप
        3.2.38|वद्|प्रिय KARMAN||KARTR|प्रियंवद
        3.2.38|वद्|वश KARMAN||KARTR|वशंवद
        3.2.39|तप् णिच्|द्विषत् KARMAN||KARTR|द्विषन्तप
        3.2.39|तप् णिच्|पर KARMAN||KARTR|परन्तप
        3.2.40|यम्|वाच् KARMAN||KARTR VRATA|वाचंयम
        3.2.41|दॄ णिच्|पुर् KARMAN||KARTR|पुरन्दर
        3.2.41|सह्|सर्व KARMAN||KARTR|सर्वंसह
        3.2.42|कष्|सर्व KARMAN||KARTR|सर्वङ्कष
        3.2.42|कष्|कूल KARMAN||KARTR|कूलङ्कष
        3.2.42|कष्|अभ्र KARMAN||KARTR|अभ्रङ्कष
        3.2.43|कृ|मेघ KARMAN||KARTR|मेघङ्कर
        3.2.43|कृ|भय KARMAN||KARTR|भयङ्कर
        3.2.43|कृ|अभय KARMAN||KARTR|अभयङ्कर
        3.2.44|कृ|क्षेम KARMAN||KARTR|क्षेमकार क्षेमङ्कर
        3.2.44|कृ|प्रिय KARMAN||KARTR|प्रियकार प्रियङ्कर
        3.2.45|भू|आशित SUP||KARANA_ARTHA|आशितम्भव
        3.2.46|भृ|विश्व KARMAN||KARTR SAMJNA|विश्वम्भर
        3.2.46|तॄ|रथ SUP||KARTR SAMJNA|रथन्तर
        3.2.46|जि|शत्रु KARMAN||KARTR SAMJNA|शत्रुञ्जय
        3.2.46|धृ णिच्|युग KARMAN||KARTR SAMJNA|युगन्धर
        3.2.46|दम्|अरि KARMAN||KARTR SAMJNA|अरिन्दम
        3.2.47|गम्|सुत KARMAN||KARTR SAMJNA|सुतङ्गम
        3.2.48|गम्|अन्त KARMAN||KARTR|अन्तग
        3.2.48|गम्|अत्यन्त KARMAN||KARTR|अत्यन्तग
        3.2.48|गम्|अध्वन् KARMAN||KARTR|अध्वग
        3.2.48|गम्|दूर KARMAN||KARTR|दूरग
        3.2.48|गम्|पार KARMAN||KARTR|पारग
        3.2.49|हन्|तिमि KARMAN||ASHIS|तिमिह
        3.2.49|हन्|शत्रु KARMAN||ASHIS|शत्रुह
        3.2.1|हन्|शत्रु KARMAN||KARTR|शत्रुघात
        3.2.50|हन्|क्लेश KARMAN|अप|KARTR|क्लेशापह
        3.2.50|हन्|तमस् KARMAN|अप|KARTR|तमोऽपह
        3.2.51|हन्|कुमार KARMAN||KARTR|कुमारघातिन्
        3.2.51|हन्|शीर्ष KARMAN||KARTR|शीर्षघातिन्
        3.2.52|हन्|जाया KARMAN||KARTR LAKSHANA|जायाघ्न
        3.2.52|हन्|पति KARMAN||KARTR LAKSHANA|पतिघ्न
        3.2.53|हन्|श्लेष्मन् KARMAN||KARTR AMANUSHYA_KARTR|श्लेष्मघ्न
        3.2.53|हन्|पित्त KARMAN||KARTR AMANUSHYA_KARTR|पित्तघ्न
        3.2.54|हन्|हस्तिन् KARMAN||KARTR SHAKTI|हस्तिघ्न
        3.2.54|हन्|कपाट KARMAN||KARTR SHAKTI|कपाटघ्न
        3.2.56|कृ|आढ्य KARMAN||KARANA_ARTHA CVYARTHA|आढ्यङ्करण
        3.2.56|कृ|सुभग KARMAN||KARANA_ARTHA CVYARTHA|सुभगङ्करण
        3.2.57|भू|आढ्य SUP||KARTR CVYARTHA|आढ्यम्भविष्णु आढ्यम्भावुक
        3.2.58|स्पृश्|घृत KARMAN||KARTR|घृतस्पृश्
        3.2.1|स्पृश्|उदक KARMAN||KARTR|उदकस्पर्श
        3.2.60|दृश्|तद् SUP||KARTR|तादृश तादृश् तादृक्ष
        3.2.60|दृश्|यद् SUP||KARTR|यादृश यादृश् यादृक्ष
        3.2.60|दृश्|किम् SUP||KARTR|कीदृश कीदृश् कीदृक्ष
        3.2.60|दृश्|इदम् SUP||KARTR|ईदृश ईदृश् ईदृक्ष
        3.2.60|दृश्|समान SUP||KARTR|सदृश सदृश् सदृक्ष
        3.2.60|दृश्|अन्य SUP||KARTR|अन्यादृश अन्यादृश् अन्यादृक्ष
        3.2.62|भज्|अर्ध KARMAN||KARTR|अर्धभाज्
        3.2.62|भज्||प्र|KARTR|प्रभाज्
        3.2.68|अद्|आम KARMAN||KARTR|आमाद्
        3.2.68|अद्|सस्य KARMAN||KARTR|सस्याद्
        3.2.1|अद्|अन्न KARMAN||KARTR|अन्नाद
        3.2.69|अद्|क्रव्य KARMAN||KARTR|क्रव्याद्
        3.2.77|स्था|शम् SUP||KARTR SAMJNA|शंस्थ शंस्था
        3.2.78|भुज्|उष्ण KARMAN||TACCHILYA|उष्णभोजिन्
        3.2.78|भुज्|शीत KARMAN||TACCHILYA|शीतभोजिन्
        3.2.79|क्रुश्|उष्ट्र UPAMANA||KARTR|उष्ट्रक्रोशिन्
        3.2.79|रु|ध्वाङ्क्ष UPAMANA||KARTR|ध्वाङ्क्षराविन्
        3.2.80|शी|स्थण्डिल ADHIKARANA||KARTR VRATA|स्थण्डिलशायिन्
        3.2.80|भुज्|अश्राद्ध KARMAN||KARTR VRATA|अश्राद्धभोजिन्
        3.2.81|पा|क्षीर KARMAN||KARTR ABHIKSHNYA|क्षीरपायिन्
        3.2.81|पा|कषाय KARMAN||KARTR ABHIKSHNYA|कषायपायिन्
        3.2.82|मन्|दर्शनीय KARMAN||KARTR|दर्शनीयमानिन्
        3.2.82|मन्|शोभन KARMAN||KARTR|शोभनमानिन्
        3.2.83|मन्|पण्डित KARMAN||KARTR ATMAMANA|पण्डितम्मन्य पण्डितमानिन्
        3.2.83|मन्|दर्शनीय KARMAN||KARTR ATMAMANA|दर्शनीयम्मन्य दर्शनीयमानिन्
        3.2.85|यज्|अग्निष्टोम KARANA||KARTR_BHUTA|अग्निष्टोमयाजिन्
        3.2.86|हन्|पितृव्य KARMAN||KARTR_BHUTA|पितृव्यघातिन्
        3.2.86|हन्|मातुल KARMAN||KARTR_BHUTA|मातुलघातिन्
        3.2.87|हन्|ब्रह्मन् KARMAN||KARTR_BHUTA|ब्रह्महन्
        3.2.87|हन्|भ्रूण KARMAN||KARTR_BHUTA|भ्रूणहन्
        3.2.87|हन्|वृत्र KARMAN||KARTR_BHUTA|वृत्रहन्
        3.2.89|कृ||सु|KARTR_BHUTA|सुकृत्
        3.2.89|कृ|कर्मन् KARMAN||KARTR_BHUTA|कर्मकृत्
        3.2.89|कृ|पाप KARMAN||KARTR_BHUTA|पापकृत्
        3.2.89|कृ|मन्त्र KARMAN||KARTR_BHUTA|मन्त्रकृत्
        3.2.89|कृ|पुण्य KARMAN||KARTR_BHUTA|पुण्यकृत्
        3.2.90|सु|सोम KARMAN||KARTR_BHUTA|सोमसुत्
        3.2.91|चि|अग्नि KARMAN||KARTR_BHUTA|अग्निचित्
        3.2.93|क्री|सोम KARMAN|वि|KARTR_BHUTA|सोमविक्रयिन्
        3.2.93|क्री|रस KARMAN|वि|KARTR_BHUTA|रसविक्रयिन्
        3.2.94|दृश्|मेरु KARMAN||KARTR_BHUTA|मेरुदृश्वन्
        3.2.94|दृश्|परलोक KARMAN||KARTR_BHUTA|परलोकदृश्वन्
        3.2.95|युध्|राजन् KARMAN||KARTR_BHUTA|राजयुध्वन्
        3.2.95|कृ|राजन् KARMAN||KARTR_BHUTA|राजकृत्वन्
        3.2.96|युध्|सह SUP||KARTR_BHUTA|सहयुध्वन्
        3.2.96|कृ|सह SUP||KARTR_BHUTA|सहकृत्वन्
        3.2.97|जन्|उपसर ADHIKARANA||KARTR_BHUTA|उपसरज
        3.2.97|जन्|मन्दुरा ADHIKARANA||KARTR_BHUTA|मन्दुरज
        3.2.98|जन्|बुद्धि APADANA||KARTR_BHUTA|बुद्धिज
        3.2.98|जन्|संस्कार APADANA||KARTR_BHUTA|संस्कारज
        3.2.98|जन्|दुःख APADANA||KARTR_BHUTA|दुःखज
        3.2.99|जन्||प्र|KARTR_BHUTA SAMJNA|प्रज
        3.2.100|जन्|स्त्री KARMAN|अनु|KARTR_BHUTA|स्त्र्यनुज
        3.2.101|जन्|अ SUP||KARTR_BHUTA|अज
        3.2.101|जन्|द्वि SUP||KARTR_BHUTA|द्विज
        3.2.135|कृ|||TACCHILYA|कर्तृ चक्रि
        3.2.135|वद्|||TACCHILYA|वदितृ
        3.2.136|कृ|अलम् SUP||TACCHILYA|अलङ्करिष्णु
        3.2.136|कृ||निर् आङ्|TACCHILYA|निराकरिष्णु
        3.2.136|जन्||प्र|TACCHILYA|प्रजनिष्णु
        3.2.136|पच्||उद्|TACCHILYA|उत्पचिष्णु
        3.2.136|मद्||उद्|TACCHILYA|उन्मदिष्णु उद्मदिष्णु उन्मादिन् उद्मादिन्
        3.2.136|रुच्|||TACCHILYA|रोचिष्णु
        3.2.136|त्रप्||अप|TACCHILYA|अपत्रपिष्णु
        3.2.136|वृत्|||TACCHILYA|वर्तिष्णु वर्तन
        3.2.136|वृध्|||TACCHILYA|वर्धिष्णु वर्धन
        3.2.136|सह्|||TACCHILYA|सहिष्णु
        3.2.136|चर्|||TACCHILYA|चरिष्णु
        3.2.138|भू|||TACCHILYA CHANDAS|भविष्णु
        3.2.139|ग्लै|||TACCHILYA|ग्लास्नु
        3.2.139|जि|||TACCHILYA|जिष्णु जयिन् जित्वर
        3.2.139|स्था|||TACCHILYA|स्थास्नु स्थावर
        3.2.139|भू|||TACCHILYA|भूष्णु
        3.2.140|त्रस्|||TACCHILYA|त्रस्नु
        3.2.140|गृध्|||TACCHILYA|गृध्नु गर्धन
        3.2.140|धृष्|||TACCHILYA|धृष्णु धृष्णज्
        3.2.140|क्षिप्|||TACCHILYA|क्षिप्नु
        3.2.141|शम्|||TACCHILYA|शमिन्
        3.2.141|तम्|||TACCHILYA|तमिन्
        3.2.141|दम्|||TACCHILYA|दमिन्
        3.2.141|श्रम्|||TACCHILYA|श्रमिन्
        3.2.141|भ्रम्|||TACCHILYA|भ्रमिन्
        3.2.141|मद्||प्र|TACCHILYA|प्रमादिन्
        3.2.142|पृच्||सम्|TACCHILYA|सम्पर्किन्
        3.2.142|रुध्||अनु|TACCHILYA|अनुरोधिन्
        3.2.142|यम्||आङ्|TACCHILYA|आयामिन्
        3.2.142|यस्||आङ्|TACCHILYA|आयासिन्
        3.2.142|सृ||परि|TACCHILYA|परिसारिन्
        3.2.142|सृज्||सम्|TACCHILYA|संसर्गिन्
        3.2.142|देव्||परि|TACCHILYA|परिदेविन्
        3.2.142|ज्वर्||सम्|TACCHILYA|सञ्ज्वारिन्
        3.2.142|क्षिप्||परि|TACCHILYA|परिक्षेपिन् परिक्षेपक
        3.2.142|रट्||परि|TACCHILYA|परिराटिन् परिराटक
        3.2.142|वद्||परि|TACCHILYA|परिवादिन् परिवादक
        3.2.142|दह्||परि|TACCHILYA|परिदाहिन्
        3.2.142|मुह्||परि|TACCHILYA|परिमोहिन्
        3.2.142|दुष्|||TACCHILYA|दोषिन्
        3.2.142|द्विष्|||TACCHILYA|द्वेषिन्
        3.2.142|द्रुह्|||TACCHILYA|द्रोहिन्
        3.2.142|दुह्|||TACCHILYA|दोहिन्
        3.2.142|युज्|||TACCHILYA|योगिन्
        3.2.142|क्रीड्||आङ्|TACCHILYA|आक्रीडिन्
        3.2.142|विच्||वि|TACCHILYA|विवेकिन्
        3.2.142|त्यज्|||TACCHILYA|त्यागिन्
        3.2.142|रञ्ज्|||TACCHILYA|रागिन्
        3.2.142|भज्|||TACCHILYA|भागिन्
        3.2.142|चर्||अति|TACCHILYA|अतिचारिन्
        3.2.142|चर्||अप|TACCHILYA|अपचारिन्
        3.2.142|मुष्||आङ्|TACCHILYA|आमोषिन्
        3.2.142|हन्||अभि आङ्|TACCHILYA|अभ्याघातिन्
        3.2.143|कष्||वि|TACCHILYA|विकाषिन्
        3.2.143|लस्||वि|TACCHILYA|विलासिन्
        3.2.143|कत्थ्||वि|TACCHILYA|विकत्थिन्
        3.2.143|स्रम्भ्||वि|TACCHILYA|विस्रम्भिन्
        3.2.144|लष्||वि|TACCHILYA|विलाषिन्
        3.2.145|लप्||प्र|TACCHILYA|प्रलापिन्
        3.2.145|सृ||प्र|TACCHILYA|प्रसारिन्
        3.2.145|द्रु||प्र|TACCHILYA|प्रद्राविन्
        3.2.145|मथ्||प्र|TACCHILYA|प्रमाथिन्
        3.2.145|वद्||प्र|TACCHILYA|प्रवादिन्
        3.2.145|वस्||प्र|TACCHILYA|प्रवासिन्
        3.2.146|निन्द्|||TACCHILYA|निन्दक
        3.2.146|हिंस्|||TACCHILYA|हिंसक हिंस्र
        3.2.146|क्लिश्|||TACCHILYA|क्लेशक
        3.2.146|खाद्|||TACCHILYA|खादक
        3.2.146|क्षिप्||परि|TACCHILYA|परिक्षेपिन् परिक्षेपक
        3.2.146|रट्||परि|TACCHILYA|परिराटिन् परिराटक
        3.2.146|वद्||परि|TACCHILYA|परिवादिन् परिवादक
        3.2.146|नश् णिच्||वि|TACCHILYA|विनाशक
        3.2.146|भाष्||वि आङ्|TACCHILYA|व्याभाषक
        3.2.147|क्रुश्||आङ्|TACCHILYA|आक्रोशक
        3.2.147|क्रुश्||परि|TACCHILYA|परिक्रोशक
        3.2.147|दिव् णिच्||आङ्|TACCHILYA|आदेवक
        3.2.148|चल्|||TACCHILYA|चलन
        3.2.148|चुप्|||TACCHILYA|चोपन
        3.2.148|रु|||TACCHILYA|रवण
        3.2.149|वृत्|||TACCHILYA|वर्तिष्णु वर्तन
        3.2.149|वृध्|||TACCHILYA|वर्धिष्णु वर्धन
        3.2.150|सृ|||TACCHILYA|सरण सृत्वर सृमर सस्रि
        3.2.150|ज्वल्|||TACCHILYA|ज्वलन
        3.2.150|शुच्|||TACCHILYA|शोचन
        3.2.150|लष्|||TACCHILYA|लषण
        3.2.150|पत्|||TACCHILYA|पतन
        3.2.150|पद्|||TACCHILYA|पदन
        3.2.150|गृध्|||TACCHILYA|गृध्नु गर्धन
        3.2.151|क्रुध्|||TACCHILYA|क्रोधन
        3.2.151|रुष्|||TACCHILYA|रोषण
        3.2.151|भूष्|||TACCHILYA|भूषण
        3.2.154|लष्||अप|TACCHILYA|अपलाषिन् अपलाषुक
        3.2.154|पत्||प्र|TACCHILYA|प्रपातुक
        3.2.154|पद्||उप|TACCHILYA|उपपादुक
        3.2.154|स्था||उप|TACCHILYA|उपस्थायुक
        3.2.154|भू||प्र|TACCHILYA|प्रभावुक
        3.2.154|वृष्||प्र|TACCHILYA|प्रवर्षुक
        3.2.154|हन्||आङ्|TACCHILYA|आघातुक
        3.2.154|कम्|||TACCHILYA|कम्र कामुक
        3.2.154|गम्||आङ्|TACCHILYA|आगामुक
        3.2.154|शॄ|||TACCHILYA|शरारु शारुक
        3.2.155|जल्प्|||TACCHILYA|जल्पाक
        3.2.155|भिक्ष्|||TACCHILYA|भिक्षाक भिक्षु
        3.2.155|वृ|||TACCHILYA|वराक
        3.2.157|जि|||TACCHILYA|जिष्णु जयिन् जित्वर
        3.2.157|दृ|||TACCHILYA|दरिन्
        3.2.157|क्षि|||TACCHILYA|क्षयिन्
        3.2.157|श्रि||वि|TACCHILYA|विश्रयिन्
        3.2.157|इ||अति|TACCHILYA|अत्ययिन्
        3.2.157|वम्|||TACCHILYA|वमिन्
        3.2.157|अम्||अभि|TACCHILYA|अभ्यमिन्
        3.2.157|भू||परि|TACCHILYA|परिभविन् परिभावुक
        3.2.157|सू||प्र|TACCHILYA|प्रसविन्
        3.2.158|दय्|||TACCHILYA|दयालु
        3.2.158|द्रा||नि|TACCHILYA|निद्रालु
        3.2.158|धा|श्रत् SUP||TACCHILYA|श्रद्धालु
        3.2.158|स्पृह णिच्|||TACCHILYA|स्पृहयालु
        3.2.159|दा|||TACCHILYA|दारु
        3.2.159|धे|||TACCHILYA|धारु
        3.2.159|सि|||TACCHILYA|सेरु
        3.2.159|शद्|||TACCHILYA|शद्रु
        3.2.159|सद्|||TACCHILYA|सद्रु
        3.2.160|सृ|||TACCHILYA|सरण सृत्वर सृमर सस्रि
        3.2.160|घस्|||TACCHILYA|घस्मर
        3.2.160|अद्|||TACCHILYA|अद्मर
        3.2.161|भञ्ज्|||TACCHILYA|भङ्गुर
        3.2.161|भास्|||TACCHILYA|भास्वर भासुर भास्
        3.2.161|मिद्|||TACCHILYA|मेदुर
        3.2.162|विद्|||TACCHILYA|विदुर विन्दु
        3.2.162|भिद्|||TACCHILYA|भिदुर
        3.2.162|छिद्|||TACCHILYA|छिदुर
        3.2.163|इ|||TACCHILYA|इत्वर
        3.2.163|नश्|||TACCHILYA|नश्वर
        3.2.164|गम्|||TACCHILYA|गत्वर जग्मि
        3.2.165|जागृ|||TACCHILYA|जागरूक
        3.2.167|नम्|||TACCHILYA|नम्र नेमि
        3.2.167|कम्प्|||TACCHILYA|कम्प्र
        3.2.167|स्मि|||TACCHILYA|स्मेर
        3.2.167|दीप्|||TACCHILYA|दीप्र दीपितृ
        3.2.167|जस्|अ SUP||TACCHILYA|अजस्र
        3.2.169|इष्|||TACCHILYA|इच्छु
        3.2.172|स्वप्|||TACCHILYA|स्वप्नज्
        3.2.172|तृष्|||TACCHILYA|तृष्णज्
        3.2.173|वन्द्|||TACCHILYA|वन्दारु
        3.2.174|भी|||TACCHILYA|भीरु भीलुक भीरुक
        3.2.175|ईश्|||TACCHILYA|ईश्वर
        3.2.175|पेस्|||TACCHILYA|पेस्वर
        3.2.175|कस्||वि|TACCHILYA|विकस्वर
        3.2.175|स्था|||TACCHILYA|स्थास्नु स्थावर
        3.2.181|धा|||KARMAN_ARTHA|धात्र
        3.2.182|दा|||KARANA_ARTHA|दात्र
        3.2.182|नी|||KARANA_ARTHA|नेत्र
        3.2.182|शस्|||KARANA_ARTHA|शस्त्र
        3.2.182|यु|||KARANA_ARTHA|योत्र
        3.2.182|युज्|||KARANA_ARTHA|योक्त्र
        3.2.182|स्तु|||KARANA_ARTHA|स्तोत्र
        3.2.182|सि|||KARANA_ARTHA|सेत्र
        3.2.182|सिच्|||KARANA_ARTHA|सेक्त्र
        3.2.182|मिह्|||KARANA_ARTHA|मेढ्र
        3.2.182|दंश्|||KARANA_ARTHA|दंष्ट्र
        3.2.182|नह्|||KARANA_ARTHA|नद्ध्र
        3.2.182|पत्|||KARANA_ARTHA|पत्त्र
        3.2.183|पू|||KARANA_ARTHA HALA_SUKARA|पोत्र
        3.2.184|ऋ|||KARANA_ARTHA|अरित्र
        3.2.184|लू|||KARANA_ARTHA|लवित्र
        3.2.184|धू|||KARANA_ARTHA|धवित्र
        3.2.184|सू|||KARANA_ARTHA|सवित्र
        3.2.184|खन्|||KARANA_ARTHA|खनित्र
        3.2.184|सह्|||KARANA_ARTHA|सहित्र
        3.2.184|चर्|||KARANA_ARTHA|चरित्र
        3.2.185|पू|||KARANA_ARTHA SAMJNA|पवित्र
        3.3.16|पद्|||KARTR|पाद
        3.3.16|रुज्|||KARTR|रोग
        3.3.16|विश्|||KARTR|वेश
        3.3.16|स्पृश्|||KARTR|स्पर्श
        3.3.17|सृ|||KARTR STHIRA|सार
        3.3.19|अस्||प्र|KARAKA_SAMJNA|प्रास
        3.3.19|सिव्||प्र|KARAKA_SAMJNA|प्रसेव
        3.3.19|हृ||आङ्|KARAKA_SAMJNA|आहार
        3.3.20|चि||निस्|BHAVA PARIMANA_VACANA|निश्चाय
        3.3.20|कॄ|||BHAVA PARIMANA_VACANA|कार
        3.3.21|02.0041||अधि|BHAVA|अध्याय
        3.3.22|रु||सम्|BHAVA|संराव
        3.3.22|रु||उप|BHAVA|उपराव
        3.3.23|यु||सम्|BHAVA|संयाव
        3.3.23|द्रु||सम्|BHAVA|सन्द्राव
        3.3.24|श्रि|||BHAVA|श्राय
        3.3.24|नी|||BHAVA|नाय
        3.3.24|भू|||BHAVA|भाव
        3.3.57|भू||प्र|BHAVA|प्रभव
        3.3.56|नी||प्र|BHAVA|प्रणय
        3.3.25|क्षु||वि|BHAVA|विक्षाव
        3.3.25|श्रु||वि|BHAVA|विश्राव
        3.3.26|नी||अव|BHAVA|अवनाय
        3.3.26|नी||उद्|BHAVA|उन्नाय उद्नाय
        3.3.27|द्रु||प्र|BHAVA|प्रद्राव
        3.3.27|स्तु||प्र|BHAVA|प्रस्ताव
        3.3.27|स्रु||प्र|BHAVA|प्रस्राव
        3.3.28|पू||निस्|BHAVA|निष्पाव
        3.3.28|लू||अभि|BHAVA|अभिलाव
        3.3.29|गॄ||उद्|BHAVA|उद्गार
        3.3.29|गॄ||नि|BHAVA|निगार
        3.3.30|कॄ||उद्|BHAVA DHANYA|उत्कार
        3.3.30|कॄ||नि|BHAVA DHANYA|निकार
        3.3.31|स्तु||सम्|BHAVA YAJNAKARMA|संस्ताव
        3.3.57|स्तु||सम्|BHAVA|संस्तव
        3.3.33|स्तॄ||वि|BHAVA PRATHANA|विस्तार
        3.3.57|स्तॄ||वि|BHAVA|विस्तर
        3.3.35|ग्रह्||उद्|BHAVA|उद्ग्राह
        3.3.36|ग्रह्||सम्|BHAVA MUSHTI|सङ्ग्राह
        3.3.58|ग्रह्||सम्|BHAVA|सङ्ग्रह
        3.3.37|नी||परि|BHAVA DYUTA|परिणाय
        3.3.37|02.0040||नि|BHAVA ABHRESHA|न्याय
        3.3.38|02.0040||परि|BHAVA ANUPATYAYA|पर्याय
        3.3.56|02.0040||परि|BHAVA|पर्यय
        3.3.39|शी||वि|BHAVA PARYAYA|विशाय
        3.3.39|शी||उप|BHAVA PARYAYA|उपशाय
        3.3.40|चि||प्र|BHAVA HASTADANA|प्रचाय
        3.3.56|चि||प्र|BHAVA|प्रचय
        3.3.41|चि||नि|BHAVA NIVASA_CITI_SHARIRA|निकाय
        3.3.45|ग्रह्||अव|BHAVA AKROSHA|अवग्राह
        3.3.45|ग्रह्||नि|BHAVA AKROSHA|निग्राह
        3.3.58|ग्रह्||अव|BHAVA|अवग्रह
        3.3.49|श्रि||उद्|BHAVA|उच्छ्राय उच्श्राय
        3.3.49|यु||उद्|BHAVA|उद्याव
        3.3.49|पू||उद्|BHAVA|उत्पाव
        3.3.49|द्रु||उद्|BHAVA|उद्द्राव
        3.3.50|रु||आङ्|BHAVA|आराव आरव
        3.3.50|प्लु||आङ्|BHAVA|आप्लाव आप्लव
        3.3.56|चि|||BHAVA|चय
        3.3.56|जि|||BHAVA|जय
        3.3.56|क्षि|||BHAVA|क्षय
        3.3.59|अद्||वि|BHAVA|विघस
        3.3.59|अद्||प्र|BHAVA|प्रघस
        3.3.60|अद्||नि|BHAVA|न्याद निघस
        3.3.61|व्यध्|||BHAVA|व्यध
        3.3.61|जप्|||BHAVA|जप
        3.3.62|स्वन्|||BHAVA|स्वन स्वान
        3.3.62|हस्|||BHAVA|हस हास
        3.3.63|यम्||सम्|BHAVA|संयम संयाम
        3.3.63|यम्||नि|BHAVA|नियम नियाम
        3.3.63|यम्|||BHAVA|यम याम
        3.3.64|गद्||नि|BHAVA|निगद निगाद
        3.3.64|नद्||नि|BHAVA|निनद निनाद
        3.3.64|पठ्||नि|BHAVA|निपठ निपाठ
        3.3.65|क्वण्||नि|BHAVA|निक्वण निक्वाण
        3.3.65|क्वण्|||BHAVA|क्वण क्वाण
        3.3.66|पण्|||BHAVA PARIMANA_VACANA|पण
        3.3.18|पण्|||BHAVA|पाण
        3.3.67|मद्|||BHAVA|मद
        3.3.68|मद्||प्र|BHAVA HARSHA|प्रमद
        3.3.18|मद्||प्र|BHAVA|प्रमाद
        3.3.69|अज्||सम्|BHAVA PASHU|समज
        3.3.69|अज्||उद्|BHAVA PASHU|उदज
        3.3.70|ग्रह्|||BHAVA DYUTA|ग्लह
        3.3.75|ह्वे|||BHAVA|हव
        3.3.76|हन्|||BHAVA|वध
        3.3.18|हन्||प्र|BHAVA|प्रघात
        3.3.77|हन्|||BHAVA MURTI|घन
        3.3.77|हन्|अभ्र SUP||BHAVA MURTI|अभ्रघन
        3.3.82|हन्|अयस् KARMAN||KARANA_ARTHA|अयोघन
        3.3.82|हन्||वि|KARANA_ARTHA|विघन
        3.3.82|हन्|द्रु KARMAN||KARANA_ARTHA|द्रुघन
        3.3.84|हन्||परि|KARANA_ARTHA|परिघ
        3.3.85|हन्||उप|BHAVA ASHRAYA|उपघ्न
        3.3.87|हन्||नि|BHAVA NIMITA|निघ
        3.3.88|पच्|||NIRVRTTI|पक्त्रि
        3.3.88|वप्|||NIRVRTTI|उप्त्रि
        3.3.88|08.0010|||NIRVRTTI|कृत्रि
        3.3.89|वेप्|||BHAVA|वेपथु
        3.3.89|श्वि|||BHAVA|श्वयथु
        3.3.89|02.0031|||BHAVA|क्षवथु
        3.3.92|दा||प्र|BHAVA|प्रदि
        3.3.92|धा||प्र|BHAVA|प्रधि
        3.3.92|धा||सम्|BHAVA|सन्धि
        3.3.92|धा||वि|BHAVA|विधि
        3.3.92|धा|अन्तर् SUP||BHAVA|अन्तर्धि
        3.3.93|धा|जल KARMAN||ADHIKARANA_ARTHA|जलधि
        3.3.93|धा|शर KARMAN||ADHIKARANA_ARTHA|शरधि
        3.3.95|स्था||प्र|STRI_BHAVA|प्रस्थिति
        3.3.95|गै||उद्|STRI_BHAVA|उद्गीति
        3.3.95|पा||प्र|STRI_BHAVA|प्रपीति
        3.3.95|पच्|||STRI_BHAVA|पक्ति
        3.3.98|व्रज्|||STRI_BHAVA|व्रज्या
        3.3.98|यज्|||STRI_BHAVA|इज्या
        3.3.99|अज्||सम्|STRI_BHAVA SAMJNA|समज्या
        3.3.99|सद्||नि|STRI_BHAVA SAMJNA|निषद्या
        3.3.99|पत्||नि|STRI_BHAVA SAMJNA|निपत्या
        3.3.99|मन्|||STRI_BHAVA SAMJNA|मन्या
        3.3.99|विद्|||STRI_BHAVA SAMJNA|विद्या वेदना
        3.3.99|सु|||STRI_BHAVA SAMJNA|सुत्या
        3.3.99|शी|||STRI_BHAVA SAMJNA|शय्या
        3.3.99|भृ|||STRI_BHAVA SAMJNA|भृत्या
        3.3.99|02.0040|||STRI_BHAVA SAMJNA|इत्या
        3.3.100|कृ|||STRI_BHAVA|क्रिया कृत्या कृति
        3.3.101|इष्|||STRI_BHAVA|इच्छा
        3.3.103|ईह्|||STRI_BHAVA|ईहा
        3.3.103|ऊह्|||STRI_BHAVA|ऊहा
        3.3.105|चिन्त् णिच्|||STRI_BHAVA|चिन्ता
        3.3.105|पूज् णिच्|||STRI_BHAVA|पूजा
        3.3.105|कथ णिच्|||STRI_BHAVA|कथा
        3.3.105|चर्च् णिच्|||STRI_BHAVA|चर्चा
        3.3.106|दा||प्र|STRI_BHAVA|प्रदा
        3.3.106|दा||उप|STRI_BHAVA|उपदा
        3.3.106|धा||उप|STRI_BHAVA|उपधा
        3.3.106|धा|श्रत् SUP||STRI_BHAVA|श्रद्धा
        3.3.106|धा|अन्तर् SUP||STRI_BHAVA|अन्तर्धा
        3.3.107|कृ णिच्|||STRI_BHAVA|कारणा
        3.3.107|हृ णिच्|||STRI_BHAVA|हारणा
        3.3.107|आस्|||STRI_BHAVA|आसना
        3.3.107|श्रन्थ्|||STRI_BHAVA|श्रन्थना
        3.3.108|वह्||प्र|STRI_BHAVA ROGA|प्रवाहिका
        3.3.108|चर्च्||वि|STRI_BHAVA ROGA|विचर्चिका
        3.3.109|भञ्ज्|शाल KARMAN||STRI_BHAVA SAMJNA|शालभञ्जिका
        3.3.109|भञ्ज्|ताल KARMAN||STRI_BHAVA SAMJNA|तालभञ्जिका
        3.3.110|पठ्|||STRI_BHAVA PRASHNA_AKHYANA|पाठि पाठिका
        3.3.111|शी|||STRI_BHAVA PARYAYA|शायिका
        3.3.112|कृ|अ SUP||STRI_BHAVA AKROSHA|अकरणि
        3.3.116|पा|पयस् KARMAN||BHAVA SHARIRA_SUKHA|पयᳶपान
        3.3.116|भुज्|ओदन KARMAN||BHAVA SHARIRA_SUKHA|ओदनभोजन
        3.3.117|06.0012|इध्म KARMAN|प्र|KARANA_ARTHA|इध्मप्रव्रश्चन
        3.3.117|दुह्|गो KARMAN||ADHIKARANA_ARTHA|गोदोहन
        3.3.118|कृ||आङ्|ADHIKARANA_ARTHA SAMJNA|आकर
        3.3.118|ली||आङ्|ADHIKARANA_ARTHA SAMJNA|आलय
        3.3.119|चर्|गो SUP||ADHIKARANA_ARTHA SAMJNA|गोचर
        3.3.119|चर्||सम्|KARANA_ARTHA SAMJNA|सञ्चर
        3.3.119|वह्|||KARANA_ARTHA SAMJNA|वह
        3.3.119|व्रज्|||KARANA_ARTHA SAMJNA|व्रज
        3.3.119|अज्||वि|KARANA_ARTHA SAMJNA|व्यज
        3.3.119|पण्||आङ्|KARANA_ARTHA SAMJNA|आपण
        3.3.119|गम्||नि|KARANA_ARTHA SAMJNA|निगम
        3.3.120|तॄ||अव|KARANA_ARTHA SAMJNA|अवतार
        3.3.120|स्तॄ||अव|KARANA_ARTHA SAMJNA|अवस्तार
        3.3.121|लिख्|||KARANA_ARTHA SAMJNA|लेख
        3.3.121|विद्|||KARANA_ARTHA SAMJNA|वेद
        3.3.121|वेष्ट्|||KARANA_ARTHA SAMJNA|वेष्ट
        3.3.121|बन्ध्|||KARANA_ARTHA SAMJNA|बन्ध
        3.3.121|मृज्|||KARANA_ARTHA SAMJNA|मार्ग
        3.3.122|02.0041||अधि|KARANA_ARTHA SAMJNA|अध्याय
        3.3.122|02.0040||नि|KARANA_ARTHA SAMJNA|न्याय
        3.3.122|यु||उद्|KARANA_ARTHA SAMJNA|उद्याव
        3.3.122|हृ||सम्|KARANA_ARTHA SAMJNA|संहार
        3.3.122|धृ||आङ्|KARANA_ARTHA SAMJNA|आधार
        3.3.125|खन्||आङ्|KARANA_ARTHA SAMJNA|आखन आखान आख आखर आखनिक आखनिकवक
        3.3.128|पा|ईषत् SUP||KRCCHRAKRCCHRA|ईषत्पान
        3.3.128|पा||दुस्|KRCCHRAKRCCHRA|दुष्पान
        3.3.128|पा||सु|KRCCHRAKRCCHRA|सुपान
        3.3.128|दा||दुर्|KRCCHRAKRCCHRA|दुर्दान
    """.trimIndent().lines()

    @Test
    fun `each sense gives its forms`() {
        val wrong = table.parallelStream().map { row ->
            val (sutra, root, upapada, upasargas, sense, forms) = row.split("|")
            val said = sense.split(" ")
            val request = KrtSenseRequest(
                dhatu = root.substringBefore(" "),
                sanadi = root.substringAfter(" ", "").takeIf { it.isNotEmpty() && it != "णिच्" },
                outer = upasargas.takeIf { it.startsWith("<") }?.drop(1),
                meaning = DerivationalMeaning.valueOf(said.first()),
                upapada = upapada.substringBefore(" ").ifEmpty { null },
                relation = upapada.substringAfter(" ", "").ifEmpty { null }?.let(UpapadaRelation::valueOf),
                upasargas = upasargas.split(" ").filter { it.isNotEmpty() && !it.startsWith("<") },
                nic = root.endsWith("णिच्"),
                affix = said.firstOrNull { it.startsWith("+") }?.drop(1),
                environments = said.drop(1).filter { !it.startsWith("+") }.map(DerivationalEnvironment::valueOf).toSet(),
            )
            val got = runCatching { KrtSenseEngine().deriveAll(request) }
            val found = got.getOrNull()?.map { it.stem.replace(' ', '_') }?.toSet()
            val rules = got.getOrNull()?.map { it.sutra }
            if (found == forms.split(" ").toSet() && sutra in rules.orEmpty()) null
            else "$row -> ${found ?: got.exceptionOrNull()?.let { "!! ${it.message?.take(90)} ${it.stackTrace.firstOrNull { at -> "Krt" !in at.toString() && "panini" in at.toString() }}" }} ${rules.orEmpty()}"
        }.toList().filterNotNull()
        assertEquals("", wrong.joinToString("\n"), "\n" + wrong.joinToString("\n") + "\nEND")
    }

    private operator fun <T> List<T>.component6() = this[5]
}
