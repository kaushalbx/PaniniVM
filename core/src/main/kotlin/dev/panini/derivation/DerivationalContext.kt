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
    /** 3.3.43 कर्मव्यतिहारे: the act done by each to the other (व्यावक्रोशी). */
    KARMA_VYATIHARA,
    /** 3.3.44 अभिविधौ: the act done by all and throughout (सांराविण). */
    ABHIVIDHI_BHAVA,
    /** 3.2.187, 3.2.188 वर्तमाने: what is wished, known or honoured now, or the state one is in (राज्ञां मतः). */
    VARTAMANA_KTA,
    /** 3.4.67 कर्तरि कृत्: the agent (कुम्भकार). */
    KARTR,
    /** 3.2.84 भूते: the agent of a past act (ब्रह्महन्, अग्निचित्). */
    KARTR_BHUTA,
    /** 3.3.19 अकर्तरि च कारके संज्ञायाम्: a name for a kāraka other than the agent (प्रास). */
    KARAKA_SAMJNA,
    /** 3.3.94 स्त्रियाम्: the act, or a kāraka other than the agent, said with a feminine (क्रिया, इच्छा). */
    STRI_BHAVA,
    /** 3.2.182, 3.3.117 करणे: that by which the act is done (दात्र, नेत्र). */
    KARANA_ARTHA,
    /** 3.3.93, 3.3.117 अधिकरणे: that in which the act is done (जलधि). */
    ADHIKARANA_ARTHA,
    /** 3.2.181 कर्मणि: what the act is done to (धात्र). */
    KARMAN_ARTHA,
    /** 3.3.113 बहुलम्: the one to whom (दानीय), and that from which (प्रपतन). */
    SAMPRADANA_ARTHA, APADANA_ARTHA,
    /** 3.3.2 भूतेऽपि दृश्यन्ते: a name, with an uṇādi affix, from what has been (वर्त्मन्, चर्मन्). */
    UNADI_BHUTA,
    /** 3.3.88 with 4.4.20: brought about by the act (पक्त्रिम, कृत्रिम). */
    NIRVRTTI,
    /** 3.3.126 कृच्छ्राकृच्छ्रार्थेषु: hard or easy to do (सुपान, ईषत्पान). */
    KRCCHRAKRCCHRA,
    APATYA, GOTRA, ANANTARA_APATYA, TADRAJA, SAMUHA, VISHAYA_DESE, NIVASA,
    /** 5.3.10 सप्तम्याः: the sense of the locative itself, "in that" (तत्र, इह, क्व); TATRA_BHAVA is what is found there (ग्राम्य). */
    SAPTAMI_ARTHA,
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
    /** 4.2.1: dyed with it (काषाय). */
    RAKTA,
    /** 4.2.3: a time the moon spends with that asterism (पौष). */
    NAKSHATRA_KALA,
    /** 4.2.7: a sāman that sage saw (वासिष्ठ). */
    DRSHTA_SAMA,
    /** 4.2.10: a chariot covered with it (वास्त्र). */
    PARIVRTA,
    /** 4.2.14: food taken up in that vessel (शाराव). */
    UDDHRTA,
    /** 4.2.16: food prepared in it (भ्राष्ट्र). */
    SAMSKRTA_BHAKSHA,
    /** 4.2.21: the month or half-month that has that full moon (पौष). */
    PAURNAMASI,
    /** 4.2.24: that is its deity (ऐन्द्र). */
    DEVATA,
    /** 4.3.83: arises from there (हैमवत). */
    PRABHAVATI,
    /** 4.3.85: a road or messenger that goes there (स्रौघ्न). */
    GACCHATI,
    /** 4.3.86: a gate that opens towards it (माथुर). */
    ABHINISHKRAMATI,
    /** 4.3.87: a book composed about it (सौभद्र). */
    ADHIKRTYA_KRTA,
    /** 4.3.89: that is where one lives (माथुर). */
    SO_ASYA_NIVASA,
    /** 4.3.101: taught by that person (पाणिनीय). */
    PROKTA,
    /** 4.3.115: first known by that person (पाणिनीय). */
    UPAJNATA,
    /** 4.3.116: a book made by that person (वाररुच). */
    KRTA_GRANTHA,
    /** 4.3.120: this is that one's (राष्ट्रिय). */
    TASYEDAM,
    /** 4.3.134: made of it (मार्त्तिक). */
    VIKARA,
    /** 4.4.2: plays, digs or wins with it (आक्षिक). */
    DIVYATI,
    /** 4.4.3: seasoned with it (दाधिक). */
    SAMSKRTA,
    /** 4.4.5: crosses with it (औडुपिक). */
    TARATI,
    /** 4.4.22: mixed with it (दाधिक). */
    SAMSRSHTA,
    /** 4.4.32: gleans it (बादरिक). */
    UNCHATI,
    /** 4.4.33: guards it (सामाजिक). */
    RAKSHATI,
    /** 4.4.35: kills it (मात्स्यिक). */
    HANTI,
    /** 4.4.41: practises it (धार्मिक). */
    DHARMAM_CARATI,
    /** 4.4.51: that is what one sells (आपूपिक). */
    PANYA,
    /** 4.4.55: that is one's craft (मार्दङ्गिक). */
    SHILPA,
    /** 4.4.57: that is one's weapon (धानुष्क). */
    PRAHARANA,
    /** 4.4.60: that is one's belief (आस्तिक). */
    MATI,
    /** 4.4.61: that is one's habit (आपूपिक). */
    SHILA,
    /** 4.4.69: appointed to it (दौवारिक). */
    NIYUKTA,
    /** 4.4.76: draws it (रथ्य). */
    VAHATI,
    /** 4.4.83: pierces it, but not with a bow (पद्य). */
    VIDHYATI,
    /** 4.4.84: gains it (धन्य). */
    LABDHA,
    /** 4.4.92: not departing from it (न्याय्य). */
    ANAPETA,
    /** 4.4.95: dear to it (हृद्य). */
    PRIYA,
    /** 4.4.98: good at it (कर्मण्य). */
    TATRA_SADHU,
    /** 5.1.5: good for it (वत्सीय). */
    HITA,
    /** 5.1.12: material meant for making it (शङ्कव्य). */
    TADARTHA,
    /** 5.1.37: bought for that much (नैष्किक). */
    KRITA,
    /** 5.1.43: known there (सार्वभौम). */
    VIDITA,
    /** 5.1.63: deserves it (दण्ड्य). */
    ARHATI,
    /** 5.1.79: finished in that time (मासिक). */
    NIRVRTTA,
    /** 5.1.80: asked, hired, past or to come for that time (मासिक). */
    ADHISHTADI,
    /** 5.1.109: that is its purpose (ऐन्द्रमहिक). */
    PRAYOJANA,
    /** 5.1.115: the action is like that one's (ब्राह्मणवत्). */
    TULYA_KRIYA,
    /** 5.1.116: as there, as of that (मथुरावत्). */
    IVA,
    /** 5.1.117: worthy of that (राजवत्). */
    ARHA,
    /** 5.1.119, 5.1.124: the state or the work of that (शौक्ल्य). */
    TASYA_BHAVA,
    /** 5.2.1: a field where it grows (मौद्गीन). */
    BHAVANA_KSHETRA,
    /** 5.2.36: it has come out on this (पुष्पित). */
    SAMJATA,
    /** 5.2.37: that is its measure (जानुदघ्न). */
    PRAMANA,
    /** 5.2.39: so much is its amount (यावत्). */
    PARIMANA,
    /** 5.2.94: has it, or it is in this (दण्डिन्). */
    MATVARTHA,
    /** 4.3.41: fits in it, or has come to be there (कौशेय). */
    SAMBHUTA,
    /** 5.3.47: a poor one of its kind (वैयाकरणपाश). */
    YAPYA,
    /** 5.3.55: more so of two (पटीयस्, पटुतर). */
    VIBHAJYA,
    /** 5.3.57: most so of many (पटिष्ठ, पटुतम). */
    ATISHAYANA,
    /** 5.3.66: a fine one of its kind (वैयाकरणरूप). */
    PRASHASTA,
    /** 4.2.67: a place named for what is in it (औदुम्बर). */
    ASMIN_ASTI_DESHA,
    /** 4.2.68: a place named for who founded it (कौशाम्ब). */
    NIRVRTTA_DESHA,
    /** 4.2.69: a place named for those who live there (शैब). */
    NIVASA_DESHA,
    /** 4.2.70: a place named for what is not far from it (वैदिश). */
    ADURABHAVA,
    /** 4.3.38: made, got or bought there, or skilled there (स्रौघ्न). */
    KRTA_LABDHA,
    /** 4.3.39: mostly found there (औपजानुक). */
    PRAYABHAVA,
    /** 4.3.44: sown at that time (वासन्तक). */
    UPTA,
    /** 4.3.47: a debt to be paid at that time (मासिक). */
    DEYA_RNA,
    /** 4.3.95: one is devoted to it, or fond of it (वासुदेवक). */
    BHAKTI,
    /** 4.3.112: in one direction with it (सौदामन). */
    EKADIK,
    /** 4.3.117: a name for what that one made (क्षौद्र, honey). */
    KRTA_SAMJNA,
    /** 4.3.163: its fruit (प्लाक्ष). */
    PHALA,
    /** 4.4.15: carries with it (भस्त्रिक). */
    HARATI,
    /** 4.4.26: moistened with it (सौपिक). */
    UPASIKTA,
    /** 4.4.27: acts with it, or in that way (साहसिक). */
    VARTATE,
    /** 4.4.30: lends at a rate one is blamed for (द्वैगुणिक). */
    PRAYACCHATI_GARHYAM,
    /** 4.4.34: makes it (शाब्दिक). */
    KAROTI,
    /** 4.4.37: runs along it or after it (आनुपदिक). */
    DHAVATI,
    /** 4.4.39: takes up that word or thing (आर्थिक). */
    GRHNATI,
    /** 4.4.42: comes along it (प्रातिपथिक). */
    ETI,
    /** 4.4.43: joins that company (सैनिक). */
    SAMAVAITI,
    /** 4.4.46: looks at it, as a name (लालाटिक). */
    PASHYATI,
    /** 4.4.47: what is by custom due from it (शौल्कशालिक). */
    DHARMYA,
    /** 4.4.65: that food is good for one (आपूपिक). */
    HITA_BHAKSHA,
    /** 4.4.66: that is regularly given to one (आग्रभोजनिक). */
    DIYATE_NIYUKTAM,
    /** 4.4.71: studies at a place or time that is not for study (श्माशानिक). */
    ADHYAYIN,
    /** 4.4.72: deals in it (प्रास्तारिक). */
    VYAVAHARATI,
    /** 4.4.73, 4.4.107: lives there (नैकटिक, सतीर्थ्य). */
    VASATI,
    /** 4.4.86: come under it (वश्य). */
    GATA,
    /** 4.4.87: that is to be seen in it (पद्य). */
    DRSHYA,
    /** 4.4.88: its root is to be pulled up (मूल्य). */
    AVARHIN,
    /** 4.4.90: joined with him, said of a fire (गार्हपत्य). */
    SAMYUKTA,
    /** 4.4.91: to be crossed by it, equal to it, killed by it and the rest (नाव्य, वयस्य, तुल्य). */
    TARYADI,
    /** 4.4.93: made by it (औरस). */
    NIRMITA,
    /** 4.4.96: a mantra that binds the heart (हृद्य). */
    BANDHANA_MANTRA,
    /** 4.4.97: its doing, its talk, its ploughing (जन्य, हल्य). */
    KARANA_JALPA_KARSHA,
    /** 4.4.108: has lain there (सोदर्य). */
    SHAYITA,
    /** 5.1.38: a contact or an omen that causes it (धन्य). */
    NIMITTA,
    /** 5.1.42: its lord (पार्थिव). */
    ISHVARA,
    /** 5.1.45: a field in which so much is sown (प्रास्थिक). */
    VAPA,
    /** 5.1.47: so much is given in it as interest, rent, profit, toll or bribe (पञ्चक). */
    ASMIN_DIYATE,
    /** 5.1.50: takes, carries or brings it (वांशभारिक). */
    HARATI_VAHATI,
    /** 5.1.52: holds, falls short of or cooks so much (प्रास्थिक). */
    SAMBHAVATI_PACATI,
    /** 5.1.72: performs that rite (चान्द्रायणिक). */
    VARTAYATI,
    /** 5.1.73: fallen into it (सांशयिक). */
    APANNA,
    /** 5.1.74: goes that distance or that way (पथिक). */
    YATI,
    /** 5.1.76: always on the road (पान्थ). */
    NITYAM_YATI,
    /** 5.1.81: so old (मास्य). */
    VAYASI,
    /** 5.1.96: given or done at that time (मासिक). */
    TATRA_DIYATE,
    /** 5.1.99: looks well with it (वेष्य). */
    SAMPADIN,
    /** 5.1.101: able to do it, fit for it (योग्य). */
    TASMAI_PRABHAVATI,
    /** 5.1.104: its time has come (सामयिक). */
    PRAPTAM,
    /** 5.1.108: long in time (कालिक). */
    PRAKRSHTA,
    /** 5.3.67: nearly that (पटुकल्प). */
    ISHADASAMAPTI,
    /** 5.2.6: that in which it is seen, a mirror (यथामुखीन). */
    DARSHANA,
    /** 5.2.7: spreads over it (सर्वाङ्गीण). */
    VYAPNOTI,
    /** 5.2.8: reaches it (आप्रपदीन). */
    PRAPNOTI,
    /** 5.2.11, 5.2.15: goes there, or can go it well (अत्यन्तीन, अध्वन्य). */
    GAMIN,
    /** 5.2.18: was it before (गौष्ठीन). */
    BHUTAPURVA,
    /** 5.2.19: what it covers in a day (आश्वीन). */
    EKAHAGAMA,
    /** 5.2.24: its ripening (पीलुकुण). */
    PAKA,
    /** 5.2.24, 5.2.25: its root (कर्णजाह, पक्षति). */
    MULA,
    /** 5.2.26: known for it (विद्याचुञ्चु). */
    VITTA,
    /** 5.2.35: busy at it (कर्मठ). */
    GHATATE,
    /** 5.2.45: so many are in this over and above (एकादशं शतम्). */
    ADHIKA_ASMIN,
    /** 5.2.63: skilled in it (पथक). */
    KUSHALA,
    /** 5.2.65: the wish for it (धनक). */
    KAMA,
    /** 5.2.66: taken up with it (केशक). */
    PRASITA,
    /** 5.2.68: endowed with it throughout (सस्यक). */
    PARIJATA,
    /** 5.2.69: who is to take it (अंशक). */
    HARIN,
    /** 5.2.70: lately taken from it (तन्त्रक). */
    ACIRAPAHRTA,
    /** 5.2.72: who does it so (शीतक). */
    KARIN,
    /** 5.2.74: who desires (अनुक). */
    KAMITR,
    /** 5.2.75: seeks by means of it (पार्श्वक). */
    ANVICCHATI,
    /** 5.2.78: that one is their chief (देवदत्तक). */
    GRAMANI,
    /** 5.2.80: longing (उत्क). */
    UNMANAS,
    /** 5.2.81: an illness of that time or cause (द्वितीयक). */
    ROGA,
    /** 5.2.82: that is mostly eaten on it (कौल्माष). */
    PRAYENA_ANNA,
    /** 5.2.85: that was done by this one (श्राद्धिन्, पूर्विन्). */
    ANENA,
    /** 5.2.90: who follows and searches (अनुपदिन्). */
    ANVESHTR,
    /** 5.2.91: who saw (साक्षिन्). */
    DRASHTR,
    /** 5.2.92: to be cured there (क्षेत्रिय). */
    CIKITSYA,
    /** 5.2.93: the mark of Indra, or seen, made, enjoyed or given by him (इन्द्रिय). */
    INDRIYA,
    /** 5.2.114: a name for what has it (ज्योत्स्ना, मलिन). */
    MATVARTHA_SAMJNA,
    /** 5.2.120: stamped, or fine (रूप्य). */
    AHATA_PRASHAMSA,
    /** 5.2.126: mastery (स्वामिन्). */
    AISHVARYA,
    /** 5.3.73: one does not know whose it is (अश्वक). */
    AJNATA,
    /** 5.3.74: a sorry one (गर्दभक). */
    KUTSITA,
    /** 5.3.75: a name given in contempt (शूद्रक). */
    KUTSITA_SAMJNA,
    /** 5.3.76: said with pity or fondness (पुत्रक). */
    ANUKAMPA,
    /** 5.3.85: a little of it (तैलक). */
    ALPA,
    /** 5.3.86: a small one (वृक्षक, कुटीर). */
    HRASVA,
    /** 5.3.91: its quality is slight (वत्सतर). */
    TANUTVA,
    /** 5.3.92: one picked out of two (कतर). */
    NIRDHARANA_DVAYOH,
    /** 5.3.93: one picked out of many (कतम). */
    NIRDHARANA_BAHUNAM,
    /** 5.3.96: an image of it (अश्वक). */
    PRATIKRTI,
    /** 5.3.101: like it (मुख्य, कुशाग्रीय). */
    IVARTHA,
    /** 5.4.3: of that sort (स्थूलक). */
    PRAKARAVACANA,
    /** 5.4.4: not wholly done (भिन्नक). */
    ANATYANTA_GATI,
    /** 5.4.7, 5.4.23: the sense of the stem itself (भैषज्य, देवता). */
    SVARTHA,
    /** 5.4.9: a thing of that kind (ब्राह्मणजातीय). */
    BANDHU,
    /** 5.4.21: said of what is there in plenty (अन्नमय). */
    PRAKRTAVACANA,
    /** 5.4.24: meant for that one (आतिथ्य, पाद्य). */
    TADARTHYA,
    /** 5.4.30: a gem (लोहितक). */
    MANI,
    /** 5.4.35: spoken as a message (वाचिक). */
    VYAHRTARTHA,
}

/** Non-semantic derivational circumstances that govern rule applicability. */
enum class DerivationalEnvironment {
    /** 4.2.96: a dog, a sword or an ornament (कौलेयक). */
    SHVA_ASI_ALANKARA,
    /** 4.2.128: blame or skill (नागरक). */
    KUTSANA_PRAVINYA,
    /** 4.2.129, 4.2.134: a person, or what belongs to one (आरण्यक). */
    MANUSHYA,
    /** 4.3.147: the word is a name (पिष्टक). */
    SAMJNA_VISHAYA,
    /** 3.2.123 वर्तमाने: the act is going on (यजमान). */
    VARTAMANA,
    /** 3.2.130: without effort (अधीयत्). */
    AKRCCHRIN,
    /** 3.2.131: an enemy (द्विषत्). */
    AMITRA,
    /** 3.2.132: one who presses soma at a sacrifice (सुन्वत्). */
    YAJNA_SAMYOGA,
    /** 3.2.133: in praise (अर्हत्). */
    STUTI_KARTR,
    /** 3.2.186: the agent is a deity (पवित्र). */
    DEVATA_KARTR,
    /** 3.2.22: for wages (कर्मकर). */
    BHRTI,
    /** 3.2.55: the agent is a craftsman (पाणिघ). */
    SHILPIN,
    /** 3.2.92: the name of a fire altar (श्येनचित्). */
    AGNI_AKHYA,
    /** 3.2.179: one who stands between two others (प्रतिभू). */
    ANTARA,
    /** 3.3.32, 3.3.47: at a sacrifice (परिग्राह). */
    YAJNA_VISHAYA,
    /** 3.3.42: a company of living beings, none above another (भिक्षुनिकाय). */
    SANGHA,
    /** 3.3.46: hoping to get something (पात्रप्रग्राह). */
    LIPSA,
    /** 3.3.51: the rains held back (अवग्राह). */
    VARSHA_PRATIBANDHA,
    /** 3.3.52: what traders hold, the string of a balance (तुलाप्रग्राह). */
    VANIJ,
    /** 3.3.53: a rein (प्रग्राह). */
    RASHMI,
    /** 3.3.54: a covering (प्रावार). */
    ACCHADANA_VISHESHA,
    /** 3.3.55: contempt (परिभाव). */
    AVAJNANA,
    /** 3.3.73: battle (आहव). */
    YUDDHA,
    /** 3.3.74: a trough by a well (आहाव). */
    NIPANA,
    /** 3.3.79: a part of a house (प्रघण). */
    AGARA_EKADESHA,
    /** 3.3.80: the block on which wood is cut (उद्घन). */
    ATYADHANA,
    /** 3.3.81: a hand or a foot (अपघन). */
    ANGA_VISHESHA,
    /** 3.3.86: a herd, or praise (संघ, उद्घ). */
    GANA_PRASHAMSA,
    /** 3.3.123: not of water (तैलोदङ्क). */
    ANUDAKA,
    /** 3.3.124: a net (आनाय). */
    JALA,
    /** 3.2.9: taking without lifting (अंशहर). */
    ANUDYAMANA,
    /** 3.2.10: the act tells the age (कवचहर). */
    VAYAS,
    /** 3.2.20: the agent is the cause, has the habit, or is compliant (शोककर). */
    HETU_SHILA_ANULOMYA,
    /** 3.2.40, 3.2.80: a vow (वाचंयम, स्थण्डिलशायिन्). */
    VRATA,
    /** 3.2.52: a mark that foretells the act (जायाघ्न). */
    LAKSHANA,
    /** 3.2.53: the agent is no human being (पित्तघ्न). */
    AMANUSHYA_KARTR,
    /** 3.2.54: able to do the act (हस्तिघ्न). */
    SHAKTI,
    /** 3.2.56: becoming what one was not (आढ्यंकरण). */
    CVYARTHA,
    /** 3.2.81: again and again (क्षीरपायिन्). */
    ABHIKSHNYA,
    /** 3.2.83: thinking oneself so (पण्डितंमन्य). */
    ATMAMANA,
    /** 3.2.183: the snout of a plough or a boar (पोत्र). */
    HALA_SUKARA,
    /** 3.3.17: a lasting agent (सार). */
    STHIRA,
    /** 3.3.33: spreading, not of words (विस्तार). */
    PRATHANA,
    /** 3.3.36: the fist (संग्राह). */
    MUSHTI,
    /** 3.3.37, 3.3.70: dice (परिणाय, ग्लह). */
    DYUTA,
    /** 3.3.37: not straying from what is right (न्याय). */
    ABHRESHA,
    /** 3.3.38: due order (पर्याय). */
    ANUPATYAYA,
    /** 3.3.39, 3.3.111: a turn (उपशाय, शायिका). */
    PARYAYA,
    /** 3.3.40: taking by hand, not theft (प्रचाय). */
    HASTADANA,
    /** 3.3.41: a dwelling, a piled altar, a body or a heap (निकाय). */
    NIVASA_CITI_SHARIRA,
    /** 3.3.68: joy (प्रमद). */
    HARSHA,
    /** 3.3.69: cattle (समज). */
    PASHU,
    /** 3.3.77: solidity (घन). */
    MURTI,
    /** 3.3.85: nearness (उपघ्न). */
    ASHRAYA,
    /** 3.3.87: of equal measure all round (निघ). */
    NIMITA,
    /** 3.3.108: the name of an illness (प्रवाहिका). */
    ROGA,
    /** 3.3.110: a question or its answer (पाठि). */
    PRASHNA_AKHYANA,
    /** 3.3.116: bodily pleasure from touching it (पयःपान). */
    SHARIRA_SUKHA,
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
    /** 4.1.21: the stem is a द्विगु; stated by the caller. */
    DVIGU,
    /** 4.2.123 प्राचाम्: a place in the east; stated by the speaker. */
    PRACYA_DESHA,
    /** 4.1.168: the word names both a people's land and its kṣatriya (पञ्चाल). */
    JANAPADA_KSHATRIYA,
    /** 4.3.154: a living creature. */
    PRANIN,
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
    /** 4.3.11, 5.1.78 कालात्: the stem names a time (मास, संवत्सर); stated by the speaker, as are the next ones. */
    KALA_VACANA,
    /** 4.3.55, 5.1.6 शरीरावयवात्: the stem names a part of the body (दन्त). */
    SHARIRAVAYAVA,
    /** 4.3.81 हेतुमनुष्येभ्यः: the stem names a cause or a human being (देवदत्त). */
    HETU_MANUSHYA,
    /** 4.2.47 अचित्त: the stem names something without a mind (अपूप). */
    ACITTA,
    /** 4.3.77 विद्यायोनिसंबन्धेभ्यः: the stem names a tie of learning or birth (आचार्य, मातामह). */
    VIDYA_YONI_SAMBANDHA,
    /** 4.3.126 (Kāśikā): the stem names a Vedic school (कठ), and its law or text is meant. */
    CARANA,
    /** 4.3.143: what is made is food or clothing (मौद्ग सूप). */
    BHAKSHYA_ACCHADANA,
    /** 4.3.145 पुरीषे: dung is meant (गोमय). */
    PURISHA,
    /** 5.1.19: the stem names a measure (प्रस्थ). */
    PARIMANA_VACANA,
    /** 5.1.123 वर्ण: the stem names a colour (शुक्ल). */
    VARNA_VACANA,
    /** 5.1.124 गुणवचन: the stem names a quality and what has it (जड). */
    GUNA_VACANA,
    /** 5.2.1 धान्यानाम्: the stem names a grain (मुद्ग). */
    DHANYA,
    /** 5.2.96 (vārttika): the stem names a part of a living being (चूडा). */
    PRANYANGA,
    /** 5.2.106 उन्नत: the teeth stand out (दन्तुर). */
    UNNATA,
    /** 5.2.125 (vārttika): one who talks much and badly (वाचाल). */
    KUTSITA_BAHUBHASHIN,
    /** 7.3.3 पदान्ताभ्याम्: the य् or व् before the stem's first vowel ends a pada (व्याकरण from वि + आकरण, न्याय from नि + आय). */
    PADANTA_YAN,
    /** 4.3.3 एकवचने: युष्मद् or अस्मद् speaks of one (तावक, मामक). */
    EKAVACANA_ARTHA,
    /** 8.3.8 ऋक्षु: the text is a ṛk. */
    RK,
    /** 6.1.115 अन्तःपादम्, 8.3.9 समानपादे: the words stand within one quarter of a ṛk; stated by the speaker. */
    ANTAHPADA,
    /** 8.3.51 अध्यर्थे: परि means "above" (दिवस्परि), not "all round"; stated by the speaker. */
    ADHYARTHA,
    /** 6.1.83 (Kāśikā): the word is said of something feminine (वत्सतरी प्रवय्या); stated by the speaker. */
    STRIYAM,
    /** 6.1.117–6.1.121 यजुषि, 8.3.104 यजुष्येकेषाम्: the text is a Yajus. */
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

/** How the word before the root is related to it (3.1.92 तत्रोपपदं सप्तमीस्थम्). SUP: any case word, or a word without case. */
enum class UpapadaRelation { KARMAN, SUP, ADHIKARANA, KARANA, APADANA, KARTR, UPAMANA }

/** The upapada, its relation to the root, and the upasargas, as the speaker states them. */
data class KrtWords(val upapada: String? = null, val relation: UpapadaRelation? = null, val upasargas: List<String> = emptyList(),
    /** The word before the upapada: ईषत् in ईषदाढ्यंकर (3.3.127). */
    val outer: String? = null,
    /** The affix usage shows in the word, where the sūtra leaves it to usage (3.2.75, 3.3.2, 3.3.113). */
    val affix: String? = null)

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
    /** The words the speaker puts before the root, while the kṛt affix is being chosen. */
    val krtWords: KrtWords? = null,
    /** The word of a sentence that 8.1 is judging. */
    val vakyaStep: VakyaStep? = null,
    /** The word that is being said twice (8.1.1). */
    val dvirvacana: DvirvacanaStep? = null,
) {
    fun has(environment: DerivationalEnvironment): Boolean = environment in environments
}

/** Āśīrliṅ: liṅ in the benedictive sense (3.3.173), whose tiṅ are ārdhadhātuka by 3.4.116. */
val DerivationalContext.isAshirling: Boolean
    get() = rupa.lakara == Lakara.LING && requestedMeaning == DerivationalMeaning.ASHIS
