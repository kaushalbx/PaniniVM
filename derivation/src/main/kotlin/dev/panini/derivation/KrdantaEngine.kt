package dev.panini.derivation

import dev.panini.shiksha.toDevanagari
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.core.KrtAffix
import dev.panini.core.SanadiAffix
import dev.panini.shiksha.Samjna
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.toVarnas

data class KrdantaDerivationRequest(
    val dhatu: String,
    val samjna: Samjna,
    val upasarga: String? = null,
    val sanadiPratyayas: List<String> = emptyList(),
    /** A requested meaning that rules read (6.1.81 śakyārtha, 6.1.82 tadartha); never inferred. */
    val meaning: DerivationalMeaning? = null,
    /** Senses the speaker states (8.2.49 विजिगीषा, 8.2.58 भोग, and the like); never inferred. */
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /** For शानच्: the thing done or the act itself (3.1.67 यक्, क्रियमाण), not the doer (कुर्वाण). */
    val prayoga: dev.panini.core.Prayoga = dev.panini.core.Prayoga.KARTARI,
    /** For शतृ and शानच्: in place of लृट् (3.3.14, करिष्यत्), not of लट् (कुर्वत्). */
    val future: Boolean = false,
)

sealed interface KrdantaSourceStem {
    val surface: String

    data class Productive(
        override val surface: String,
        val supportsAStemDeclension: Boolean,
        val derivation: DerivationResult,
    ) : KrdantaSourceStem {
        /**
         * What a stem in शतृ was made with, which its feminine and neuter ask about (7.1.78–7.1.81): शतृ and the class sign before it, if that was not dropped again
         * (2.4.72, 2.4.75). Empty for any other stem.
         */
        val satrMaking: Set<String> get() = derivation.final.let { final ->
            if (final.allEffectiveTerms.none { it.upadesha == KrtAffix.SHATR.upadesha }) emptySet()
            else linkedSetOf(KrtAffix.SHATR.upadesha) + final.allEffectiveTerms.filter { it.kind == TermKind.PRATYAYA && it.droppedBySutra?.startsWith("2.4.") != true }
                .mapNotNull { it.upadesha }.filter { it in setOf("शप्", "श्यन्", "श", "स्य") }
        }

        /** The root itself, where no class sign stands between it and शतृ (यात्, ददत्). */
        val satrRoot: String? get() = if (satrMaking.size != 1) null else derivation.final.allEffectiveTerms.firstNotNullOfOrNull { term -> term.sourceDhatuId.takeIf { term.kind == TermKind.DHATU } }
    }

    data class Unresolved(
        override val surface: String,
        val reason: Reason,
    ) : KrdantaSourceStem {
        enum class Reason { UNKNOWN_DHATU, UNKNOWN_KRT_AFFIX, INVALID_AFFIX_CONTEXT, INCOMPLETE_DERIVATION }
    }
}

/**
 * Kṛdanta derivation runs every executable sūtra in one engine, as tiṅanta and subanta do: which rule applies is
 * decided by the rules themselves and by vipratiṣedha, not by a fixed sequence of phases. The affix the request
 * names is the one the speaker means (requestedKrt); no other affix of the third book is introduced.
 */
class KrdantaEngine(
    private val engine: DerivationEngine = DerivationEngine(Ashtadhyayi.executableSutras),
) {
    fun deriveSourceStem(
        dhatu: String,
        pratyaya: String,
        sanadiPratyayas: List<String> = emptyList(),
        upasargas: List<String> = emptyList(),
        /** A word before the root that is no upasarga: ईषत् for खल् (3.3.126, ईषत्कर), उखा for क्विप् (3.2.76, उखास्रस्). */
        upapada: String? = null,
        /** A stated sense, such as TACCHILYA for क्विप् (3.2.178, जगत्). */
        meaning: DerivationalMeaning? = null,
        /** For शानच्: KARMANI gives क्रियमाण, KARTARI कुर्वाण. */
        prayoga: dev.panini.core.Prayoga = dev.panini.core.Prayoga.KARTARI,
        /** For शतृ and शानच्: करिष्यत्, करिष्यमाण (3.3.14). */
        future: Boolean = false,
    ): KrdantaSourceStem {
        // ल्यप् is the contextual replacement of क्त्वा, not an independently
        // selected suffix. Use the existing 3.4.21 -> 7.1.37 derivation path.
        if (KrtAffix.fromUpadesha(pratyaya) == KrtAffix.LYAP && upasargas.isEmpty()) {
            return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.INVALID_AFFIX_CONTEXT)
        }
        // कण्डूञ् + यक् + क्त्वा: a root of 3.1.27, asked without its marker.
        val listed = if (sanadiPratyayas == listOf(dev.panini.ganapatha.KandvadiRoots.YAK)) dev.panini.ganapatha.KandvadiRoots.find(dhatu) else null
        listed?.upadesha?.removeSuffix("ञ्")?.removeSuffix("ङ्")?.takeIf { it != dhatu }?.let { plain ->
            return deriveSourceStem(plain, pratyaya, sanadiPratyayas, upasargas, upapada, meaning, prayoga, future) }
        val samjna = sourceAffixSamjna(pratyaya)
        val hasDhatu = listed != null || NamadhatuStems.isNoun(dhatu, sanadiPratyayas) || DhatuPatha.find(dhatu) != null || DhatuPatha.all.any { it.matchesSurface(dhatu) }
        if (samjna == null) return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.UNKNOWN_KRT_AFFIX)
        if (!hasDhatu) return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.UNKNOWN_DHATU)

        // The upasarga next to the root goes through the derivation (ṇatva 8.4.14, 6.1.91 act there);
        // each outer one then joins the result as a prefix: उद् + आहरण → उदाहरण.
        val inner = upasargas.lastOrNull()
        // 3.3.126 looks at ईषत्, दुस्, सु wherever they stand before the root: सु + प्र + लभ् is सुप्रलम्भ.
        val khalUpapada = samjna == Samjna.KHAL && (upapada == "ईषत्" || upasargas.dropLast(1).any { it in setOf("सु", "दुस्", "दुर्") })
        val result = derive(
            KrdantaDerivationRequest(
                dhatu = dhatu,
                samjna = samjna,
                upasarga = inner,
                sanadiPratyayas = sanadiPratyayas,
                meaning = meaning,
                prayoga = prayoga,
                future = future,
                environments = when {
                    khalUpapada -> setOf(DerivationalEnvironment.KHAL_UPAPADA)
                    samjna == Samjna.KVIP && upapada in setOf("आयत", "कट") -> setOf(DerivationalEnvironment.KVIP_DIRGHA_UPAPADA)
                    samjna == Samjna.KVIP && upapada == "अग्रे" -> setOf(DerivationalEnvironment.KVIP_AGRE_UPAPADA)
                    else -> emptySet()
                },
            ),
        )
        if (result.final.terms.any { it.matchesAffix(KrtAffix.LYAP) } &&
            result.final.terms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            result.applications.none { it.sutra == "6.4.56" }
        ) {
            // A णिच् neither deleted (6.4.51) nor replaced (6.4.56) is an underived form.
            // Do not advertise mechanical sandhi as a form.
            return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.INCOMPLETE_DERIVATION)
        }
        if (samjna == Samjna.KVIP) return KrdantaSourceStem.Productive(
            surface = kvipJoined(upasargas + listOfNotNull(upapada).takeIf { upasargas.isEmpty() }.orEmpty(), result.final, rootOf(dhatu, sanadiPratyayas)),
            supportsAStemDeclension = false, derivation = result)
        val prefixed = upasargas.dropLast(1).foldRight(joinedPrefixes(listOfNotNull(inner), result.final, rootOf(dhatu, sanadiPratyayas))) {
            outer, stem -> SandhiEngine().joinPrefix(upasargaSurface(outer), stem, rootOf(dhatu, sanadiPratyayas))
        }
        return KrdantaSourceStem.Productive(
            // The त् of शतृ stays in the stem, which is no pada yet (8.2.39): प्रभवत्.
            // ईषत् and the kṛt word make an upapada compound (2.2.19 उपपदमतिङ्): ईषल्लभ, by 8.4.60 तोर्लि.
            surface = upapada?.let { word -> SandhiEngine().let { it.render(it.joinSamasaMembers(word, prefixed)) } } ?: if (samjna == Samjna.SATR && prefixed.endsWith("द्")) prefixed.dropLast(2) + "त्" else prefixed,
            supportsAStemDeclension = samjna in setOf(Samjna.KTA, Samjna.GHAN, Samjna.AP, Samjna.LYUT, Samjna.KHAL, Samjna.NANG_PRATYAYA, Samjna.NAN_PRATYAYA),
            derivation = result,
        )
    }

    /** The sūtras that make the stem before the kṛt affix comes: णिच् with the root's augment, सन् or यङ्. */
    private fun sanadiFirst(request: KrdantaDerivationRequest): List<String> = request.sanadiPratyayas.flatMap {
        when (it) {
            "सन्" -> listOf("3.1.7")
            "यङ्" -> listOf("3.1.22")
            // स्थापयित्वा, ध्यापयित्वा: the root takes its augment before णिच् (6.1.45, 7.3.36, 7.3.37).
            "णिच्" -> if (NamadhatuStems.isNoun(request.dhatu, request.sanadiPratyayas)) emptyList() else listOf("3.1.26", "6.1.45", "7.3.36", "7.3.37")
            else -> emptyList()
        }
    }

    /** A noun with क्यच्, काम्यच्, क्यङ् or यक् (or क्यष्) is a root by 3.1.32: पुत्रीय, पुत्रकाम्य, कण्डूय. */
    internal fun denominative(noun: String, affix: String, environments: Set<DerivationalEnvironment>): DerivationResult {
        // कण्डूञ् of the कण्ड्वादि gaṇa has an it of its own.
        val upadesha = if (affix != "यक्") noun else listOf(noun, noun + "ञ्", noun + "ङ्").firstOrNull { dev.panini.ganapatha.GanaPatha.isEligibleMember(35, it, emptySet()) } ?: noun
        val term = DerivationTerm("stem", noun, TermKind.PRATIPADIKA, upadesha = upadesha)
        val naming = NamadhatuStems.naming(noun, affix)
        val rule = naming ?: canonicalSutra(when (affix) { "क्यच्" -> "3.1.8"; "काम्यच्" -> "3.1.9"; "यक्" -> "3.1.27"; "क्यष्" -> "3.1.13"; else -> "3.1.11" })
        val initial = DerivationState(listOf(if (affix == "यक्") term.copy(kind = TermKind.DHATU) else term),
            samjnas = if (affix == "क्यच्") setOf(SamjnaAssignment(term.id, Samjna.KYAC)) else emptySet(), activeAdhikaras = setOf("6.4.1"),
            context = DerivationalContext(environments = environments, requestedSanadi = setOf(affix),
                requestedMeaning = naming?.meaning ?: when (affix) { "क्यङ्" -> DerivationalMeaning.ACARA; "क्यष्" -> DerivationalMeaning.BHAVA; else -> null }))
        require(rule.matches(initial)) { "${rule.sutra} does not give $affix after $noun." }
        val change = rule.apply(initial)
        val result = engine.derive(change.state.recordAppliedSutra(rule.sutra, false), DerivationConfig(validateFinalItProcessing = false))
        return DerivationResult(initial, result.final, listOf(DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope, rule.renderTrace(),
            initial, change.state, change.explanation)) + result.applications, result.events)
    }

    /** The state in which a kṛt affix is chosen, with the [words] the speaker puts before the root. */
    internal fun initialState(request: KrdantaDerivationRequest, words: KrtWords?): DerivationState =
        request.sanadiPratyayas.singleOrNull()?.takeIf { it in nominalSanadi }?.let { affix ->
            val stem = denominative(request.dhatu, affix, request.environments).final.surface
            val root = DerivationTerm("dhatu_1", stem, TermKind.DHATU, upadesha = stem, itStatus = dev.panini.shiksha.ItStatus.SET)
            DerivationState(listOf(root), samjnas = setOf(SamjnaAssignment(root.id, Samjna.DHATU)), activeAdhikaras = setOf("3.1.91", "6.4.1"),
                context = DerivationalContext(environments = request.environments + DerivationalEnvironment.ARDHADHATUKA, requestedMeaning = request.meaning,
                    requestedSanadi = setOf(affix), krtWords = words))
        } ?: buildInitialState(request, rootOf(request.dhatu, request.sanadiPratyayas)).let { it.copy(context = it.context.copy(krtWords = words)) }

    internal companion object {
        /** What makes a root of a noun and leaves one stem (3.1.8–3.1.13, 3.1.27). */
        val nominalSanadi = setOf("क्यच्", "काम्यच्", "क्यङ्", "यक्")
    }

    /** The derivation with [affix], one of those [rule] gives. */
    internal fun deriveGiven(request: KrdantaDerivationRequest, words: KrtWords, rule: dev.panini.ashtadhyayi.KrtAffixSutra, affix: String, form: String?): List<DerivationResult> {
        val first = initialState(request, words)
        // कि and किन् are like लिट् (3.2.171 लिट् च), so the root is doubled before them: पपि, जग्मि.
        val doubled = (rule.sutra == "3.2.171" || affix == "क्वसुँ") && first.context.requestedSanadi.isEmpty()
        val initial = if (!doubled) first else first.copy(context = first.context.copy(rupa = Rupa(lakara = dev.panini.core.Lakara.LIT)))
        val ask = dev.panini.ashtadhyayi.KrtAsk.of(first)
        val selection = object : DerivationSutra by rule {
            override fun matches(context: DerivationState) = true
            override fun apply(context: DerivationState) = rule.give(context, affix, ask, form)
        }
        // खश् and श are सार्वधातुक (3.4.113): the vikaraṇa comes in with them, before any guṇa of the root.
        val shit = affix in dev.panini.ashtadhyayi.shitKrt
        val bootstrap = sanadiFirst(request).map(::canonicalSutra) + selection +
            (if (shit) listOf("3.1.67", "3.1.69", "3.1.73", "3.1.77", "3.1.68", "2.4.75", "6.1.10") else if (doubled) listOf("6.1.8") /* 1.1.59: before the आ goes */ else if (affix == "क्त") listOf("1.1.26") else listOf("2.4.38")).map(::canonicalSutra)
        val state = if (shit) initial.copy(context = initial.context.copy(environments = initial.context.environments - DerivationalEnvironment.ARDHADHATUKA)) else initial
        return run(state, bootstrap, branching = affix == "क्तिच्") // 6.4.45 gives साति, सति and सन्ति.
    }

    /**
     * The upasargas and the upapada joined to a finished kṛt stem: every spelling, the usual one first, each with the optional sūtra that sets it apart. After उद्
     * 8.4.45 gives उन्नाय beside उद्नाय, and 8.4.63 उच्छ्राय beside उच्श्राय.
     */
    internal fun joinedWords(dhatu: String, upasargas: List<String>, upapada: String?, affix: String, final: DerivationState): List<Pair<String, String?>> {
        val root = findDhatu(dhatu)
        if (affix in zeroAffixes) return kvipJoined(listOfNotNull(upapada) + upasargas, final, root).let { if (upapada == null && upasargas.size == 1) spellings(upasargas.single(), it) else listOf(it to null) }
        val inner = joinedPrefixes(upasargas.takeLast(1), final, root).let { if (upasargas.isEmpty()) listOf(it to null) else spellings(upasargas.last(), it) }
        val prefixed = upasargas.dropLast(1).foldRight(inner) { outer, stems -> stems.flatMap { (stem, spelling) ->
            spellings(outer, SandhiEngine().joinPrefix(upasargaSurface(outer), stem, root)).map { (form, own) -> form to (own ?: spelling) } } }
        return prefixed.map { (stem, spelling) -> when {
            // स्वप्नज् and तृष्णज् are stems; the क् of 8.2.30 is only for a pada (स्वप्नक्, but स्वप्नजौ).
            affix == "नजिँङ्" -> stem.removeSuffix("क्") + "ज्"
            upapada == null -> stem
            else -> SandhiEngine().let { it.render(it.joinUpapada(upapada, stem, root, final.context.environments.filterTo(mutableSetOf()) { env -> env == DerivationalEnvironment.AHITA })) }
        } to spelling }
    }

    /** उद् is the one upasarga that ends in a stop. */
    private fun spellings(upasarga: String, joined: String): List<Pair<String, String?>> {
        if (upasarga != "उद्") return listOf(joined to null)
        val (rule, changed) = SandhiEngine().optionalSpelling(joined, at = 2) ?: return listOf(joined to null)
        return listOf(changed to rule, joined to null)
    }

    /** The affixes of which nothing is left (6.1.67 वेरपृक्तस्य). */
    private val zeroAffixes = setOf("क्विप्", "क्विन्", "ण्वि", "विट्", "ण्विन्", "विच्")

    /**
     * Where the prefix still stands apart from the stem, prefix sandhi applies here: उद् + हृत्य
     * gives उद्धृत्य. A prefix the derivation already merged (6.1.94, 6.1.91) is left as it is.
     */
    private fun joinedPrefixes(upasargas: List<String>, final: DerivationState, dhatu: Dhatu): String {
        val prefix = final.terms.firstOrNull()
        if (upasargas.size != 1 || prefix?.id != "upasarga_1" || final.terms.size < 2) return final.surface
        if (prefix.surface.isEmpty() || !final.surface.startsWith(prefix.surface)) return final.surface
        // प्र + ऊढ: a vowel after the prefix would be written into its last letter.
        val rest = if (final.terms[1].varnas.firstOrNull() is dev.panini.shiksha.Svara) final.terms.drop(1).flatMap { it.varnas }.toDevanagari() else final.surface.removePrefix(prefix.surface)
        if (rest.isEmpty()) return final.surface
        return SandhiEngine().joinPrefix(prefix.surface, rest, dhatu)
    }

    /**
     * The words before a क्विप् stem joined to it. The stem is no pada, so it is joined as it stands before a vowel ending (विद्युतौ,
     * उखास्रसौ), and the ending is taken off. 6.3.116 नहिवृतिवृषिव्यधिरुचिसहितनिषु क्वौ lengthens the vowel before these roots: नीवृत्, परीतत्.
     */
    private fun kvipJoined(before: List<String>, final: DerivationState, dhatu: Dhatu): String {
        val stem = final.terms.filter { it.id != "upasarga_1" }.joinToString("") { it.surface }.let { it.toVarnas().toDevanagari() }
        val ending = dev.panini.shiksha.Svara.AU
        val consonantal = stem.toVarnas().last() is dev.panini.shiksha.Vyanjana
        val open = if (consonantal) (stem.toVarnas() + ending).toDevanagari() else stem
        val joined = before.withIndex().toList().foldRight(open) { (index, word), right ->
            val left = upasargaSurface(word)
            val plain = if (dev.panini.core.Upasarga.fromUpadesha(word) != null) SandhiEngine().joinPrefix(left, right, dhatu)
                else SandhiEngine().let { it.render(it.joinUpapada(left, right, dhatu, final.context.environments.filterTo(mutableSetOf()) { env -> env == DerivationalEnvironment.CHANDAS && dhatu.derivationalSurface.removeSuffix("्") == "सन" })) }
            // The join keeps the word's sounds before a consonant, so its last vowel is still where it was: परि + नह् → परीणह्.
            val at = left.toVarnas().lastIndex
            val sounds = plain.toVarnas()
            val long = shortVowels[sounds.getOrNull(at)]
            if (index == before.lastIndex && long != null && dhatu.upadesha in dirghaBeforeKvi && left.toVarnas().last() == sounds[at])
                (sounds.take(at) + long + sounds.drop(at + 1)).toDevanagari() else plain
        }
        return if (consonantal) joined.toVarnas().dropLast(1).toDevanagari() else joined
    }

    private val shortVowels = mapOf<dev.panini.shiksha.Varna, dev.panini.shiksha.Varna>(dev.panini.shiksha.Svara.A to dev.panini.shiksha.Svara.AA, dev.panini.shiksha.Svara.I to dev.panini.shiksha.Svara.II,
        dev.panini.shiksha.Svara.U to dev.panini.shiksha.Svara.UU, dev.panini.shiksha.Svara.R to dev.panini.shiksha.Svara.RR)
    private val dirghaBeforeKvi = setOf("णहँ", "वृतुँ", "वृषुँ", "व्यधँ", "रुचँ", "षहँ", "तनुँ")

    /** आङ्'s ङ् is an it (1.3.3 हलन्त्यम्, 1.3.9 तस्य लोपः); the term keeps आङ् as its upadeśa, as 6.1.95 reads it. */
    private fun upasargaSurface(upadesha: String): String =
        if (dev.panini.core.Upasarga.fromUpadesha(upadesha) == dev.panini.core.Upasarga.ANG) "आ" else upadesha

    private fun sourceAffixSamjna(pratyaya: String): Samjna? = when (KrtAffix.fromUpadesha(pratyaya)) {
        KrtAffix.KTA -> Samjna.KTA
        KrtAffix.KTAVATU -> Samjna.KTAVATU
        KrtAffix.KTVA, KrtAffix.LYAP -> Samjna.KTVA
        KrtAffix.TUMUN -> Samjna.TUMUN
        KrtAffix.TAVYAT -> Samjna.TAVYA
        KrtAffix.ANIYAR -> Samjna.ANIYAR
        KrtAffix.NYAT -> Samjna.NYAT
        KrtAffix.YAT -> Samjna.YAT
        KrtAffix.NVUL -> Samjna.NVUL
        KrtAffix.TRC -> Samjna.TRC
        KrtAffix.GHAN -> Samjna.GHAN
        KrtAffix.AP -> Samjna.AP
        KrtAffix.KTIN -> Samjna.KTIN
        KrtAffix.LYUT -> Samjna.LYUT
        KrtAffix.IK -> Samjna.IK_PRATYAYA
        KrtAffix.KVIP -> Samjna.KVIP
        KrtAffix.KVASU -> Samjna.KVASU
        KrtAffix.KANAC -> Samjna.KANAC
        KrtAffix.KHAL -> Samjna.KHAL
        KrtAffix.SHATR -> Samjna.SATR
        KrtAffix.SHANAC -> Samjna.SANAC
        KrtAffix.NANG -> Samjna.NANG_PRATYAYA
        KrtAffix.NAN -> Samjna.NAN_PRATYAYA
        else -> null
    }

    /**
     * Every optional branch of the iṭ, aṅga and final-consonant stages (7.2.56, 6.4.18, 8.2.33): क्रमित्वा, क्रान्त्वा,
     * क्रन्त्वा; मूढ, मुग्ध.
     */
    fun deriveAll(request: KrdantaDerivationRequest): List<DerivationResult> =
        derive(request, branching = true)

    fun derive(request: KrdantaDerivationRequest): DerivationResult = derive(request, branching = false).single()

    private fun derive(asked: KrdantaDerivationRequest, branching: Boolean): List<DerivationResult> {
        // 3.1.25: a root of the tenth class has its own णिच् before any affix: चोरयत्, चोरित, चोरयितुम्.
        val request = if (asked.sanadiPratyayas.isEmpty() && findDhatu(asked.dhatu).gana == dev.panini.core.DhatuGana.CURADI)
            asked.copy(sanadiPratyayas = listOf(SanadiAffix.NIC.upadesha)) else asked
        require(request.sanadiPratyayas.all { SanadiAffix.fromUpadesha(it) in setOf(SanadiAffix.NIC, SanadiAffix.SAN, SanadiAffix.YANG) } || request.sanadiPratyayas == listOf(SanadiAffix.YAK.upadesha) || NamadhatuStems.isNoun(request.dhatu, request.sanadiPratyayas)) {
            "Unsupported sanādi pratyaya in kṛdanta derivation: ${request.sanadiPratyayas.joinToString()}"
        }
        require(request.sanadiPratyayas.distinct().size == request.sanadiPratyayas.size) {
            "A sanādi affix may be introduced only once in one kṛdanta request."
        }
        val entry = rootOf(request.dhatu, request.sanadiPratyayas)
        val initial = buildInitialState(request, entry)
        val selection = canonicalSelectionSutra(request)
        require(selection.matches(initial)) {
            "Canonical sutra ${selection.sutra} cannot select ${request.samjna} for ${request.dhatu}."
        }
        val bootstrap = buildList {
            addAll(sanadiFirst(request).map(::canonicalSutra))
            add(selection)
            // 1.1.59: the root is doubled before कानच् takes its vowel away or makes it a semivowel: चक्राण, चिक्यान.
            if (request.samjna == Samjna.KANAC) add(canonicalSutra("6.1.8"))
            if (request.samjna == Samjna.GHAN || request.samjna == Samjna.AP) add(canonicalSutra("2.4.38"))
            if (request.samjna == Samjna.KVIP && dev.panini.ashtadhyayi.vartika.VartikaSetting.on) {
                add(canonicalSutra("vartika:3.2.178:dve")); add(canonicalSutra("vartika:3.2.178:dirgha"))
            }
            if (request.samjna == Samjna.KTA || request.samjna == Samjna.KTAVATU) {
                add(canonicalSutra("1.1.26"))
            }
            // They are सार्वधातुक, so the sign of the root's class comes in with them, before any guṇa: दीव्यत्, सुन्वत्, रुन्धत्.
            // Before the शतृ of लृट् there is स्य instead (3.1.33).
            if (request.future) add(canonicalSutra("3.1.33"))
            else if (request.samjna == Samjna.SATR || request.samjna == Samjna.SANAC) addAll(listOf("3.1.28", "3.1.29", "3.1.30", "3.1.67", "3.1.74", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81", "3.1.68").map(::canonicalSutra))
            if (request.samjna == Samjna.KTVA && !request.upasarga.isNullOrBlank()) {
                // In the Veda 7.1.38 has its choice first: परिधापयित्वा.
                if (DerivationalEnvironment.CHANDAS !in request.environments) add(canonicalSutra("7.1.37"))
                add(canonicalSutra("6.1.71"))
            }
        }
        return run(initial, bootstrap, branching)
    }

    /**
     * The requested affix is introduced by its own sūtra (with 1.1.26, 7.1.37 where they belong); the engine then runs
     * to a fixed point. Optional rules branch only when every form is asked for; the doubling and nasal options of
     * 8.4.46, 8.4.47 and 8.4.57 are spelling variants and are left out.
     */
    private fun run(initial: DerivationState, bootstrap: List<DerivationSutra>, branching: Boolean): List<DerivationResult> {
        var state = initial
        val applications = mutableListOf<DerivationApplication>()
        bootstrap.forEach { sutra ->
            if (!sutra.matches(state)) return@forEach
            val change = sutra.apply(state)
            require(change.applied && change.state != state) { "Bootstrap sūtra ${sutra.sutra} did not perform an operation." }
            applications += DerivationApplication(sutra.sutra, sutra.role, sutra.action, sutra.scope, sutra.renderTrace(),
                state, change.state, change.explanation)
            state = change.state.recordAppliedSutra(sutra.sutra, sutra.advancesTripadiFrontier && change.advancesTripadiFrontier)
        }
        val meant = applications.flatMap { it.delta.addedTerms }.filter { it.kind == TermKind.PRATYAYA }.map { it.upadesha }.toSet()
        state = state.copy(context = state.context.copy(requestedKrt = meant, krtWords = null))
        val config = DerivationConfig(validateFinalItProcessing = false)
        val kvip = meant.any { it in zeroAffixes }
        val results = if (branching) engine.deriveAll(state, config).filter { result ->
            result.applications.none { it.sutra in phoneticOptions }
        } else listOf(engine.derive(state, config))
        return results.map { if (kvip) beforeTripadi(it) else it }.map { result ->
            val final = result.final.copy(stage = DerivationStage.FINAL).requireCompleteItProcessing()
            DerivationResult(initial, final, applications + result.applications, result.events, svaraResult = result.svaraResult)
        }.distinctBy { it.final.surface to it.applications.map(DerivationApplication::sutra) }
    }

    /**
     * A क्विप् stem is no pada yet, and nothing stands after it: युज्, विश्, प्राश्, as युजौ and विशौ show. The word-final changes of the
     * tripādī (युक्, विट्) come only with its सुप्, so the stem is taken before them.
     */
    private fun beforeTripadi(result: DerivationResult): DerivationResult {
        val at = result.applications.indexOfFirst { application -> listOf("8.2.", "8.3.", "8.4.").any(application.sutra::startsWith) }
        return if (at < 0) result else result.copy(final = result.applications[at].before, applications = result.applications.take(at))
    }

    private val phoneticOptions = setOf("8.4.46", "8.4.47", "8.4.57")

    private fun canonicalSelectionSutra(request: KrdantaDerivationRequest): DerivationSutra = canonicalSutra(when (request.samjna) {
        Samjna.KTVA -> "3.4.21"
        Samjna.TUMUN -> "3.3.158"
        Samjna.TAVYA, Samjna.ANIYAR -> "3.1.96"
        Samjna.NYAT -> "3.1.124"
        Samjna.YAT -> "3.1.97"
        Samjna.KTA, Samjna.KTAVATU -> "3.2.102"
        Samjna.NVUL, Samjna.TRC -> "3.1.133"
        Samjna.GHAN -> "3.3.18"
        // अप्: 3.3.58 for the roots it names (ग्रह → ग्रह), otherwise 3.3.57 for ॠ- and उवर्ण-final roots (भू → भव).
        Samjna.AP -> if (canonicalSutra("3.3.58").matches(buildInitialState(request, rootOf(request.dhatu, request.sanadiPratyayas)))) "3.3.58" else "3.3.57"
        Samjna.KTIN -> "3.3.94"
        Samjna.LYUT -> "3.3.115"
        Samjna.KA -> "3.1.135"
        Samjna.NAMUL -> "3.4.22"
        Samjna.KHAL -> "3.3.126"
        Samjna.IK_PRATYAYA -> "vartika:3.3.108:ik-shtipau"
        // 3.2.178 is for a stated habit; otherwise any root takes क्विप् by 3.2.76.
        Samjna.KVIP -> if (request.meaning == DerivationalMeaning.TACCHILYA) "3.2.178" else "3.2.76"
        Samjna.NANG_PRATYAYA -> "3.3.90"
        Samjna.NAN_PRATYAYA -> "3.3.91"
        Samjna.KVASU -> "3.2.107"
        Samjna.KANAC -> "3.2.106"
        Samjna.SATR, Samjna.SANAC -> if (request.future) "3.3.14" else "3.2.124"
        else -> error("Unsupported Kṛdanta request: ${request.samjna}")
    })

    private fun canonicalSutra(number: String) = Ashtadhyayi.requireExecutable(number)

    /** The root [dhatu], or the noun that [sanadi] makes one (3.1.8–3.1.25). */
    private fun rootOf(dhatu: String, sanadi: List<String>): Dhatu =
        if (NamadhatuStems.isNoun(dhatu, sanadi)) Dhatu("नाम.$dhatu", 0, dhatu, dhatu, "", "", "", dev.panini.core.DhatuGana.BHVADI, itStatus = dev.panini.shiksha.ItStatus.SET) else findDhatu(dhatu)

    /** A Dhātupāṭha id such as 04.0067 names one root exactly; a surface may name several. */
    private fun findDhatu(dhatu: String): Dhatu {
        DhatuPatha.find(dhatu)?.let { return it }
        val candidates = DhatuPatha.preferRoots(DhatuPatha.all.filter { it.matchesSurface(dhatu) })
        return candidates.firstOrNull { it.preferredForSourceDerivation }
            ?: candidates.firstOrNull { it.derivationalSurface.removeSuffix("्") == dhatu.removeSuffix("्") }
            ?: candidates.firstOrNull()
            // असु, कण्डू: a root of 3.1.27 stands in the Gaṇapāṭha only.
            ?: dev.panini.ganapatha.KandvadiRoots.find(dhatu)?.let { Dhatu("यक्.${it.upadesha}", 0, it.upadesha, dhatu, it.artha, it.artha, it.english, dev.panini.core.DhatuGana.BHVADI,
                itStatus = dev.panini.shiksha.ItStatus.SET) }
            ?: throw IllegalArgumentException("Unknown dhātu in kṛdanta derivation: $dhatu")
    }

    private fun Dhatu.matchesSurface(value: String): Boolean {
        val normalized = value.removeSuffix("्")
        return sequenceOf(upadesha, derivationalSurface, sourceSurface).any {
            it == value || it.removeSuffix("्") == normalized
        }
    }

    private fun buildInitialState(request: KrdantaDerivationRequest, entry: Dhatu): DerivationState {
        val terms = mutableListOf<DerivationTerm>()
        val samjnas = mutableSetOf<SamjnaAssignment>()
        request.upasarga?.takeIf(String::isNotBlank)?.let { value ->
            val term = DerivationTerm("upasarga_1", upasargaSurface(value), TermKind.PRATIPADIKA, upadesha = value)
            terms += term
            samjnas += SamjnaAssignment(term.id, Samjna.UPASARGA)
        }
        // The selected lexicon entry supplies the marker-free derivational root;
        // source upadeśas such as चिञ् must not retain their it letters here.
        val lexicalSurface = entry.derivationalSurface
        // An adanta curādi upadeśa (कथ, गण) keeps its final अ, which 6.4.48 deletes before णिच्.
        val adanta = entry.gana == dev.panini.core.DhatuGana.CURADI &&
            entry.upadesha.toVarnas().lastOrNull() == dev.panini.shiksha.Svara.A
        // कण्डूय, असूय: with यक् the root of 3.1.27 is a new one (3.1.32), and the kṛt affix is put after that.
        val noun = NamadhatuStems.isNoun(request.dhatu, request.sanadiPratyayas)
        val ofNi = noun && request.sanadiPratyayas.single() in setOf("णिच्", "णिङ्")
        val surface = if (ofNi) request.dhatu else if (noun) denominative(request.dhatu, request.sanadiPratyayas.single(), request.environments).final.surface
            else if (request.sanadiPratyayas == listOf(SanadiAffix.YAK.upadesha)) denominative(request.dhatu, SanadiAffix.YAK.upadesha, request.environments).final.surface
            else if (!adanta && lexicalSurface.lastOrNull()?.let(Varnamala::isConsonant) == true) "$lexicalSurface्" else lexicalSurface
        val dhatu = DerivationTerm("dhatu_1", surface, TermKind.DHATU, upadesha = surface, itStatus = entry.itStatus, gana = entry.gana, blocksNicGuna = entry.blocksNicGuna,
            sourceDhatuId = entry.id.takeIf { it.first().isDigit() }, sourceDhatuKrama = entry.krama.takeIf { it > 0 })
        val ni = if (ofNi) NamadhatuStems.withNic(request.dhatu, request.environments).final else null
        if (ni != null) terms += NamadhatuStems.terms(ni) else terms += dhatu
        samjnas += SamjnaAssignment(dhatu.id, Samjna.DHATU)
        samjnas += SamjnaAssignment(dhatu.id, request.samjna)
        if (!ofNi && request.sanadiPratyayas.any { SanadiAffix.fromUpadesha(it) == SanadiAffix.NIC }) {
            samjnas += SamjnaAssignment(dhatu.id, Samjna.NIC)
        }
        return DerivationState(
            terms = terms,
            samjnas = samjnas,
            activeAdhikaras = setOf("3.1.91", "6.4.1"),
            appliedSutras = ni?.appliedSutras?.filter { it < "8.2" }.orEmpty(),
            stage = DerivationStage.INITIAL,
            // शतृ and शानच् stand for लट् and are sārvadhātuka (3.4.113). In place of लृट् they have स्य before them, which the root meets, and it is ārdhadhātuka (3.4.114).
            context = DerivationalContext(environments = setOfNotNull(DerivationalEnvironment.ARDHADHATUKA.takeIf { request.future || request.samjna != Samjna.SATR && request.samjna != Samjna.SANAC }) + request.environments, requestedMeaning = request.meaning,
                requestedSanadi = request.sanadiPratyayas.filter { it != "णिच्" }.toSet(),
                // क्वसु stands for लिट् (3.2.107), so the root is doubled as before लिट् (6.1.8).
                rupa = if (request.samjna == Samjna.KVASU || request.samjna == Samjna.KANAC) dev.panini.derivation.Rupa(lakara = dev.panini.core.Lakara.LIT) else if (request.samjna == Samjna.SATR || request.samjna == Samjna.SANAC) dev.panini.derivation.Rupa(lakara = if (request.future) dev.panini.core.Lakara.LRT else dev.panini.core.Lakara.LAT, prayoga = request.prayoga)
                else dev.panini.derivation.Rupa()),
        )
    }
}
