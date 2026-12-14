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
    /** 3.3.173 आशिषि लिङ्लोटौ: the benedictive sense of liṅ (āśīrliṅ). */
    ASHIS,
    /** 6.1.81 क्षय्यजय्यौ शक्यार्थे: the kṛtya means "able to be" (क्षेतुं शक्यम्). */
    SHAKYA,
    /** 6.1.82 क्रय्यस्तदर्थे: क्री + यत् means "set out for purchase" (क्रय्यो गौः). */
    KRAYARTHA,
}

/** Non-semantic derivational circumstances that govern rule applicability. */
enum class DerivationalEnvironment {
    ARDHADHATUKA, PRAGDIVYATIYA, UDICYA, ASATTVA, KRIYAYOGA, SVANGA,
    KALAVRTTI, CHATURARTHIKA, UNADI_LICENSED, DHATU_LOPA,
    /** The left word of a pada boundary is a non-final compound member, not itself an uttarapada. */
    SAMASA_PURVAPADA,
    /** Vedic usage (छन्दसि): licenses rules restricted to the Veda. */
    CHANDAS,
    /** 6.1.137 भूषणे: कृ in the sense of adorning. */
    BHUSHANA,
    /** 6.1.138 समवाये: कृ in the sense of a gathering. */
    SAMAVAYA,
    /** 6.1.139: उप + कृ for effort, alteration or supplying an ellipsis (प्रतियत्नवैकृतवाक्याध्याहार). */
    PRATIYATNA_VAIKRTA_VAKYADHYAHARA,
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
    /** 8.2.104: a blessing. */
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
