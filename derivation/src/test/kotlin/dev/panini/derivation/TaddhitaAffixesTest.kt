package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals

/** The taddhita affixes of 4.1.83–5.2.131 with the Kāśikā's examples: stem | sense | what the speaker states (+ the stem's own affix) | every form. */
class TaddhitaAffixesTest {
    private val engine = TaddhitaEngine()

    private fun forms(stem: String, sense: String, said: String): Set<String> {
        val (own, stated) = said.split(' ').filter { it.isNotBlank() }.partition { it.startsWith("+") }
        return engine.deriveAll(TaddhitaDerivationRequest(stem, DerivationalMeaning.valueOf(sense),
            stated.map { DerivationalEnvironment.valueOf(it) }.toSet(), own.map { it.drop(1) }.toSet())).map { it.final.surface }.toSet()
    }

    @Test fun `every form in the sense stated`() {
        val wrong = table.trim().lines().mapNotNull { line ->
            val (stem, sense, said, expected) = line.trim().split('|')
            val got = runCatching { forms(stem, sense, said) }.getOrElse { setOf("! ${it.message}") }
            "$line => $got".takeIf { got != expected.split(' ').toSet() }
        }
        assertEquals(emptyList(), wrong, "\n" + wrong.joinToString("\n") + "\nEND\n")
    }

    @Test fun `the य before ङी of 6_4_149`() {
        fun stri(stem: String, samjna: dev.panini.shiksha.Samjna, vararg own: String) = StriPratyayaEngine().derive(StriPratyayaRequest(stem, samjna, sourceSuffixUpadeshas = own.toSet())).final.surface
        assertEquals("सौरी", stri("सौर्य", dev.panini.shiksha.Samjna.NIP, "अण्"))
        assertEquals("आगस्ती", stri("आगस्त्य", dev.panini.shiksha.Samjna.NIP, "अण्"))
        assertEquals("मत्सी", stri("मत्स्य", dev.panini.shiksha.Samjna.NIS))
    }

    private val table = """
        दिति|APATYA||दैत्य
        प्रजापति|DEVATA||प्राजापत्य
        बृहस्पति|DEVATA||बार्हस्पत्य
        यम|TASYEDAM||याम्य
        सौर्य|TASYEDAM||सौरीय
        आगस्त्य|TASYEDAM||आगस्तीय
        कषाय|RAKTA||काषाय
        मञ्जिष्ठा|RAKTA||माञ्जिष्ठ
        लाक्षा|RAKTA||लाक्षिक
        रोचना|RAKTA||रौचनिक
        पुष्य|NAKSHATRA_KALA||पौष
        मघा|NAKSHATRA_KALA||माघ
        वसिष्ठ|DRSHTA_SAMA||वासिष्ठ
        विश्वामित्र|DRSHTA_SAMA||वैश्वामित्र
        वस्त्र|PARIVRTA||वास्त्र
        चर्मन्|PARIVRTA||चार्मण
        शराव|UDDHRTA||शाराव
        कुम्भ|SAMSKRTA_BHAKSHA||कौम्भ
        पौषी|PAURNAMASI||पौष
        इन्द्र|DEVATA||ऐन्द्र
        सोम|DEVATA||सौम्य
        अग्नि|DEVATA||आग्नेय
        काक|SAMUHA||काक
        भिक्षा|SAMUHA||भैक्ष
        युवति|SAMUHA||यौवत
        औपगव|SAMUHA|GOTRA|औपगवक
        उक्षन्|SAMUHA||औक्षक
        राजन्|SAMUHA||राजक
        मनुष्य|SAMUHA||मानुष्यक
        वृद्ध|SAMUHA||वार्द्धक
        ब्राह्मण|SAMUHA||ब्राह्मण्य
        माणव|SAMUHA||माणव्य
        जन|SAMUHA||जनता
        ग्राम|SAMUHA||ग्रामता
        अपूप|SAMUHA|ACITTA|आपूपिक
        हस्तिन्|SAMUHA||हास्तिक
        धेनु|SAMUHA||धैनुक
        केश|SAMUHA|ACITTA|कैश्य कैशिक
        अश्व|SAMUHA||अश्वीय आश्व
        छन्दस्|ADHYAYANA_VEDANA||श्रोत्रिय छान्दस
        व्याकरण|ADHYAYANA_VEDANA|PADANTA_YAN|वैयाकरण
        उत्पात|ADHYAYANA_VEDANA||औत्पात
        मुहूर्त|ADHYAYANA_VEDANA||मौहूर्त
        राष्ट्र|JATA||राष्ट्रिय
        अवारपार|JATA||अवारपारीण
        ग्राम|JATA||ग्राम्य ग्रामीण
        दक्षिणा|JATA||दाक्षिणात्य
        पश्चात्|JATA||पाश्चात्त्य पश्चिम
        पुरस्|JATA||पौरस्त्य
        दिव्|TATRA_BHAVA||दिव्य
        प्राच्|TATRA_BHAVA||प्राच्य
        उदच्|TATRA_BHAVA||उदीच्य
        प्रत्यच्|TATRA_BHAVA||प्रतीच्य
        अमा|TATRA_BHAVA||अमात्य
        इह|TATRA_BHAVA||इहत्य
        तत्र|TATRA_BHAVA||तत्रत्य
        इतस्|TATRA_BHAVA||इतस्त्य
        गार्ग्य|TASYEDAM|+यञ्|गार्गीय
        शाला|TATRA_BHAVA||शालीय
        तद्|TASYEDAM||तदीय
        युष्मद्|TASYEDAM||यौष्माकीण युष्मदीय यौष्माक
        अस्मद्|TASYEDAM||आस्माकीन अस्मदीय आस्माक
        युष्मद्|TASYEDAM|EKAVACANA_ARTHA|तावकीन त्वदीय तावक
        अस्मद्|TASYEDAM|EKAVACANA_ARTHA|मामकीन मदीय मामक
        मध्य|TATRA_BHAVA||मध्यम मध्यीय माध्यम मध्यमीय माध्यंदिन
        आदि|TATRA_BHAVA||आद्य
        आदि|JATA||आदिम
        मास|TATRA_BHAVA|KALA_VACANA|मासिक
        संवत्सर|JATA|KALA_VACANA|सांवत्सरिक
        सायम्|TATRA_BHAVA|KALA_VACANA|सायंतन
        चिरम्|TATRA_BHAVA|KALA_VACANA|चिरंतन
        दिवा|TATRA_BHAVA|KALA_VACANA|दिवातन
        प्राह्णे|TATRA_BHAVA|KALA_VACANA|प्राह्णेतन
        स्रुघ्न|JATA||स्रौघ्न
        मथुरा|JATA||माथुर
        दन्त|TATRA_BHAVA|SHARIRAVAYAVA|दन्त्य
        कर्ण|TATRA_BHAVA|SHARIRAVAYAVA|कर्ण्य
        ओष्ठ|TATRA_BHAVA|SHARIRAVAYAVA|ओष्ठ्य
        जिह्वामूल|TATRA_BHAVA||जिह्वामूलीय
        अङ्गुलि|TATRA_BHAVA||अङ्गुलीय
        कवर्ग|TATRA_BHAVA||कवर्गीय
        सुप्|VYAKHYANA||सौप
        तिङ्|VYAKHYANA||तैङ
        उपाध्याय|TATAH_AGATA|VIDYA_YONI_SAMBANDHA|औपाध्यायक
        आचार्य|TATAH_AGATA|VIDYA_YONI_SAMBANDHA|आचार्यक
        मातुल|TATAH_AGATA|VIDYA_YONI_SAMBANDHA|मातुलक
        होतृ|TATAH_AGATA|VIDYA_YONI_SAMBANDHA|हौतृक
        भ्रातृ|TATAH_AGATA|VIDYA_YONI_SAMBANDHA|भ्रातृक
        पितृ|TATAH_AGATA|VIDYA_YONI_SAMBANDHA|पित्र्य पैतृक
        देवदत्त|TATAH_AGATA|HETU_MANUSHYA|देवदत्तरूप्य देवदत्तमय दैवदत्त
        हिमवत्|PRABHAVATI||हैमवत
        मथुरा|GACCHATI||माथुर
        सुभद्रा|ADHIKRTYA_KRTA||सौभद्र
        पाणिनि|PROKTA||पाणिनीय
        वररुचि|KRTA_GRANTHA||वाररुच
        उपगु|TASYEDAM||औपगव
        कठ|TASYEDAM|CARANA|काठक
        गो|TASYEDAM|PURISHA|गोमय
        अश्मन्|VIKARA||अश्ममय आश्म
        मूर्वा|VIKARA||मूर्वामय मौर्व
        मुद्ग|VIKARA|BHAKSHYA_ACCHADANA|मौद्ग
        आम्र|VIKARA||आम्रमय
        शर|VIKARA||शरमय
        मृद्|VIKARA||मृन्मय
        वाच्|VIKARA||वाङ्मय
        गो|VIKARA||गव्य
        पयस्|VIKARA||पयस्य
        अक्ष|DIVYATI||आक्षिक
        दधि|SAMSKRTA||दाधिक
        उडुप|TARATI||औडुपिक
        नौ|TARATI||नाविक
        घट|TARATI||घटिक
        बाहु|TARATI||बाहुक
        शकट|CARATI||शाकटिक
        हस्तिन्|CARATI||हास्तिक
        पिप्पली|SAMSRSHTA||पैप्पलिक
        बदर|UNCHATI||बादरिक
        समाज|RAKSHATI||सामाजिक
        मत्स्य|HANTI||मात्स्यिक
        पक्षिन्|HANTI||पाक्षिक
        धर्म|DHARMAM_CARATI||धार्मिक
        अपूप|PANYA||आपूपिक
        मृदङ्ग|SHILPA||मार्दङ्गिक
        असि|PRAHARANA||आसिक
        धनुस्|PRAHARANA||धानुष्क
        शक्ति|PRAHARANA||शाक्तीक
        यष्टि|PRAHARANA||याष्टीक
        अस्ति|MATI||आस्तिक
        नास्ति|MATI||नास्तिक
        मोदक|SHILA||मौदकिक
        छत्र|SHILA||छात्र
        द्वार|NIYUKTA||दौवारिक
        आकर|NIYUKTA||आकरिक
        रथ|VAHATI||रथ्य
        युग|VAHATI||युग्य
        धुर्|VAHATI||धुर्य धौरेय
        पाद|VIDHYATI||पद्य
        ऊरु|VIDHYATI||ऊरव्य
        धन|LABDHA||धन्य
        धर्म|ANAPETA||धर्म्य
        पथिन्|ANAPETA||पथ्य
        न्याय|ANAPETA||न्याय्य
        हृदय|PRIYA||हृद्य
        सामन्|TATRA_SADHU||सामन्य
        कर्मन्|TATRA_SADHU||कर्मण्य
        शरण|TATRA_SADHU||शरण्य
        प्रतिजन|TATRA_SADHU||प्रातिजनीन
        कथा|TATRA_SADHU||काथिक
        पथिन्|TATRA_SADHU||पाथेय
        अतिथि|TATRA_SADHU||आतिथेय
        सभा|TATRA_SADHU||सभ्य
        वत्स|HITA||वत्सीय
        पटु|HITA||पटव्य
        गो|HITA||गव्य
        हविस्|HITA||हविष्य
        कण्ठ|HITA|SHARIRAVAYAVA|कण्ठ्य
        आत्मन्|HITA||आत्मनीन
        विश्वजन|HITA||विश्वजनीन
        अङ्गार|TADARTHA||अङ्गारीय
        शङ्कु|TADARTHA||शङ्कव्य
        निष्क|KRITA||नैष्किक
        प्रस्थ|KRITA|PARIMANA_VACANA|प्रास्थिक
        सप्तति|KRITA||साप्ततिक
        पञ्चन्|KRITA||पञ्चक
        शत|KRITA||शतिक शत्य
        बहु|KRITA||बहुक
        सर्वभूमि|VIDITA||सार्वभौम
        पृथिवी|VIDITA||पार्थिव
        श्वेतच्छत्र|ARHATI||श्वैतच्छत्रिक
        दण्ड|ARHATI||दण्ड्य
        यज्ञ|ARHATI||यज्ञिय
        ऋत्विज्|ARHATI||आर्त्विजीन
        अहन्|NIRVRTTA||आह्निक
        मास|NIRVRTTA||मासिक
        पक्त्रि|NIRVRTTA|+क्त्रि|पक्त्रिम
        मास|ADHISHTADI||मासिक
        इन्द्रमह|PRAYOJANA||ऐन्द्रमहिक
        ब्राह्मण|TULYA_KRIYA||ब्राह्मणवत्
        मथुरा|IVA||मथुरावत्
        राजन्|ARHA||राजवत्
        ऋषि|ARHA||ऋषिवत्
        पृथु|TASYA_BHAVA||प्रथिमन् पार्थव पृथुत्व पृथुता
        मृदु|TASYA_BHAVA||म्रदिमन् मार्दव मृदुत्व मृदुता
        महत्|TASYA_BHAVA||महिमन् महत्त्व महत्ता
        गुरु|TASYA_BHAVA||गरिमन् गौरव गुरुत्व गुरुता
        लघु|TASYA_BHAVA||लघिमन् लाघव लघुत्व लघुता
        बहु|TASYA_BHAVA||बाहव भूमन् बहुत्व बहुता
        प्रिय|TASYA_BHAVA||प्रेमन् प्रियत्व प्रियता
        दीर्घ|TASYA_BHAVA||द्राघिमन् दीर्घत्व दीर्घता
        शुक्ल|TASYA_BHAVA|VARNA_VACANA|शौक्ल्य शुक्लिमन् शुक्लत्व शुक्लता
        कृष्ण|TASYA_BHAVA|VARNA_VACANA|कार्ष्ण्य कृष्णिमन् कृष्णत्व कृष्णता
        दृढ|TASYA_BHAVA||दार्ढ्य द्रढिमन् दृढत्व दृढता
        जड|TASYA_BHAVA|GUNA_VACANA|जाड्य जडिमन् जडत्व जडता
        ब्राह्मण|TASYA_BHAVA||ब्राह्मण्य ब्राह्मणत्व ब्राह्मणता
        स्तेन|TASYA_BHAVA||स्तेय स्तेनत्व स्तेनता
        सखि|TASYA_BHAVA||सख्य सखित्व सखिता
        कपि|TASYA_BHAVA||कापेय कपित्व कपिता
        सेनापति|TASYA_BHAVA||सैनापत्य सेनापतित्व सेनापतिता
        पुरोहित|TASYA_BHAVA||पौरोहित्य पुरोहितत्व पुरोहितता
        राजन्|TASYA_BHAVA||राज्य राजत्व राजता
        युवन्|TASYA_BHAVA||यौवनक यौवन युवत्व युवता
        शुचि|TASYA_BHAVA||शौच शुचित्व शुचिता
        मुनि|TASYA_BHAVA||मौन मुनित्व मुनिता
        रमणीय|TASYA_BHAVA||रामणीयक रमणीयत्व रमणीयता
        मुद्ग|BHAVANA_KSHETRA|DHANYA|मौद्गीन
        कोद्रव|BHAVANA_KSHETRA|DHANYA|कौद्रवीण
        व्रीहि|BHAVANA_KSHETRA|DHANYA|व्रैहेय
        शालि|BHAVANA_KSHETRA|DHANYA|शालेय
        तारका|SAMJATA||तारकित
        पुष्प|SAMJATA||पुष्पित
        जानु|PRAMANA||जानुद्वयस जानुदघ्न जानुमात्र
        यद्|PARIMANA||यावत्
        तद्|PARIMANA||तावत्
        एतद्|PARIMANA||एतावत्
        किम्|PARIMANA||कियत्
        इदम्|PARIMANA||इयत्
        चूडा|MATVARTHA|PRANYANGA|चूडाल चूडावत् चूडिन्
        वत्स|MATVARTHA||वत्सल
        फेन|MATVARTHA||फेनिल फेनल फेनवत्
        लोमन्|MATVARTHA||लोमश लोमवत्
        पामन्|MATVARTHA||पामन पामवत्
        पङ्क|MATVARTHA||पङ्किल पङ्कवत्
        प्रज्ञा|MATVARTHA||प्राज्ञ प्रज्ञिल प्रज्ञावत्
        श्रद्धा|MATVARTHA||श्राद्ध श्रद्धावत्
        तपस्|MATVARTHA||तपस्विन् तापस तपस्वत्
        सहस्र|MATVARTHA||सहस्रिन् साहस्र सहस्रवत्
        दन्त|MATVARTHA|UNNATA|दन्तुर
        मधु|MATVARTHA||मधुर
        केश|MATVARTHA||केशव केशिन् केशिक केशवत्
        दण्ड|MATVARTHA||दण्डिन् दण्डिक दण्डवत्
        व्रीहि|MATVARTHA||व्रीहिल व्रीहिन् व्रीहिक व्रीहिमत्
        माया|MATVARTHA||मायाविन् मायिन् मायिक मायावत्
        यशस्|MATVARTHA||यशस्विन् यशस्वत्
        मेधा|MATVARTHA||मेधाविन् मेधावत्
        स्रज्|MATVARTHA||स्रग्विन् स्रग्वत्
        वाच्|MATVARTHA||वाग्ग्मिन्
        वाच्|MATVARTHA|KUTSITA_BAHUBHASHIN|वाचाल वाचाट
        अर्शस्|MATVARTHA||अर्शस अर्शस्वत्
        सुख|MATVARTHA||सुखिन्
        रस|MATVARTHA||रसवत्
    """
}
