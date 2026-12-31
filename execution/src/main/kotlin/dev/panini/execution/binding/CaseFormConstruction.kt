package dev.panini.execution.binding

import dev.panini.analysis.DhatuArthaClass
import dev.panini.analysis.KriyaFrame
import dev.panini.analysis.hasArtha
import dev.panini.analysis.PurposeActionGovernor
import dev.panini.analysis.SemanticRelation
import dev.panini.core.KrtAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaKridantaDerivation
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada

/**
 * Relations that the case together with the stem's class decides, for any root.
 * Reason (2.3.23) is mostly absent on purpose: दण्डेन and अध्ययनेन differ only in meaning.
 */
internal object CaseFormConstruction {
    private val accusativeGovernors = setOf("परितः", "अभितः", "सर्वतः", "उभयतः", "समया", "निकषा", "धिक्", "हा", "उपर्युपरि", "अध्यधि", "अधोऽधः")
    /** The प्रकृत्यादि words (vārttika on 2.3.18), with the measures of a price that the Kāśikā names there. */
    val prakrtyadi = setOf("प्रकृति", "प्राय", "गोत्र", "सम", "विषम", "द्विद्रोण", "पञ्चक", "साहस्र")
    /** Words in इनि after क्त (5.2.88) whose object stands in the locative. */
    private val ktaIn = setOf("अधीतिन्", "परिगणितिन्", "आम्नातिन्", "इष्टिन्", "श्रुतिन्", "पठितिन्")
    /** What an animal is killed for, joined to it (the verse चर्मणि द्वीपिनं हन्ति). */
    private val taken = setOf("चर्मन्", "दन्त", "केश", "सीमन्")
    private val pains = setOf("रोग", "आमय", "व्याधि")
    private val dativeGovernors = setOf("नमः", "स्वाहा", "स्वधा", "वषट्")
    private val bhavaAffixes = setOf(KrtAffix.GHAN, KrtAffix.KTIN, KrtAffix.LYUT, KrtAffix.A, KrtAffix.YUC, KrtAffix.KI)
    private val bodyParts = setOf("अक्षि", "नेत्र", "नयन", "चक्षुस्", "पाद", "चरण", "पाणि", "कर", "हस्त", "कर्ण", "श्रोत्र", "पृष्ठ", "चर्मन्", "त्वच्")
    private val deformities = setOf("काण", "खञ्ज", "कुणि", "कुण्ठ", "कुष्ठ", "कुब्ज", "बधिर")
    /** Words that end in तर without being तरप् comparatives. */
    private val notComparatives = setOf("अन्तर", "उत्तर", "इतर", "अपर", "तर")

    /** मासात् परम्, ग्रामात् पूर्वम्: a word of direction or time in अम् right after the ablative it governs (2.3.29). */
    fun isBeyond(frame: KriyaFrame, index: Int): Boolean {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        fun only(at: Int, case: Vibhakti) = nominals.getOrNull(at)?.supCandidates.orEmpty().let { sups -> sups.isNotEmpty() && sups.all { it.vibhakti == case } }
        if (((nominals[index].pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text !in setOf("पर", "पूर्व", "ऊर्ध्व", "अनन्तर")) return false
        return only(index, Vibhakti.DVITIYA) && only(index - 1, Vibhakti.PANCHAMI) &&
            frame.vakya.padas.indexOfFirst { it === nominals[index].pada } == frame.vakya.padas.indexOfFirst { it === nominals[index - 1].pada } + 1
    }

    fun infer(frame: KriyaFrame): Map<Int, Set<SemanticRelation>> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        fun pratipadika(index: Int) = (nominals[index].pada as? SubantaPada)?.pratipadika
        fun stem(index: Int) = (pratipadika(index) as? MulaPratipadika)?.text
        fun onlyCase(index: Int, case: Vibhakti) = nominals[index].supCandidates.isNotEmpty() &&
            nominals[index].supCandidates.all { it.vibhakti == case }
        // भ्याम् and भ्यस् do not show which case they are, so a rule defined by the root may claim them.
        fun fits(index: Int, case: Vibhakti) = nominals[index].supCandidates.any { it.vibhakti == case } &&
            nominals[index].supCandidates.none { it.vibhakti == Vibhakti.PRATHAMA || it.vibhakti == Vibhakti.DVITIYA }
        fun allowsCase(index: Int, case: Vibhakti) = nominals[index].supCandidates.any { it.vibhakti == case }
        val deformed = nominals.indices.any { stem(it) in deformities }
        val comparative = nominals.indices.any { index -> onlyCase(index, Vibhakti.PRATHAMA) &&
            stem(index)?.let { it.endsWith("तर") && it !in notComparatives } == true }
        // 2.3.41 मनुष्याणां क्षत्रियः शूरतमः: a plural genitive or locative beside a तम superlative.
        val superlative = nominals.indices.any { index -> onlyCase(index, Vibhakti.PRATHAMA) && stem(index)?.endsWith("तम") == true }
        val pada = frame.kriya?.analysis?.pada
        val roots = setOfNotNull(pada?.dhatu?.mulaDhatu, frame.kriya?.dhatu?.sourceSurface)
        val prefixes = pada?.upasargas.orEmpty()
        val root = frame.kriya?.dhatu
        fun rooted(vararg names: String) = names.any { it in roots }
        val causativeStem = dev.panini.core.SanadiAffix.NIC in pada?.dhatu?.sanadiAffixes.orEmpty()
        // त्वत् विद्यां लब्धुम् इच्छामि: wishing takes nothing from anyone, so an ablative belongs to the infinitive (3.3.158).
        val wished = frame.vakya.padas.mapNotNull { (it as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation }.singleOrNull { it.krtAffix == KrtAffix.TUMUN }
            ?.takeIf { prefixes.isEmpty() && pada?.dhatu?.mulaDhatu in wishing }
        val states = nominals.indices.filter { onlyCase(it, Vibhakti.PRATHAMA) }
        val governedDatives = frame.vakya.padas.any { (it as? AvyayaPada)?.form in dativeGovernors + "अलम्" }
        val distances = VoiceRoleConstruction.timeWords + VoiceRoleConstruction.distanceWords + "योजन"
        val becoming = (rooted("कृपूँ", "कृप्") || "सम्" in prefixes && rooted("पद्", "पदँ") || prefixes.isEmpty() && rooted("जन्", "जनीँ", "जनी")) && !causativeStem
        val governed = VoiceRoleConstruction.genitiveRoles(frame)
        // 2.3.54 चौरस्य रुजति रोगः: a disease is the agent.
        val paining = rooted("रुज्", "रुजोँ", "रुजँ") && states.singleOrNull()?.let { stem(it) in pains } == true && nominals.indices.any { onlyCase(it, Vibhakti.SASTHI) }
        return buildMap {
            nominals.indices.forEach { index ->
                when {
                    // The vārttikas on 2.3.13: मूत्राय कल्पते यवागूः (what it comes to), वाताय कपिला विद्युत् (what an omen shows), यूपाय दारु (what it is for).
                    onlyCase(index, Vibhakti.CHATURTHI) && becoming -> put(index, setOf(SemanticRelation.KLRP_RESULT))
                    onlyCase(index, Vibhakti.CHATURTHI) && !governedDatives && prefixes.isEmpty() && root.hasArtha(DhatuArthaClass.BEING) && states.isNotEmpty() && states.none { stem(it) == "हित" } ->
                        put(index, setOf(if (states.any { stem(it) in setOf("विद्युत्", "उत्पात", "उल्का") }) SemanticRelation.UTPATA_INDICATED else SemanticRelation.TADARTHYA_PURPOSE))
                    // Vārttika on 2.3.28: गवीधुमतः साङ्काश्यं चतुर्षु योजनेषु, कार्त्तिक्या आग्रहायणी मासे. The point a distance or a time is measured from.
                    onlyCase(index, Vibhakti.PANCHAMI) && prefixes.isEmpty() && root.hasArtha(DhatuArthaClass.BEING) && nominals.indices.any { it != index && stem(it) in distances && (onlyCase(it, Vibhakti.SAPTAMI) || onlyCase(it, Vibhakti.PRATHAMA)) } ->
                        put(index, setOf(SemanticRelation.MEASURE_ORIGIN))
                    // Vārttikas on 2.3.36: अधीती व्याकरणे, चर्मणि द्वीपिनं हन्ति.
                    onlyCase(index, Vibhakti.SAPTAMI) && states.any { stem(it) in ktaIn } -> put(index, setOf(SemanticRelation.KTA_IN_OBJECT_LOCUS))
                    onlyCase(index, Vibhakti.SAPTAMI) && stem(index) in taken && prefixes.isEmpty() && rooted("हन्", "हनँ") && nominals.indices.any { onlyCase(it, Vibhakti.DVITIYA) } ->
                        put(index, setOf(SemanticRelation.NIMITTA_OBJECT_LOCUS))
                    // Vārttika on 1.4.48: ग्रामे उपवसति. In the locative the word उपवसति says that one fasts there.
                    onlyCase(index, Vibhakti.SAPTAMI) && prefixes == listOf("उप") && rooted("वस्", "वसँ") -> put(index, setOf(SemanticRelation.LOCATION, SemanticRelation.FASTING_SENSE))
                    // 2.3.17 तृणाय मन्ये: the dative itself shows the disregard.
                    fits(index, Vibhakti.CHATURTHI) && prefixes.isEmpty() && rooted("मन्", "मनँ") -> put(index, setOf(SemanticRelation.DESIRED_OBJECT, SemanticRelation.MAN_INANIMATE_DISREGARD_OBJECT))
                    index in governed -> put(index, governed.getValue(index))
                    paining && onlyCase(index, Vibhakti.SASTHI) -> put(index, setOf(SemanticRelation.DISEASE_PAIN_OBJECT, SemanticRelation.DESIRED_OBJECT, SemanticRelation.SESHA_RELATION))
                    paining && index == states.single() -> put(index, setOf(SemanticRelation.INDEPENDENT_AGENT, SemanticRelation.BHAVA_EVENT))
                    // Vārttika on 1.3.55: दास्या संप्रयच्छते. In the ātmanepada the instrumental is the one given to.
                    onlyCase(index, Vibhakti.TRTIYA) && prefixes == listOf("सम्", "प्र") && rooted("दाण्") -> put(index, setOf(SemanticRelation.RECIPIENT, SemanticRelation.IMPROPER_RECIPIENT))
                    // बालकेभ्यः हितम्: the vārttika हितयोगे च on 2.3.13. इन्द्रियेभ्यः परं मनः: a दिक्शब्द, of place or time or rank (2.3.29).
                    fits(index, Vibhakti.CHATURTHI) && !onlyCase(index, Vibhakti.PANCHAMI) && root.hasArtha(DhatuArthaClass.BEING) && states.any { stem(it) == "हित" } ->
                        put(index, setOf(SemanticRelation.HITA_BENEFICIARY))
                    fits(index, Vibhakti.PANCHAMI) && root.hasArtha(DhatuArthaClass.BEING) && states.any { stem(it) == "पर" } ->
                        put(index, setOf(SemanticRelation.DIRECTIONAL_EXCLUSION))
                    index + 1 in nominals.indices && isBeyond(frame, index + 1) -> put(index, setOf(SemanticRelation.DIRECTIONAL_EXCLUSION))
                    wished != null && fits(index, Vibhakti.PANCHAMI) && DhatuCache.resolve(wished.dhatu).hasArtha(DhatuArthaClass.TAKING) ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    // अन्नात् प्राणः भवति: 1.4.31 भुवः प्रभवः names भू itself, and with one nominative it is coming to be that is said.
                    // A quality in the ablative is a reason instead (2.3.25).
                    onlyCase(index, Vibhakti.PANCHAMI) && prefixes.isEmpty() && rooted("भू", "भूँ") && states.size == 1 && stem(index) != null && !WordKinds.isQuality(stem(index)) &&
                        stem(states.single()).let { it != null && !dev.panini.execution.Vacyalinga.contains(it) && it !in setOf("अधिक", "न्यून") } ->
                        put(index, setOf(SemanticRelation.FIRST_MANIFESTATION_SOURCE))
                    // देवदत्तेन नेतव्या अजा: beside a kṛtya or क्त word of the state, the one by whom (3.4.70 तयोरेव कृत्यक्तखलर्थाः).
                    onlyCase(index, Vibhakti.TRTIYA) && root.hasArtha(DhatuArthaClass.BEING) && frame.prayoga == dev.panini.core.Prayoga.KARTARI && stem(index)?.let { !VoiceRoleConstruction.namesMeans(it) && !WordKinds.isReason(it, false) && it !in VoiceRoleConstruction.timeWords } == true &&
                        states.any { (pratipadika(it) as? KridantaPratipadika)?.krtPratyaya in setOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "क्यप्") } -> put(index, setOf(SemanticRelation.INDEPENDENT_AGENT))
                    // 2.3.23 अध्ययनेन वसति: an action noun is no tool, and a mere copula needs no means, so these name the reason.
                    onlyCase(index, Vibhakti.TRTIYA) && stem(index) !in prakrtyadi && !root.hasArtha(DhatuArthaClass.DOING) && stem(index) !in VoiceRoleConstruction.timeWords && (
                        (pratipadika(index) as? KridantaPratipadika)?.let { krt -> krt.krtAffix in bhavaAffixes &&
                            // 3.3.114–3.3.117: a ल्युट् with a feminine affix is no bhāva noun but a means or locus (लेखनी).
                            !(krt.krtPratyaya == "ल्युट्" && krt.vikaras.any { it is dev.panini.vyakaranam.ast.StriVikara }) } == true ||
                            (root.hasArtha(DhatuArthaClass.BEING) && !deformed && stem(index) != null && nominals.indices.none { it != index && onlyCase(it, Vibhakti.TRTIYA) })) &&
                        nominals.indices.none { stem(it) in setOf("तुल्य", "सम", "समान", "सदृश", "न्यून", "अधिक") } && frame.prayoga == dev.panini.core.Prayoga.KARTARI ->
                        put(index, setOf(SemanticRelation.CAUSE_HETU))
                    // 2.3.25 ऊनत्वान्न सिध्यति: a quality in the ablative with "succeed" is the reason, not a place left.
                    onlyCase(index, Vibhakti.PANCHAMI) && rooted("सिध्", "षिधुँ") && dev.panini.execution.FailureCause.named(pratipadika(index)) != null ->
                        put(index, setOf(SemanticRelation.CAUSE_HETU, SemanticRelation.NON_FEMININE_QUALITY_CAUSE))
                    // 1.4.24 with repetition, वृक्षाद् वृक्षं कूर्दन्ति: the place left in each leap.
                    fits(index, Vibhakti.PANCHAMI) && nominals.indices.any { it != index && stem(it) == stem(index) && onlyCase(it, Vibhakti.DVITIYA) } ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    onlyCase(index, Vibhakti.DVITIYA) && nominals.indices.any { it != index && stem(it) == stem(index) && onlyCase(it, Vibhakti.PANCHAMI) } ->
                        put(index, setOf(SemanticRelation.DESIRED_OBJECT))
                    // Rules defined by the root and the case together: भयहेतु 1.4.25, रुचि 1.4.33, क्रोध 1.4.37, स्मरण 2.3.52.
                    fits(index, Vibhakti.PANCHAMI) && (root.hasArtha(DhatuArthaClass.FEAR) || rooted("त्रा", "त्रैङ्", "रक्ष्", "रक्षँ") ||
                        "उद्" in prefixes && rooted("विज्", "ओँविजीँ")) ->
                        put(index, setOf(SemanticRelation.FEAR_CAUSE, SemanticRelation.FEAR_PROTECTION_ACTION_SENSE))
                    // 1.4.24 कूपात् जलम् आहरति, सरसः पिबति, वणिजः क्रीणाति: a thing taken leaves the place or person it is taken from.
                    fits(index, Vibhakti.PANCHAMI) && nominals.indices.any { onlyCase(it, Vibhakti.DVITIYA) } && dev.panini.execution.FailureCause.named(pratipadika(index)) == null &&
                        ((root?.operations.isNullOrEmpty() || root?.artha == "पाने") && root.hasArtha(DhatuArthaClass.TAKING) || prefixes.isEmpty() && rooted("क्री", "डुक्रीञ्") || prefixes.any { it in setOf("आङ्", "अप", "उद्") } && rooted("हृञ्", "हृ")) ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    // पुष्पेभ्यः मधु सञ्चिन्वन्ति: with दुह्, चि and मुष् the thing drawn from is a karman only where it is not said to be left (1.4.51 अकथितं च); in the ablative it is said.
                    fits(index, Vibhakti.PANCHAMI) && nominals.indices.any { onlyCase(it, Vibhakti.DVITIYA) } && !causativeStem && rooted("चिञ्", "चि", "दुहँ", "दुह्", "मुषँ", "मुष्") ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    // रोगी व्याधेः विमुच्यते, बन्धनात् मोचयति: what one is freed from is what one parts from (1.4.24), in any voice.
                    fits(index, Vibhakti.PANCHAMI) && rooted("मुचॢँ", "मुच्") && dev.panini.execution.FailureCause.named(pratipadika(index)) == null ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    // कलशात् अर्धं कुम्भकाराय अददात्: so does a part or thing given out of something.
                    onlyCase(index, Vibhakti.PANCHAMI) && nominals.indices.any { onlyCase(it, Vibhakti.DVITIYA) } && root?.artha?.contains("दाने") == true &&
                        !WordKinds.isQuality(stem(index)) && dev.panini.execution.FailureCause.named(pratipadika(index)) == null ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    // Vārttika on 1.4.32, क्रियया यमभिप्रैति सोऽपि सम्प्रदानम्: मित्राय पत्रं लिखति, पत्ये कथयति. The one told or written to.
                    fits(index, Vibhakti.CHATURTHI) && (pratipadika(index) as? KridantaPratipadika) == null && (rooted("कथ", "लिख्", "लिखँ") ||
                        // One sends a thing to me or to you; with any other word it may be what one is sent for (युद्धाय प्रेषयति).
                        causativeStem && "प्र" in prefixes && rooted("इष्") && stem(index) in setOf("अस्मद्", "युष्मद्")) ->
                        put(index, setOf(SemanticRelation.RECIPIENT))
                    // Of an action without an object too: पत्ये शेते.
                    fits(index, Vibhakti.CHATURTHI) && prefixes.isEmpty() && rooted("शीङ्", "शी") && (pratipadika(index) as? KridantaPratipadika) == null -> put(index, setOf(SemanticRelation.RECIPIENT))
                    // 1.4.36 पुष्पेभ्यः स्पृहयति: what is longed for.
                    fits(index, Vibhakti.CHATURTHI) && rooted("स्पृह") -> put(index, setOf(SemanticRelation.LONGED_FOR_OBJECT))
                    fits(index, Vibhakti.CHATURTHI) && root.hasArtha(DhatuArthaClass.DELIGHT) ->
                        put(index, setOf(SemanticRelation.PLEASED_EXPERIENCER, SemanticRelation.RUCI_ACTION_SENSE))
                    fits(index, Vibhakti.CHATURTHI) && prefixes.isEmpty() && root.hasArtha(DhatuArthaClass.ANGER) ->
                        put(index, setOf(SemanticRelation.ANGER_TARGET, SemanticRelation.ANGER_ACTION_SENSE))
                    onlyCase(index, Vibhakti.SASTHI) && rooted("स्मृ") ->
                        put(index, setOf(SemanticRelation.REMEMBERING_SENSE, SemanticRelation.DESIRED_OBJECT, SemanticRelation.SESHA_RELATION))
                    // 1.4.29 उपाध्यायादधीते: the teacher one learns from.
                    fits(index, Vibhakti.PANCHAMI) && (root.hasArtha(DhatuArthaClass.STUDY) || prefixes.isEmpty() && rooted("पठ्", "पठँ")) -> put(index, setOf(SemanticRelation.FORMAL_INSTRUCTION_SOURCE))
                    // 1.4.24 पर्वतादवरोहति, 1.4.26 अध्ययनात् पराजयते, 1.4.27 यवेभ्यो गां वारयति, 1.4.30 गोमयाद् वृश्चिको जायते, 1.4.31 हिमवतो गङ्गा प्रभवति.
                    fits(index, Vibhakti.PANCHAMI) && "अव" in prefixes && rooted("रुह्", "रुहँ", "तॄ") ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    fits(index, Vibhakti.PANCHAMI) && "परा" in prefixes && rooted("जि") -> put(index, setOf(SemanticRelation.UNBEARABLE_OBJECT))
                    fits(index, Vibhakti.PANCHAMI) && causativeStem && rooted("वृ", "वृञ्", "वृङ्") ->
                        put(index, setOf(SemanticRelation.PREVENTED_DESIRED_OBJECT))
                    onlyCase(index, Vibhakti.DVITIYA) && causativeStem && rooted("वृ", "वृञ्", "वृङ्") -> put(index, setOf(SemanticRelation.DESIRED_OBJECT))
                    // Vārttika on 1.4.24, जुगुप्साविरामप्रमादार्थानाम् उपसङ्ख्यानम्: अधर्माद् विरमति.
                    onlyCase(index, Vibhakti.PANCHAMI) && (prefixes == listOf("वि") && rooted("रम्", "रमुँ", "रमँ") || prefixes == listOf("प्र") && rooted("मद्", "मदीँ") ||
                        rooted("गुप्", "गुपँ") && dev.panini.core.SanadiAffix.SAN in pada?.dhatu?.sanadiAffixes.orEmpty()) ->
                        put(index, setOf(SemanticRelation.SOURCE, SemanticRelation.SEPARATION_REFERENCE))
                    // 1.4.28 उपाध्यायान्निलीयते, उपाध्यायादन्तर्धत्ते: whoever one hides from.
                    fits(index, Vibhakti.PANCHAMI) && ("नि" in prefixes && rooted("ली", "लीङ्") || "अन्तर्" in prefixes && rooted("धा", "डुधाञ्")) ->
                        put(index, setOf(SemanticRelation.CONCEALMENT_OBSERVER, SemanticRelation.SELF_CONCEALMENT))
                    fits(index, Vibhakti.PANCHAMI) && rooted("जन्", "जनँ", "जनी") -> put(index, setOf(SemanticRelation.BIRTH_MATERIAL_CAUSE))
                    fits(index, Vibhakti.PANCHAMI) && "प्र" in prefixes && rooted("भू", "भूँ") -> put(index, setOf(SemanticRelation.FIRST_MANIFESTATION_SOURCE))
                    // 1.4.35 देवदत्ताय शतं धारयति: the creditor, and the debt as the object.
                    fits(index, Vibhakti.CHATURTHI) && causativeStem && rooted("धृ", "धृञ्", "धृङ्") -> put(index, setOf(SemanticRelation.CREDITOR))
                    onlyCase(index, Vibhakti.DVITIYA) && causativeStem && rooted("धृ", "धृञ्", "धृङ्") -> put(index, setOf(SemanticRelation.DESIRED_OBJECT))
                    // 1.4.38 देवदत्तम् अभिक्रुध्यति: with an upasarga the target is karma.
                    onlyCase(index, Vibhakti.DVITIYA) && prefixes.isNotEmpty() && rooted("क्रुध्", "क्रुधँ", "द्रुह्", "द्रुहँ") ->
                        put(index, setOf(SemanticRelation.ANGER_TARGET, SemanticRelation.ANGER_ACTION_SENSE))
                    // Vārttika on 2.3.36: साधुर्देवदत्तो मातरि.
                    onlyCase(index, Vibhakti.SAPTAMI) && nominals.indices.any { stem(it) in setOf("साधु", "असाधु") } ->
                        put(index, setOf(SemanticRelation.SADHU_ASADHU_REFERENCE))
                    // 1.4.46, 1.4.48: ग्रामम् अधिशेते, ग्रामम् उपवसति. The locus is named as the object.
                    onlyCase(index, Vibhakti.DVITIYA) && ("अधि" in prefixes && rooted("शीङ्", "शी", "स्था", "ष्ठा", "आस्", "आसँ") ||
                        prefixes.any { it in setOf("उप", "अनु", "अधि", "आङ्") } && rooted("वस्", "वसँ")) ->
                        put(index, setOf(SemanticRelation.LOCATION))
                    superlative && nominals[index].supCandidates.isNotEmpty() && nominals[index].supCandidates.all {
                        (it.vibhakti == Vibhakti.SASTHI || it.vibhakti == Vibhakti.SAPTAMI) && it.vacana == Vacana.BAHUVACANA } ->
                        put(index, setOf(SemanticRelation.GROUP_SELECTION, SemanticRelation.NIRDHARANA_REFERENCE))
                    // 2.3.6 मासेन अधीते: a span of time or distance in the instrumental.
                    onlyCase(index, Vibhakti.TRTIYA) && (stem(index) in VoiceRoleConstruction.timeWords || stem(index) in VoiceRoleConstruction.distanceWords) ->
                        put(index, setOf(SemanticRelation.COMPLETION_LIMIT, SemanticRelation.CONTINUOUS_TIME_DISTANCE_EXTENT))
                    // 2.3.15 अध्ययनाय वसति: a bhāva noun in the dative stands for tumun.
                    fits(index, Vibhakti.CHATURTHI) && (pratipadika(index) as? KridantaPratipadika)?.krtAffix in bhavaAffixes ->
                        put(index, setOf(SemanticRelation.PURPOSE_ACTION, SemanticRelation.ACTION_NOUN_DENOTATION))
                    // 2.3.20 अक्ष्णा काणः: the body part that shows the deformity.
                    deformed && onlyCase(index, Vibhakti.TRTIYA) && stem(index) in bodyParts ->
                        put(index, setOf(SemanticRelation.BODY_DEFORMITY))
                    // 2.3.42 माथुराः पाटलीपुत्रकेभ्यः आढ्यतराः: the group a comparative separates from.
                    comparative && allowsCase(index, Vibhakti.PANCHAMI) -> put(index, setOf(SemanticRelation.COMPARATIVE_DISTINCTION,
                        SemanticRelation.NIRDHARANA_REFERENCE, SemanticRelation.SEPARATE_COMPARISON_GROUPS))
                }
            }
        }
    }

    /**
     * Upapada governance, from the case beside the written avyaya: रामेण सह (2.3.19), रामेण विना (2.3.32),
     * and ग्रामं परितः (vārttika on 2.3.2). Word order is free, so position decides nothing: the dependent is the one word
     * of the clause wholly in the governed case. Several such words are an ambiguity reported with the avyaya's span.
     */
    fun upapadaDependents(sentence: AkhyataVakya, frame: KriyaFrame): Map<Int, Set<SemanticRelation>> {
        return buildMap {
            sentence.padas.forEach { pada ->
                val avyaya = pada as? AvyayaPada ?: return@forEach
                fun inCase(vararg cases: Vibhakti) = governedDependent(sentence, avyaya, frame, cases.toSet())
                when (avyaya.form) {
                    "सह" -> inCase(Vibhakti.TRTIYA)?.let { put(it, setOf(SemanticRelation.ACCOMPANIMENT, SemanticRelation.NON_PRINCIPAL_ACCOMPANIMENT)) }
                    "विना", "पृथक्", "नाना" -> inCase(Vibhakti.TRTIYA, Vibhakti.PANCHAMI, Vibhakti.DVITIYA)?.let {
                        put(it, setOf(SemanticRelation.EXCLUSION_VINA, SemanticRelation.PRTHAG_VINA_NANA_LINK)) }
                    "परितः", "अभितः", "सर्वतः", "उभयतः", "समया", "निकषा", "धिक्", "हा", "उपर्युपरि", "अध्यधि", "अधोऽधः" -> inCase(Vibhakti.DVITIYA)?.let { put(it, emptySet()) }
                    "नमः", "स्वाहा", "स्वधा", "वषट्" -> inCase(Vibhakti.CHATURTHI)?.let { put(it, emptySet()) }
                }
            }
        }
    }

    /** The written avyaya governing the accusative beside it, for the vārttika उभसर्वतसोः कार्या. */
    fun avyayaGovernors(sentence: AkhyataVakya, frame: KriyaFrame): Map<Int, AvyayaPada> {
        return buildMap {
            sentence.padas.forEach { pada ->
                val avyaya = (pada as? AvyayaPada)?.takeIf { it.form in dativeGovernors || it.form in accusativeGovernors } ?: return@forEach
                val case = if (avyaya.form in dativeGovernors) Vibhakti.CHATURTHI else Vibhakti.DVITIYA
                governedDependent(sentence, avyaya, frame, setOf(case))?.let { put(it, avyaya) }
            }
        }
    }

    /**
     * The nominal an upapada avyaya governs: the unique word of the clause whose every reading is in [cases]. None
     * leaves the avyaya without a dependent; more than one is [AMBIGUOUS_ATTACHMENT], never a nearest-word choice.
     */
    private fun governsInstrumental(pada: Pada): Boolean = (pada as? AvyayaPada)?.form == "सह" ||
        ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text in setOf("सम", "तुल्य", "सदृश", "समान")

    private fun governedDependent(sentence: AkhyataVakya, avyaya: AvyayaPada, frame: KriyaFrame, cases: Set<Vibhakti>): Int? {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        val candidates = nominals.indices.filter { index ->
            nominals[index].supCandidates.isNotEmpty() && nominals[index].supCandidates.all { it.vibhakti in cases }
        }
        if (candidates.size <= 1) return candidates.singleOrNull()
        // विद्यया विना मनुष्यः पशुना समः: one stands beside विना, and each of the rest beside a word of its own that governs its case (2.3.72).
        val words = sentence.padas
        fun beside(index: Int, governs: (Pada) -> Boolean): Boolean {
            val at = words.indexOf(nominals[index].pada)
            return at >= 0 && listOfNotNull(words.getOrNull(at - 1), words.getOrNull(at + 1)).any(governs)
        }
        val near = candidates.filter { index -> beside(index) { it === avyaya } }
        if (near.size == 1 && candidates.all { it == near.single() || beside(it, ::governsInstrumental) }) return near.single()
        throw dev.panini.execution.PvmSemanticException(dev.panini.execution.ExecutionDiagnostic(
            code = AMBIGUOUS_ATTACHMENT,
            message = "सम्बन्धसन्देहः: '${avyaya.form}' इत्यनेन ${candidates.joinToString(", ") { "'${nominals[it].pada.sourceText}'" }} " +
                "इत्येतेषु कतमस्य योगः इति न निश्चीयते। '${avyaya.form}' governs exactly one word in its case; " +
                "rephrase so that only one stands in that case.",
            span = (avyaya as? dev.panini.vyakaranam.ast.SourceLocatedNode)?.sourceSpan,
            offendingText = avyaya.sourceText,
        ))
    }

    /** Code for a modifier or dependent that more than one word could attach to. */
    const val AMBIGUOUS_ATTACHMENT: String = "AMBIGUOUS_ATTACHMENT"

    /**
     * Which accusative belongs to a non-finite action. Morphology alone cannot say (शास्त्रं पठितुं विद्यालयं गच्छामि:
     * both are accusative, and meaning pairs them), so this keeps a positional reading: the nearest candidate belongs to
     * the action if it stands nearer that action than the finite verb, or if another candidate is left for the verb.
     * Replacing it needs dhātu-domain semantics (a destination for गम्), not a stricter agreement check.
     *
     * Karmatva does decide it where the Dhātupāṭha settles it (1.4.49 कर्तुरीप्सिततमं कर्म): an akarmaka action takes
     * no karma, so it owns no accusative (ग्रामं शयानो बालको गच्छति); and beside an akarmaka finite verb the one
     * accusative can only be the action's, wherever it stands.
     */
    fun ownedBy(padas: List<dev.panini.vyakaranam.ast.Pada>, candidates: List<Pair<Int, dev.panini.vyakaranam.ast.Pada>>,
        action: dev.panini.vyakaranam.ast.Pada, finite: dev.panini.vyakaranam.ast.Pada?): List<Int> {
        if (akarmaka(action)) return emptyList()
        // सूर्ये अस्तं गते: अस्तम् is one word with the action (1.4.68 अस्तं च), and to set takes no object.
        if (padas.getOrNull(padas.indexOfFirst { it === action } - 1)?.sourceText?.trim() in setOf("अस्तम्", "अस्तं")) return emptyList()
        val groups = coordinated(padas, candidates)
        // 3.3.158 समानकर्तृकेषु तुमुन्, 3.4.65: of wishing and being able, the infinitive itself is what is wished, so त्वां द्रष्टुम् इच्छामि has one reading.
        if (finite is dev.panini.vyakaranam.ast.TingantaPada && ((action as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.krtAffix == KrtAffix.TUMUN &&
            finite.upasargas.isEmpty() && finite.dhatu.sanadiAffixes.isEmpty() && finite.dhatu.mulaDhatu in wishing) return groups.singleOrNull()?.map { it.first }.orEmpty()
        if (finite != null && akarmaka(finite)) return groups.singleOrNull()?.map { it.first }.orEmpty()
        // च joins words and takes no place of its own.
        val places = padas.flatMap { if (it is dev.panini.vyakaranam.ast.SamuccitaSubanta) it.members else listOf(it) }.filterNot(::isCa)
        fun position(pada: dev.panini.vyakaranam.ast.Pada?) = places.indexOfFirst { it === pada }
        val at = position(action)
        val verb = position(finite)
        if (at < 0) return emptyList()
        fun distance(group: List<Pair<Int, dev.panini.vyakaranam.ast.Pada>>, from: Int) = group.minOf { kotlin.math.abs(position(it.second) - from) }
        // द्वे त्रीणि च योजयितुं पञ्च मुद्रय: of two equally near, what stands before the action is its object.
        val nearest = groups.minWithOrNull(compareBy({ distance(it, at) }, { position(it.last().second) > at })) ?: return emptyList()
        // पठितुं पाठशालां गच्छति: a place is gone to, and is not what is recited, said or eaten.
        if (groups.size == 1 && finite is dev.panini.vyakaranam.ast.TingantaPada && DhatuCache.resolve(finite).hasArtha(DhatuArthaClass.MOTION) &&
            nonFiniteRoot(action).hasArtha(DhatuArthaClass.STUDY, DhatuArthaClass.SPEECH, DhatuArthaClass.EATING) &&
            nearest.all { (_, word) -> dev.panini.derivation.AmaraSenses.isPlace(((word as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text) }) return emptyList()
        // ग्रामं पश्यन् गच्छति: one accusative, two sakarmaka actions. 1.4.49 fits both and word order is free,
        // so form cannot say whose karma it is; the program must.
        if (groups.size == 1 && verb >= 0 && finite != null) HistoryPhrase.ambiguous(
            "'${nearest.last().second.sourceText}' may be the karma of '${action.sourceText}' or of '${finite.sourceText}' (1.4.49); " +
                "give each action its own karma. " + readings(nearest.last().second, action, finite), nearest.map { it.second } + listOf(action, finite))
        val nearer = verb < 0 || distance(nearest, at) < distance(nearest, verb)
        return nearest.map { it.first }.takeIf { groups.size > 1 || nearer }.orEmpty()
    }

    /** Both readings, each written so that it is the only one. */
    private fun readings(word: dev.panini.vyakaranam.ast.Pada, action: dev.panini.vyakaranam.ast.Pada?, finite: dev.panini.vyakaranam.ast.Pada): String {
        val infinitive = ((action as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.takeIf { it.krtAffix == KrtAffix.TUMUN }
        val stem = word.sourceText.substringBeforeLast("+").trim()
        // 2.3.65: beside a kṛt noun the object is in the genitive, and तुमर्थाच्च भाववचनात् (2.3.15) gives the noun the dative of a purpose.
        val first = infinitive?.let { "$stem + ङस् ${(it.upasargas + it.dhatu.sourceText).joinToString(" + ")} + ल्युट् + ङे ${finite.sourceText}" }
            ?: "${word.sourceText} ${action?.sourceText} in a sentence of its own"
        return "1: it is what '${action?.sourceText}' acts on; write $first. 2: it is what '${finite.sourceText}' acts on; write ${word.sourceText} ${finite.sourceText} in a sentence of its own."
    }

    private fun nonFiniteRoot(action: dev.panini.vyakaranam.ast.Pada): dev.panini.dhatupatha.Dhatu? =
        (((action as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.dhatu ?: ((action as? SubantaPada)?.pratipadika as? KridantaPratipadika)?.dhatu)?.let(DhatuCache::resolve)

    private val wishing = setOf("इष्", "इषुँ", "इषँ", "शक्", "शकँ", "शकॢँ")

    private fun isCa(pada: dev.panini.vyakaranam.ast.Pada) = (pada as? AvyayaPada)?.form == "च"

    /** Words joined by च share one role (द्वे त्रीणि च, द्वे च त्रीणि च), so an action takes all of them or none. */
    private fun coordinated(padas: List<dev.panini.vyakaranam.ast.Pada>, candidates: List<Pair<Int, dev.panini.vyakaranam.ast.Pada>>):
        List<List<Pair<Int, dev.panini.vyakaranam.ast.Pada>>> {
        val groups = mutableListOf<List<Pair<Int, dev.panini.vyakaranam.ast.Pada>>>()
        var run = mutableListOf<Pair<Int, dev.panini.vyakaranam.ast.Pada>>()
        var closed: MutableList<Pair<Int, dev.panini.vyakaranam.ast.Pada>>? = null
        fun flush() { run.forEach { groups += listOf(it) }; run = mutableListOf(); closed?.let { groups += it }; closed = null }
        padas.forEach { pada ->
            val candidate = candidates.firstOrNull { it.second === pada }
            // द्वे च त्रीणि च, which the parser has already joined.
            val joined = (pada as? dev.panini.vyakaranam.ast.SamuccitaSubanta)?.members?.mapNotNull { member -> candidates.firstOrNull { it.second === member } }.orEmpty()
            when {
                joined.isNotEmpty() -> { val open = run; run = mutableListOf(); flush(); open.forEach { groups += listOf(it) }; groups += joined }
                candidate != null -> run += candidate
                isCa(pada) && run.isNotEmpty() -> {
                    // द्वे च त्रीणि च: each word with its own च continues the same set.
                    val previous = closed
                    if (previous != null && run.size == 1) previous += run else { closed?.let { groups += it }; closed = run }
                    run = mutableListOf()
                }
                else -> { val open = run; run = mutableListOf(); flush(); open.forEach { groups += listOf(it) } }
            }
        }
        val open = run; run = mutableListOf(); flush(); open.forEach { groups += listOf(it) }
        return groups
    }

    /**
     * Whether the Dhātupāṭha makes [pada]'s action akarmaka. An upasarga or a sanādi affix can give a root a karma
     * (उद्घटते तालम्, ṇic), and an unresolved root is not known to lack one, so all of those count as not akarmaka.
     */
    private fun akarmaka(pada: dev.panini.vyakaranam.ast.Pada): Boolean {
        val dhatu = when (pada) {
            is dev.panini.vyakaranam.ast.TingantaPada ->
                if (pada.upasargas.isNotEmpty() || pada.dhatu.sanadiAffixes.isNotEmpty()) return false
                else DhatuCache.resolve(pada)
            is AvyayaPada -> (pada.derivation as? AvyayaKridantaDerivation)
                ?.takeIf { it.upasargas.isEmpty() && it.dhatu.sanadiPratyayas.isEmpty() }
                ?.let { DhatuCache.resolve(it.dhatu) }
            is SubantaPada -> (pada.pratipadika as? KridantaPratipadika)
                ?.takeIf { it.upasargas.isEmpty() && it.dhatu.sanadiPratyayas.isEmpty() }
                ?.let { DhatuCache.resolve(it.dhatu) }
            else -> null
        }
        return dhatu?.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA
    }

    /** शास्त्रं पठितुं गच्छामि: the accusative written directly before tumun belongs to it. */
    fun infinitiveObjects(sentence: AkhyataVakya, frame: KriyaFrame): Map<Int, PurposeActionGovernor> {
        val nominals = frame.nominalRelations?.nominalPadas.orEmpty()
        return sentence.padas.withIndex().flatMap { (position, pada) ->
            val infinitive = pada as? AvyayaPada ?: return@flatMap emptyList()
            if ((infinitive.derivation as? AvyayaKridantaDerivation)?.krtAffix != KrtAffix.TUMUN) return@flatMap emptyList()
            val accusatives = nominals.indices.filter { nominals[it].supCandidates.isNotEmpty() && nominals[it].supCandidates.all { sup -> sup.vibhakti == Vibhakti.DVITIYA } }
            ownedBy(sentence.padas, accusatives.map { it to nominals[it].pada }, infinitive, sentence.tinganta)
                .map { index -> index to PurposeActionGovernor.Written("tumun-$position", infinitive) }
        }.toMap()
    }
}
