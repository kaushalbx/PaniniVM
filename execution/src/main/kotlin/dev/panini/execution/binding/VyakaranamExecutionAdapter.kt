package dev.panini.execution.binding

import dev.panini.execution.languageDiagnostic
import dev.panini.core.Karaka
import dev.panini.core.Lakara
import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.derivation.SubantaEngine
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.DhatuInvocation
import dev.panini.execution.ExecutableUkti
import dev.panini.execution.ExecutionBindingResult
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecuteConditional
import dev.panini.execution.ExecuteInvocation
import dev.panini.execution.ExecuteRepeat
import dev.panini.execution.ExecuteSequence
import dev.panini.execution.ExecutionNode
import dev.panini.execution.KriyaInvocationId
import dev.panini.execution.GrammaticalFeatures
import dev.panini.execution.Polarity
import dev.panini.execution.WeakIdentityMap
import dev.panini.execution.SambhashanaContext
import dev.panini.execution.SanskritUktiInput
import dev.panini.execution.VakyaPrayojana
import dev.panini.execution.ValueEnvironment
import dev.panini.execution.bindingName
import dev.panini.execution.memory.KriyaMemory
import dev.panini.analysis.hasArtha
import dev.panini.analysis.PadaAnalyzer
import dev.panini.analysis.SankhyaPadaValueResolver
import dev.panini.analysis.KriyaQualificationKind
import dev.panini.analysis.UktiAnalysis
import dev.panini.analysis.UktiAnalyzer
import dev.panini.analysis.VakyaAnalyzer
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaFunction
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Pipeline
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.ProgramNodeTransformer
import dev.panini.vyakaranam.ast.ProgramNodeVisitor
import dev.panini.vyakaranam.ast.Prakriya
import dev.panini.vyakaranam.ast.Quotation
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Recurrence
import dev.panini.vyakaranam.ast.SankhyaAbhyasaPada
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.SequenceConnector
import dev.panini.vyakaranam.ast.Scope
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.spans
import dev.panini.vyakaranam.ast.Vakya
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.expandedInvocations
import dev.panini.vyakaranam.ast.depthFirst
import dev.panini.vyakaranam.ast.accept
import dev.panini.vyakaranam.ast.relationSpan
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import dev.panini.vyakaranam.lexicon.VyakaranamLexicon
import dev.panini.vyakaranam.parser.PaniniParseException
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.collections.plusAssign
import java.util.IdentityHashMap

/**
 * Thin bridge from canonical vyākaraṇa analysis to execution semantics.
 * Grammatical case-to-kāraka policy remains owned by the vyākaraṇa package.
 *
 * Delegates to specialised internal objects:
 * - [DhatuCache]         — dhātu lookup and root resolution
 * - [ExpressionBuilder]  — SubantaPada → ExecutionExpression conversion
 * - [FrequencyExtractor] — repetition count extraction
 * - [KarakaExtractor]    — kāraka binding extraction
 */
object VyakaranamExecutionAdapter {
    data class FrequencyDiagnostic(
        override val code: String,
        override val message: String,
        override val span: dev.panini.vyakaranam.ast.DocumentSourceSpan?,
        override val offendingText: String,
        override val corrections: List<dev.panini.vyakaranam.ast.SourceCorrection> = emptyList(),
    ) : dev.panini.vyakaranam.ast.SemanticDiagnostic<String>

    sealed interface FrequencyAnalysis {
        data class Resolved(val ukti: Ukti) : FrequencyAnalysis
        data class Invalid(val diagnostic: FrequencyDiagnostic) : FrequencyAnalysis
    }

    private class InvalidFrequency(
        val code: String,
        val invocation: Invocation,
        message: String,
        val corrections: List<dev.panini.vyakaranam.ast.SourceCorrection> = emptyList(),
    ) : IllegalArgumentException(message)

    private val parser = PaniniParser()
    // UktiAnalysis frames retain their source AST, so weak keys alone cannot make
    // this cache collectible. Bound it explicitly while retaining AST identity.
    private val analysisCache = WeakIdentityMap<Ukti, UktiAnalysis>(maxEntries = 256)

    /** Grammar-only consumers receive partial frames with blocking diagnostics for unresolved heads. */
    fun analyzeGrammar(ukti: Ukti): UktiAnalysis? = (participialSentence(ukti) ?: verblessSentence(ukti) ?: joinedParticipials(ukti))?.let { runCatching { analyzeUncached(it) }
        // Two readings are said, not hidden: त्वां द्रष्टुम् आगतः.
        .getOrElse { problem -> if ((problem as? dev.panini.execution.PvmSemanticException)?.message.orEmpty().startsWith(CaseFormConstruction.AMBIGUOUS_ATTACHMENT)) throw problem else null } } ?: analyze(withRecipient(ukti))

    /**
     * पुत्राय पुस्तकं क्रीत्वा ददाति: giving asks for one who is given to (1.4.32) and buying does not, so a dative said before the gerund is read with the giving,
     * as in पुस्तकं क्रीत्वा पुत्राय ददाति.
     */
    private fun withRecipient(ukti: Ukti): Ukti {
        val invocation = ukti.body as? Invocation ?: return ukti
        val vakya = invocation.vakya as? AkhyataVakya ?: return ukti
        fun gives(dhatu: dev.panini.vyakaranam.ast.DhatuPrakriti) = DhatuCache.resolve(dhatu)?.artha?.contains("दाने") == true
        if (vakya.tinganta.isKarmani || !gives(vakya.tinganta.dhatu)) return ukti
        val at = vakya.padas.indexOfFirst { pada -> ((pada as? dev.panini.vyakaranam.ast.AvyayaPada)?.derivation as? dev.panini.vyakaranam.ast.AvyayaKridantaDerivation)
            ?.let { it.krtAffix in setOf(dev.panini.core.KrtAffix.KTVA, dev.panini.core.KrtAffix.LYAP) && !gives(it.dhatu) } == true }
        fun dative(pada: dev.panini.vyakaranam.ast.Pada) = (pada as? SubantaPada)?.sup?.affixCandidates?.let { sups -> sups.isNotEmpty() && sups.all { it.vibhakti == Vibhakti.CHATURTHI } } == true
        val recipient = vakya.padas.filter(::dative).singleOrNull() ?: return ukti
        val from = vakya.padas.indexOfFirst { it === recipient }
        if (from > at) return ukti
        val padas = vakya.padas.toMutableList().apply { add(at + 1, recipient); removeAt(from) }
        return ukti.copy(body = invocation.copy(vakya = vakya.copy(padas = padas)))
    }

    /** चन्द्रः क्रुध्यति यतः त्वया शशकाः हताः: a clause with a participle for its verb, joined to another. */
    private fun joinedParticipials(ukti: Ukti): Ukti? {
        val sequence = ukti.body as? dev.panini.vyakaranam.ast.Sequence ?: return null
        val statements = sequence.statements.map { statement -> participialSentence(Ukti(statement.sourceText, body = statement))?.body ?: statement }
        return if (statements == sequence.statements) null else ukti.copy(body = sequence.copy(statements = statements))
    }

    /** The other roots whose क्त speaks of the one who acts, with the object left in the accusative: 3.4.72 names श्लिष् and those after it, and 2.1.24 has श्रित, प्राप्त and आपन्न. */
    private val agentKta = setOf("श्लिष्", "शी", "स्था", "आस्", "वस्", "जन्", "रुह्", "जॄ", "श्रि", "आप्", "पद्")

    /**
     * रामेण रावणः हतः, पिता गतवान्: a sentence whose predicate is a participle, as one with a finite verb of the same root and voice. क्तवतुँ speaks
     * of the kartā (3.4.67), and so does क्त of roots of motion and those without an object (3.4.72); other क्त speaks of the object (3.4.70), and so do the kṛtya affixes: धर्मः रक्षणीयः.
     */
    private fun participialSentence(ukti: Ukti): Ukti? {
        val vakya = (ukti.body as? Invocation)?.vakya as? dev.panini.vyakaranam.ast.NamaVakya ?: return null
        fun nominative(pada: dev.panini.vyakaranam.ast.Pada) = (pada as? SubantaPada)?.let { dev.panini.core.SupAffix.fromUpadesha(it.sup.text) }?.takeIf { it.vibhakti == Vibhakti.PRATHAMA }
        // अधीताः वेदाः तेन: the predicate may come first, and then it is the one participle there.
        val predicate = (vakya.padas.lastOrNull() as? SubantaPada)?.takeIf { it.pratipadika is dev.panini.vyakaranam.ast.KridantaPratipadika } ?:
            vakya.padas.filterIsInstance<SubantaPada>().filter { it.pratipadika is dev.panini.vyakaranam.ast.KridantaPratipadika }.singleOrNull() ?: return null
        val others = vakya.padas.filter { it !== predicate }
        val number = nominative(predicate)?.vacana ?: return null
        val stem = predicate.pratipadika as? dev.panini.vyakaranam.ast.KridantaPratipadika ?: return null
        val krtya = stem.krtAffix in setOf(dev.panini.core.KrtAffix.TAVYAT, dev.panini.core.KrtAffix.ANIYAR, dev.panini.core.KrtAffix.YAT, dev.panini.core.KrtAffix.NYAT)
        if (!krtya && stem.krtAffix != dev.panini.core.KrtAffix.KTA && stem.krtAffix != dev.panini.core.KrtAffix.KTAVATU) return null
        // माता पिता च पूजनीयौ: two joined by च are spoken of in the dual.
        val joined = number != dev.panini.core.Vacana.EKAVACANA && others.any { it is AvyayaPada && it.form == "च" } && others.count { nominative(it) != null } > 1
        if (!joined && others.none { nominative(it)?.vacana == number }) return null
        val dhatu = DhatuCache.resolve(stem.dhatu) ?: return null
        val instrumental = vakya.padas.any { (it as? SubantaPada)?.let { word -> dev.panini.core.SupAffix.fromUpadesha(word.sup.text)?.vibhakti } == Vibhakti.TRTIYA }
        val accusative = vakya.padas.any { (it as? SubantaPada)?.let { word -> dev.panini.core.SupAffix.fromUpadesha(word.sup.text)?.vibhakti } == Vibhakti.DVITIYA }
        val speaksOfAgent = !krtya && (stem.krtAffix == dev.panini.core.KrtAffix.KTAVATU || dhatu.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA && stem.dhatu.sanadiPratyayas.isEmpty() ||
            (dhatu.hasArtha(dev.panini.analysis.DhatuArthaClass.MOTION) || accusative && dhatu.derivationalSurface in agentKta) && stem.dhatu.sanadiPratyayas.isEmpty() && !instrumental)
        val middle = !speaksOfAgent || dhatu.pada == dev.panini.core.PadaType.ATMANEPADA
        val ending = when (number) { dev.panini.core.Vacana.EKAVACANA -> if (middle) "त" else "तिप्"; dev.panini.core.Vacana.DVIVACANA -> if (middle) "आताम्" else "तस्"; else -> if (middle) "झ" else "झि" }
        val verb = dev.panini.vyakaranam.ast.TingantaPada(predicate.sourceText, stem.upasargas, stem.dhatu, dev.panini.core.Lakara.LAT,
            dev.panini.vyakaranam.ast.TingPratyaya(ending, ending), if (speaksOfAgent) null else dev.panini.vyakaranam.ast.Vikarana.YAK)
        return Ukti(ukti.sourceText, body = Invocation(AkhyataVakya(vakya.sourceText, others + verb, verb)))
    }

    /**
     * विद्या मित्रम् प्रवासे: a statement with no verb has अस्ति understood (vārttika on 2.3.1: अस्तिर्भवन्तीपरः प्रथमपुरुषोऽप्रयुज्यमानोऽप्यस्ति). Only a reader of the
     * sentence is told so; a program still writes its verb.
     */
    private fun verblessSentence(ukti: Ukti): Ukti? {
        val vakya = (ukti.body as? Invocation)?.vakya as? dev.panini.vyakaranam.ast.NamaVakya ?: return null
        if (vakya.padas.any { it is dev.panini.vyakaranam.ast.TingantaPada }) return null
        val nominatives = vakya.padas.mapNotNull { pada -> (pada as? SubantaPada)?.takeIf { it.pratipadika is dev.panini.vyakaranam.ast.MulaPratipadika }
            ?.let { dev.panini.core.SupAffix.fromUpadesha(it.sup.text) }?.takeIf { it.vibhakti == Vibhakti.PRATHAMA }?.vacana }
        if (nominatives.size != 2 || nominatives.distinct().size != 1) return null
        val ending = when (nominatives.first()) { dev.panini.core.Vacana.EKAVACANA -> "तिप्"; dev.panini.core.Vacana.DVIVACANA -> "तस्"; else -> "झि" }
        val verb = dev.panini.vyakaranam.ast.TingantaPada("असँ + लट् + $ending", emptyList(), dev.panini.vyakaranam.ast.DhatuPrakriti("असँ", "असँ"), dev.panini.core.Lakara.LAT,
            dev.panini.vyakaranam.ast.TingPratyaya(ending, ending), null)
        return Ukti(ukti.sourceText, body = Invocation(AkhyataVakya(vakya.sourceText, vakya.padas + verb, verb)))
    }

    /** The roles of the words outside a running sentence's frame, declaration words read from their own frames. */
    fun nonKriyaWords(document: dev.panini.vyakaranam.ast.ProgramDocument): List<dev.panini.analysis.NonKriyaWord> =
        dev.panini.analysis.NonKriyaWords.of(document) { statement -> runCatching { analyzeAsWritten(parser.parse(statement)) }.getOrNull() }

    fun analyzeAsWritten(ukti: Ukti): UktiAnalysis? {
        val analysis = analyzeUncached(ukti, asWritten = true)
        val headers = loopHeaders(ukti.body).mapIndexedNotNull { position, header ->
            analyzeUncached(Ukti(header.sourceText, body = Invocation(header)), asWritten = true, loopHeader = true).frames.singleOrNull()
                ?.let { it.copy(id = dev.panini.analysis.KriyaId("loop-header-$position")) }
        }
        return analysis.copy(frames = headers + analysis.frames)
    }

    private val takingHead by lazy {
        (parser.parse("ग्रह् + लोट् + सिप् ।").body as Invocation).vakya.let { (it as AkhyataVakya).tinganta }
    }

    /** दत्तसूच्याः प्रत्येकं सदस्यं गृहीत्वा: the words a loop header consumes, as the sentence of its own action. */
    private fun loopHeaders(node: ProgramNode?): List<AkhyataVakya> = when (node) {
        is dev.panini.vyakaranam.ast.ForEach -> {
            val selections = node.relativeSelections.flatMap { listOf(it.relation, it.binding) }
            val padas = listOfNotNull(node.collection, node.reduction?.initial, node.reduction?.accumulator, node.quantifier, node.member,
                node.indexRelation, node.index) + selections + node.companions.flatMap { listOf(it.collection, it.member) }
            listOf(AkhyataVakya(node.sourceText, padas + takingHead, takingHead)) + loopHeaders(node.body)
        }
        is dev.panini.vyakaranam.ast.Sequence -> node.statements.flatMap(::loopHeaders)
        is dev.panini.vyakaranam.ast.Conditional -> loopHeaders(node.consequent) + loopHeaders(node.alternate)
        is dev.panini.vyakaranam.ast.WhileLoop -> loopHeaders(node.body) + loopHeaders(node.exhausted)
        is dev.panini.vyakaranam.ast.Repeat -> loopHeaders(node.body)
        else -> emptyList()
    }

    /** Grammar of a written call to a known procedure; null when the utterance is not such a call. */
    fun analyzeProcedureCall(ukti: Ukti, procedureStems: Set<String>): UktiAnalysis? {
        val call = runCatching { dev.panini.execution.PrakriyaInvocationMatcher.match(ukti, procedureStems) }.getOrNull()
            ?: return null
        return analyzeUncached(ukti, procedureCall = call)
    }

    internal fun analyzeForMemory(text: String): UktiAnalysis? {
        val ukti = try {
            parser.parse(text)
        } catch (_: PaniniParseException) {
            return null
        }
        if (ukti.grammaticalVakyas().filterIsInstance<AkhyataVakya>().any { DhatuCache.resolve(it.tinganta) == null }) {
            return null
        }
        return analyze(ukti)
    }

    internal fun analyzeForMemory(ukti: Ukti): UktiAnalysis? {
        if (ukti.grammaticalVakyas().filterIsInstance<AkhyataVakya>().any { DhatuCache.resolve(it.tinganta) == null }) {
            return null
        }
        return analyze(ukti)
    }

    private data class Written(val ukti: Ukti, val spans: List<List<dev.panini.vyakaranam.ast.DocumentSourceSpan>>)

    private const val HELD_SENTENCES = 1024
    private val sentences = object : LinkedHashMap<Written, Ukti>(64, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Written, Ukti>) = size > HELD_SENTENCES
    }

    /**
     * A loop builds its sentences anew in each round. The one with the same words in the same places is used again, so that its
     * grammar, which no value changes, is worked out once.
     */
    private fun sameSentence(ukti: Ukti): Ukti {
        val written = Written(ukti, ukti.grammaticalVakyas().map { vakya -> vakya.padas.flatMap { it.spans() } })
        return synchronized(sentences) { sentences.getOrPut(written) { ukti } }
    }

    private fun analyze(ukti: Ukti): UktiAnalysis = analysisCache.getOrPut(ukti) {
        analyzeUncached(ukti)
    }

    /** Structural object evidence is analyzed separately from the cached grammar-only result. */
    private fun analyzeUncached(ukti: Ukti, suppliedObjectVakyas: Set<Vakya> = emptySet(),
        procedureCall: dev.panini.execution.PrakriyaInvocationShape? = null, asWritten: Boolean = false, loopHeader: Boolean = false): UktiAnalysis = UktiAnalyzer { executed, frameId ->
        // तर्हि सत्यम् अस्ति: a value branch keeps its written verb, so it is analysed as the verbal sentence it is.
        val stated = (executed as? dev.panini.vyakaranam.ast.NamaVakya)?.let { nama ->
            nama.padas.filterIsInstance<dev.panini.vyakaranam.ast.TingantaPada>().singleOrNull()?.let { AkhyataVakya(nama.sourceText, nama.padas, it) }
        } ?: executed
        val vakya = stated
        val akhyata = vakya as? AkhyataVakya
        if (akhyata == null) {
            VakyaAnalyzer(
                PadaAnalyzer(
                    object : VyakaranamLexicon {
                        override fun findPratipadika(text: String): PratipadikaEntry? =
                            dev.panini.vyakaranam.lexicon.StandardPratipadikaLexicon.findPratipadika(text)
                        override fun findDhatu(text: String): Dhatu? = null
                    },
                    sankhyaValueResolver = SankhyaPadaValueResolver(dev.panini.execution.NominalValueAnalysis::fallbackValue),
                ),
            ).analyze(vakya, frameId)
        } else {
            val dhatu = DhatuCache.resolve(akhyata.tinganta) ?: VoiceRoleConstruction.causativeRoot(akhyata)
            val analyzer = VakyaAnalyzer(
                PadaAnalyzer(
                    object : VyakaranamLexicon {
                        override fun findPratipadika(text: String): PratipadikaEntry? =
                            dev.panini.vyakaranam.lexicon.StandardPratipadikaLexicon.findPratipadika(text)
                        // फलं भक्षयितुं वृक्षम् आरोहति: the infinitive has a root of its own.
                        override fun findDhatu(text: String): Dhatu? = if (text == akhyata.tinganta.dhatu.mulaDhatu) dhatu
                            else DhatuCache.resolve(dev.panini.vyakaranam.ast.DhatuPrakriti(text, text)) ?: dhatu
                    },
                    validatePadaCompatibility = true,
                    allowUnresolvedDhatu = true,
                    sankhyaValueResolver = SankhyaPadaValueResolver(dev.panini.execution.NominalValueAnalysis::fallbackValue),
                ),
            )
            val initialFrame = analyzer.analyze(vakya, frameId)
            val afterAnother = "क्त्वा" in ukti.sourceText || "ल्यप्" in ukti.sourceText
            val voiceRelations = VoiceRoleConstruction.infer(akhyata, dhatu, initialFrame,
                priorAction = afterAnother, declared = akhyata.padas.any { (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.form == "नाम" }) +
                // Each thing taken by a loop header is an object of that taking.
                (if (loopHeader) initialFrame.nominalRelations?.nominalPadas.orEmpty().withIndex().filter { (_, nominal) ->
                    nominal.supCandidates.isNotEmpty() && nominal.supCandidates.all { it.vibhakti == Vibhakti.DVITIYA }
                }.associate { it.index to setOf(dev.panini.analysis.SemanticRelation.DESIRED_OBJECT) } else emptyMap())
            val objectContext = dev.panini.analysis.VakyaSemanticContext(
                // Non-binding readings wait, so that the instruction's own slots may claim those words first.
                participantRelations = voiceRelations.filterKeys { it !in VoiceRoleConstruction.nonBinding(initialFrame, voiceRelations) } +
                    ProgramObjectConstruction.infer(akhyata, dhatu, initialFrame) +
                    ProgramAgentConstruction.infer(akhyata, dhatu, initialFrame, akhyata.padas.any { (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.form == "नाम" }))
            val objectFrame = if (objectContext.participantRelations.isEmpty()) initialFrame else
                analyzer.analyze(vakya, frameId, objectContext)
            val construction = dev.panini.analysis.VakyaSemanticContext(
                // What the instruction declares comes last and so wins over these general readings.
                participantRelations = voiceRelations + CaseFormConstruction.infer(initialFrame) + CaseFormConstruction.upapadaDependents(akhyata, initialFrame) +
                    objectContext.participantRelations.filterKeys { it !in voiceRelations } +
                    ProgramObjectConstruction.infer(akhyata, dhatu, initialFrame) + ProgramAgentConstruction.infer(akhyata, dhatu, initialFrame, akhyata.padas.any { (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.form == "नाम" }) +
                    ProgramMeansConstruction.infer(akhyata, dhatu, objectFrame) +
                    ProgramLocusConstruction.infer(akhyata, dhatu, objectFrame) +
                    procedureCall?.let { ProgramProcedureCallConstruction.infer(it, objectFrame) }.orEmpty() +
                    ProgramPurposeConstruction.infer(dhatu, objectFrame) +
                    CaseFormConstruction.infinitiveObjects(akhyata, initialFrame).keys.associateWith { setOf(dev.panini.analysis.SemanticRelation.DESIRED_OBJECT) },
                purposeGovernors = CaseFormConstruction.infinitiveObjects(akhyata, initialFrame),
                krtGovernors = VoiceRoleConstruction.krtGovernors(initialFrame),
                avyayaGovernors = CaseFormConstruction.avyayaGovernors(akhyata, initialFrame),
                nonBindingReadings = VoiceRoleConstruction.nonBinding(initialFrame, voiceRelations + CaseFormConstruction.infer(initialFrame)) -
                    (ProgramObjectConstruction.infer(akhyata, dhatu, initialFrame).keys + ProgramMeansConstruction.infer(akhyata, dhatu, objectFrame).keys + ProgramLocusConstruction.infer(akhyata, dhatu, objectFrame).keys),
                // A slot the instruction declares is not a default; the rest stay marked.
                defaultReadings = (VoiceRoleConstruction.defaults(initialFrame, voiceRelations + CaseFormConstruction.infer(initialFrame) +
                    CaseFormConstruction.upapadaDependents(akhyata, initialFrame)) +
                    VoiceRoleConstruction.krtGovernors(initialFrame).keys + CaseFormConstruction.infinitiveObjects(akhyata, initialFrame).keys) -
                    (ProgramObjectConstruction.infer(akhyata, dhatu, initialFrame).keys + ProgramAgentConstruction.infer(akhyata, dhatu, initialFrame, akhyata.padas.any { (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.form == "नाम" }).keys +
                        ProgramMeansConstruction.infer(akhyata, dhatu, objectFrame).keys + ProgramLocusConstruction.infer(akhyata, dhatu, objectFrame).keys))
            // ओदनं पक्त्वा अतिथिभ्यः ददाति: what is given is the object of the action before, which this clause leaves unsaid.
            // पत्ये अकथयत्: telling has something told, said or not, and the one it is told to is the same (1.4.32).
            val telling = akhyata.tinganta.dhatu.mulaDhatu == "कथ" && !akhyata.tinganta.isKarmani
            val unsaidObject = if (!afterAnother && !telling || initialFrame.nominalRelations?.nominalPadas.orEmpty().any { nominal ->
                            nominal.supCandidates.any { it.vibhakti == Vibhakti.DVITIYA } }) emptyMap()
                        else (voiceRelations + CaseFormConstruction.infer(initialFrame)).filterValues { dev.panini.analysis.SemanticRelation.RECIPIENT in it }.keys.associateWith<Int, Int?> { null }
            val frame = if (construction == objectContext && unsaidObject.isEmpty()) objectFrame else
                analyzer.analyze(vakya, frameId, construction.copy(intendedObjects = unsaidObject))
            if (vakya !in suppliedObjectVakyas || dhatu == null ||
                dhatu.operations.none { it.resultBindingKaraka == Karaka.SAMPRADANA }) frame else {
                // A structurally supplied कर्मन् (e.g. a pipeline result) is
                // evidence of an omitted object. No runtime value or operation
                // compatibility is consulted to manufacture recipient meaning.
                val recipients = frame.nominalRelations?.nominalPadas.orEmpty().mapIndexedNotNull { index, nominal ->
                    val relation = frame.relations.firstOrNull { it.participant.pada === nominal.pada }
                    index.takeIf { relation?.resolution is dev.panini.analysis.FrameKarakaResolution.Unassigned &&
                        relation.unresolvedObjectMediators.isEmpty() && nominal.supCandidates.isNotEmpty() &&
                        nominal.supCandidates.all { it.vibhakti == Vibhakti.CHATURTHI } }
                }.associateWith<Int, Int?> { null }
                if (recipients.isEmpty()) frame else analyzer.analyze(vakya, frameId,
                    construction.copy(intendedObjects = recipients))
            }
        }
    }.analyze(ukti)

    /** Preserves explicit Sanskrit frequency morphology in the shared program AST. */
    internal fun analyzeFrequencyAst(ukti: Ukti): FrequencyAnalysis = try {
        FrequencyAnalysis.Resolved(normalizeFrequencyAstInternal(ukti))
    } catch (error: InvalidFrequency) {
        FrequencyAnalysis.Invalid(FrequencyDiagnostic(
            error.code,
            error.message.orEmpty(),
            error.invocation.relationSpan(),
            error.invocation.sourceText,
            error.corrections,
        ))
    }

    internal fun normalizeFrequencyAst(ukti: Ukti): Ukti = when (val analysis = analyzeFrequencyAst(ukti)) {
        is FrequencyAnalysis.Resolved -> analysis.ukti
        is FrequencyAnalysis.Invalid -> throw dev.panini.execution.PvmSemanticException(
            dev.panini.execution.ExecutionDiagnostic.from(analysis.diagnostic))
    }

    private fun normalizeFrequencyAstInternal(ukti: Ukti): Ukti {
        val body = object : ProgramNodeTransformer() {
            override fun visitSequence(node: Sequence): ProgramNode {
                // A leading frequency qualifies this connected event chain, not an
                // enclosing conditional or distributive clause.
                val first = node.statements.firstOrNull() as? Invocation ?: return super.visitSequence(node)
                return when (val qualified = visitInvocation(first)) {
                    is Repeat -> Repeat(node.sourceText, qualified.count, node.copy(statements =
                        listOf(qualified.body) + node.statements.drop(1).map(::transform)))
                    is Recurrence -> Recurrence(node.sourceText, node.copy(statements =
                        listOf(qualified.body) + node.statements.drop(1).map(::transform)))
                    else -> super.visitSequence(node)
                }
            }
            override fun visitInvocation(node: Invocation): ProgramNode {
                val numericCount = FrequencyExtractor.extractAbhyasaCount(node.vakya.padas)
                val punah = node.vakya.padas.filterIsInstance<AvyayaPada>()
                    .filter { it.function == AvyayaFunction.REPETITION }
                // The fix removes the पुनः that says nothing more: all of them beside a count, all but the first otherwise.
                fun removing(markers: List<AvyayaPada>) = markers.mapNotNull { marker -> marker.sourceSpan?.let {
                    dev.panini.vyakaranam.ast.SourceCorrection(it, "", "पुनः इति अपनय (remove पुनः)") } }
                if (numericCount != null && punah.isNotEmpty()) throw InvalidFrequency(
                    "REPETITION_MARKER_CONFLICT", node,
                    "Use either an explicit repetition count or पुनः, not both.", removing(punah))
                if (punah.size > 1) throw InvalidFrequency(
                    "REPEATED_PUNAH_MARKER", node, "Use पुनः only once on an action.", removing(punah.drop(1)))
                if (numericCount == null && punah.isEmpty()) return node
                val count = numericCount
                val padas = node.vakya.padas.filterNot {
                    it is SankhyaAbhyasaPada && !FrequencyExtractor.isPortion(it) ||
                        it is AvyayaPada && it.function == AvyayaFunction.REPETITION
                }
                val sourceText = padas.joinToString(" ") { it.sourceText }
                val vakya = when (val original = node.vakya) {
                    is AkhyataVakya -> original.copy(sourceText = sourceText, padas = padas)
                    is dev.panini.vyakaranam.ast.NamaVakya -> original.copy(sourceText = sourceText, padas = padas)
                }
                val body = node.copy(vakya = vakya)
                return if (punah.isNotEmpty()) Recurrence(node.sourceText, body)
                else Repeat(node.sourceText, requireNotNull(count), body)
            }
        }.transform(ukti.body)
        // Unchanged, the sentence keeps its identity so the identity-keyed analysis cache hits.
        return if (body === ukti.body) ukti else ukti.copy(body = body)
    }

    fun bind(
        input: SanskritUktiInput,
        conversation: SambhashanaContext,
        memory: KriyaMemory = KriyaMemory(),
        environment: ValueEnvironment = ValueEnvironment(),
    ): ExecutionBindingResult {
        if (input.text.isBlank()) {
            return ExecutionBindingResult.Invalid("वाक्यं रिक्तम् अस्ति। (The Sanskrit utterance is empty)")
        }
        val ukti = try {
            parser.parse(input.text)
        } catch (e: PaniniParseException) {
            return ExecutionBindingResult.Invalid(e.message ?: "Invalid annotated Sanskrit morphology.")
        }
        return bind(input, ukti, conversation, memory, environment)
    }

    /** Binds an already parsed utterance without serializing and reparsing its AST. */
    fun bind(
        input: SanskritUktiInput,
        ukti: Ukti,
        conversation: SambhashanaContext,
        memory: KriyaMemory = KriyaMemory(),
        environment: ValueEnvironment = ValueEnvironment(),
        injectedBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
    ): ExecutionBindingResult = bindParsed(
        input, ukti, conversation, memory, environment, injectedBindings,
    ).binding

    /** Parses, binds, and returns the analysis already produced by binding for memory recording. */
    internal fun bindWithAnalysis(
        input: SanskritUktiInput,
        conversation: SambhashanaContext,
        memory: KriyaMemory = KriyaMemory(),
        environment: ValueEnvironment = ValueEnvironment(),
    ): AnalyzedExecutionBinding {
        if (input.text.isBlank()) {
            return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid("वाक्यं रिक्तम् अस्ति। (The Sanskrit utterance is empty)"))
        }
        val ukti = try {
            parser.parse(input.text)
        } catch (e: PaniniParseException) {
            return AnalyzedExecutionBinding(
                ExecutionBindingResult.Invalid(e.message ?: "Invalid annotated Sanskrit morphology."),
            )
        }
        return bindParsed(input, ukti, conversation, memory, environment)
    }

    /** Binds a caller-owned AST and returns the analysis produced by that same pass. */
    internal fun bindWithAnalysis(
        input: SanskritUktiInput,
        ukti: Ukti,
        conversation: SambhashanaContext,
        memory: KriyaMemory = KriyaMemory(),
        environment: ValueEnvironment = ValueEnvironment(),
        injectedBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
    ): AnalyzedExecutionBinding = bindParsed(
        input, ukti, conversation, memory, environment, injectedBindings,
    )

    private fun bindParsed(
        input: SanskritUktiInput,
        ukti: Ukti,
        conversation: SambhashanaContext,
        memory: KriyaMemory,
        environment: ValueEnvironment,
        injectedBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
    ): AnalyzedExecutionBinding {
        try {
            val context = dev.panini.execution.ExecutionContext(variables = environment.values)
            dev.panini.execution.validateAcyclicValues(environment.values.entries.map { it.value } +
                injectedBindings.values.flatMap(context::resolveValues))
        } catch (failure: IllegalArgumentException) {
            return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(failure.message ?: "Invalid structured value.", failure.languageDiagnostic("Invalid structured value.", input.text)))
        }
        if (input.text.isBlank()) {
            return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid("वाक्यं रिक्तम् अस्ति। (The Sanskrit utterance is empty)"))
        }
        val loweredUkti = try {
            var semanticDiagnostic: dev.panini.vyakaranam.ast.SemanticDiagnostic<*>? = null
            val declarations = object : ProgramNodeTransformer() {
                override fun visitQuotation(node: Quotation): ProgramNode {
                    if (semanticDiagnostic != null) return node
                    return when (val analysis = dev.panini.execution.ListDeclarationLowering.analyze(node)) {
                        dev.panini.execution.ListDeclarationLowering.Analysis.NotDeclaration -> node
                        is dev.panini.execution.ListDeclarationLowering.Analysis.Resolved -> analysis.sequence
                        is dev.panini.execution.ListDeclarationLowering.Analysis.Invalid -> {
                            semanticDiagnostic = analysis.diagnostic
                            node
                        }
                    }
                }
                override fun visitInvocation(node: Invocation): ProgramNode {
                    if (semanticDiagnostic != null) return node
                    when (val copular = dev.panini.execution.CopularAgreement.analyze(node)) {
                        dev.panini.execution.CopularAgreement.Analysis.Valid -> Unit
                        is dev.panini.execution.CopularAgreement.Analysis.Invalid -> {
                            semanticDiagnostic = copular.diagnostic
                            return node
                        }
                    }
                    when (val member = dev.panini.execution.CollectionMemberMorphology.analyze(node)) {
                        dev.panini.execution.CollectionMemberMorphology.Analysis.Valid -> Unit
                        is dev.panini.execution.CollectionMemberMorphology.Analysis.Invalid -> {
                            semanticDiagnostic = member.diagnostic
                            return node
                        }
                    }
                    val declaration = when (val analysis = dev.panini.execution.ListDeclarationLowering.analyze(node)) {
                        dev.panini.execution.ListDeclarationLowering.Analysis.NotDeclaration -> null
                        is dev.panini.execution.ListDeclarationLowering.Analysis.Resolved -> analysis.sequence
                        is dev.panini.execution.ListDeclarationLowering.Analysis.Invalid -> {
                            semanticDiagnostic = analysis.diagnostic
                            return node
                        }
                    }
                    if (declaration != null) return declaration
                    return when (val analysis = dev.panini.execution.OrdinalObjectLowering.analyze(node)) {
                        dev.panini.execution.OrdinalObjectLowering.Analysis.NotOrdinalObject -> node
                        is dev.panini.execution.OrdinalObjectLowering.Analysis.Resolved -> analysis.sequence
                        is dev.panini.execution.OrdinalObjectLowering.Analysis.Invalid -> {
                            semanticDiagnostic = analysis.diagnostic
                            node
                        }
                    }
                }
            }.transform(ukti.body)
            semanticDiagnostic?.let { diagnostic ->
                return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(
                    diagnostic.message,
                    dev.panini.execution.ExecutionDiagnostic.from(diagnostic),
                ))
            }
            var priorDiagnostic: dev.panini.execution.PriorActionLowering.Diagnostic? = null
            val priorActions = object : ProgramNodeTransformer() {
                override fun visitInvocation(node: Invocation): ProgramNode {
                    if (priorDiagnostic != null) return node
                    return when (val analysis = dev.panini.execution.PriorActionLowering.analyze(node)) {
                        dev.panini.execution.PriorActionLowering.Analysis.NotPriorAction -> node
                        is dev.panini.execution.PriorActionLowering.Analysis.Resolved -> analysis.sequence
                        is dev.panini.execution.PriorActionLowering.Analysis.Invalid -> {
                            priorDiagnostic = analysis.diagnostic
                            node
                        }
                    }
                }
            }.transform(declarations)
            priorDiagnostic?.let { diagnostic ->
                return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(
                    diagnostic.message,
                    dev.panini.execution.ExecutionDiagnostic.from(diagnostic),
                ))
            }
            if (priorActions === ukti.body) ukti else ukti.copy(body = priorActions)
        } catch (error: IllegalArgumentException) {
            return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(error.message ?: "Invalid prior-action construction.", error.languageDiagnostic("Invalid prior-action construction.", input.text)))
        }
        val executableUkti = when (val frequency = analyzeFrequencyAst(loweredUkti)) {
            is FrequencyAnalysis.Resolved -> sameSentence(StatedMeans.lower(frequency.ukti.body).let { body -> if (body === frequency.ukti.body) frequency.ukti else frequency.ukti.copy(body = body) })
            is FrequencyAnalysis.Invalid -> return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(
                frequency.diagnostic.message,
                dev.panini.execution.ExecutionDiagnostic.from(frequency.diagnostic),
            ))
        }
        val quotations = quotationBindings(executableUkti.body)

        var listener = input.listener
        executableUkti.sambodhana?.subanta?.pratipadika?.baseText()?.let { addressed ->
            if (!input.listener.startsWith(addressed)) listener = addressed
        }

        if (input.speaker != conversation.speaker) {
            return AnalyzedExecutionBinding(
                ExecutionBindingResult.Invalid("Utterance speaker does not match the trusted conversation context."),
            )
        }
        // कति asks how many of a collection fit (§9.6); anywhere else it names no number.
        executableUkti.grammaticalVakyas().flatMap { it.padas }.firstOrNull { it is dev.panini.vyakaranam.ast.SankhyaPada &&
            it.stems.map(String::trim) == listOf("किम्", "डति") }?.let { return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(
            "कति प्रश्नः, न सङ्ख्या। (कति asks how many members of a collection fit; it names no number: ${it.sourceText})")) }
        val unresolved = executableUkti.grammaticalVakyas().filterIsInstance<AkhyataVakya>()
            .firstOrNull { DhatuCache.resolve(it.tinganta) == null }
        if (unresolved != null) {
            return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(
                "अज्ञातः धातुः। (Unknown verbal action/dhātu: ${unresolved.tinganta.sourceText})",
            ))
        }
        // A verb ending that contradicts its root's pada (धातोः पदविरोधः) is a grammatical error, not a crash.
        var utteranceAnalysis = try {
            analyze(executableUkti)
        } catch (error: IllegalArgumentException) {
            return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(error.message ?: "Invalid verbal form.",
                error.languageDiagnostic("Invalid verbal form.", input.text)))
        }
        utteranceAnalysis.blockingDiagnostics.firstOrNull()?.let { diagnostic ->
            return AnalyzedExecutionBinding(
                ExecutionBindingResult.Invalid(diagnostic.message),
                utteranceAnalysis,
            )
        }

        val invocations = mutableListOf<DhatuInvocation>()
        val qualificationKinds = utteranceAnalysis.frames
            .flatMap { it.qualifications }
            .mapTo(mutableSetOf()) { it.kind }
        val prayer = KriyaQualificationKind.COURTESY in qualificationKinds
        val prohibition = KriyaQualificationKind.NEGATION in qualificationKinds
        val localVariables = mutableSetOf<String>()
        val previousActionIdentities = mutableListOf<dev.panini.core.ActionIdentity?>()
        val localVariableInvocationIds = mutableMapOf<String, String>()

        val executionBody = if (executableUkti.body is Repeat) {
            executableUkti.body
        } else lowerFrequencyQualifiers(executableUkti.body, utteranceAnalysis)
        val executionVakyas = executionBody.expandedInvocations().map(Invocation::vakya)
        val pipelineKarmanSources = pipelineKarmanSources(executionBody)
        val suppliedObjectVakyas = java.util.Collections.newSetFromMap(IdentityHashMap<Vakya, Boolean>()).apply {
            executionVakyas.forEachIndexed { index, vakya ->
                if (Karaka.KARMAN in injectedBindings || pipelineKarmanSources[index + 1] != null) add(vakya)
            }
        }
        if (suppliedObjectVakyas.isNotEmpty()) {
            utteranceAnalysis = analyzeUncached(executableUkti, suppliedObjectVakyas)
        }
        val framesByVakyaIdentity = IdentityHashMap<Vakya, MutableList<dev.panini.analysis.KriyaFrame>>().apply {
            utteranceAnalysis.frames.forEach { frame -> getOrPut(frame.sourceVakya) { mutableListOf() }.add(frame) }
        }

        executionVakyas.forEachIndexed { index, vakya ->
            val padas = vakya.padas
            val tinganta = (vakya as? AkhyataVakya)?.tinganta
            val dhatu = if (tinganta != null) {
                DhatuCache.resolve(tinganta)
                    ?: return AnalyzedExecutionBinding(
                        ExecutionBindingResult.Invalid("अज्ञातः धातुः। (Unknown verbal action/dhātu: ${tinganta.sourceText})"),
                    )
            } else {
                DhatuCache["असँ"]
                    ?: return AnalyzedExecutionBinding(
                        ExecutionBindingResult.Invalid("Imputed copular action 'अस्' not registered in DhatuPatha."),
                    )
            }
            val actionFrames = framesByVakyaIdentity[vakya].orEmpty()
            val frame = actionFrames.singleOrNull { it.vakya === vakya }
                ?: actionFrames.singleOrNull { it.kriya?.analysis?.pada === tinganta }
                ?: return AnalyzedExecutionBinding(
                    ExecutionBindingResult.Invalid(
                        "Executable clause has no identity-preserving semantic frame: ${vakya.sourceText}",
                    ),
                    utteranceAnalysis,
                )
            val ctx = BindingContext(
                conversation = conversation,
                clauseIndex = index,
                dhatu = dhatu,
                frame = frame,
                actionFrames = actionFrames,
                memory = memory,
                previousDhatus = invocations.map { it.dhatu },
                localVariables = localVariables,
                localVariableInvocationIds = localVariableInvocationIds,
                environment = environment,
                previousActionIdentities = previousActionIdentities,
            )
            val invocation = try {
                requireNameTarget(padas, tinganta)
                buildDhatuInvocation(
                index = index,
                padas = padas,
                ctx = ctx,
                dhatu = dhatu,
                tinganta = tinganta,
                listener = listener,
                prayer = prayer,
                pipelineKarmanSource = pipelineKarmanSources[index + 1],
                quotedVakya = quotations[vakya],
                injectedBindings = injectedBindings,
            ) } catch (error: IllegalArgumentException) {
                return AnalyzedExecutionBinding(ExecutionBindingResult.Invalid(error.message ?: "Invalid grammatical operand.", error.languageDiagnostic("Invalid grammatical operand.", failingText(error, padas, vakya.sourceText))), utteranceAnalysis)
            }
            invocations += invocation
            previousActionIdentities += frame.kriya?.actionIdentity
            val bindingKaraka = dhatu.operations.firstOrNull { it.resultBindingKaraka != null }?.resultBindingKaraka
            val bindingName = bindingKaraka?.let { invocation.bindings[it] }?.bindingName()
            if (bindingName != null) {
                localVariables.add(bindingName)
                localVariableInvocationIds[bindingName] = KriyaInvocationId.of(index + 1)
            }
        }

        val lakara = executableUkti.grammaticalVakyas().filterIsInstance<AkhyataVakya>().firstOrNull()?.tinganta?.lakara
        val purpose = when {
            prohibition -> VakyaPrayojana.NISHEDHA
            prayer -> VakyaPrayojana.PRARTHANA
            lakara == null || lakara.commands -> VakyaPrayojana.AJNA
            else -> VakyaPrayojana.VIDHANA
        }
        if (invocations.isEmpty()) {
            return AnalyzedExecutionBinding(
                ExecutionBindingResult.Invalid("No executable verbal action was identified."),
            )
        }
        if (listener != conversation.listener) {
            return AnalyzedExecutionBinding(
                ExecutionBindingResult.Invalid("Addressed listener does not match the trusted conversation context."),
            )
        }
        return AnalyzedExecutionBinding(ExecutionBindingResult.Bound(
            ExecutableUkti(
                speaker = input.speaker,
                listener = listener,
                text = input.text,
                prayojana = purpose,
                polarity = if (prohibition) Polarity.NEGATIVE else Polarity.POSITIVE,
                lakara = lakara,
                invocations = invocations,
                control = buildExecutionControl(executionBody),
            ),
            listOf("Bound canonical vyākaraṇa AST with ${ukti.grammaticalVakyas().size} clause(s) directly to execution."),
        ), utteranceAnalysis)
    }

    /** पञ्च शते स्थापय: a cardinal is always read as its number, so a value placed under it could not be read back. */
    private fun requireNameTarget(padas: List<Pada>, tinganta: TingantaPada?) {
        if (tinganta == null || tinganta.upasargas.isNotEmpty() ||
            tinganta.canonicalDhatuIdentity() != CanonicalDhatuIdentity.STHA ||
            dev.panini.core.SanadiAffix.NIC !in tinganta.dhatu.sanadiAffixes) return
        fun dev.panini.vyakaranam.ast.SupBearingPada.allIn(vibhakti: Vibhakti) =
            dev.panini.core.SupAffix.candidates(sup.text).let { c -> c.isNotEmpty() && c.all { it.vibhakti == vibhakti } }
        val nominals = padas.filterIsInstance<dev.panini.vyakaranam.ast.SupBearingPada>()
        if (nominals.any { pada -> dev.panini.core.SupAffix.candidates(pada.sup.text).any { it.vibhakti == Vibhakti.SASTHI } }) return
        nominals.firstOrNull { it.allIn(Vibhakti.SAPTAMI) && NumeralPadaBinder.extractNumeralValue(it) != null }
            ?.let { throw dev.panini.execution.NumeralDiagnostics.reservedNumeral(it) }
        // A pratyāhāra name always denotes its varṇas (1.1.71), so it cannot name a value either.
        nominals.firstOrNull { pada -> pada.allIn(Vibhakti.SAPTAMI) && (pada as? dev.panini.vyakaranam.ast.SubantaPada)?.pratipadika
            ?.let { it as? dev.panini.vyakaranam.ast.MulaPratipadika }?.let { dev.panini.execution.PratyaharaMembership.sounds(it.text) != null || it.text == dev.panini.execution.Kosha.NAME } == true }
            ?.let { throw dev.panini.execution.NumeralDiagnostics.reservedPratyahara(it) }
    }

    private fun buildExecutionControl(root: ProgramNode): ExecutionNode {
        var nextInvocation = 1
        val visitor = object : ProgramNodeVisitor<ExecutionNode> {
            private fun build(node: ProgramNode): ExecutionNode = node.accept(this)
            override fun visitInvocation(node: Invocation): ExecutionNode =
                ExecuteInvocation(KriyaInvocationId.of(nextInvocation++))
            override fun visitSequence(node: Sequence): ExecutionNode =
                ExecuteSequence(node.statements.map(::build))
            override fun visitConditional(node: Conditional): ExecutionNode = ExecuteConditional(
                // च-conjoined clauses keep their written order, so their invocation ids follow the first clause.
                condition = if (node.conjuncts.isEmpty()) build(node.condition)
                    else ExecuteSequence((listOf(node.condition) + node.conjuncts).map(::build)),
                consequent = build(node.consequent),
                alternate = node.alternate?.let(::build),
            )
            override fun visitQuotation(node: Quotation): ExecutionNode = build(node.reporting)
            override fun visitRepeat(node: Repeat): ExecutionNode =
                ExecuteRepeat(List(node.count) { build(node.body) })
            override fun visitRecurrence(node: Recurrence): ExecutionNode = build(node.body)
            override fun visitWhileLoop(node: WhileLoop): ExecutionNode = build(node.body)
            override fun visitForEach(node: dev.panini.vyakaranam.ast.ForEach): ExecutionNode = build(node.body)
            override fun visitCollectionRelativeAction(
                node: dev.panini.vyakaranam.ast.CollectionRelativeAction,
            ): ExecutionNode {
                val action = build(node.actionInvocation())
                return node.continuation?.let { ExecuteSequence(listOf(action, build(it))) } ?: action
            }
            override fun visitQuantifiedCollectionPredicate(
                node: dev.panini.vyakaranam.ast.QuantifiedCollectionPredicate,
            ): ExecutionNode = build(node.predicate)
            override fun visitRelativeSelection(node: dev.panini.vyakaranam.ast.RelativeSelection): ExecutionNode =
                ExecuteSequence(node.predicates.map(::build) + build(node.main))
            override fun visitPipeline(node: Pipeline): ExecutionNode =
                error("Pipelines are executed through their semantic stage engine.")
            override fun visitPrakriya(node: Prakriya): ExecutionNode =
                error("Prakriya declarations are registered before utterance binding.")
            override fun visitScope(node: Scope): ExecutionNode =
                error("Scope declarations are registered before utterance binding.")
        }
        return root.accept(visitor)
    }

    private fun purposeRequiresListenerAsAgent(prayer: Boolean, lakara: Lakara): Boolean =
        prayer || lakara.commands

    /**
     * Extracts kāraka bindings for [padas] and constructs the [DhatuInvocation] for
     * clause number [index] (0-based).
     */
    private fun buildDhatuInvocation(
        index: Int,
        padas: List<Pada>,
        ctx: BindingContext,
        dhatu: Dhatu,
        tinganta: TingantaPada?,
        listener: String,
        prayer: Boolean,
        pipelineKarmanSource: Int?,
        quotedVakya: Vakya?,
        injectedBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
    ): DhatuInvocation {
        val extracted = KarakaExtractor.extractKarakas(padas, ctx)
        val bindings = extracted.bindings.toMutableMap()
        if (quotedVakya != null) {
            bindQuotation(quotedVakya, ctx).forEach { (karaka, expression) ->
                bindings.putIfAbsent(karaka, expression)
            }
        }
        injectedBindings.forEach { (karaka, expression) ->
            bindings[karaka] = bindings[karaka]?.let { written ->
                ExecutionExpression.Coordination(listOf(expression, written))
            } ?: expression
        }
        // ततः द्वे च योजय: the object stands open with च, so the result joins it, as an injected one does above.
        val written = bindings[Karaka.KARMAN]
        if (pipelineKarmanSource != null && written != null && Karaka.KARMAN !in injectedBindings &&
            written !is ExecutionExpression.Coordination && padas.none { it is dev.panini.vyakaranam.ast.SamuccitaSubanta } &&
            padas.any { it is AvyayaPada && it.form == "च" } &&
            padas.none { it is SubantaPada && PhalaReference.isReference(it) }
        ) bindings[Karaka.KARMAN] = ExecutionExpression.Coordination(listOf(
            ExecutionExpression.Reference(KriyaInvocationId.of(pipelineKarmanSource)), written))
        val pipedObject = pipelineKarmanSource != null && Karaka.KARMAN !in bindings
        if (pipedObject) {
            bindings[Karaka.KARMAN] = ExecutionExpression.Reference(
                KriyaInvocationId.of(requireNotNull(pipelineKarmanSource)),
            )
        }
        val implicitAgent = tinganta != null && purposeRequiresListenerAsAgent(prayer, tinganta.lakara) && Karaka.KARTR !in bindings
        if (implicitAgent) {
            bindings[Karaka.KARTR] = ExecutionExpression.Pada(listener)
        }
        val metadataMap = buildMap {
            if (implicitAgent) put(dev.panini.execution.ExecutionMetadata.IMPLICIT_AGENT, "true")
            put("sourceClause", padas.joinToString(" ") { it.sourceText })
            tinganta?.listMemberType?.let { put("listMemberType", it.name) }
            put(dev.panini.execution.ExecutionMetadata.DEFAULT_DHATU, dhatu.upadesha)
            put(dev.panini.execution.ExecutionMetadata.dhatu(KriyaInvocationId.of(index + 1)), dhatu.upadesha)
            if (quotedVakya != null) {
                put(dev.panini.execution.RENDER_ACTIVE_RANGE_METADATA, "true")
            }
        }
        return DhatuInvocation(
            id = KriyaInvocationId.of(index + 1),
            dhatu = dhatu,
            bindings = bindings,
            selectedOperation = null,
            metadata = metadataMap,
            grammaticalFeatures = GrammaticalFeatures(
                upasargas = tinganta?.upasargas?.toSet() ?: emptySet(),
                sanadi = tinganta?.dhatu?.sanadiPratyayas?.toSet() ?: emptySet(),
                avyayas = padas.filterIsInstance<AvyayaPada>().mapTo(mutableSetOf()) { it.form },
                lakara = tinganta?.lakara ?: Lakara.LAT,
            ),
            nominalBindings = extracted.nominalBindings,
            copularPredicate = extracted.copularPredicate,
            historyParticipants = if (extracted.historyParticipants.isEmpty()) emptyList() else buildList {
                injectedBindings.filterKeys { it != Karaka.ANIRDHARITA }.forEach { (role, expression) ->
                    add(dev.panini.execution.HistoryParticipant(expression, role))
                }
                if (pipedObject) add(dev.panini.execution.HistoryParticipant(bindings.getValue(Karaka.KARMAN), Karaka.KARMAN))
                addAll(extracted.historyParticipants)
                if (quotedVakya != null) bindings.filterKeys { it !in extracted.bindings && it !in injectedBindings &&
                    it != Karaka.ANIRDHARITA && !(implicitAgent && it == Karaka.KARTR) && !(pipedObject && it == Karaka.KARMAN)
                }.forEach { (role, expression) -> add(dev.panini.execution.HistoryParticipant(expression, role)) }
                if (implicitAgent) add(dev.panini.execution.HistoryParticipant(bindings.getValue(Karaka.KARTR), Karaka.KARTR, implicit = true))
            },
            ambiguousBindings = extracted.ambiguous,
            karakaTrace = extracted.trace + if (pipelineKarmanSource != null && Karaka.KARMAN in bindings &&
                Karaka.KARMAN !in extracted.bindings
            ) {
                listOf("Piped the preceding ततः result into the missing KARMAN binding.")
            } else {
                emptyList()
            },
        )
    }

    /** Converts the quoted command to printable operands without scheduling its verb. */
    private fun bindQuotation(vakya: Vakya, ctx: BindingContext): Map<Karaka, ExecutionExpression> {
        // A quotation denotes the words themselves. Its cases are not operands
        // of the reporting verb and must not be reinterpreted as a range.
        val words = vakya.padas.filterIsInstance<SubantaPada>()
            .map { pada ->
                val stem = pada.pratipadika.baseText()
                val affix = SupAffix.candidates(pada.sup.text).singleOrNull()
                val surface = runCatching {
                    requireNotNull(affix) { "Quoted syncretic morphology must be preserved." }
                    SubantaEngine().derive(
                        SubantaDerivationRequest(stem, affix.vibhakti, affix.vacana),
                    ).final.surface
                }.getOrDefault(pada.sourceText)
                ExecutionExpression.Pada(surface)
            }.toMutableList<ExecutionExpression>()
        (vakya as? AkhyataVakya)?.tinganta?.let { tinganta ->
            words += ExecutionExpression.Pada(dev.panini.execution.PvmUktiSadhaka().sadhayaTinganta(tinganta))
        }
        val karman = when (words.size) {
            0 -> null
            1 -> words.single()
            else -> ExecutionExpression.Coordination(words)
        }
        return listOfNotNull(karman?.let { Karaka.KARMAN to it }).toMap()
    }

    /** Finds quotation/reporting pairs at any depth without scheduling quoted commands. */
    private fun quotationBindings(root: ProgramNode): Map<Vakya, Vakya> = buildMap {
        root.depthFirst().filterIsInstance<Quotation>().forEach { quotation ->
            val reporting = quotation.reporting as? Invocation ?: return@forEach
            put(reporting.vakya, quotation.quoted.vakya)
        }
    }

    /** Maps a ततः target invocation to the single invocation that immediately precedes it. */
    private fun pipelineKarmanSources(root: ProgramNode): Map<Int, Int> {
        data class Shape(val entries: Set<Int>, val exits: Set<Int>)

        var nextInvocation = 1
        val sources = mutableMapOf<Int, Int>()

        fun visit(node: ProgramNode): Shape = when (node) {
            is Invocation -> {
                val id = nextInvocation++
                Shape(setOf(id), setOf(id))
            }
            is Sequence -> {
                val shapes = node.statements.map(::visit)
                shapes.zipWithNext().forEachIndexed { boundary, (before, after) ->
                    if (node.boundaries.getOrNull(boundary)?.resultFlow ==
                        dev.panini.vyakaranam.ast.SequenceResultFlow.PREVIOUS_RESULT &&
                        (node.statements[boundary + 1] as? Invocation)?.let {
                            dev.panini.execution.PriorResultInjection.hasExplicitDisplayObject(it)
                        } != true &&
                        before.exits.size == 1 && after.entries.size == 1
                    ) {
                        sources[after.entries.single()] = before.exits.single()
                    }
                }
                Shape(shapes.first().entries, shapes.last().exits)
            }
            is Conditional -> if (node.relation == dev.panini.vyakaranam.ast.ConditionalRelation.FALLBACK) {
                // A … अन्यथा B: the attempt once, and B in its place when it fails.
                val attempt = visit(node.consequent)
                val alternate = visit(requireNotNull(node.alternate))
                Shape(attempt.entries, attempt.exits + alternate.exits)
            } else {
                val condition = visit(node.condition)
                node.conjuncts.forEach(::visit)
                val consequent = visit(node.consequent)
                val alternate = node.alternate?.let(::visit)
                Shape(condition.entries, consequent.exits + (alternate?.exits ?: emptySet()))
            }
            is Quotation -> visit(node.reporting)
            is Repeat -> {
                val repetitions = List(node.count) { visit(node.body) }
                Shape(repetitions.first().entries, repetitions.last().exits)
            }
            is Recurrence -> visit(node.body)
            is WhileLoop -> {
                val body = visit(node.body)
                node.exhausted?.let(::visit)
                node.resultTarget?.let(::visit)
                body
            }
            is dev.panini.vyakaranam.ast.ForEach -> visit(node.body)
            is dev.panini.vyakaranam.ast.CollectionRelativeAction -> {
                val action = visit(node.actionInvocation())
                val continuation = node.continuation?.let(::visit)
                Shape(action.entries, continuation?.exits ?: action.exits)
            }
            is dev.panini.vyakaranam.ast.QuantifiedCollectionPredicate -> visit(node.predicate)
            is dev.panini.vyakaranam.ast.RelativeSelection -> {
                val predicate = node.predicates.map(::visit).first()
                val main = visit(node.main)
                Shape(predicate.entries, main.exits)
            }
            is Pipeline -> Shape(emptySet(), emptySet())
            is Prakriya -> Shape(emptySet(), emptySet())
            is Scope -> Shape(emptySet(), emptySet())
        }

        visit(root)
        return sources
    }

    private fun lowerFrequencyQualifiers(
        root: ProgramNode,
        analysis: UktiAnalysis,
    ): ProgramNode {
        val transformer = object : ProgramNodeTransformer() {
            override fun visitSequence(node: Sequence): ProgramNode {
                val transformed = node.copy(statements = node.statements.map(::transform))
                return when (val qualified = transformed.statements.firstOrNull()) {
                    is Repeat -> Repeat(node.sourceText, qualified.count, transformed.copy(
                        statements = listOf(qualified.body) + transformed.statements.drop(1)))
                    is Recurrence -> Recurrence(node.sourceText, transformed.copy(
                        statements = listOf(qualified.body) + transformed.statements.drop(1)))
                    else -> transformed
                }
            }

            override fun visitInvocation(node: Invocation): ProgramNode {
                val head = (node.vakya as? AkhyataVakya)?.tinganta
                val frame = requireNotNull(analysis.frames.singleOrNull { it.vakya === node.vakya }
                    ?: analysis.frames.singleOrNull { it.sourceVakya === node.vakya && it.kriya?.analysis?.pada === head }) {
                    "Frequency qualification has no identity-preserving action owner: ${node.sourceText}"
                }
                val count = FrequencyExtractor.extractFrequencyCount(node.vakya.padas, frame)
                return if (count != null && count > 1) Repeat(node.sourceText, count, node) else node
            }
        }
        return transformer.transform(root)
    }

    /**
     * The narrowest source an operand failure belongs to: the pada its message names, else its own clause,
     * so a diagnostic in a multi-clause sentence does not point at the whole sentence.
     */
    private fun failingText(error: IllegalArgumentException, padas: List<dev.panini.vyakaranam.ast.Pada>,
        clause: String): String {
        val message = error.message.orEmpty()
        return padas.map { it.sourceText }.filter { it.isNotBlank() && it in message }
            .maxByOrNull(String::length) ?: clause
    }
}
