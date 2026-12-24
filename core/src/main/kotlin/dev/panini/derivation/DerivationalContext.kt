package dev.panini.derivation

import dev.panini.core.Kala
import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti

/** The requested taddhita/kṛt meaning; distinct from grammatical facts established by rules. */
enum class DerivationalMeaning {
    APATYA, GOTRA, ANANTARA_APATYA, TADRAJA, SAMUHA, VISHAYA_DESE, NIVASA,
    TATRA_BHAVA, JATA, VYAKHYANA, TATAH_AGATA, ABHIJANA, ADHYAYANA_VEDANA,
    KARTR_VEDANA, APADANA, BHAVA, BHAVISYAT, CARATI, JIVATI,
    /** 3.1.11 कर्तुः क्यङ् सलोपश्च: the agent behaves like the standard named by the stem (श्येनायते); stated by the speaker. */
    ACARA,
    /** 3.2.134 तच्छीलतद्धर्मतत्साधुकारिषु: the agent's habit, duty or skill (3.2.178: दिद्युत्, जगत्); stated by the speaker. */
    TACCHILYA,
    /** 3.3.173 आशिषि लिङ्लोटौ: the benedictive sense of liṅ (āśīrliṅ). */
    ASHIS,
    /** 6.1.81 क्षय्यजय्यौ शक्यार्थे: the kṛtya means "able to be" (क्षेतुं शक्यम्). */
    SHAKYA,
    /** 6.1.82 क्रय्यस्तदर्थे: क्री + यत् means "set out for purchase" (क्रय्यो गौः). */
    KRAYARTHA,
    /** 5.3.15 काले: the time at which (यदा, सर्वदा). */
    KALA,
    /** 5.3.21 अनद्यतने: a time not of today (कर्हि, यर्हि, तर्हि). */
    ANADYATANA,
    /** 5.3.23 प्रकारवचने: the manner in which (यथा, इत्थम्, कथम्). */
    PRAKARA,
    /** 5.3.9 (Kāśikā): परि and अभि in the sense of "all" and "both" (परितः, अभितः). */
    SARVOBHAYA,
    /** 5.3.22: the day on which (अद्य, पूर्वेद्युः). */
    AHAN,
    /** 5.3.22: the year in which (परुत्, ऐषमः). */
    SAMVATSARA,
}

/** Non-semantic derivational circumstances that govern rule applicability. */
enum class DerivationalEnvironment {
    ARDHADHATUKA, PRAGDIVYATIYA, UDICYA, ASATTVA, KRIYAYOGA, SVANGA,
    KALAVRTTI, CHATURARTHIKA, UNADI_LICENSED, DHATU_LOPA,
    /** The left word of a pada boundary is a non-final compound member, not itself an uttarapada. */
    SAMASA_PURVAPADA,
    /** 6.1.140 लवने: कॄ means cutting; stated by the speaker. */
    LAVANA,
    /** 6.1.141 हिंसायाम्: the action hurts; stated by the speaker. */
    HIMSA,
    /** 3.1.5 (Kāśikā): गुप् means blaming (जुगुप्सते); stated by the speaker. */
    NINDA,
    /** 3.1.5 (Kāśikā): तिज् means forbearing (तितिक्षते); stated by the speaker. */
    KSHAMA,
    /** 3.1.5 (Kāśikā): कित् means treating a disease (चिकित्सति); stated by the speaker. */
    VYADHIPRATIKARA,
    /** 3.1.6 (Kāśikā): मान् means inquiring (मीमांसते); stated by the speaker. */
    JIJNASA,
    /** 3.1.6 (Kāśikā): बध् means loathing (बीभत्सते); stated by the speaker. */
    VAIRUPYA,
    /** 3.1.6 (Kāśikā): दान् means straightening (दीदांसते); stated by the speaker. */
    ARJAVA,
    /** 3.1.6 (Kāśikā): शान् means sharpening (शीशांसते); stated by the speaker. */
    NISHANA,
    /** 6.1.56–6.1.57, 7.3.40 (Kāśikā): the causer himself is what is feared (मुण्डो भीषयते); stated by the speaker. */
    HETUBHAYA,
    /** 7.3.42 (Kāśikā): शद् means anything but moving (पुष्पाणि शातयति, but गाः शादयति); stated by the speaker. */
    AGATI,
    /** 6.1.49 (Kāśikā): what सिध् brings about is not for the next world (अन्नं साधयति, but तापसं सेधयति); stated by the speaker. */
    APARALAUKIKA,
    /** 7.3.39 (Kāśikā): ली or ला means melting fat (घृतं विलीनयति); stated by the speaker. */
    SNEHAVIPATANA,
    /** 7.4.57 (Kāśikā): मुच् has no object (मोक्षते वत्सः स्वयमेव); stated by the speaker. */
    AKARMAKA,
    /** 6.4.74: the verb is said with माङ् (मा भवान् कार्षीत्); stated by the speaker. */
    MANG_YOGA,
    /** 3.1.87: the object is spoken of as the agent of its own action (लूयते केदारः स्वयमेव); stated by the speaker. */
    KARMAKARTR,
    /** 7.1.66 (Kāśikā): उप + लभ् is said in praise (उपलम्भ्या विद्या); stated by the speaker. */
    PRASHAMSA,
    /** 7.1.74 (Kāśikā): a neuter stem also used in the masculine with the same sense (ग्रामणि ब्राह्मणकुलम्); stated by the speaker. */
    BHASHITAPUMSKA,
    /** 3.3.126: ईषत्, दुस् or सु stands before the root as its upapada, outside any upasarga next to it (ईषत्कर, सुप्रलम्भ). */
    KHAL_UPAPADA,
    /** The vārttika on 3.2.178: आयत stands before स्तु, or कट before प्रु, as its upapada (आयतस्तू, कटप्रू). */
    KVIP_DIRGHA_UPAPADA,
    /** 6.1.55 (Kāśikā): वी means making conceive (गाः प्रवापयति); stated by the speaker. */
    PRAJANA,
    /** 6.4.91 (Kāśikā): दुष् means spoiling a mind (चित्तं दूषयति or दोषयति); stated by the speaker. */
    CITTAVIRAGA,
    /** 7.3.38 (Kāśikā): वै means fanning (पक्षेणोपवाजयति); stated by the speaker. */
    VIDHUNANA,
    /** 3.1.76 तनूकरणे: तक्ष् means paring (तक्ष्णोति काष्ठम्); stated by the speaker. */
    TANUKARANA,
    /** 3.1.28: पण् means praising (पणायति), not buying and selling (पणते); stated by the speaker. */
    STUTI,
    /** 7.3.78, as the Kāśikā reads it: सृ means running fast (धावति); stated by the speaker. */
    VEGA,
    /** 3.1.46 आलिङ्गने: श्लिष् means embracing (अश्लिक्षत्); stated by the speaker. */
    ALINGANA,
    /** 6.4.30 पूजायाम्: अञ्च् means honouring (अञ्च्यात्); stated by the speaker. */
    PUJA,
    /** 2.4.46–2.4.47 अबोधने: the root means understanding (प्रत्याययति, प्रतीषिषति); stated by the speaker. */
    BODHANA,
    /** 3.1.40: the auxiliary added after आम्, whose अस् 2.4.52 does not replace (ईहामास). */
    ANUPRAYOGA,
    /** 6.1.142: a four-footed animal or a bird scrapes the ground; stated by the speaker. */
    CATUSHPAD_SHAKUNI_ALEKHANA,
    /** 6.1.143 जातिः: the word names a kind (a species); stated by the speaker. */
    JATI,
    /** 6.1.144 क्रियासातत्ये: an action goes on without a break; stated by the speaker. */
    KRIYA_SATATYA,
    /** 8.2.71: भुवस् is the mahāvyāhṛti (भुवः, the middle region), not a case form of भू; stated by the speaker. */
    MAHAVYAHRTI,
    /** Every accent in the state was stated by the speaker or follows from 8.2.4–8.2.6; 8.4.66 reads it. */
    STATED_SVARA,
    /** 8.2.61: the niṣṭhā stands after नञ् (नसत्त, अनुत्त); stated by the speaker. */
    NAN_PURVA,
    /** 6.1.145: a place cows frequent, one they never reach, or a hoofprint as a measure; stated by the speaker. */
    SEVITA_ASEVITA_PRAMANA,
    /** 6.1.146 प्रतिष्ठायाम्: a footing, a standing place; stated by the speaker. */
    PRATISHTHA,
    /** 6.1.147 अनित्ये: something out of the ordinary; stated by the speaker. */
    ANITYA,
    /** 6.1.148 वर्चस्के: dung, refuse; stated by the speaker. */
    VARCASKA,
    /** 6.1.149 रथाङ्गम्: a part of a chariot; stated by the speaker. */
    RATHANGA,
    /** 6.1.150 शकुनिः: a bird; stated by the speaker. */
    SHAKUNI,
    /** 6.1.151 मन्त्रे: the word is used in a mantra; stated by the speaker. */
    MANTRA,
    /** 6.1.153 ऋषी: the word names a ṛṣi; stated by the speaker. */
    RSHI,
    /** 6.1.154 वेणु: a bamboo; stated by the speaker. */
    VENU,
    /** 6.1.154 परिव्राजक: a wandering ascetic; stated by the speaker. */
    PARIVRAJAKA,
    /** 6.1.155 नगरे: the word names a town; stated by the speaker. */
    NAGARA,
    /** 6.1.156 वृक्षः: the word names a tree; stated by the speaker. */
    VRKSHA,
    /** 8.2.13 उदधौ: the ocean is meant; stated by the speaker. */
    UDADHI,
    /** 8.2.14 सौराज्ये: a land with a good king is meant; stated by the speaker. */
    SAURAJYA,
    /** 8.2.49 विजिगीषायाम्: दिव् means the wish to win (gambling, द्यूत); stated by the speaker. */
    VIJIGISHA,
    /** 8.2.50 वाते: the wind is the one that blows out; stated by the speaker. */
    VATA,
    /** 8.2.58 भोगप्रत्यययोः: what is enjoyed (wealth) or what is known (renowned); stated by the speaker. */
    BHOGA_PRATYAYA,
    /** 8.2.59 शकलम्: a piece, a fragment; stated by the speaker. */
    SHAKALA,
    /** 8.2.60 आधमर्ण्ये: a debt; stated by the speaker. */
    ADHAMARNYA,
    /** 6.1.24 द्रवमूर्ति: a liquid set solid (शीनं घृतम्); stated by the speaker. */
    DRAVAMURTI,
    /** 6.1.24, 8.2.47 स्पर्श: touch, the feel of cold (शीतं जलम्); stated by the speaker. */
    SPARSHA,
    /** Vedic usage (छन्दसि): licenses rules restricted to the Veda. */
    CHANDAS,
    /** 6.1.137 भूषणे: कृ in the sense of adorning. */
    BHUSHANA,
    /** 8.3.102 आसेवने: the action is done again and again (निस्तपति); stated by the speaker, never read from the form. */
    ASEVANA,
    /** 8.3.68: support (आलम्बन) or nearness (आविदूर्य) is meant with अव + स्तम्भ्; stated by the speaker. */
    ALAMBANA_AVIDURYA,
    /** 8.3.69 वेश्च स्वनो भोजने: स्वन् means eating; stated by the speaker. */
    BHOJANA,
    /** 8.3.72: the one who oozes (स्यन्द्) is not a living being; stated by the speaker. */
    APRANI,
    /** 8.3.75 परिस्कन्दः प्राच्यभरतेषु: the word is used among the eastern Bharatas. */
    PRACYA_BHARATA,
    /** 8.3.86: the compound names a sound (शब्दसंज्ञा). */
    SHABDA_SAMJNA,
    /** 8.3.89: स्ना means skill (कौशल). */
    KAUSHALA,
    /** 8.3.90 सूत्रं प्रतिष्णातम्: प्रतिस्नात means a thread (सूत्र). */
    SUTRA_ARTHA,
    /** 8.3.91 कपिष्ठलो गोत्रे: the word names a gotra. */
    GOTRA,
    /** 8.3.92 प्रष्ठोऽग्रगामिनि: the word means one who goes in front. */
    AGRAGAMI,
    /** 8.3.93 वृक्षासनयोर्विष्टरः: the word means a tree or a seat. */
    VRKSHA_ASANA,
    /** 8.3.94 छन्दोनाम्नि च: the word names a metre. */
    CHANDONAMA,
    /** 8.3.104 यजुष्येकेषाम्: the text is a Yajus. */
    YAJUSH,
    /** 6.1.138 समवाये: कृ in the sense of a gathering. */
    SAMAVAYA,
    /** 6.1.139: उप + कृ for effort, alteration or supplying an ellipsis (प्रतियत्नवैकृतवाक्याध्याहार). */
    PRATIYATNA_VAIKRTA_VAKYADHYAHARA,
    /** 6.1.136, 7.2.13, 7.4.10 (vārttikas): a form of कृ said with सुट् (संचस्करतुः, संचस्करिथ); stated by the speaker for लिट्. */
    SASUTKA,
    /** 6.1.134 लोपे चेत् पादपूरणम्: the dropped सु fills out the quarter of the verse (सैष दाशरथी रामः); stated by the speaker. */
    PADAPURANA,
    /** 8.3.44 सामर्थ्ये: the two words are construed together (सर्पिष्करोति, but तिष्ठतु सर्पिः, पिब त्वमुदकम्); stated by the speaker. */
    SAMARTHYA,
    /** 6.1.92 सुपि: the verb joined is a nāmadhātu (सुब्धातु), made from a nominal (ऋषभीयति from ऋषभ). */
    NAMADHATU,
    /** 8.4.6: the prior member of a compound names a herb (ओषधि) or a tree (वनस्पति). */
    OSHADHI_VANASPATI,
    /** 8.2.83 प्रत्यभिवादेऽशूद्रे: the sentence answers a greeting (not to a śūdra). */
    PRATYABHIVADA,
    /** 8.2.84 दूराद्धूते च: the sentence calls someone from afar. */
    DURAD_DHUTA,
    /** 8.4.3, 8.4.4: the compound is a name (संज्ञा). */
    SAMJNA,
    /** 8.4.8 वाहनमाहितात्: the prior member names what is loaded on the vehicle. */
    AHITA,
    /** 8.4.9 पानं देशे: the compound with पान names a country (its people). */
    DESHA,
    /** 8.4.10 वा भावकरणयोः: पान means the act of drinking or its instrument. */
    BHAVA_KARANA,
    /** 8.4.48 नादिन्याक्रोशे पुत्रस्य: the word is said in abuse. */
    AKROSHA,
    /** 8.2.95 आम्रेडितं भर्त्सने: a threat, with the word repeated. */
    BHARTSANA,
    /** 8.2.97 विचार्यमाणानाम्: the sentence weighs alternatives. */
    VICARYAMANA,
    /** 8.2.99 प्रतिश्रवणे च: the sentence answers a call or grants a request. */
    PRATISHRAVANA,
    /** 8.2.100 अनुदात्तं प्रश्नान्ताभिपूजितयोः: the sentence ends a question. */
    PRASHNANTA,
    /** 8.2.94 निगृह्यानुयोगे च: the speaker repeats an opponent's claim as a question, to refute it. */
    NIGRHYANUYOGA,
    /** 8.2.93 विभाषा पृष्टप्रतिवचने हेः: the sentence answers a question put to the speaker. */
    PRSHTA_PRATIVACANA,
    /** 8.2.100 अनुदात्तं प्रश्नान्ताभिपूजितयोः: the sentence praises the one addressed. */
    ABHIPUJITA,
    /** 8.2.87 ओमभ्यादाने: the sentence begins a recitation. */
    ABHYADANA,
    /** 8.2.88, 8.2.91 (यज्ञकर्मणि): the sentence is said in a sacrificial act. */
    YAJNAKARMA,
    /** 8.2.89 प्रणवष्टेः: a ṛc pāda recited in a sacrificial act, closed by the praṇava. */
    PRANAVA,
    /** 8.2.90 याज्यान्तः: the sentence ends a yājyā. */
    YAJYANTA,
    /** 8.2.92 अग्नीत्प्रेषणे परस्य च: the agnīdh is dispatched (ओ श्रावय). */
    AGNIT_PRESHANA,
    /** 8.2.101 चिदिति चोपमार्थे प्रयुज्यमाने: चित् is used in the sense of comparison. */
    UPAMA,
    /** 8.2.103: the repetition shows envy. */
    ASUYA,
    /** 8.2.103: the repetition shows approval. */
    SAMMATI,
    /** 8.2.103: the repetition shows anger. */
    KOPA,
    /** 8.2.103: the repetition shows contempt. */
    KUTSANA,
    /** 8.2.104: reproach. */
    KSHIYA,
    /** 8.2.104, and 7.1.35 with लोट्: a blessing (जीवतात्). */
    ASHIH,
    /** 8.2.104: a command. */
    PRAISHA,
    /** 8.2.105 अनन्त्यस्यापि प्रश्नाख्यानयोः: the sentence reports (ākhyāna). */
    AKHYANA,
}

enum class PhonologicalRequest { GUNA, VRDDHI }
/** A completed expression is not necessarily followed by a pause. */
enum class SpeechBoundary { CONTINUATION, AVASANA }
enum class LetAugment { AT, AAT }
enum class LetFormation { PRESENT_STEM, SIP_AORIST }
enum class LetEOption { E, AI }

/** Typed morphosyntactic axes replace independent boolean-like feature flags. */
data class Rupa(
    val linga: Linga? = null,
    val vibhakti: Vibhakti? = null,
    val vacana: Vacana? = null,
    val purusha: Purusha? = null,
    val prayoga: Prayoga? = null,
    val lakara: Lakara? = null,
    val pada: PadaType? = null,
    /** Sambodhana is not one of the seven sup-vibhakti axes. */
    val isVocative: Boolean = false,
)

data class DerivationalContext(
    /** User-requested derivational meaning; rules establish grammar separately in samjnas. */
    val requestedMeaning: DerivationalMeaning? = null,
    /** Sanādi identities explicitly requested by the derivation input. */
    val requestedSanadi: Set<String> = emptySet(),
    /**
     * The kṛt affix the speaker means (vivakṣā): kṛt affixes are taught for meanings (3.1.91 ff.), so a derivation
     * that asks for one introduces that one and no other. Empty when no kṛt affix is asked for.
     */
    val requestedKrt: Set<String> = emptySet(),
    /** Meanings established during the derivation by an executable sūtra. */
    val derivedMeanings: Set<DerivationalMeaning> = emptySet(),
    val environments: Set<DerivationalEnvironment> = emptySet(),
    val kala: Kala? = null,
    val phonologicalRequest: PhonologicalRequest? = null,
    val letAugment: LetAugment = LetAugment.AAT,
    val letFormation: LetFormation = LetFormation.PRESENT_STEM,
    val letEOption: LetEOption = LetEOption.E,
    val rupa: Rupa = Rupa(),
    /** Where sandhi joined two accented vowels, for 8.2.4–8.2.6; the accents are the speaker's. */
    val svaraJunctions: List<SvaraJunction> = emptyList(),
    /** The root, affix or member whose accent is being settled. */
    val svaraStep: SvaraStep? = null,
    /** Compound class established by the samāsa derivation, when applicable. */
    val samasaType: SamasaType? = null,
    /** Standalone derivations retain their historical pause-ending convention;
     * external sandhi supplies its own explicit endpoint. */
    val finalBoundary: SpeechBoundary = SpeechBoundary.AVASANA,
) {
    fun has(environment: DerivationalEnvironment): Boolean = environment in environments
}

/** Āśīrliṅ: liṅ in the benedictive sense (3.3.173), whose tiṅ are ārdhadhātuka by 3.4.116. */
val DerivationalContext.isAshirling: Boolean
    get() = rupa.lakara == Lakara.LING && requestedMeaning == DerivationalMeaning.ASHIS
