parser grammar VyakaranamParser;

options {
    tokenVocab = VyakaranamLexer;
}

@header {
package dev.panini.parser;
}

@members {
/** Whether प्रत्येक or एकैक stands before the sentence's first gerund: only then is collection, member and gerund a loop. */
private fun distributes(): Boolean {
    var at = 1
    while (true) {
        val type = tokenStream.LA(at)
        if (type == Tokens.KTVA || type == Tokens.LYAP || type == Tokens.DANDA || type == Tokens.DOUBLE_DANDA || type == -1) return false
        val text = tokenStream.LT(at)?.text
        if (text == "प्रत्येक" || text == "एकैक") return true
        at++
    }
}

/** Whether यद् and तद् (or यत्र and तत्र, यथा and तथा) join two finite verbs with no particle between: यः परिश्रमं करोति सः सुखं लभते. */
private fun correlates(): Boolean {
    val words = generateSequence(1) { it + 1 }.map { tokenStream.LT(it) }
        .takeWhile { it != null && it.type != Tokens.DANDA && it.type != Tokens.DOUBLE_DANDA && it.type != -1 }.map { it!!.text.orEmpty() }.toList()
    return words.count { it in lakaras } == 2 && correlatives.any { (relative, main) -> relative in words && main in words }
}

/** Places, which hold no members to pick one from: यः भूमौ निधिं लभते tells where he finds it. */
private val places = setOf("भूमि", "ग्राम", "नगर", "वन", "अरण्य", "गृह", "देश", "क्षेत्र", "नदी", "मार्ग", "पथिन्", "समुद्र", "पर्वत", "विदेश", "लोक")

/** Times hold no members either: यः प्रातःकाले वेदं पठति. */
private val times = setOf("काल", "प्रातःकाल", "समय", "दिन", "दिवस", "रात्रि", "मास", "वर्ष", "प्रभात", "मध्याह्न", "सायङ्काल", "ऋतु")

/** Whether यद् stands in the case of the noun right after it (यस्मात् वृक्षात्), or before a place, and so picks nothing from a list. */
private fun describesNoun(): Boolean {
    if (!correlates()) return false
    val words = generateSequence(1) { it + 1 }.map { tokenStream.LT(it) }
        .takeWhile { it != null && it.type != Tokens.DANDA && it.type != Tokens.DOUBLE_DANDA && it.type != -1 }.map { it!!.text.orEmpty() }.toList()
    val sup = words.getOrNull(words.indexOf("यद्") + 2) ?: return false
    val rest = words.drop(words.indexOf("यद्") + 3)
    if (rest.firstOrNull() in places || rest.firstOrNull() in times) return true
    // यः शीघ्रं कर्म करोति सः शोचति: a list is named in the locative or genitive (2.3.41), so any other case right after यद् names none.
    if (words.firstOrNull() == "यद्" && rest.getOrNull(1) == "+") {
        var end = 2
        while (rest.getOrNull(end + 1) == "+") end += 2
        if (rest.getOrNull(end) !in setOf("ङि", "ङस्", "सुप्", "आम्", "ओस्")) return true
    }
    return rest.firstOrNull() != "यद्" && rest.getOrNull(rest.indexOf("+") + 1) == sup
}

private val correlatives = listOf("यद्" to "तद्", "यत्र" to "तत्र", "यथा" to "तथा")
private val lakaras = setOf("लट्", "लिट्", "लुट्", "लृट्", "लेट्", "लोट्", "लङ्", "लिङ्", "लुङ्", "लृङ्")

/** Whether a word before the sentence's end distributes it (प्रत्येक) or relates back to each member (तद्-उत्तर). */
private fun relates(): Boolean {
    if (distributes()) return true
    var at = 1
    while (true) {
        val type = tokenStream.LA(at)
        if (type == Tokens.DANDA || type == Tokens.DOUBLE_DANDA || type == -1) return false
        if (tokenStream.LT(at)?.text == "तद्") return true
        at++
    }
}
}

// ============================================================================
// उक्तिः
// ============================================================================

ukti
    : sentence (DANDA | DOUBLE_DANDA)? EOF
    ;

document
    : documentItem* (trailingHeader=prakriyaHeader | trailing=sentence)? EOF
    ;

// IDE completion entry points deliberately require EOF. This keeps error recovery
// inside the active morphology rule so expected tokens at a caret are authoritative.
completionSubantaEntry : subantaPada EOF ;
completionKridantaEntry : kridantaPratipadika EOF ;
completionUnadyantaEntry : unadyantaPratipadika EOF ;
completionAvyayaKridantaEntry : avyayaKridanta EOF ;
completionSankhyaAbhyasaEntry : sankhyaAbhyasaPada EOF ;

documentItem
    : prakriyaBlock
    | prakriyaHeader DANDA
    | sentence (DANDA | DOUBLE_DANDA)
    ;

prakriyaEntry
    : prakriyaBlock EOF
    ;

rangeDeclarationEntry
    : rangeDeclaration DANDA? EOF
    ;

rangeDeclaration
    : boundary=paryantaRange ITI marker=subantaPada copula=tingantaPada?
    ;

scopeDeclarationEntry
    : scopeDeclaration DANDA? EOF
    ;

scopeDeclaration
    : domain=subantaPada ITI marker=subantaPada copula=tingantaPada?
    ;

// Explicit nominal naming declaration; lexical marker/qualifier meaning is
// validated from the parsed morphology by the AST builder.
prakriyaBlock
    : prakriyaHeader DANDA
      (body+=sentence DANDA)*? body+=sentence DOUBLE_DANDA
    ;

prakriyaHeader
    // योजनं नाम प्रक्रिया अस्ति: नाम introduces a name; इति is kept for quotation.
    : names+=subantaPada+ NAAMA declaration=prakriyaDeclaration
    ;

prakriyaDeclaration
    : qualifiers+=subantaPada* PRAKRIYA_NOUN PLUS markerSup=supPratyaya
      result=subantaPada? copula=tingantaPada
    ;

// A whole sentence. The अन्यथा fallback stands only here: inside a clause body (प्रति …, a branch) अन्यथा
// belongs to the enclosing यदि.
sentence
    // न चेत् first: after a finite action it is the fallback, not a postposed चेत् condition (whose न precedes its verb).
    : block
    | guardedAction
    | utterance
    | fallbackClause
    ;

// अथ … । … । इति: several whole sentences standing as one, the body of a loop or a branch. अथ opens a topic
// (अथेत्ययमधिकारार्थः) and इति closes it, as it closes a chapter (इति … अध्यायः).
block
    : ATHA ({ tokenStream.LA(1) != Tokens.ITI }? statements+=sentence DANDA)+ ITI
    ;

// Reusable clause content: document/block entry rules own their delimiters and EOF.
utterance
    : reductionClause
    | relativeClause
    | quantifiedCollectionClause
    | naturalRelativeActionClause
    | naturalIndexedDistributiveClause
    | correspondingClause
    | distributiveClause
    | quotationClause
    | whileClause
    | conditionalPipelineClause
    | attributePipelineClause
    | pipelineClause
    | conditionalClause
    | conditionalActionSequence
    // ततः शशकाः सुखम् अवसन्: before the first word it takes up the sentence before, and joins nothing inside this one.
    | sambodhana?
      opening=TATAH?
      vakya
      (vakyaSambandha vakya)*
    // यः परिश्रमं करोति सः सुखं लभते: the pronouns alone join the two.
    | { correlates() }? sambodhana? vakya vakya
    ;

// Direct pairwise collection action: “add each number to the numbers after it”.
// The relative compound is interpreted structurally; it is not a lexical variable.
naturalRelativeActionClause
    // सूच्याः मूल्यानां योगम् उत्तर-फले स्थापय has the same words but nothing distributive or relative.
    : { relates() }? collection=subantaPada quantifier=subantaPada member=subantaPada
      relative=compoundSubantaPada relativeType=subantaPada? action=tingantaPada
      (TATAH continuation=relativeActionContinuation)?
    ;

relativeActionContinuation
    : conditionalExpression
    | vakya
    ;

// The written samāsa boundary keeps this clause syntactically distinct from
// ordinary multi-argument finite invocations; parentheses are unnecessary.
compoundSubantaPada
    : samasaPratipadika
      pratipadikaVikara*
      PLUS supPratyaya
    ;

// Natural collection predicates: “some/every member of the collection satisfies …”.
// The nominative member introduces a scoped singular referent which is also the
// implicit subject of the following finite predicate.
quantifiedCollectionClause
    : collection=subantaPada quantifier=(KASHCHIT | EKAIKAH)
      member=subantaPada predicate=akhyataVakya
    ;

// सूच्यां ये पञ्चभ्यः अधिकाः सन्ति तान् मुद्रय: the यद् clause selects members of the whole named in the
// locative or genitive (2.3.41 यतश्च निर्धारणम्), and तद् in the main clause takes them up.
relativeClause
    : { !describesNoun() }? (collection=subantaPada relative=relativePada repeated=relativePada? | relative=relativePada repeated=relativePada? collection=subantaPada)
      (tests+=relativeTest clauseJoiner)* tests+=relativeTest
      (mainSequence=conditionalActionSequence | main=vakya)
    ;

relativeTest
    : vakyaPada+ tingantaPada
    ;

relativePada
    : YAD pratipadikaVikara* PLUS supPratyaya
    ;

// वामसूच्याः दक्षिणसूच्याः च वामं दक्षिणं च यथासङ्ख्यं प्रति: lists of equal length, member by member (1.3.10).
correspondingClause
    : collections+=subantaPada collections+=subantaPada+ CHA
      members+=subantaPada members+=subantaPada+ CHA order=IDENTIFIER PRATI body=sentence
    ;

// Accusative distributive प्रति: “for each member of the genitive whole”.
distributiveClause
    : collection=subantaPada member=subantaPada index=subantaPada? PRATI body=sentence
    ;

// Natural left reduction: “from this initial value, for each accumulated value and member …”.
reductionClause
    : collection=subantaPada initial=subantaPada connector=IDENTIFIER
      accumulator=subantaPada member=subantaPada (PRATI | acquisition=avyayaKridanta) body=sentence
    ;

// Natural indexed iteration: “having taken each member of the collection and its index ...”.
// Lexical and case constraints are checked by the AST builder rather than encoded
// as unsegmented keywords: सूची + ङस् प्रत्येक + अम् सदस्य + अम्
// तद् + ङस् क्रम + अम् च ग्रह् + क्त्वा ...
naturalIndexedDistributiveClause
    // कोशस्य लाभे त्रीणि व्यये एकं च स्थापयित्वा … has the same words but no प्रत्येक: it is an action and the next one.
    : { distributes() }? collection=subantaPada quantifier=subantaPada member=subantaPada
      (relations+=subantaPada selections+=subantaPada)+
      CHA acquisition=avyayaKridanta
      sequential=KRAMASHAH?
      body=sentence
    // दत्तसूच्याः प्रत्येकं सदस्यं गृहीत्वा: प्रत्येक marks a loop where no other word could.
    | collection=subantaPada each=eachQuantifier member=subantaPada
      acquisition=avyayaKridanta
      sequential=KRAMASHAH?
      body=sentence
    ;

eachQuantifier
    : EKAIKA pratipadikaVikara* PLUS supPratyaya
    ;

quotationClause
    : quoted=vakya ITI reporting=akhyataVakya
    ;

conditionalPipelineClause
    : source=akhyataVakya (TATAH stages+=akhyataVakya)*
      TATAH (conditional=conditionalExpression | temporal=temporalConditionalExpression)
    ;

attributePipelineClause
    : source+=subantaPada source+=subantaPada+
      TATAH targets+=akhyataVakya (TATAH targets+=akhyataVakya)*
    ;

whileClause
    : (limit=sankhyaAbhyasaPada YAVAT (conjoined=conjoinedCondition | condition=vakya) TAVAT (block | body=vakya)
      | YAVAT (conjoined=conjoinedCondition | condition=vakya) TAVAT boundary=ordinalAttemptBoundary (block | body=vakya)
      | YAVAT (conjoined=conjoinedCondition | condition=vakya) TAVAT (block | body=vakya))
      (ANYATHA exhausted=whileExhausted)? (TATAH target=vakya)?
    ;

whileExhausted
    : quoted=vakya ITI reporting=vakya
    | plain=vakya
    ;

/* “up to the fifth attempt”: पञ्चमस्य प्रयत्नस्य पर्यन्तम्. */
ordinalAttemptBoundary
    : ordinal=sankhyaPuranaPada attempt=subantaPada
      PARI PLUS limitBase=IDENTIFIER PLUS SUP_AM
    ;

pipelineClause
    : (arguments+=subantaPada)+ CHA
      stages+=pipelineStage stages+=pipelineStage+
      purvaparaDirective pipelineResult tingantaPada
    | (arguments+=subantaPada)+ CHA
      stages+=pipelineStage (TATAH stages+=pipelineStage)+
      tingantaPada
    ;

pipelineStage
    : domain=subantaPada operation=subantaPada
    ;

purvaparaDirective
    : purva=subantaPada para=subantaPada
    ;

pipelineResult
    : subantaPada
    ;

// गृहाण, अन्यथा शून्यं मुद्रय: an action, and what to do instead if it fails. Without यदि, अन्यथा after a finite
// action is "otherwise", i.e. if that action does not succeed. The failure is read in the alternate as दोष.
fallbackClause
    // The attempt may be several actions joined by च, अथ or ततः: a failure in any of them is the failure.
    : (attemptSequence=conditionalActionSequence | attemptChain=conditionalResultChain | attempt=vakya) ANYATHA alternate=conditionalArm
    ;

// न चेत् ("if not, then"): the same fallback, but never the else of a यदि, so it may stand inside a branch too.
guardedAction
    : (attemptSequence=conditionalActionSequence | attemptChain=conditionalResultChain | attempt=vakya) NA CHET alternate=conditionalArm
    ;

conditionalClause
    : (conditionalExpression | temporalConditionalExpression) (TATAH target=vakya)?
    ;

conditionalExpression
    : (YADI condition=conditionClause (TARHI | TADA) | condition=conditionClause CHET)
      ( // अन्यथा closes the consequent, so a ततः chain before it can only belong to that arm.
        // After the alternate, or with no अन्यथा, ततः continues the whole conditional (conditionalClause).
        consequentChain=conditionalResultChain (DANDA)? ANYATHA (nested=conditionalExpression | alternate=conditionalArm)
      | consequent=conditionalArm
        (DANDA TADA continuations+=utterance)*
        ((DANDA)? ANYATHA (nested=conditionalExpression | alternate=conditionalArm))?
      )
    ;

// Result flow inside one branch: each stage's फल is the previous stage's result.
conditionalResultChain
    : stages+=akhyataVakya (TATAH stages+=akhyataVakya)+
    ;

temporalConditionalExpression
    // यदा यदा … तदा: वीप्सा (8.1.4), "whenever"; तदा may be doubled with it.
    : YADA repeated=YADA condition=conditionClause TADA TADA? consequent=conditionalArm
    | YADA condition=conditionClause TADA consequent=conditionalArm
      (DANDA TADA continuations+=utterance)*
    ;

conditionClause
    : quantifiedCollectionClause
    | conjoinedCondition
    | vakya
    ;

// Clauses joined by च or by वा. As with action-level च, the coordinator immediately follows a finite head, so it
// joins whole clauses; च before that head coordinates nominal operands.
conjoinedCondition
    : clauses+=coordinatedActionVakya clauseJoiner (clauses+=coordinatedActionVakya clauseJoiner)* last=vakya
    ;

// च: all hold. वा: one holds (विकल्प). The two are not mixed; the AST builder says so.
clauseJoiner
    : CHA
    | VAA
    ;

conditionalArm
    // First, so that न चेत् after an action is always its fallback, never a postposed चेत् condition.
    : block
    | guardedAction
    | relativeClause
    | reductionClause
    | naturalIndexedDistributiveClause
    | correspondingClause
    | distributiveClause
    | conditionalPipelineClause
    | conditionalActionSequence
    | temporalConditionalExpression
    | vakya
    ;

// Coordinated complete actions, including inside one selected branch.
conditionalActionSequence
    : statements+=coordinatedActionVakya connectors+=actionCoordinator
      (statements+=coordinatedActionVakya connectors+=actionCoordinator)*
      finalStatement=vakya
    ;

// The coordinator immediately follows a finite head. This gives action-level च
// an unambiguous owner; च before that head remains nominal/operand coordination.
coordinatedActionVakya
    : purvaVakyaPada* tingantaPada
    ;

actionCoordinator
    : ATHA
    | CHA
    ;

// ============================================================================
// वाक्यम्
// ============================================================================

vakya
    : akhyataVakya
    | namaVakya
    ;

/*
 * A finite sentence must contain at least one तिङन्तपदम्.
 *
 * Examples:
 *
 * राम + सुँ फल + अम् खाद् + लट् + तिप्
 * फल + अम् राम + सुँ खाद् + लट् + तिप्
 * खाद् + लट् + तिप् राम + सुँ फल + अम्
 */
akhyataVakya
    : purvaVakyaPada*
      tingantaPada
      uttaraVakyaPada*
    ;

purvaVakyaPada
    : vakyaPada
    ;

uttaraVakyaPada
    : vakyaPada
    ;

/*
 * Nominal sentence containing an understood copular verb.
 *
 * Example:
 *
 * राम + सुँ राजा + सुँ
 */
namaVakya
    : vakyaPada+
    ;

vakyaPada
    : paryantaRange
    | subantaVakyaPada
    | avyayaPada
    ;

/*
 * Inclusive limit construction:
 *
 * एक + ङसिँ दशन् + शस् परि + अन्त + अम्
 * "from one through ten"
 *
 * The lexical identity of the final IDENTIFIER is checked by the AST builder;
 * only अन्त licenses the पर्यन्त limit relation.
 */
paryantaRange
    : lower=ablativeBoundary
      upper=accusativeBoundary
      PARI PLUS limitBase=IDENTIFIER PLUS SUP_AM
    ;

ablativeBoundary
    : ablativeNumeral
    | ablativeOrdinal
    ;

accusativeBoundary
    : accusativeNumeral
    | accusativeOrdinal
    ;

ablativeNumeral
    : (sankhyaStem PLUS)+ ablativeSup
    | namedBound=samasaPratipadika PLUS ablativeSup
    ;

accusativeNumeral
    : (sankhyaStem PLUS)+ accusativeSup
    | namedBound=samasaPratipadika PLUS accusativeSup
    ;

ablativeOrdinal
    : (sankhyaStem PLUS)+ puranaPratyaya PLUS ablativeSup
    ;

accusativeOrdinal
    : (sankhyaStem PLUS)+ puranaPratyaya PLUS accusativeSup
    ;

ablativeSup
    : SUP_NGASI
    | SUP_BHYAM
    | SUP_BHYAS
    ;

accusativeSup
    : SUP_AM
    | SUP_AUT
    | SUP_SHAS
    ;

subantaVakyaPada
    : explicitSamuccitaSubanta
    | subantaPada
    | samuccitaSubanta
    | sankhyaPada
    | sankhyaPuranaPada
    | sankhyaAbhyasaPada
    | katapayadiPada
    | aryabhatiyaPada
    | bhutasamkhyaPada
    ;

vakyaSambandha
    : CHA
    // तथा + अपि: two चादि members; the sandhi engine renders तथापि (6.1.101).
    | TATHA PLUS API
    | VAA
    | ITI
    | ATHA
    | TATAH
    | ANANTARAM
    | KINTU
    | ATAH
    | YATAH
    ;

// ============================================================================
// सम्बोधनम्
// ============================================================================

sambodhana
    : sambodhanaSuchaka
      subantaPada
      (subantaPada+ CHA COMMA | COMMA?)
    ;

sambodhanaSuchaka
    : HE
    | BHOH
    ;

// ============================================================================
// पदम्
// ============================================================================

pada
    : subantaPada
    | tingantaPada
    | avyayaPada
    | sankhyaPada
    ;

// ============================================================================
// संख्यापदम्
// ============================================================================

sankhyaPada
    : (sankhyaStem PLUS)+ supPratyaya
    ;

sankhyaPuranaPada
    : (sankhyaStem PLUS)+ puranaPratyaya (PLUS striPratyaya)? PLUS supPratyaya
    ;

puranaPratyaya
    : THA
    | PRATYAYA_MA
    | PRATYAYA_TAMA
    | PRATYAYA_TIYA
    | PRATYAYA_AMACH
    ;

sankhyaAbhyasaPada
    : (sankhyaStem PLUS)+ KRITVAS
    | (sankhyaStem PLUS)+ SUC
    | (sankhyaStem PLUS)+ DHAA
    | (sankhyaStem PLUS)+ SUP_SHAS PLUS SUP_SU
    ;

katapayadiPada
    : KATAPAYADI IDENTIFIER PLUS supPratyaya
    ;

aryabhatiyaPada
    : ARYABHATIYA IDENTIFIER PLUS supPratyaya
    ;

bhutasamkhyaPada
    : BHUTASAMKHYA (IDENTIFIER PLUS)+ supPratyaya
    ;

sankhyaStem
    : IDENTIFIER
    | PRAKRIYA_NOUN
    | UNA
    | ADHIKA
    ;

// ============================================================================
// सुबन्तपदम्
// ============================================================================

subantaPada
    : pratipadika
      PLUS supPratyaya
    ;

// ============================================================================
// प्रातिपदिकम्
// ============================================================================

pratipadika
    : pratipadikaMula
      pratipadikaVikara*
    ;

pratipadikaMula
    : mulaPratipadika
    | samjnaQualifierPratipadika
    | kridantaPratipadika
    | unadyantaPratipadika
    | samasaPratipadika
    | LPAREN pratipadika RPAREN
    ;

pratipadikaVikara
    : PLUS taddhitaPratyaya
    | PLUS striPratyaya
    ;

mulaPratipadika
    : IDENTIFIER
    | YAD
    | AC | AT | AN | UK   // pratyāhāra names, homophonous with kṛt affixes (1.1.71)
    | SUP_AM              // अम् (अ … म्), homophonous with the accusative ending
    | EKAIKA
    | NAAMA
    | PRAKRIYA_NOUN
    | ADHIKA
    | UNA
    ;

samjnaQualifierPratipadika
    : NI PLUS TYA
    | ANTAR PLUS IDENTIFIER
    ;

// ============================================================================
// कृदन्तप्रातिपदिकम्
// ============================================================================

// पठ् + लृट् + शतृ: लृटः सद्वा (3.3.14) replaces the lakāra, which gives the time. Plain शतृ is present (3.2.124).
kridantaPratipadika
    : upasargaKrama?
      dhatuPrakriti
      PLUS LRT PLUS (SHATR | SHANACH)
    | upasargaKrama?
      dhatuPrakriti
      PLUS krtPratyaya
    ;

// ============================================================================
// उणाद्यन्तप्रातिपदिकम्
// ============================================================================

unadyantaPratipadika
    : upasargaKrama?
      dhatuPrakriti
      PLUS unadiPratyaya
    ;

unadiPratyaya
    : UNADI LPAREN unadiNama RPAREN
    | UNADI_PRATYAYA
    ;

// Many of these affixes are also spelled like one of the Aṣṭādhyāyī: तृच्, क्विप्, यत्.
unadiNama
    : IDENTIFIER
    | krtPratyaya
    | avyayaKrtPratyaya
    | taddhitaPratyaya
    | U_VIKARANA
    | TU_AVYAYA
    | ITI
    | ATI
    | NA
    | YUK
    | VI
    | ATHA
    | APA
    | NI
    | YAK
    | SAN
    | TA
    | PRATYAYA_AMACH
    | striPratyaya
    ;

// ============================================================================
// तद्धितप्रत्ययाः
// ============================================================================

taddhitaPratyaya
    : MATUP
    | VATUP
    | MAT
    | VAT
    | INI
    | TVA
    | TAL
    | TARAP
    | TAMAP
    | CARAT
    | TAYAP
    | MAYAT
    | TASIL
    | AN
    | INJ
    | DHAK
    | THAJ
    | CHHA
    | KA
    | KAN
    | YAT
    | AYANA
    | IYA
    | INA
    | DAA
    | DHAA
    | TYAP
    | TYA
    | TADDHITA_ANYA
    | KRT_TADDHITA
    ;

// ============================================================================
// स्त्रीप्रत्ययाः
// ============================================================================

striPratyaya
    : TAAP
    | DAAP
    | CHAAP
    | NEEP
    | NEESH
    | NEEN
    | UUNG
    | TICH
    ;

// ============================================================================
// समासप्रातिपदिकम्
// ============================================================================

samasaPratipadika
    : samasaAnga
      (SAMASA_SEPARATOR samasaAnga)+
    ;

samasaAnga
    : asamasikaPratipadika
      samasaSupAvastha?
    ;

samasaSupAvastha
    : PLUS supPratyaya
      PLUS supAvastha
    ;

supAvastha
    : LUK
    | SHLU
    | LUP
    | ALUK
    ;

asamasikaPratipadika
    : asamasikaPratipadikaMula
      pratipadikaVikara*
    ;

asamasikaPratipadikaMula
    : mulaPratipadika
    | samjnaQualifierPratipadika
    | kridantaPratipadika
    | unadyantaPratipadika
    | LPAREN samasaPratipadika RPAREN
    ;

// ============================================================================
// समुच्चितसुबन्तम्
// ============================================================================

samuccitaSubanta
    : supantaPada
      (COMMA? supantaPada)+
      CHA
    ;

explicitSamuccitaSubanta
    : subantaSamudaya CHA (subantaSamudaya CHA)+
    ;

subantaSamudaya
    : supantaPada+
    ;

supantaPada
    : subantaPada
    | sankhyaPuranaPada
    | sankhyaPada
    | katapayadiPada
    | aryabhatiyaPada
    | bhutasamkhyaPada
    ;

// ============================================================================
// धातुप्रकृतिः
// ============================================================================

dhatuPrakriti
    : dhatuMula
      (PLUS sanadiPratyaya)*
    ;

// Roots spelled like an affix or particle: the position after them tells them apart.
dhatuMula
    : IDENTIFIER
    | DAA
    | DHAA
    | SU
    | VAA
    | MAA
    | TU_AVYAYA
    | HI
    | UNA
    | SAM
    | SAN
    | LAT
    | LUT
    | TIP
    | TAS
    | VAS
    | MAS
    | IT
    | SUP_JAS
    | SUP_AM
    | SUP_SHAS
    | SUP_BHYAS
    | SHAP
    | U_VIKARANA
    | SIC
    | AT
    | MUT
    | KHAL
    | AC
    | AN
    | KAN
    | LUP
    ;

// ============================================================================
// सनादिप्रत्ययाः
// ============================================================================

sanadiPratyaya
    : SAN
    | NIC
    | NING
    | YAN
    | YUK_SAN
    | KYACH
    | KANDVADI_YAK
    | KAAMYACH
    | KYASH
    | KYANG
    ;

// ============================================================================
// उपसर्गाः
// ============================================================================

upasargaKrama
    : upasarga PLUS
      (upasarga PLUS)*
    ;

upasarga
    : PRA
    | PARAA
    | APA
    | SAM
    | ANUU
    | AVA
    | NIS
    | DUS
    | VI
    | AANG
    | NI
    | ADHI
    | API
    | ATI
    | SU
    | UD
    | ABHI
    | PRATI
    | PARI
    | UPA
    | ANTAR
    ;

// ============================================================================
// तिङन्तपदम्
// ============================================================================

// कृष्ण + क्विप् + लट् + तिप्: क्विप् makes a verb of a noun (a vārttika on 3.1.11). As a kṛt it ends a stem and no lakāra follows it.
tingantaPada
    : upasargaKrama?
      dhatuPrakriti
      (PLUS KWIP)?
      (PLUS vikarana)?
      PLUS lakara
      PLUS tingPratyaya
    ;

// ============================================================================
// विस्तृतव्युत्पत्तिः
// ============================================================================

// Derivation entry uses the same segmented verbal morphology as ordinary source.
// Augments, reduplication and substitutions are licensed by the derivation engine,
// not supplied as invented constructor calls in source text.
vyutpattiTinganta
    : tingantaPada
      EOF
    ;

// ============================================================================
// लकाराः
// ============================================================================

lakara
    : LAT
    | LIT
    | LUT
    | LRT
    | LET
    | LOT
    | LANG
    | LIN
    | LUNG
    | LRNG
    ;

// ============================================================================
// तिङ्प्रत्ययाः
// ============================================================================

tingPratyaya
    : TIP
    | TAS
    | JHI
    | SIP
    | THAS
    | THA
    | MIP
    | VAS
    | MAS
    | TA
    | ATAAM
    | JHA
    | THAS_A
    | ATHAAM
    | DHVAM
    | IT
    | VAHI
    | MAHING
    ;

// ============================================================================
// सुप्प्रत्ययाः
// ============================================================================

supPratyaya
    : SUP_SU
    | SUP_AU
    | SUP_JAS
    | SUP_AM
    | SUP_AUT
    | SUP_SHAS
    | SUP_TA
    | SUP_BHYAM
    | SUP_BHIS
    | SUP_NGE
    | SUP_BHYAS
    | SUP_NGASI
    | SUP_NGAS
    | SUP_OS
    | SUP_AAM
    | SUP_NGI
    | SUP_SUP
    ;

// ============================================================================
// विकरणाः
// ============================================================================

// Only what the lakāra does not decide: the gaṇa of a homonym and the passive. स्य, तास् and च्लि follow from the lakāra (3.1.33, 3.1.43).
vikarana
    : SHAP
    | SHYAN
    | SHNU
    | SHNAM
    | SHNA
    | U_VIKARANA
    | YAK
    | SHAH
    ;

// ============================================================================
// आगमाः
// ============================================================================

agama
    : AT
    | IT
    | IIT_AGAMA
    | NUM
    | TUK
    | MUT
    | NUT
    | YASUT
    | SIYUT
    | SUK
    | RUK
    | RIK
    | PUK
    | YUK
    | VUK
    ;

// ============================================================================
// कृत्प्रत्ययाः
// ============================================================================

krtPratyaya
    : KTA
    | KTAVATU
    | KVASU
    | TAVYAT
    | ANIYAR
    | YAT
    | NYAT
    | KYAP
    | SHATR
    | SHANACH
    | GHANJ
    | LYUT
    | NVUL
    | TRICH
    | ANIN
    | KHAL
    | KWIP
    | KTIN
    | AC
    | AP
    | KA
    | NIN
    | NINI
    | IN_KRT
    | TI_KRT
    | TRA
    | ITRA
    | ISHNUCH
    | UK
    | KRT_ANYA
    | KRT_TADDHITA
    ;

// ============================================================================
// अव्ययकृदन्तम्
// ============================================================================

avyayaKrtPratyaya
    : KTVA
    | LYAP
    | TUMUN
    | NAMUL
    | KASUN
    | KTVOS
    ;

avyayaKridanta
    : upasargaKrama?
      dhatuPrakriti
      PLUS avyayaKrtPratyaya
    ;

// ============================================================================
// अव्ययपदम्
// ============================================================================

avyayaPada
    : mulaAvyaya
    | nipataSamuccaya
    | avyayaKridanta
    | avyayaTaddhitanta
    | avyayibhavaPada
    | sankhyaAvyaya
    ;

// यदि + अपि: nipātas written together keep their own identities (1.4.57); 6.1.77 makes यद्यपि.
nipataSamuccaya
    : YADI PLUS API
    ;

sankhyaAvyaya
    : ADHIKA
    | UNA
    | SAKRIT
    | DVIH
    | TRIH
    | CHATUH
    | IDENTIFIER KRITVAS
    | IDENTIFIER DHAA
    | IDENTIFIER SHAH
    ;

// A prefix written alone is karmapravacanīya (1.4.83): जपम् अनु प्रावर्षत्.
mulaAvyaya
    : IDENTIFIER
    | ANUU
    | UPA
    | APA
    | PARI
    | AANG
    | PRATI
    | ADHI
    | ABHI
    | ATI
    | SU
    | MAA
    | YAVAT
    | TAVAT
    | NA
    | ITI
    | API
    | NAAMA
    | NI
    | EVA
    | CHA
    | VAA
    | TU_AVYAYA
    | HI
    | KHALU
    | NANU
    // TATAH is reserved as the structural sequence boundary. Allowing it here
    // lets an akhyāta greedily absorb the next stage's pre-verbal operands.
    | ANANTARAM
    | KINTU
    | ATAH
    | YATAH
    | YATHA
    | TATHA
    | YADA
    | TADA
    | YATRA
    | TATRA
    | KADA
    | KUTRA
    | SARVATRA
    | KATHAM
    | KUTAH
    | KRPAYA
    | SAHASAA
    | SHANAIH
    | KRAMASHAH
    | PUNAH
    | NYUNATAYA
    | ADYA
    | SHVAH
    | HYAH
    | INTERJECTION
    ;

avyayaTaddhitanta
    : mulaPratipadika
      PLUS avyayaTaddhitaPratyaya
    ;

avyayaTaddhitaPratyaya
    : TASIL
    | TRA
    | HA
    | DAA
    | THAAL
    | THAMU
    | SAATI
    | CVI
    | VAT
    | DHAA
    ;

avyayibhavaPada
    : samasaPratipadika
    ;
