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
    /** 3.1.17–3.1.21 करणे, told by a verb: one makes, takes or does what the noun names (शब्दायते, नमस्यति, मुण्डयति). */
    NAMA_KARANA,
    /** 3.1.14, 3.1.15, 3.1.16: one sets out for it with a crooked mind (कष्टायते); one chews it or practises it (रोमन्थायते, तपस्यति); one gives it off (बाष्पायते). */
    KRAMANA, VARTI_CARANA, UDVAMANA,
    /** 3.4.70, 3.3.163–3.3.172: what is to be done, may be done or is fit to be done (कार्यम्, लभ्यम्), and the act itself. */
    KRTYA,
    /** 3.4.18–3.4.64: an act beside another of the same agent, told by क्त्वा or णमुल् with the word before it (जीवग्राहं गृह्णाति). */
    SAHAKRIYA,
    /** 3.4.9–3.4.17 तुमर्थे: the end for which something is done, in the Veda (जीवसे, पातवै). */
    TUMARTHA,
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
    /** Vārttikas on 4.2.35: that is held in it (नावयज्ञिक, पौर्णमासी). */
    ASMIN_VARTATE,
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
    /** Vārttikas on 4.4.1: says so (माशब्दिक). */
    TAD_AHA,
    /** Vārttika on 4.4.1: asks so (सौस्नातिक). */
    PRCCHATI,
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
    /** 4.1.163: a descendant from the great-grandson on, while an elder of the line lives (गार्ग्यायण). */
    YUVAN_APATYA,
    /** 4.1.93: a remote descendant whose gotra name the stem already is (गार्ग्य). */
    EKA_GOTRA,
    /** 4.2.13: said of one who was not married before (कौमार). */
    APURVA_VACANA,
    /** 4.2.15: one who sleeps there by a vow (स्थाण्डिल). */
    SHAYITR_VRATA,
    /** 4.2.36: his or her brother (पितृव्य, मातुल). */
    BHRATR_ARTHA,
    /** 4.2.36: his or her father (पितामह, मातामह). */
    PITR_ARTHA,
    /** 4.2.55: a pragātha that begins with that metre (पाङ्क्त). */
    PRAGATHA,
    /** 4.2.56: a battle for her sake, or of those fighters (सौभद्र, भारत). */
    SANGRAMA,
    /** 4.2.57: a game in which that is the weapon (दाण्डा). */
    KRIDA,
    /** 4.2.58: a day or a hunt in which that is done (श्यैनंपाता). */
    ASYAM_KRIYA,
    /** 4.3.43: good, in bloom or ripening at that time (शारदाः शालयः). */
    SADHU_PUSHPYAT,
    /** 4.3.51: a beast that calls at that time (नैश). */
    VYAHARATI_MRGA,
    /** 4.3.52: one who has mastered it, said of a time of study (नैश). */
    SODHA,
    /** 4.3.135: a part of it, of a creature, a herb or a tree (कापोत). */
    AVAYAVA_ARTHA,
    /** 4.4.50: the toll or rent of it (आपणिक). */
    AVAKRAYA,
    /** 4.4.63: one who made that slip in reciting (ऐकान्यिक). */
    ADHYAYANE_VRTTA,
    /** 4.4.89: a cow given to be milked against a debt (धेनुष्या). */
    DHENU_BANDHA,
    /** 4.4.119: given there, in the Veda (बर्हिष्य). */
    DATTA,
    /** 4.4.120: his share or his work, in the Veda (दूत्य). */
    BHAGA_KARMAN,
    /** 4.4.121: what kills them, in the Veda (रक्षस्या). */
    HANANI,
    /** 4.4.122: the praise of it, in the Veda (रेवत्य). */
    PRASHASYA_ARTHA,
    /** 4.4.125: bricks laid with a mantra that has that word (वर्चस्या). */
    ISHTAKA,
    /** 4.4.133: made by those before, in the Veda (पूर्विण). */
    PURVAIH_KRTA,
    /** 4.4.135: equal to it, in the Veda (सहस्रिय). */
    SAMMITA,
    /** 4.4.143: what makes it, in the Veda (शिवताति). */
    KARA,
    /** 5.1.16: that may well be made of it, or stand in it (प्रासादीय). */
    SYAT,
    /** 5.1.56: that is its share, price or wage (पञ्चक). */
    AMSHA_VASNA,
    /** 5.1.57: that is its measure (प्रास्थिक, विंशति). */
    ASYA_PARIMANA,
    /** 5.1.90: ripening in that time (षष्टिक). */
    PACYANTE,
    /** 5.1.93: to be cured, got or done in that time (मासिक). */
    PARIJAYYA,
    /** 5.1.94: studentship for that time (मासिक). */
    BRAHMACARYA,
    /** 5.1.95: the fee of that sacrifice (वाजपेयिकी). */
    DAKSHINA,
    /** 5.1.114: beginning and ending at one time (आकालिक). */
    ADYANTA,
    /** 5.1.118: the act with its preverb, in the Veda (उद्वत्). */
    DHATVARTHA,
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
    /** 5.2.41 संख्यापरिमाणे: how many (कति). */
    SANKHYA_PARIMANA,
    /** 5.2.77 तावतिथं ग्रहणम्: gone over for the second, third time (द्विक, द्वितीयक). */
    TAVATITHA_GRAHANA,
    /** 5.3.14 इतराभ्योऽपि: beside भवत् and its like, in any case (ततो भवान्, तत्र भवान्). */
    BHAVADADI_YOGA,
    /** 5.3.26 हेतौ: for what reason (कथा). */
    HETU_ARTHA,
    /** 5.3.42 विधार्थे: in so many ways (द्वैधम्, द्वेधा). */
    VIDHA,
    /** 5.3.43 अधिकरणविचाले: one thing made into so many (पञ्चधा कुरु). */
    ADHIKARANA_VICALA,
    /** 5.2.5 कृतः: made by means of it (सर्वचर्मीण). */
    TENA_KRTA,
    /** 5.2.9 बद्धा: bound along it (अनुपदीना). */
    BADDHA,
    /** 5.2.9 भक्षयति: who eats it (सर्वान्नीन). */
    BHAKSHAYATI,
    /** 5.2.9 नेय: to be moved to it (अयानयीन). */
    NEYA,
    /** 5.2.10 अनुभवति: who lives to see it (पुत्रपौत्रीण). */
    ANUBHAVATI,
    /** 5.2.12, 5.2.13 विजायते: who gives birth then (समांसमीना, अद्यश्वीना). */
    VIJAYATE,
    /** 5.2.14 a workman until the cow comes back (आगवीन). */
    KARMAKARIN,
    /** 5.2.20 अधृष्टाकार्ययोः: who is not bold, what is not to be done (शालीन, कौपीन). */
    ADHRSHTA_AKARYA,
    /** 5.2.22 सख्यम्: friendship reached by it (साप्तपदीन). */
    SAKHYA,
    /** 5.2.27 न सह: apart from (विना, नाना). */
    ASAHA,
    /** 5.2.28–5.2.30: a preverb with what it implies (विशाल, प्रकट, अवकुटार). */
    UPASARGA_SVARTHA,
    /** The senses of vārttikas on 4.2.36 and 5.2.29: a ewe's milk, what bears no fruit, the place of cattle, a spread, a pair. */
    DUGDHA, NISHPHALA, PASHU_STHANA, VISTARA, DVITVA,
    /** Six of a kind, an oil, the dust of a plant (on 5.2.29), wet eyes (5.2.33), what is old (5.4.25). */
    SHATTVA, SNEHA, RAJAS, KLINNA_CAKSHUS, PURATANA,
    /** 5.2.31 नते नासिकायाः: a flat nose (अवटीट). */
    NASIKA_NATA,
    /** 5.2.34 आसन्नारूढयोः: the land beside or upon a mountain (उपत्यका, अधित्यका). */
    ASANNA_ARUDHA,
    /** 5.2.47 गुणस्य निमाने: so many shares are the price of one (द्विमय). */
    NIMANA,
    /** 5.2.59 सूक्तसाम्नोः: a hymn or chant that has the word in it (अच्छावाकीय). */
    SUKTA_SAMAN,
    /** 5.2.60 अध्यायानुवाकयोः: a lesson that has the word in it (गर्दभाण्डीय, वैमुक्त). */
    ADHYAYA_ANUVAKA,
    /** 5.2.79 बन्धनं करभे: a young camel's tether (शृङ्खलक). */
    BANDHANA_KARABHA,
    /** 5.2.89 पर्यवस्थातरि: an adversary (परिपन्थिन्). */
    PARYAVASTHATR,
    /** 5.3.27 दिग्देशकालेषु: in, from or as a quarter, place or time (पुरस्तात्, दक्षिणतः, उपरि). */
    DIGDESHAKALA,
    /** 5.3.48 भागे: the share with that number (द्वितीय, षाष्ठ). */
    PURANA_BHAGA,
    /** 5.3.52 असहाये: alone (एकाकिन्). */
    ASAHAYA,
    /** 5.3.54 षष्ठ्या: what was formerly that person's (देवदत्तरूप्य). */
    TASYA_BHUTAPURVA,
    /** 5.3.77 नीतौ: a kind word that goes with a gift (धानकाः). */
    NITI,
    /** 5.3.95 अवक्षेपणे: that by which one is brought to contempt (व्याकरणक). */
    AVAKSHEPANA,
    /** 5.4.1 वीप्सायाम्: so many each (द्विपदिकां ददाति). */
    VIPSA,
    /** 5.4.2 दण्डव्यवसर्गयोः: a fine or a gift of so many (द्विशतिकां दण्डितः). */
    DANDA_VYAVASARGA,
    /** 5.4.10 सस्थानेन: one that holds the same place (पितृस्थानीय). */
    SASTHANA,
    /** 5.4.44 प्रतियोगे पञ्चम्याः: beside प्रति (वासुदेवतः प्रति). */
    PRATI_YOGA,
    /** vārttika on 5.4.44 आद्यादिभ्य उपसंख्यानम्: any case (आदितः). */
    ADYADI,
    /** 5.4.46 अतिग्रहाव्यथनक्षेपेषु: that by which one excels, stands firm or is blamed (वृत्ततः). */
    ATIGRAHADI,
    /** 5.4.47 हीयमानपापयोगात्: that in which one falls short or sins (वृत्ततो हीयते). */
    HIYAMANA_PAPA,
    /** 5.4.48 व्याश्रये: whose side one takes (देवा अर्जुनतोऽभवन्). */
    VYASHRAYA,
    /** 5.4.49 रोगाच्चापनयने: an illness to be cured (प्रवाहिकातः कुरु). */
    ROGA_APANAYANA,
    /** 5.4.53 अभिविधौ: all of a kind turn in part into it (उदकसात्). */
    ABHIVIDHI_VIKARA,
    /** 5.4.54 तदधीनवचने: made over to that person (राजसात्). */
    TADADHINA,
    /** 5.4.55 देये त्रा च: given over to that person (ब्राह्मणत्रा). */
    DEYA_ADHINA,
    /** 5.4.56 द्वितीयासप्तम्योः: to or among them (देवत्रा). */
    DVITIYA_SAPTAMI,
    /** 5.4.58–5.4.67: beside कृ in the sense each sūtra states (द्वितीया करोति, समया करोति). */
    KRNO_YOGA,
}

/** Non-semantic derivational circumstances that govern rule applicability. */
enum class DerivationalEnvironment {
    /** 1.4.9: the noun goes with a genitive: कुलुञ्चानां पतये. */
    SHASHTHI_YUKTA,
    /** 1.1.30: the first member of the compound had the third case: मासपूर्व. 1.1.28: the compound names a quarter between two (2.2.26). */
    TRTIYA_SAMASA, DIK_SAMASA,
    /** 1.1.35: स्व as a kinsman or as wealth. */
    JNYATI_DHANA,
    /** 3.1.101: to be blamed; to be sold or dealt in; under no restraint. */
    GARHYA, PANITAVYA, ANIRODHA,
    /** 3.1.103: a master or a vaiśya. */
    SVAMI_VAISHYA,
    /** 3.1.105: friendship. */
    SANGATA,
    /** 3.1.117: मुञ्ज, कल्क or हलि. */
    MUNJADI,
    /** 3.1.119: a pada, one not his own master, what is outside, or a partisan. */
    PADA_ASVAIRIN,
    /** 3.1.121: a mount or draught animal. */
    PATTRA,
    /** 3.1.125: what must be done. */
    AVASHYAKA,
    /** 3.1.128: one not approved of, or without desire. */
    ASAMMATI,
    /** 3.1.129: an oblation; the kindling verse. */
    HAVIS, SAMIDHENI,
    /** 3.1.144: a house, or the wife in it. */
    GEHA,
    /** 3.1.148: rice, or a year. */
    VRIHI_KALA,
    /** 3.4.13: with ईश्वर, the power for something. 3.4.16, 3.4.17: an act that marks the time of another. */
    ISHVARA_YOGA, BHAVA_LAKSHANA,
    /** 3.3.10: an act done for the sake of another act (भोक्तुं व्रजति). 3.4.66: with a word for ability to the full (पर्याप्तो भोक्तुम्). */
    KRIYARTHA, ALAMARTHA,
    /** 3.4.19: barter. 3.4.20: what lies on this or that side of a thing. 3.4.23: यद् where nothing more is expected. */
    VYATIHARA, PARAVARA, YAD_ANAKANKSHA,
    /** 3.4.60: the end of the act. 3.4.62: what was not so becomes so is CVYARTHA. 3.4.64: compliance. */
    APAVARGA, ANULOMYA,
    /** 3.1.10: what one is treated as is an object (पुत्रीयति छात्रम्), or a place (प्रासादीयति कुट्याम्). */
    UPAMANA_KARMAN, UPAMANA_ADHIKARANA,
    /** 3.1.23: one moves crookedly. 3.1.24: the act itself is blamed. 3.1.22: over and over, or hard. */
    KAUTILYA, BHAVA_GARHA, KRIYA_SAMABHIHARA,
    /** 3.1.65: remorse. 3.1.88: the object of तप् is penance. */
    ANUTAPA, TAPAH_KARMAN,
    /** 3.1.86: the Vedic blessing in लिङ् that is a sārvadhātuka too (3.4.117). */
    ASHIR_ANG,
    /** What the niṣṭhā word names in 7.2.17–7.2.33: the state or a beginning; the churn, the mind, darkness, what sticks, the unclear, a tone, what
     * costs no effort, plenty; boldness; the stout or strong; a lord; the hard to do or deep; not speech; nearness; a text gone through; hair; soma. */
    BHAVADIKARMAN, MANTHA, MANAS_ARTHA, TAMAS_ARTHA, SAKTA, AVISPASHTA, SVARA_ARTHA, ANAYASA, BHRSHA_ARTHA, VAIYATYA, STHULA_BALAVAT, PRABHU_ARTHA,
    KRCCHRA_GAHANA, AVISHABDANA, AVIDURYA, ADHYAYANA_ARTHA, LOMAN_ARTHA, SOMA_ARTHA,
    /** The vārttikas on 7.2.29, 8.2.44, 7.1.51, 6.4.24 and 6.1.63: wonder or a blow; what is spoilt; a mouthful that binds of itself; craving; making the
     * deer play; a sound of speech. */
    VISMAYA, VINASHA, GRASA_KARMAKARTR, LALASA, MRGARAMANA, VARNA_ARTHA,
    /** The vārttika वर्जने on 2.4.54: one to be shunned. */
    VARJANIYA,
    /** The vārttika ऊ च गमादीनाम् on 6.4.40: the word अग्रे stands before the root in क्विप्. */
    KVIP_AGRE_UPAPADA,
    /** 1.2.20: forbearance. */
    TITIKSHA,
    /** 7.3.11–7.3.14: the first member names a part; a quarter of the sky. */
    AVAYAVA_VACANA, DIK_PURVA,
    /** 6.3.28, 7.3.21: a dvandva of deities that share a hymn or an offering. */
    DEVATA_DVANDVA,
    /** 7.3.6: the action goes both ways. */
    KARMAVYATIHARA_ARTHA,
    /** 7.3.46–7.3.48: the अ before the क stands for the आ of a feminine; of one that has no masculine. */
    AT_STHANIKA, ABHASHITAPUMSKA,
    /** 7.3.53–7.3.69: a word of the न्यङ्कु list; the hand; an illness; a part of a sacrifice; going; what can be done; what is eaten. */
    NYANKVADI, PANI_ARTHA, UPATAPA_ARTHA, YAJNANGA, GATI_ARTHA, SHAKYA_ARTHA, BHAKSHYA_ARTHA,
    /** 7.2.69: the word सनिम् stands before. */
    SANIM_PURVA,
    /** 7.1.51: a longing for oneself. 7.1.57: the word stands at the end of a quarter of a ṛc. */
    ATMAPRITI, RK_PADANTA,
    /** 6.4.28: speed. 6.4.61: pity. */
    JAVA, DAINYA,
    /** 3.2.125: one called to. */
    SAMBODHANA,
    /** 3.1.149: the act done well. */
    SADHUKARIN,
    /** vārttika on 5.2.77: the one who goes over the text is meant (षट्को देवदत्तः). */
    PURUSHA_GRAHITR,
    /** 5.4.11 अद्रव्यप्रकर्षे excludes it: the thing itself is said to excel (उच्चैस्तरः). */
    DRAVYA_PRAKARSHA,
    /** 5.4.20 अविप्रकृष्टकाले: at short intervals (बहुधा दिवसस्य भुङ्क्ते). */
    AVIPRAKRSHTA_KALA,
    /** 5.2.128 प्राणिस्थात्: what is in a living body or worn on it (कुष्ठिन्). */
    PRANISTHA,
    /** 5.2.134 ब्रह्मचारिणि: a student under vow (वर्णिन्). */
    BRAHMACARIN,
    /** vārttika on 5.2.135 अर्थाच्चासन्निहिते: what one wants and has not (अर्थिन्). */
    ASANNIHITA,
    /** 5.3.35 अदूरे: not far off (उत्तरेण). */
    ADURA,
    /** 5.3.37 दूरे: far off (दक्षिणाहि). */
    DURA,
    /** 5.3.35 अपञ्चम्याः excludes it: the ablative is meant. */
    PANCAMYARTHA,
    /** 5.3.51 पश्वङ्ग: a part of an animal (अष्टमो भागः). */
    PASHVANGA,
    /** 5.3.56 तिङः: the word is a finite verb (पचतितमाम्). */
    TINGANTA,
    /** 5.3.78 मनुष्यनाम्नः: a person's name (देविक). */
    MANUSHYA_NAMAN,
    /** 5.3.99 जीविकार्थे चापण्ये: an image one lives by and does not sell (वासुदेव). */
    JIVIKARTHA,
    /** 5.3.106 तद्विषयात्: a compound that itself means a likeness (काकतालीय). */
    SAMASA_IVA,
    /** 5.3.112 पूगात्: a guild that lives by trade (लौहध्वज्य). */
    PUGA,
    /** 5.3.113 व्रात: a troop that lives by labour or violence (कापोतपाक्य). */
    VRATA_SANGHA,
    /** 5.4.5 सामिवचने: half is said by another word (सामिकृत). */
    SAMI_VACANA,
    /** 5.4.16 मत्स्ये: a fish (वैसारिण). */
    MATSYA,
    /** 5.4.22 बहुषु: many are meant (मौदकिक). */
    BAHUSHU,
    /** 5.4.32 रक्ते: dyed with it (लोहितक). */
    RANGA_RAKTA,
    /** 1.3.72: the fruit of the action is the agent's own (यजते). */
    KARTR_ABHIPRAYA,
    /** 1.3.72: the fruit of the action is another's (यजन्ति याजकाः). */
    PARARTHA,
    /** 1.3.77: a word beside the verb, and not its ending, shows whose the fruit is (स्वं यज्ञं यजति). */
    UPAPADA_PHALA,
    /** The verb is used with an object; [AKARMAKA] says it is used without one. */
    SAKARMAKA,
    /** 1.3.14: the action is exchanged, each doing the other's (व्यतिलुनते). */
    KARMA_VYATIHARA,
    /** 1.3.16: इतरेतर, अन्योन्य or परस्पर stands beside the verb. */
    ITARETARA_UPAPADA,
    /** 1.3.20: opening the mouth, or what is like it (आस्यं व्याददाति). */
    ASYA_VIHARANA,
    /** 1.3.21 vārttika: making a noise (संक्रीडन्ति शकटानि). */
    KUJANA,
    /** 1.3.22 vārttika, 1.3.52: affirming, holding to a view (शतं संगिरते). */
    PRATIJNANA,
    /** 1.3.23: showing one's mind to someone, or turning to a judge (तिष्ठते कन्या छात्रेभ्यः). */
    PRAKASHANA,
    /** 1.3.24: striving, and not standing up (गेहे उत्तिष्ठते). */
    IHA,
    /** 1.3.25: with a mantra as the means, or in the worship, meeting and befriending of the vārttika (आदित्यमुपतिष्ठते). */
    MANTRAKARANA,
    /** 1.3.27, 1.3.28 vārttika: the object is the agent's own limb (उत्तपते पाणिम्). */
    SVANGA_KARMAN,
    /** 1.3.31: a challenge (मल्लो मल्लमाह्वयते). */
    SPARDHA,
    /** 1.3.32: informing against, reviling, serving, daring, improving, telling or giving to a cause (उत्कुरुते). */
    GANDHANA,
    /** 1.3.33: overcoming (तमधिचक्रे). */
    PRASAHANA,
    /** 1.3.34: the object is a sound (क्रोष्टा विकुरुते स्वरान्). */
    SHABDA_KARMAN,
    /** 1.3.36: honouring, raising, investiture, understanding, hire, paying off or spending; 1.3.70: honouring. */
    SAMMANANA,
    /** 1.3.37: the object is in the agent and is no part of the body (क्रोधं विनयते). */
    KARTRSTHA_KARMAN,
    /** 1.3.38: unhindered course, zeal or thriving (ऋक्ष्वस्य क्रमते बुद्धिः). */
    VRTTI_SARGA_TAYANA,
    /** 1.3.40: the rising of a light in the sky (आक्रमते आदित्यः). */
    UDGAMANA,
    /** 1.3.41: stepping (साधु विक्रमते). */
    PADAVIHARANA,
    /** 1.3.42: beginning (प्रक्रमते भोक्तुम्). */
    ADIKARMAN,
    /** 1.3.44: denying (शतमपजानीते). */
    APAHNAVA,
    /** 1.3.46, 1.3.67: remembering with longing (मातुः संजानाति). */
    ADHYANA,
    /** 1.3.47: shining, coaxing, knowing, endeavour, dissent or secret persuasion (वदते चार्वी लोकायते). */
    BHASANA,
    /** 1.3.48: people speaking together (संप्रवदन्ते ब्राह्मणाः). */
    SAMUCCARANA,
    /** 1.3.50: speaking together and contradicting (विप्रवदन्ते मौहूर्ताः). */
    VIPRALAPA,
    /** 1.3.54: an instrumental is used with it (अश्वेन संचरते). */
    TRTIYA_YOGA,
    /** 1.3.55: that instrumental stands for a dative (दास्या संप्रयच्छते). */
    CATURTHY_ARTHA,
    /** 1.3.56: taking as one's own wife (भार्यामुपयच्छते). */
    SVAKARANA,
    /** 1.3.64: of the vessels of a sacrifice (पात्राणि प्रयुनक्ति). */
    YAJNAPATRA,
    /** 1.3.66: protecting (भुनक्ति). */
    AVANA,
    /** 1.3.67: what was the object without णिच् is now the agent (आरोहयते हस्ती स्वयमेव). */
    KARMA_KARTA_NAU,
    /** 1.3.69, 1.3.70: deceiving (माणवकं वञ्चयते). */
    PRALAMBHANA,
    /** 1.3.70: bringing low (श्येनो वर्तिकामुल्लापयते). */
    SHALINIKARANA,
    /** 1.3.71: with मिथ्या, again and again (पदं मिथ्या कारयते). */
    MITHYA_ABHYASA,
    /** 1.3.75: of a book or a science (उद्यच्छति चिकित्सां वैद्यः). */
    GRANTHA,
    /** 1.3.88: without णिच् its agent is a being with a mind (आस्ते देवदत्तः, आसयति देवदत्तम्). */
    CITTAVAT_KARTR,
    /** 4.3.153: made to a fixed weight (हाटको निष्कः). */
    PARIMANE,
    /** 5.1.59: so many tens (विंशति is two of them). */
    DASHAT,
    /** 7.3.16: the years are still to come (त्रैवर्षिक). */
    BHAVISHYATI,
    /** 4.1.90: the stem ends in the affix of a युवन्, and the affix before that is stated too. */
    YUVAN_ANTA,
    /** 5.1.135: the stem names a priest (अच्छावाक). */
    HOTRA,
    /** 5.1.134: boasting of it, or scorning others by it (गार्गिका). */
    SHLAGHADI,
    /** 5.1.113: a thief (ऐकागारिक). */
    CAURA,
    /** 5.1.89: one that has a mind (द्विवर्ष, a boy). */
    CITTAVAT,
    /** 5.1.62: a Brāhmaṇa of so many chapters (त्रैंश). */
    BRAHMANA_GRANTHA,
    /** 5.1.60: a set (पञ्चत्). */
    VARGA,
    /** 4.4.130: a day (ओजसीन). */
    AHNI,
    /** 4.4.128: a month, or a body (नभस्य). */
    MASA_TANU,
    /** 4.4.127: the bricks called वयस्या. */
    VAYASYA,
    /** 4.4.124: magic power (आसुरी). */
    MAYA,
    /** 4.3.162: a measure (द्रुवय). */
    MANA,
    /** 4.3.155: the stem itself means what is made of something (दैवदारव). */
    VIKARANTA,
    /** 4.2.44, 4.3.140: the first vowel of the stem is unaccented (कपोत). */
    ANUDATTADI,
    /** 4.3.135: the stem names a herb. */
    OSHADHI,
    /** 4.3.130: pupils (दाक्ष). */
    DANDAMANAVA,
    /** 4.3.127: a company, a brand or a mark (गार्ग). */
    SANGHA_ANKA,
    /** 4.3.125: a feud or a marriage tie between the two (काकोलूकिका). */
    VAIRA_MAITHUNIKA,
    /** 4.3.105: a Brāhmaṇa or Kalpa taught by a sage of old (भाल्लविन्). */
    PURANA_PROKTA,
    /** 4.3.99: the stem is the name of a kṣatriya (नाकुलक). */
    KSHATRIYA,
    /** 4.3.91: those who live by arms, from that mountain (हृद्गोलीय). */
    AYUDHAJIVIN,
    /** 4.3.65: an ornament (कर्णिका). */
    ALANKARA,
    /** 4.3.64: not a class of sounds (वासुदेववर्ग्य). */
    ASHABDA,
    /** 4.3.37: the stem names an asterism (रोहिण). */
    NAKSHATRA,
    /** 4.3.13: an illness, or the heat of the sun. */
    ROGA_ATAPA,
    /** 4.3.12: the rite for the dead (शारदिक). */
    SHRADDHA,
    /** 4.3.9: neither too much nor too little (मध्य). */
    SAMPRATIKA,
    /** 4.3.7: a part of a village or of a land (पौर्वार्ध). */
    EKADESHA,
    /** 4.2.144: not a person (पार्वत). */
    AMANUSHYA,
    /** 4.2.136: an ox, or gruel (साल्वक). */
    GO_YAVAGU,
    /** 4.2.135: a foot soldier (साल्व). */
    PADATI,
    /** 4.2.125: a name used in the plural alone (अङ्गाः). */
    BAHUVACANA_VISHAYA,
    /** 4.2.118: a Vāhīka village among the Uśīnaras. */
    USHINARA,
    /** 4.2.117: a village of the Vāhīkas (शाकलिक). */
    VAHIKA_GRAMA,
    /** 4.2.103: the country by the river Varṇu (कान्थक). */
    VARNU,
    /** 4.2.85: a river (उदुम्बरावती). */
    NADI,
    /** 4.2.81, 4.2.124: a people's land (पञ्चालाः). */
    JANAPADA_DESHA,
    /** 4.2.76: a place with a feminine name, of the Sauvīras, Sālvas or the east (काकन्दी). */
    STRI_DESHA,
    /** 4.2.74: on the north bank of the Vipāś. */
    VIPASH_UTTARA,
    /** 4.2.73: a well (दैर्घवरत्र). */
    KUPA,
    /** 4.2.65, 5.1.58: a book of sūtras (अष्टक). */
    SUTRA_GRANTHA,
    /** 4.2.64: the stem ends in the affix of what one taught (पाणिनीय). */
    PROKTA_ANTA,
    /** 4.2.6, 5.1.133: the stem is a द्वन्द्व. */
    DVANDVA,
    /** 4.2.4: the whole day and night, neither named (अद्य पुष्यः). */
    AVISHESHA,
    /** 4.1.109, 4.1.176: the descendant is a woman. */
    STRI_APATYA,
    /** 4.1.124: of the line of Kaśyapa (वैकर्णेय). */
    KASHYAPA,
    /** 4.1.102 and others: the one line the sūtra names (शारद्वतायन, a Bhārgava). */
    GOTRA_VISHESHA,
    /** 4.1.148: of the Sauvīras (भागवित्तिक). */
    SAUVIRA,
    /** 4.1.165: another and older kinsman lives. */
    SAPINDA_STHAVIRA_JIVATI,
    /** 4.1.164: his elder brother lives. */
    BHRATR_JYAYAS_JIVATI,
    /** 4.1.163: a father or forefather of the descendant lives. */
    VAMSHYA_JIVATI,
    /** 4.1.162: the descendant is a grandson or later. */
    PAUTRA_PRABHRTI,
    /** 4.1.12 and others: the stem is a बहुव्रीहि; stated by the speaker. */
    BAHUVRIHI,
    /** 4.1.48 पुंयोग: a woman is named by her tie to the man of that name (गणकी). */
    PUMYOGA,
    /** 4.1.22: a taddhita after the compound has gone by लुक् (पञ्चाश्वा). */
    TADDHITA_LUK,
    /** 4.1.23: a field (द्विकाण्डा). */
    KSHETRA,
    /** 4.1.24: the word gives a length or a depth (द्विपुरुषी). */
    PRAMANE,
    /** 4.1.42, 4.1.49 and others: the word has the one special sense its sūtra or vārttika names (कुण्डी, हिमानी). */
    STRI_VISHESHA,
    /** 4.1.39, 4.1.40: the last vowel of the stem is unaccented (एत). */
    ANUDATTANTA,
    /** 4.1.52: the last vowel of the stem has the acute (केशलून). */
    ANTODATTA,
    /** 4.1.50: the first member is the means (वस्त्रक्रीत). */
    KARANA_PURVA,
    /** 4.1.51: only a little of it (अभ्रविलिप्त). */
    ALPA_AKHYA,
    /** 4.1.63 स्त्रीविषय: the word is used of the feminine alone (मक्षिका). */
    NITYA_STRI,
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
    /** 4.3.166 vārttika: a flower or a root (मल्लिका, बृहती). */
    PUSHPA_MULA,
    /** 3.2.40, 3.2.80, 7.4.41 vārttika: a vow (वाचंयम, स्थण्डिलशायिन्). */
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
    /** The vārttikas on 8.4.47: the speaker doubles a sound also beside a semivowel or a sibilant and at the end: उल्क्का, वत्स्सः, वाक्क्. */
    DVITVA_VISHESHA,

    /** The speaker allows ल् beside र् in वार, मूर, रघु, असुर, अङ्गुरि (a vārttika on 8.2.18). */
    RALAYOR_VIKALPA,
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
    /** 4.2.47 अचित्त: the stem names something without a mind (अपूप); 3.1.134 (gaṇa): the agent has none (अकारिन्). */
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
    /** 6.1.27 (Kāśikā): what is cooked is milk or an oblation. 6.1.61 (vārttika): it is said of the hair. */
    KSHIRA_HAVIS, KESHA,
    /** 7.4.34: hunger, thirst and greed. 7.4.38 यजुषि काठके: the Kāṭhaka recension. 7.4.39 ऋचि: a verse of the Ṛgveda. */
    BUBHUKSHA, PIPASA, GARDHA, KATHAKA, RCI,
    /** 8.3.18 and 8.4.50 शाकटायनस्य, 8.4.51 शाकल्यस्य, 8.4.52 आचार्याणाम्: the speaker follows that teacher's view. */
    SHAKATAYANA_MATA, SHAKALYA_MATA, ACARYA_MATA,
    /** 6.1.79 (vārttika): a measure of the road (गव्यूति). */
    ADHVA_PARIMANA,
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
    /** 2.4.32–2.4.34 अन्वादेश: the thing has been spoken of already and is now spoken of again (एनम्). */
    ANVADESHA,
    /** 2.4.60 इञः प्राचाम्: the line belongs to the people of the east (पान्नागारि). */
    PRACYA_GOTRA,
    /** 4.1.89 गोत्रेऽलुगचि: the word is wanted for an affix of 4.1.83–4.4.2 that begins with a vowel (गार्गीय of the Gargas). */
    AJADI_PRAGDIVYATIYA,
    /** 6.3.35, 6.3.36: the stem ends in a feminine affix and has a masculine of its own in the same sense (पट्वी beside पटु). */
    STRYANTA,
    /** 6.3.39: the stem is made by a taddhita that gives वृद्धि, not in the sense of a dye or a product (माथुरी, स्रौघ्नी). */
    VRDDHI_NIMITTA_TADDHITA,
    /** 6.3.55 ऋचः शे: the word is said of a verse of the Ṛgveda (पच्छः). */
    RC,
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
    /** The upasargas the speaker joins to the verb. */
    val upasargas: List<String> = emptyList(),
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
