package dev.panini.execution.binding

import dev.panini.analysis.AdverbialAnalyzer
import dev.panini.analysis.DhatuArthaClass
import dev.panini.analysis.hasArtha
import dev.panini.analysis.FrameKarakaResolution
import dev.panini.analysis.KriyaFrame
import dev.panini.analysis.KrtGovernorReading
import dev.panini.analysis.participialRelations
import dev.panini.core.Vacana
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.analysis.SemanticRelation
import dev.panini.core.Karaka
import dev.panini.core.Prayoga
import dev.panini.core.SanadiAffix
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.Karmatva
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SubantaPada

/**
 * Roles shown by the voice of the verb itself (3.4.69, 2.3.2, 2.3.46), for any root in the
 * Dhātupāṭha and whether or not the machine can execute it.
 *
 * It commits only where the sentence leaves one reading. Several uncoordinated nominatives may be
 * apposition or predication, and several accusatives may be dvikarmaka or predicative, so those stay
 * unassigned. A causative's accusative may be the causee, and a passive's instrumental the kartā or
 * the karaṇa, so those stay open too.
 */
internal object VoiceRoleConstruction {
    /** 3.2.182 and 3.2.184 derive these "करणे कारके" from listed roots with ष्ट्रन् and इत्र. */
    private val karanaDerived = setOf("दात्र", "नेत्र", "शस्त्र", "योत्र", "योक्त्र", "स्तोत्र", "तोत्र", "सेत्र", "सेक्त्र", "पत्र",
        "अरित्र", "लवित्र", "धवित्र", "सवित्र", "खनित्र", "सहित्र", "चरित्र",
        "नीति" /* नीयते ऽनया: क्तिन् (3.3.94) under अकर्तरि च कारके (3.3.19) never names a kartā */)
    /** लेखनी is formed in the sense of a means (3.3.117 करणाधिकरणयोश्च); कुञ्चिका, a key, is in no text read here and is taken for a tool on my own reading. */
    private val otherTools = setOf("लेखनी", "कुञ्चिका") +
        /* One is carried by a boat or a cart, and it is no agent of its own. Taken so on my own reading too. */ setOf("नौ", "नौका", "शकट", "यान")

    private fun namesTool(stem: String?): Boolean = stem in karanaDerived || stem in otherTools || dev.panini.derivation.AmaraSenses.means(stem, dev.panini.derivation.AmaraSense.TOOL)

    internal fun namesMeans(stem: String): Boolean = namesTool(stem) ||
        dev.panini.unadipatha.analysis.UnadiAnalyzer.analyzeStem(stem).matches.any { it.meaning == dev.panini.shiksha.Artha.Karaka.KARANA }

    private fun relationOpen(frame: KriyaFrame, nominal: dev.panini.analysis.SubantaAnalysis, vararg karakas: Karaka): Boolean {
        val relation = frame.relations.singleOrNull { it.participant.pada === nominal.pada } ?: return false
        val candidates = when (val resolution = relation.resolution) {
            is FrameKarakaResolution.Unassigned -> resolution.candidates
            is FrameKarakaResolution.Ambiguous -> resolution.candidates
            else -> return false
        }
        return relation.alternatives.isEmpty() && karakas.any { it in candidates }
    }

    /** वर्षासु मार्गाः पङ्किलाः: in a season is when, not among what. */
    private val seasons = setOf("वर्षा", "वसन्त", "ग्रीष्म", "शरद्", "हेमन्त", "शिशिर")
    val timeWords = setOf("क्षण", "मुहूर्त", "दिन", "दिवस", "अहन्", "रात्रि", "पक्ष", "मास", "ऋतु", "वर्ष", "संवत्सर", "युग")
    // योजन is left out: it also means joining, so योजनेन may be a real karaṇa.
    val distanceWords = setOf("क्रोश", "गव्यूति")
    private val actionNounAffixes = setOf("ल्युट्", "घञ्", "क्तिन्", "तृच्", "ण्वुल्")

    /** बालं शयानं पश्य: a participle agreeing with its noun is predicated of it, not a second role. */
    fun isAgreeingParticiple(nominal: dev.panini.analysis.SubantaAnalysis): Boolean =
        ((nominal.pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.krtPratyaya in setOf("शतृ", "शानच्")

    /**
     * 2.3.65: the clause's one genitive beside its one action noun may be that noun's kartā or karma;
     * meaning decides which. Word order is free, so position plays no part.
     */
    fun krtGovernors(frame: KriyaFrame): Map<Int, KrtGovernorReading> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val absoluteObjects = frame.participialRelations.filter { it.participle > 0 }.flatMap { relation ->
            absoluteObjects(frame, relation).map { it to KrtGovernorReading(relation.participle, setOf(Karaka.KARTR)) }
        }.toMap()
        val participleOwn = participleOwn(frame).mapValues { (_, own) -> KrtGovernorReading(own.first, setOf(if (affix(nominals[own.first]) == "क्त") Karaka.KARMAN else Karaka.KARTR)) }
        return absoluteObjects + participleOwn + genitiveOnActionNoun(frame, nominals)
    }

    private fun affix(nominal: dev.panini.analysis.SubantaAnalysis) = ((nominal.pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.krtPratyaya

    /** कविना लिखितं काव्यम् … पठ्यते: a participle in क्त that stands before the noun it is said of, in a sentence with a verb of its own, is no predicate. */
    private fun attributive(frame: KriyaFrame, index: Int, predicates: Boolean = false): Boolean {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val padas = frame.vakya.padas
        // यूयं देशात् आगताः स्थ: with being it is the predicate, and what stands before it is still its own.
        if (affix(nominals[index]) == "क्त" && nominals[index].supCandidates.let { sups -> sups.isNotEmpty() && sups.all { it.vibhakti == Vibhakti.PRATHAMA } } &&
            frame.kriya?.dhatu.hasArtha(DhatuArthaClass.BEING) && padas.getOrNull(padas.indexOfFirst { it === nominals[index].pada } + 1) is dev.panini.vyakaranam.ast.TingantaPada) return predicates
        val next = padas.getOrNull(padas.indexOfFirst { it === nominals[index].pada } + 1) ?: return false
        val noun = nominals.firstOrNull { it.pada === next } ?: return false
        return affix(nominals[index]) == "क्त" && affix(noun) == null && padas.any { it is dev.panini.vyakaranam.ast.TingantaPada } &&
            dev.panini.analysis.NominalAgreementRule.sharedSup(nominals[index].supCandidates, noun.supCandidates).isNotEmpty()
    }

    /**
     * गुरुणा शिष्यः पृष्टः तूष्णीम् अतिष्ठत्: the noun may also stand before its participle. The instrumental before them goes with what was done to it when the
     * verb of the sentence has no object, and so says nothing that anyone does to another.
     */
    private fun follows(frame: KriyaFrame, index: Int): Boolean {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val padas = frame.vakya.padas
        val before = padas.getOrNull(padas.indexOfFirst { it === nominals[index].pada } - 1) ?: return false
        val noun = nominals.firstOrNull { it.pada === before } ?: return false
        val root = ((nominals[index].pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.takeIf { it.krtPratyaya == "क्त" }?.dhatu ?: return false
        val verb = padas.lastOrNull { it is dev.panini.vyakaranam.ast.TingantaPada } as? dev.panini.vyakaranam.ast.TingantaPada ?: return false
        fun readings(written: String) = dev.panini.dhatupatha.DhatuPatha.writtenAs(written).map { it.karmatva != Karmatva.AKARMAKA }
        if (nominals.any { nominal -> nominal.supCandidates.any { it.vibhakti == Vibhakti.DVITIYA } }) return false
        return affix(noun) == null && false in readings(verb.dhatu.mulaDhatu) && readings(root.mulaDhatu).let { it.isNotEmpty() && false !in it } &&
            dev.panini.analysis.NominalAgreementRule.sharedSup(nominals[index].supCandidates, noun.supCandidates).isNotEmpty()
    }

    /**
     * What a participle has of its own, written right before it: the agent of क्त (गुरुणा पाठितः शिष्यः), or its means where the word names a tool, and
     * the place that a falling or moving thing leaves (वृक्षात् पतन्ति पर्णानि, 1.4.24). Each comes with the participle and what it means to it.
     */
    private fun participleOwn(frame: KriyaFrame): Map<Int, Pair<Int, Set<SemanticRelation>>> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val padas = frame.vakya.padas
        if (padas.none { it is dev.panini.vyakaranam.ast.TingantaPada }) return emptyMap()
        return nominals.indices.mapNotNull { participle ->
            val present = isAgreeingParticiple(nominals[participle])
            val follows = !present && follows(frame, participle)
            if (!present && !follows && !attributive(frame, participle, predicates = true)) return@mapNotNull null
            val before = padas.getOrNull(padas.indexOfFirst { it === nominals[participle].pada } - if (follows) 2 else 1) ?: return@mapNotNull null
            val index = nominals.indexOfFirst { it.pada === before }.takeIf { it >= 0 && nominals[it].supCandidates.isNotEmpty() } ?: return@mapNotNull null
            val stem = ((before as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text ?: return@mapNotNull null
            fun only(case: Vibhakti) = nominals[index].supCandidates.all { it.vibhakti == case }
            val root = ((nominals[participle].pada as SubantaPada).pratipadika as KridantaPratipadika).dhatu
            val dhatu = DhatuCache.resolve(root)
            when {
                follows && !only(Vibhakti.TRTIYA) -> null
                !present && only(Vibhakti.TRTIYA) && stem !in timeWords && stem !in distanceWords -> index to (participle to setOf(
                    if (namesMeans(stem)) SemanticRelation.INSTRUMENT else SemanticRelation.INDEPENDENT_AGENT))
                only(Vibhakti.PANCHAMI) && (dhatu.hasArtha(DhatuArthaClass.MOTION, DhatuArthaClass.FALLING) || dhatu?.sourceSurface == "पत्") ->
                    index to (participle to setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                else -> null
            }
        }.toMap()
    }

    /** रामे वनं गच्छति, पाठं पठन्: the accusative written directly before a participle is its object. */
    private fun absoluteObjects(frame: KriyaFrame, relation: dev.panini.analysis.ParticipialRelation): List<Int> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val accusatives = nominals.indices.filter { it != relation.bearer && it != relation.participle && !isAgreeingParticiple(nominals[it]) &&
            nominals[it].supCandidates.isNotEmpty() && nominals[it].supCandidates.all { sup -> sup.vibhakti == Vibhakti.DVITIYA } }
        return CaseFormConstruction.ownedBy(frame.vakya.padas, accusatives.map { it to nominals[it].pada }, nominals[relation.participle].pada, frame.vakya.padas.lastOrNull { it is dev.panini.vyakaranam.ast.TingantaPada })
    }

    /**
     * The vārttikas that keep the genitive where 2.3.69 bars it: छात्रस्य हसितम्, where क्त of a root without an object is the action itself (नपुंसके भाव उपसंख्यानम्, on 2.3.67),
     * and दास्याः कामुकः (उकप्रतिषेधे कमेर्भाषायामप्रतिषेधः).
     */
    private fun takesGenitive(word: KridantaPratipadika): Boolean = word.krtPratyaya == "क्त" && word.vikaras.isEmpty() && word.upasargas.isEmpty() && DhatuCache.resolve(word.dhatu)?.karmatva == Karmatva.AKARMAKA ||
        word.krtPratyaya == "उकञ्" && word.dhatu.mulaDhatu in setOf("कमुँ", "कम्")

    /** What the genitive of [takesGenitive] is: the one who laughed, the one desired. */
    fun genitiveRoles(frame: KriyaFrame): Map<Int, Set<SemanticRelation>> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        return genitiveOnActionNoun(frame, nominals).filterValues { takesGenitive((nominals[it.governorIndex].pada as SubantaPada).pratipadika as KridantaPratipadika) }
            .mapValues { (_, reading) -> if (affix(nominals[reading.governorIndex]) == "क्त") setOf(SemanticRelation.INDEPENDENT_AGENT, SemanticRelation.PRESENT_PARTICIPLE_AGENT) else setOf(SemanticRelation.DESIRED_OBJECT) }
    }

    private fun genitiveOnActionNoun(frame: KriyaFrame, nominals: List<dev.panini.analysis.SubantaAnalysis>): Map<Int, KrtGovernorReading> {
        val governor = nominals.indices.filter { index ->
            ((nominals[index].pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.let { it.krtPratyaya in actionNounAffixes || takesGenitive(it) } == true
        }.singleOrNull() ?: return emptyMap()
        // गुणवतः वर्धनेन कुरु: an action noun means of करोति names what is done; the genitive owns it (2.3.50), it is no kartā or karma of it.
        if (nominals[governor].supCandidates.all { it.vibhakti == Vibhakti.TRTIYA } && frame.kriya?.dhatu.hasArtha(DhatuArthaClass.DOING)) return emptyMap()
        // गणितस्य योजनं नाम प्रक्रिया: a name before नाम is a word, not an action, so the genitive owns it (2.3.50).
        val padas = frame.vakya.padas
        if ((padas.getOrNull(padas.indexOfFirst { it === nominals[governor].pada } + 1) as? AvyayaPada)?.form == "नाम") return emptyMap()
        val genitive = nominals.indices.filter { index -> nominals[index].supCandidates.isNotEmpty() &&
            nominals[index].supCandidates.all { it.vibhakti == Vibhakti.SASTHI } }.singleOrNull() ?: return emptyMap()
        return if (genitive == governor) emptyMap()
            else if (takesGenitive((nominals[governor].pada as SubantaPada).pratipadika as KridantaPratipadika)) mapOf(genitive to
                (if (affix(nominals[governor]) == "क्त") KrtGovernorReading(governor, emptySet()) else KrtGovernorReading(governor, setOf(Karaka.KARTR))))
            else mapOf(genitive to KrtGovernorReading(governor, emptySet(), setOf(Karaka.KARTR, Karaka.KARMAN)))
    }

    /**
     * Which object the passive expresses (Padamañjarī on 1.4.51). नी, हृ, कृष्, वह् express the primary, दुहादि the secondary,
     * and a motion causative the causee. Cognition, eating and speech causatives may express either, so they stay open.
     */
    private fun passiveObjects(frame: KriyaFrame, dhatu: Dhatu, written: String, causative: Boolean, nominative: Int?, accusative: Int?): Map<Int, Set<SemanticRelation>> {
        // पञ्च मुद्र्यन्ते: with no second object, the nominative of a passive is simply what the passive expresses.
        if (frame.prayoga == Prayoga.KARMANI && nominative != null && accusative == null && !causative) return mapOf(nominative to setOf(SemanticRelation.DESIRED_OBJECT))
        // A causative with one object: 1.4.52 makes an akarmaka root's causee the karman (एकः राशौ स्थाप्यताम्, as
        // एकं राशौ स्थापय); a sakarmaka root's causee stays tṛtīyā, so the passive expresses its object (ओदनः पाच्यते).
        if (frame.prayoga == Prayoga.KARMANI && nominative != null && accusative == null) return mapOf(nominative to setOf(
            if (dhatu.karmatva == Karmatva.AKARMAKA) SemanticRelation.CAUSEE_AGENT else SemanticRelation.DESIRED_OBJECT))
        if (frame.prayoga != Prayoga.KARMANI || nominative == null || accusative == null) return emptyMap()
        fun pair(expressed: SemanticRelation, other: SemanticRelation) = mapOf(nominative to setOf(expressed, SemanticRelation.DVIKARMAKA_ACTION_SENSE),
            accusative to setOf(other, SemanticRelation.DVIKARMAKA_ACTION_SENSE))
        return when {
            causative -> if (dhatu.hasArtha(DhatuArthaClass.MOTION)) pair(SemanticRelation.CAUSEE_AGENT, SemanticRelation.DESIRED_OBJECT) else emptyMap()
            dhatu.id in primaryExpressing -> pair(SemanticRelation.DESIRED_OBJECT, SemanticRelation.SECONDARY_OBJECT)
            dhatu.id in secondaryExpressing -> pair(SemanticRelation.SECONDARY_OBJECT, SemanticRelation.DESIRED_OBJECT)
                .mapValues { it.value + SemanticRelation.SECONDARY_OBJECT_PROMOTING_SENSE }
            else -> emptyMap()
        }
    }

    /**
     * Two accusatives are both karma; only the sub-role is unproved, so they follow the order of the commentary examples
     * and stay marked as defaults: गां दोग्धि पयः, अजां नयति ग्रामम्, माणवकं वेदम् अध्यापयति.
     */
    private fun twoObjects(frame: KriyaFrame, dhatu: Dhatu, written: String, causative: Boolean, open: List<Int>): Map<Int, Set<SemanticRelation>> {
        if (open.size != 2) return emptyMap()
        val (first, second) = open
        return when {
            frame.prayoga == Prayoga.CAUSATIVE && causative && dhatu.hasArtha(DhatuArthaClass.MOTION, DhatuArthaClass.COGNITION, DhatuArthaClass.STUDY, DhatuArthaClass.EATING, DhatuArthaClass.SPEECH) ->
                mapOf(first to setOf(SemanticRelation.CAUSEE_AGENT), second to setOf(SemanticRelation.DESIRED_OBJECT))
            frame.prayoga != Prayoga.KARTARI -> emptyMap()
            dhatu.id in primaryExpressing -> mapOf(first to setOf(SemanticRelation.DESIRED_OBJECT, SemanticRelation.DVIKARMAKA_ACTION_SENSE),
                second to setOf(SemanticRelation.SECONDARY_OBJECT, SemanticRelation.DVIKARMAKA_ACTION_SENSE))
            // राजानं सत्यम् अवदत्: 1.4.51 goes by the sense and not by the root (अर्थनिबन्धनेयं संज्ञा), so वद् takes the one told and what is told, as ब्रू does.
            WordKinds.isSaying(stemOf(frame, second)) && (dhatu.hasArtha(DhatuArthaClass.SPEECH) || written in setOf("वद्", "वदँ")) ->
                mapOf(first to setOf(SemanticRelation.SECONDARY_OBJECT, SemanticRelation.DVIKARMAKA_ACTION_SENSE),
                    second to setOf(SemanticRelation.DESIRED_OBJECT, SemanticRelation.DVIKARMAKA_ACTION_SENSE))
            dhatu.id in secondaryExpressing -> mapOf(first to setOf(SemanticRelation.SECONDARY_OBJECT, SemanticRelation.DVIKARMAKA_ACTION_SENSE),
                second to setOf(SemanticRelation.DESIRED_OBJECT, SemanticRelation.DVIKARMAKA_ACTION_SENSE))
            else -> emptyMap()
        }
    }

    /** Which object the passive expresses is fixed per Dhātupāṭha entry in [dev.panini.analysis.KarakaDhatuDomains]. */
    private val primaryExpressing get() = dev.panini.analysis.KarakaDhatuDomains.dvikarmakaPrimaryExpressing
    private val secondaryExpressing get() = dev.panini.analysis.KarakaDhatuDomains.dvikarmakaSecondaryExpressing

    private fun stemOf(frame: KriyaFrame, index: Int): String? =
        ((frame.nominalRelations?.nominalPadas.orEmpty()[index].pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text

    private val demonstratives = setOf("तद्", "एतद्", "इदम्", "अदस्", "सर्व", "विश्व", "स्व", "अन्य", "इतर", "अपर")

    /**
     * विशालः तरुः, असौ पुरुषः, इमम् घटम्, चत्वारः पुत्राः: a nominative, accusative or instrumental word that describes the one noun beside it in the same case and
     * number (सामानाधिकरण्य) has no role of its own. A pronoun or a numeral must stand before its noun; an adjective may stand anywhere.
     */
    fun describers(sentence: AkhyataVakya, nominals: List<dev.panini.analysis.SubantaAnalysis>): Set<Int> {
        // The written stem, whatever it is made of: a compound (शाल्मली-तरु) is a noun like any other.
        fun stem(index: Int) = (nominals[index].pada as? SubantaPada)?.takeUnless { isAgreeingParticiple(nominals[index]) }?.pratipadika?.sourceText?.trim()
        fun numeral(index: Int) = (nominals[index].pada as? SubantaPada)?.pratipadika?.let { dev.panini.execution.binding.NumeralAstNormalizer.resolve(it) } != null
        // एकाकिनी, विशाला: an adjective stays one with its feminine affix.
        fun adjective(index: Int) = stem(index)?.let { written ->
            ((nominals[index].pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text ?: written }?.let(dev.panini.execution.Vacyalinga::contains) == true
        fun position(index: Int) = sentence.padas.indexOfFirst { it === nominals[index].pada }
        val same = nominals.indices.filter { nominals[it].supCandidates.isNotEmpty() }.groupBy { index -> nominals[index].supCandidates.map { it.vibhakti to it.vacana }.toSet() }
            .filterKeys { key -> key.map { it.first }.distinct().singleOrNull() in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA, Vibhakti.TRTIYA) }
        return same.values.flatMap { group ->
            val nouns = group.filter { stem(it) != null && !adjective(it) && !numeral(it) && stem(it) !in demonstratives && stem(it) !in setOf("किम्", "यद्", "अस्मद्", "युष्मद्") &&
                // विशालः घनात् अधिकः अस्ति: the word of comparison is said of the subject and is no noun for it to describe.
                stem(it) !in setOf("अधिक", "न्यून", "सम", "समान", "तुल्य") }
            fun before(index: Int): Boolean { val next = group.firstOrNull { position(it) == position(index) + 1 } ?: return false
                return next in nouns || adjective(next) && before(next) }
            group.filter { index -> index !in nouns && (if (adjective(index)) nouns.size == 1 || before(index) else (stem(index) in demonstratives || numeral(index)) && before(index) ||
                // सरांसि सर्वाणि अशुष्यन्: all of them, said right after the noun.
                stem(index) in setOf("सर्व", "विश्व") && nouns.singleOrNull()?.let { position(it) == position(index) - 1 } == true) }
        }.toSet()
    }

    /** Readings grammar reports but an instruction may not take as operands unless it declares them. */
    fun nonBinding(frame: KriyaFrame, relations: Map<Int, Set<SemanticRelation>>): Set<Int> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        return relations.filter { (index, meanings) ->
            SemanticRelation.INSTRUMENT in meanings || SemanticRelation.CAUSE_HETU in meanings || SemanticRelation.CAUSEE_AGENT in meanings ||
                SemanticRelation.DVIKARMAKA_ACTION_SENSE in meanings ||
                (frame.prayoga == Prayoga.CAUSATIVE && SemanticRelation.DESIRED_OBJECT in meanings && nominals.indices.any { other ->
                    relations[other]?.contains(SemanticRelation.INDEPENDENT_AGENT) == true && nominals[other].supCandidates.all { it.vibhakti == Vibhakti.TRTIYA } }) ||
                (frame.prayoga == Prayoga.CAUSATIVE && SemanticRelation.INDEPENDENT_AGENT in meanings && nominals[index].supCandidates.all { it.vibhakti == Vibhakti.TRTIYA })
        }.keys
    }

    /** Readings the case and voice do not prove; intention could select another. */
    fun defaults(frame: KriyaFrame, relations: Map<Int, Set<SemanticRelation>>): Set<Int> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        fun only(index: Int, case: Vibhakti) = nominals[index].supCandidates.all { it.vibhakti == case }
        return relations.filter { (index, meanings) ->
            SemanticRelation.LOCATION in meanings || SemanticRelation.SOURCE in meanings || SemanticRelation.GROUP_SELECTION in meanings ||
                SemanticRelation.INSTRUMENT in meanings || SemanticRelation.BARE_NOMINAL_MEANING in meanings || SemanticRelation.CAUSEE_AGENT in meanings ||
                SemanticRelation.SECONDARY_OBJECT in meanings || SemanticRelation.FORMAL_INSTRUCTION_SOURCE in meanings || SemanticRelation.CAUSE_HETU in meanings || SemanticRelation.ACCUSATIVE_CONCORD in meanings ||
                SemanticRelation.BIRTH_MATERIAL_CAUSE in meanings || SemanticRelation.FIRST_MANIFESTATION_SOURCE in meanings || SemanticRelation.UNBEARABLE_OBJECT in meanings ||
                SemanticRelation.PREVENTED_DESIRED_OBJECT in meanings || SemanticRelation.CREDITOR in meanings || SemanticRelation.FEAR_CAUSE in meanings ||
                SemanticRelation.PLEASED_EXPERIENCER in meanings || SemanticRelation.ANGER_TARGET in meanings ||
                SemanticRelation.CONTINUOUS_TIME_DISTANCE_EXTENT in meanings || SemanticRelation.MOTION_GOAL in meanings ||
                (SemanticRelation.DESIRED_OBJECT in meanings && only(index, Vibhakti.DVITIYA)) ||
                (only(index, Vibhakti.TRTIYA) && meanings.any { it == SemanticRelation.INDEPENDENT_AGENT || it == SemanticRelation.PROMPTER_CAUSE })
        }.keys
    }

    /** मुनिना वने उष्यते: a यक् with neither a nominative nor an accusative is said of the action (3.4.69), so of the homonyms the akarmaka one is meant. */
    private fun bhaveRoot(head: dev.panini.vyakaranam.ast.TingantaPada, nominals: List<dev.panini.analysis.SubantaAnalysis>): Dhatu? =
        if (!head.isKarmani || head.dhatu.sanadiAffixes.isNotEmpty() || nominals.any { nominal -> nominal.supCandidates.any { it.vibhakti == Vibhakti.PRATHAMA || it.vibhakti == Vibhakti.DVITIYA } }) null
        else dev.panini.dhatupatha.DhatuPatha.writtenAs(head.dhatu.mulaDhatu).filter { it.gana != dev.panini.core.DhatuGana.CURADI && it.karmatva == Karmatva.AKARMAKA }.minByOrNull { it.id }

    /**
     * The one homonym a णिच् can be said of here. शिशुं सान्त्वयति: entries that all take an object read alike. माता पुत्रम् अन्नं भोजयति: two
     * accusatives beside a causative are the causee and the object of 1.4.52, so the homonym of a sense named there is meant.
     */
    fun causativeRoot(sentence: AkhyataVakya): Dhatu? {
        val head = sentence.tinganta
        if (head.dhatu.sanadiAffixes != listOf(SanadiAffix.NIC) || head.isKarmani) return null
        val found = dev.panini.dhatupatha.DhatuPatha.writtenAs(head.dhatu.mulaDhatu).distinctBy { it.id }
        if (found.isEmpty() || found.any { it.operations.isNotEmpty() }) return null
        val accusatives = sentence.padas.count { pada -> pada is SubantaPada && pada.sup.affixCandidates.let { sups -> sups.isNotEmpty() && sups.all { it.vibhakti == Vibhakti.DVITIYA } } }
        return found.takeIf { accusatives == 2 }?.singleOrNull { it.hasArtha(DhatuArthaClass.MOTION, DhatuArthaClass.COGNITION, DhatuArthaClass.STUDY, DhatuArthaClass.EATING, DhatuArthaClass.SPEECH) }
            ?: found.takeIf { it.none { root -> root.karmatva == Karmatva.AKARMAKA } }?.minBy { it.id }
    }

    /**
     * कुलालः दण्डेन चक्रं भ्रमयति: भ्रम् is in one gaṇa with an object and in another without, and the answer is the same for both. The nominative prompts (1.4.55),
     * the one accusative is a karman whether it names the thing moved or the one made to move (1.4.49, 1.4.52), and a tool is the means.
     */
    private fun homonymousCausative(sentence: AkhyataVakya, frame: KriyaFrame): Map<Int, Set<SemanticRelation>> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val open = nominals.indices - describers(sentence, nominals)
        fun only(case: Vibhakti) = open.filter { index -> nominals[index].supCandidates.isNotEmpty() && nominals[index].supCandidates.all { it.vibhakti == case } }
        fun stem(index: Int) = ((nominals[index].pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text
        val known = dev.panini.dhatupatha.DhatuPatha.writtenAs(sentence.tinganta.dhatu.mulaDhatu).let { found -> found.isNotEmpty() && found.none { it.operations.isNotEmpty() } }
        return listOfNotNull(only(Vibhakti.PRATHAMA).singleOrNull()?.takeIf { relationOpen(frame, nominals[it], Karaka.KARTR) }?.let { it to setOf(SemanticRelation.PROMPTER_CAUSE) },
            only(Vibhakti.DVITIYA).singleOrNull()?.takeIf { known }?.let { it to setOf(SemanticRelation.DESIRED_OBJECT) }).toMap() +
            only(Vibhakti.TRTIYA).filter { namesTool(stem(it)) }.associateWith { setOf(SemanticRelation.INSTRUMENT) } +
            // सुवर्णं वह्नौ तापयित्वा: a locative names the locus (1.4.45) whichever of the homonyms is meant.
            only(Vibhakti.SAPTAMI).filter { known && relationOpen(frame, nominals[it], Karaka.ADHIKARANA) }.associateWith { setOf(SemanticRelation.LOCATION) }
    }

    fun infer(sentence: AkhyataVakya, written: Dhatu?, frame: KriyaFrame, priorAction: Boolean = false, declared: Boolean = false): Map<Int, Set<SemanticRelation>> {
        val head = sentence.tinganta
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val dhatu = written ?: bhaveRoot(head, nominals)
        // A nominative in active voice is the kartā whichever homonym was meant; only object questions need the root.
        if (dhatu == null && frame.prayoga == Prayoga.CAUSATIVE) return homonymousCausative(sentence, frame)
        if (dhatu == null && frame.prayoga == Prayoga.KARTARI) return (nominals.indices - describers(sentence, nominals)).filter { index ->
            nominals[index].supCandidates.isNotEmpty() && nominals[index].supCandidates.all { it.vibhakti == Vibhakti.PRATHAMA }
        }.singleOrNull()?.takeIf { (frame.relations.singleOrNull { r -> r.participant.pada === nominals[it].pada }?.resolution as? FrameKarakaResolution.Unassigned)?.candidates == setOf(Karaka.KARTR) }
            ?.let { mapOf(it to setOf(SemanticRelation.INDEPENDENT_AGENT)) }.orEmpty()
        // अन्तर् is an upasarga for the rules on अङ्, कि and ण and a गति elsewhere (1.4.65 with its vārttika): अन्तर्धत्ते.
        if (dhatu == null || head.upasargas.zip(head.upasargaIdentities).any { (written, known) -> known == null && written != "अन्तर्" } || head.dhatu.sanadiAffixes.any { it == null }) return emptyMap()
        fun inCase(case: Vibhakti) = nominals.indices.filter { index ->
            nominals[index].supCandidates.isNotEmpty() && nominals[index].supCandidates.all { it.vibhakti == case }
        }
        val coordinated = sentence.padas.any { (it is AvyayaPada && it.form in setOf("च", "वा")) || it is dev.panini.vyakaranam.ast.SamuccitaSubanta }
        // प्रथमा सङ्ख्या: an ordinal before its noun qualifies it, so the two share one role.
        val ordinals = inCase(Vibhakti.PRATHAMA).filter { index -> index + 1 in inCase(Vibhakti.PRATHAMA) &&
            // प्रथमा सङ्ख्या qualifies a noun for a kind of value; द्वितीयः शून्यं न भवेत् says something of the second.
            // प्रथमः पाण्डवः युधिष्ठिरः आसीत्: with a subject and a predicate after it, the ordinal can only describe the subject.
            (nominals[index + 1].pada.sourceText.replace(" ", "").substringBeforeLast("+") in setOf("सङ्ख्या", "शब्द", "सूची") ||
                index == inCase(Vibhakti.PRATHAMA).first() && inCase(Vibhakti.PRATHAMA).size == 3 && dhatu.hasArtha(DhatuArthaClass.BEING)) &&
            dev.panini.analysis.isOrdinalWord(nominals[index].pada.sourceText) }
        // X नाम अपवादः प्रक्रिया: once the thing is named, the kind of procedure qualifies it. Bare गणनं प्रक्रिया अस्ति stays subject and predicate.
        val procedureQualifiers = inCase(Vibhakti.PRATHAMA).filter { index -> declared && index + 1 in inCase(Vibhakti.PRATHAMA) &&
            nominals[index + 1].pada.sourceText.replace(" ", "") == "प्रक्रिया+सुँ" }
        // मारीचः नाम राक्षसः: the word before नाम is the name, not the subject.
        val namedAt = sentence.padas.indexOfFirst { it is AvyayaPada && it.form == "नाम" }
        val name = sentence.padas.getOrNull(namedAt - 1)?.let { before -> nominals.indexOfFirst { it.pada === before }.takeIf { it >= 0 && it in inCase(Vibhakti.PRATHAMA) } }
        val nominalQualifiers = ordinals + procedureQualifiers.filterNot { it == name }
        val owned = participleOwn(frame)
        // An attributive participle describes its noun, as an adjective does.
        val describers = describers(sentence, nominals) + inCase(Vibhakti.PRATHAMA).filter { attributive(frame, it) }
        val nominatives = inCase(Vibhakti.PRATHAMA).filterNot { it in describers || isAgreeingParticiple(nominals[it]) || it == name || it in nominalQualifiers }
            .takeIf { it.size == 1 || coordinated }.orEmpty()
        // 2.3.41: क्षत्रियेषु शूरः, a plural beside a subject and its predicate names the group selected from.
        val groups = if (dhatu.hasArtha(DhatuArthaClass.BEING) && inCase(Vibhakti.PRATHAMA).size == 2) nominals.indices.filter { index -> stemOf(frame, index) !in seasons &&
            nominals[index].supCandidates.isNotEmpty() &&
                nominals[index].supCandidates.all { it.vibhakti == Vibhakti.SAPTAMI && it.vacana == Vacana.BAHUVACANA }
        } else emptyList()
        fun stem(index: Int) = ((nominals[index].pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text
        val motion = dhatu.hasArtha(DhatuArthaClass.MOTION)
        val absolutes = frame.participialRelations.filter { it.absolute }
        val absoluteObjects = frame.participialRelations.flatMap { absoluteObjects(frame, it) }
        val upapada = CaseFormConstruction.upapadaDependents(sentence, frame).keys
        // इमम् घटम्: only a word with no value for the machine to work on; its operands keep every accusative they are given.
        val objectDescribers = if (dhatu.operations.isEmpty()) describers.intersect(inCase(Vibhakti.DVITIYA).toSet()) else emptySet()
        val accusatives = (inCase(Vibhakti.DVITIYA) - objectDescribers - absoluteObjects.toSet() - upapada - CaseFormConstruction.infinitiveObjects(sentence, frame).keys).filterNot { isAgreeingParticiple(nominals[it]) }
        // 2.3.5: time always, and distance unless the root is motion, where क्रोशं गच्छति may name the goal.
        val extents = accusatives.filter { stem(it) in timeWords || (stem(it) in distanceWords && !motion) }
        // मासात् परं गृहं गमिष्यामि: पर after an ablative says when or where (2.3.29), and is no second object.
        val beyond = accusatives.filter { CaseFormConstruction.isBeyond(frame, it) }
        val notObjects = extents + beyond + accusatives.filter { stem(it) in distanceWords || AdverbialAnalyzer.licensesCaseForm(stem(it)) }
        // हंसौ मित्रे अवदत्: with a root of one object, the second of two accusatives side by side in one number is said of the first.
        fun apposed(open: List<Int>) = frame.prayoga == Prayoga.KARTARI && dhatu.karmatva == Karmatva.SAKARMAKA && dhatu.operations.isEmpty() && !motion && !priorAction && !coordinated &&
            !WordKinds.isSaying(stem(open[1])) && open.all { nominals[it].supCandidates.isNotEmpty() } && nominals[open[0]].supCandidates.map { it.vacana }.toSet() == nominals[open[1]].supCandidates.map { it.vacana }.toSet() &&
            sentence.padas.indexOfFirst { it === nominals[open[1]].pada } == sentence.padas.indexOfFirst { it === nominals[open[0]].pada } + 1
        // अहं त्वां मूढं मन्ये: with मन्, the first accusative is the object and the second is said of it.
        // विभीषणः रामम् शरणम् जगाम: शरण, a refuge, is said of the one gone to.
        val refuge = if (motion) accusatives.filter { stem(it) == "शरण" && accusatives.size == 2 } else emptyList()
        val accusative = (accusatives - notObjects.toSet() - refuge.toSet()).let { open -> if (open.size == 2 && (head.dhatu.mulaDhatu in setOf("मन्", "मनँ") || dhatu.sourceSurface == "मन्" || apposed(open))) open.first() else open.singleOrNull() }
        val causative = SanadiAffix.NIC in head.dhatu.sanadiAffixes
        // उद्घटते तालम्: an upasarga can give an akarmaka root an object, so a written accusative is believed.
        val sakarmaka = dhatu.karmatva != Karmatva.AKARMAKA || head.upasargas.isNotEmpty()
        // 3.4.69 गम्यते ग्रामो देवदत्तेन: a passive leaves its kartā unexpressed, so one plain instrumental is by default that kartā.
        // Kartā and karaṇa turn on intention (1.4.42, 1.4.54), so this is a default, not a proof.
        // कारकेण, कर्त्रा: ण्वुल् and तृच् name a doer (3.1.133), so a passive instrumental of one is its kartā.
        fun isFeminineLyut(index: Int) = ((nominals[index].pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.let { krt ->
            krt.krtPratyaya == "ल्युट्" && krt.vikaras.any { it is dev.panini.vyakaranam.ast.StriVikara }
        } == true
        fun isDoerNoun(index: Int) = ((nominals[index].pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.krtPratyaya in setOf("ण्वुल्", "तृच्")
        val instrumentals = inCase(Vibhakti.TRTIYA) - upapada - describers - owned.keys
        // With a क्त्वा or ल्यप् action in the clause, the instrumental may belong to either action, so it stays open.
        // रामेण सीतया च खाद्यते: agents joined by one च share the role one agent has.
        fun joined(found: List<Int>): List<Int>? = found.takeIf {
            val positions = found.map { index -> sentence.padas.indexOfFirst { it === nominals[index].pada } }
            found.size > 1 && positions.none { it < 0 } && positions.zipWithNext().all { (a, b) -> b == a + 1 } &&
                (sentence.padas.getOrNull(positions.last() + 1) as? AvyayaPada)?.form == "च"
        }
        // रामेण यन्त्रेण करणेन: the speaker says which instrumental is the means and which the agent (1.4.42, 1.4.54).
        // The dual भ्याम् is also dative and ablative, and there the statement shows the case as well.
        fun stated(karaka: Karaka) = nominals.indices.filter { index -> index > 0 && sentence.padas.indexOfFirst { it === nominals[index].pada }.let { at ->
            at > 0 && sentence.padas[at - 1] === nominals[index - 1].pada && StatedRole.of(sentence.padas[at - 1], sentence.padas[at]) == karaka } }
            .flatMap { listOf(it - 1, it) }.toSet()
        // हर्षं शोकं च जहाति: so do objects joined by one च.
        // पत्रं पुष्पं फलं तोयं प्रयच्छति: and so, in verse, do three or more nouns said one after another without it. Two may be an object and what is said of it.
        fun listed(found: List<Int>): List<Int> = found.takeIf { found.size > 2 && found.none { WordKinds.isQuality(stem(it)) || dev.panini.execution.Vacyalinga.contains(stem(it).orEmpty()) } &&
            found.map { index -> sentence.padas.indexOfFirst { it === nominals[index].pada } }.let { at -> at.none { it < 0 } && at.zipWithNext().all { (a, b) -> b == a + 1 } } }.orEmpty()
        val joinedObjects = if (dhatu.operations.isEmpty() && accusative == null) joined((accusatives - notObjects.toSet()).sorted()) ?: listed((accusatives - notObjects.toSet()).sorted()) else emptyList()
        val statedMeans = stated(Karaka.KARANA)
        val statedAgents = stated(Karaka.KARTR)
        val unstated = instrumentals.filter { it !in statedMeans && it !in statedAgents }
        fun ordinary(index: Int) = stem(index) !in timeWords && stem(index) !in distanceWords && CaseFormConstruction.infer(frame)[index] == null
        fun together(found: List<Int>) = (if (found.size == 1) found else joined(found)).orEmpty()
        // मया, कारकेण are agents beside another instrumental; दात्रेण (3.2.182 करणे) and लेखन्या (3.3.117) are means beside another.
        val doers = unstated.filter { isDoerNoun(it) || stem(it) in setOf("अस्मद्", "युष्मद्") }
        val taught = if (unstated.size > 1) unstated.filter { namesTool(stem(it)) || isFeminineLyut(it) } else emptyList()
        val passiveAgents = (when {
            priorAction -> emptyList()
            statedAgents.isNotEmpty() -> statedAgents.toList()
            doers.isNotEmpty() -> together(doers)
            else -> together(unstated - taught.toSet())
        }).takeIf { found -> found.all { index -> index in statedAgents || isDoerNoun(index) ||
            stem(index).let { it != null && !namesMeans(it) } && ordinary(index) } }.orEmpty()
        // Once the agent is known, another instrumental is by default the means, as it is in the active.
        val passiveMeans = if (passiveAgents.isEmpty()) emptyList() else (unstated - passiveAgents.toSet()).filter { stem(it) != null && ordinary(it) }
        val plainNominatives = inCase(Vibhakti.PRATHAMA).filterNot { it in describers || isAgreeingParticiple(nominals[it]) || it == name || it in nominalQualifiers }
        val namedSubject = plainNominatives.singleOrNull().takeIf { name != null }
        val sameNumber = plainNominatives.size == 2 && nominals[plainNominatives[0]].supCandidates.any { one ->
            nominals[plainNominatives[1]].supCandidates.any { it.vacana == one.vacana } }
        // 2.3.46 vārttika: देवदत्तः अध्यापकः अस्ति states of the first; दाशरथिः रामः names the second.
        val (subject, predicate) = when {
            namedSubject != null -> namedSubject to null
            coordinated || !sameNumber || groups.isNotEmpty() -> null to null
            // रामः अध्यापकः भूत्वा: the second nominative is said of the first through the prior action.
            priorAction || dhatu.hasArtha(DhatuArthaClass.BEING) -> plainNominatives[0] to plainNominatives[1]
            plainNominatives[1] == plainNominatives[0] + 1 -> plainNominatives[1] to plainNominatives[0]
            else -> null to null
        }
        val participles = inCase(Vibhakti.PRATHAMA).filter { isAgreeingParticiple(nominals[it]) }
        // 1.4.52 शाययति: an akarmaka base makes its sole accusative the causee. पाचयति: a causee stays instrumental.
        // One च-coordinated group of instrumentals (मूल्येन भारेण च) is one participant, read as a single one is.
        // Written as adjacent instrumentals closed by one च, and no other instrumental in the clause.
        val causeeIsObject = dhatu.karmatva == Karmatva.AKARMAKA || motion && head.dhatu.mulaDhatu !in setOf("णीञ्", "नी", "वहँ", "वह्")
        val limbs = inCase(Vibhakti.TRTIYA).filter { WordKinds.isLimb(stem(it)) || dev.panini.derivation.AmaraSenses.means(stem(it), dev.panini.derivation.AmaraSense.TOOL) }
        // वस्त्रेण आच्छादयति: the णिच् of a चुरादि root is its own (3.1.25) and has no one made to act, so what one covers with is the means.
        val ownNic = frame.prayoga == Prayoga.CAUSATIVE && dhatu.gana == dev.panini.core.DhatuGana.CURADI && dhatu.operations.isEmpty()
        val causativeInstrumentals = (inCase(Vibhakti.TRTIYA) - statedMeans - limbs.toSet()).takeIf { frame.prayoga == Prayoga.CAUSATIVE && !ownNic &&
            // पदगणनम् एकेन वर्धय: an akarmaka base has its causee in the accusative by 1.4.52, so an instrumental beside it is no causee.
            // So has a root of motion: वस्तु मूल्येन भारेण च प्रतिक्रमय. नी and वह् are left out of that rule (vārttika नीवह्योर्न).
            !(causeeIsObject && accusative != null) }?.let { found ->
            found.singleOrNull()?.let(::listOf) ?: joined(found)
        }.orEmpty()
        val causativeInstrumental = causativeInstrumentals.firstOrNull()
        val roles = buildMap<Int, Pair<SemanticRelation, Karaka>> {
            if (frame.prayoga == Prayoga.KARTARI) subject?.let { put(it, SemanticRelation.INDEPENDENT_AGENT to Karaka.KARTR) }
            if (frame.prayoga == Prayoga.CAUSATIVE) {
                subject?.let { put(it, SemanticRelation.PROMPTER_CAUSE to Karaka.KARTR) }
                if (dhatu.karmatva == Karmatva.AKARMAKA) accusative?.let { put(it, SemanticRelation.CAUSEE_AGENT to Karaka.KARMAN) }
                // क्षालयति वस्त्रम्: what is caused has an object, and the one accusative is a karman whether it names that or the causee (1.4.52).
                else if (dhatu.operations.isEmpty()) accusative?.let { put(it, SemanticRelation.DESIRED_OBJECT to Karaka.KARMAN) }
                limbs.forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
                if (ownNic) instrumentals.filter { stem(it) != null && ordinary(it) }.forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
                causativeInstrumentals.forEach { put(it, SemanticRelation.INDEPENDENT_AGENT to Karaka.KARTR) }
                causativeInstrumental?.let {
                    if (sakarmaka) accusative?.let { obj -> put(obj, SemanticRelation.DESIRED_OBJECT to Karaka.KARMAN) } }
                // 1.4.42 with 2.3.18: the kartā is expressed by the verb, so that instrumental is the means.
                if (causeeIsObject && accusative != null) inCase(Vibhakti.TRTIYA)
                    .forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
            }
            // 1.4.42 दात्रेण लुनाति: active voice expresses the kartā, so a plain instrumental is the means.
            // गणनेन कुरु: an action or result noun with करोति is the means of doing.
            if (dhatu.hasArtha(DhatuArthaClass.DOING) && frame.prayoga == Prayoga.KARTARI) instrumentals.filter { stem(it) == null }
                .forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
            if (frame.prayoga == Prayoga.KARTARI) instrumentals.filter { stem(it) != null && stem(it) !in timeWords &&
                stem(it) !in distanceWords && CaseFormConstruction.infer(frame)[it] == null &&
                // विद्यया विना मनुष्यः पशुना समः अस्ति: 2.3.72 gives the instrumental of what one is equal to, and being has no means.
                !(dhatu.hasArtha(DhatuArthaClass.BEING) && nominals.indices.any { head -> stem(head) in setOf("सम", "समान", "तुल्य", "सदृश") }) }
                .forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
            // 1.4.32 पुस्तकं क्रीत्वा पुत्राय ददाति: the one given to, where the thing given is the object of the action before.
            if (priorAction && frame.prayoga == Prayoga.KARTARI && "दाने" in dhatu.artha) (inCase(Vibhakti.CHATURTHI) - owned.keys).singleOrNull()
                ?.let { put(it, SemanticRelation.RECIPIENT to Karaka.SAMPRADANA) }
            // 1.4.24 ग्रामादागच्छति, रथात् पतितः: the fixed point left behind in a movement.
            if (dhatu.hasArtha(DhatuArthaClass.MOTION, DhatuArthaClass.FALLING))
                (inCase(Vibhakti.PANCHAMI) - owned.keys - beyond.map { it - 1 }.toSet()).filterNot { accusative != null && WordKinds.isQuality(stem(it)) }.forEach { put(it, SemanticRelation.SEPARATION_REFERENCE to Karaka.APADANA) }
            // 1.4.45, 2.3.36: वृक्षे वसति. A locative names the locus unless a more specific rule below claims it.
            // दूरे ग्रामस्य takes saptamī by 2.3.36 as a word of distance, with no kāraka.
            inCase(Vibhakti.SAPTAMI).filterNot { stem(it) in setOf("दूर", "अन्तिक", "अभ्याश", "निकट", "समीप") }.filterNot { ((nominals[it].pada as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.krtPratyaya in setOf("शतृ", "शानच्", "क्त") }
                .forEach { put(it, SemanticRelation.LOCATION to Karaka.ADHIKARANA) }
            // 3.3.117 करणाधिकरणयोश्च: a ल्युट् noun with a feminine affix (लिख् + ल्युट् + ङीप्, लेखनी) cannot be the bhāva
            // ल्युट् of 3.3.115, which 3.3.114 नपुंसके भावे keeps neuter, so it names karaṇa or adhikaraṇa; its instrumental
            // is the karaṇa in either voice (2.3.18). Neuter पठनेन stays open, since it may be the action itself (2.3.23).
            instrumentals.filter(::isFeminineLyut).forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
            statedMeans.forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
            if (frame.prayoga == Prayoga.KARMANI || frame.prayoga == Prayoga.BHAVE) passiveMeans.forEach { put(it, SemanticRelation.INSTRUMENT to Karaka.KARANA) }
            if (frame.prayoga == Prayoga.KARMANI || frame.prayoga == Prayoga.BHAVE) passiveAgents.forEach { put(it, (if (causative) SemanticRelation.PROMPTER_CAUSE else SemanticRelation.INDEPENDENT_AGENT) to Karaka.KARTR) }
            extents.forEach { put(it, SemanticRelation.CONTINUOUS_TIME_DISTANCE_EXTENT to Karaka.KARMAN) }
            when (frame.prayoga) {
                Prayoga.KARTARI -> {
                    nominatives.forEach { put(it, SemanticRelation.INDEPENDENT_AGENT to Karaka.KARTR) }
                    if (sakarmaka && accusative != null) put(accusative, SemanticRelation.DESIRED_OBJECT to Karaka.KARMAN)
                    if (sakarmaka) joinedObjects.forEach { put(it, SemanticRelation.DESIRED_OBJECT to Karaka.KARMAN) }
                }
                Prayoga.CAUSATIVE -> nominatives.forEach { put(it, SemanticRelation.PROMPTER_CAUSE to Karaka.KARTR) }
                Prayoga.KARMANI -> if (!causative && sakarmaka)
                    nominatives.forEach { put(it, SemanticRelation.DESIRED_OBJECT to Karaka.KARMAN) }
                    // द्वे त्रीणि च योज्यन्ताम्: coordinated patients share the role one patient has in [passiveObjects].
                    else if (causative && accusative == null && nominatives.size > 1) nominatives.forEach { put(it,
                        (if (dhatu.karmatva == Karmatva.AKARMAKA) SemanticRelation.CAUSEE_AGENT else SemanticRelation.DESIRED_OBJECT) to Karaka.KARMAN) }
                else -> Unit
            }
        }
        // 2.3.12 ग्रामाय गच्छति: the goal of bodily motion, unless it is a road being travelled.
        // A causative is no motion of its own agent: देव्यै मालाम् अर्पयति.
        val goals = if (dhatu.hasArtha(DhatuArthaClass.MOTION) && !causative) inCase(Vibhakti.CHATURTHI).filter { index ->
            // पण्यान् विक्रयाय नगरं नयति, सैनिकान् युद्धाय प्रहिणोति: 2.3.12 gives the karman its choice of cases, so where the karman already stands in
            // the accusative, the dative is the purpose (2.3.13, vārttika).
            accusatives.isEmpty() && stem(index) !in setOf("पथिन्", "मार्ग", "अध्वन्") && relationOpen(frame, nominals[index], Karaka.KARMAN, Karaka.SAMPRADANA) } else emptyList()
        // Vārttika on 2.3.28: आसनात् प्रेक्षते has lost उपविश्य, so its ablative is no separation.
        // Vārttika on 2.3.18: वेगेन धावति, प्रकृत्या दर्शनीयः names the manner, not a means.
        val mannerInstrumentals = inCase(Vibhakti.TRTIYA).filter { (stem(it) in CaseFormConstruction.prakrtyadi || stem(it) in setOf("वेग", "सुख", "दुःख")) || frame.prayoga == Prayoga.KARTARI && WordKinds.isReason(stem(it), accusative != null) }
        val lostAbsolutive = if (head.dhatu.mulaDhatu in setOf("ईक्ष्", "ईक्षँ")) inCase(Vibhakti.PANCHAMI) else emptyList()
        // भ्याम्, भ्यस् and ओस् cover several cases. The root and the voice narrow them, always as a marked default.
        // पत् is glossed only गतौ, yet रथात् पतितः always leaves a point.
        val fromAway = dhatu.hasArtha(DhatuArthaClass.FALLING) || dhatu.sourceSurface == "पत्" ||
            (dhatu.hasArtha(DhatuArthaClass.MOTION) && head.upasargas.any { it in setOf("आङ्", "अप", "निर्", "निस्", "उद्") })
        val giving = "दाने" in dhatu.artha
        val syncretic = nominals.indices.filter { index -> nominals[index].supCandidates.map { it.vibhakti }.toSet().size > 1 && index !in upapada && !dhatu.hasArtha(DhatuArthaClass.BEING) }.mapNotNull { index ->
            val cases = nominals[index].supCandidates.map { it.vibhakti }.toSet()
            val adjoining = listOf(index - 1, index + 1).any { it in nominals.indices }
            when {
                Vibhakti.PANCHAMI in cases && fromAway -> index to setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE)
                Vibhakti.CHATURTHI in cases && giving && (accusative != null || priorAction) -> index to setOf(SemanticRelation.RECIPIENT)
                Vibhakti.TRTIYA in cases && frame.prayoga == Prayoga.KARTARI && !giving && !dhatu.hasArtha(DhatuArthaClass.MOTION) -> index to setOf(SemanticRelation.INSTRUMENT)
                Vibhakti.TRTIYA in cases && frame.prayoga == Prayoga.KARMANI && !priorAction && instrumentals.isEmpty() && stem(index)?.let { namesMeans(it) } == false ->
                    index to setOf(if (causative) SemanticRelation.PROMPTER_CAUSE else SemanticRelation.INDEPENDENT_AGENT)
                Vibhakti.SAPTAMI in cases && !adjoining -> index to setOf(SemanticRelation.LOCATION)
                else -> null
            }
        }.toMap()
        return roles.mapNotNull { (index, role) ->
            val (meaning, karaka) = role
            val relation = frame.relations.singleOrNull { it.participant.pada === nominals[index].pada }
            val open = relation != null && relation.alternatives.isEmpty() && when (val resolution = relation.resolution) {
                is FrameKarakaResolution.Unassigned -> resolution.candidates == setOf(karaka)
                is FrameKarakaResolution.Ambiguous -> karaka in resolution.candidates
                else -> false
            }
            if (open && nominals[index].lexicalEntry?.semanticRelations.orEmpty().all { it == meaning })
                index to setOf(meaning) else null
        }.toMap() + groups.associateWith { setOf(SemanticRelation.GROUP_SELECTION, SemanticRelation.NIRDHARANA_REFERENCE) } +
            absolutes.flatMap { listOfNotNull(it.participle, it.bearer) }.associateWith { setOf(SemanticRelation.ACTION_MARKING) } +
            // उद्घटते तालम्, अतिशेते: an upasarga gives an akarmaka root its object, and no candidate was offered for it.
            (accusative?.takeIf { dhatu.karmatva == Karmatva.AKARMAKA && head.upasargas.isNotEmpty() && frame.prayoga == Prayoga.KARTARI }
                ?.let { mapOf(it to setOf(SemanticRelation.DESIRED_OBJECT)) }.orEmpty()) +
            extents.associateWith { setOf(SemanticRelation.CONTINUOUS_TIME_DISTANCE_EXTENT) } +
            twoObjects(frame, dhatu, head.dhatu.mulaDhatu, causative, (accusatives - notObjects.toSet())) +
            // बालं शयानं पश्य, त्वां मूढं मन्ये, मन्दं गच्छति: said of the object or the action, not a second object.
            (inCase(Vibhakti.DVITIYA).filter { isAgreeingParticiple(nominals[it]) && it !in absoluteObjects } +
                accusatives.filter { AdverbialAnalyzer.licensesCaseForm(stem(it)) } + beyond + objectDescribers + refuge +
                listOfNotNull((accusatives - notObjects.toSet()).takeIf { it.size == 2 && (head.dhatu.mulaDhatu in setOf("मन्", "मनँ") || dhatu.sourceSurface == "मन्" || apposed(it)) }?.get(1)))
                .associateWith { setOf(SemanticRelation.ACCUSATIVE_CONCORD) } +
            syncretic +
            owned.mapValues { it.value.second } +
            // 1.4.32: what is handed over (ऋ with णिच्) or taught (उप + दिश्) is meant for the one it is handed to.
            (if (causative && head.dhatu.mulaDhatu == "ऋ" || "उप" in head.upasargas && dhatu.sourceSurface == "दिश्" && accusative != null) inCase(Vibhakti.CHATURTHI) else emptyList()).associateWith { setOf(SemanticRelation.RECIPIENT) } +
            mannerInstrumentals.associateWith { setOf(SemanticRelation.PRAKRTYADI_MANNER) } +
            lostAbsolutive.associateWith { setOf(SemanticRelation.LYAB_LOPA_REFERENCE) } +
            passiveObjects(frame, dhatu, head.dhatu.mulaDhatu, causative, inCase(Vibhakti.PRATHAMA).singleOrNull(), accusative) +
            (nominalQualifiers + (describers - inCase(Vibhakti.DVITIYA).toSet())).associateWith { setOf(SemanticRelation.BARE_NOMINAL_MEANING) } +
            listOfNotNull(predicate, name).plus(participles).associateWith { setOf(SemanticRelation.BARE_NOMINAL_MEANING) } +
            absoluteObjects.associateWith { setOf(SemanticRelation.DESIRED_OBJECT) } +
            goals.associateWith { setOf(SemanticRelation.DESIRED_OBJECT, SemanticRelation.MOTION_GOAL, SemanticRelation.PHYSICAL_MOTION, SemanticRelation.NON_PATH_DESTINATION) } +
            roles.filterValues { it.first == SemanticRelation.SEPARATION_REFERENCE }.keys.filter { relationOpen(frame, nominals[it], Karaka.APADANA) }
                .associateWith { setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE) }
    }
}
