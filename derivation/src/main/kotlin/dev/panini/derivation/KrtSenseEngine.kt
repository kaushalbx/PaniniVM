package dev.panini.derivation

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.KrtAffixSutra
import dev.panini.ashtadhyayi.adhyaya3.pada1.VasarupoStriyamSutra
import dev.panini.ashtadhyayi.adhyaya3.pada4.KashadishuSutra
import dev.panini.ashtadhyayi.adhyaya6.pada3.ArurDvisadAjantasyaMumSutra
import dev.panini.ashtadhyayi.adhyaya6.pada3.KhityAnavyayasyaSutra
import dev.panini.ashtadhyayi.adhyaya6.pada3.UpasargasyaGhanyAmanusyeSutra
import dev.panini.core.SamasaType
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/** A root, the words before it, and the sense the kṛt word is to have. All of it is stated; nothing is read from a form. */
data class KrtSenseRequest(
    val dhatu: String,
    val meaning: DerivationalMeaning,
    /** The word before the root that is no upasarga, as a stem: कुम्भ in कुम्भकार. */
    val upapada: String? = null,
    val relation: UpapadaRelation? = null,
    val upasargas: List<String> = emptyList(),
    /** The root has णिच्. */
    val nic: Boolean = false,
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /** सन् or यङ् after the root, or क्यच्, काम्यच्, क्यङ् or यक् after a noun given as [dhatu] (पुत्रीया). */
    val sanadi: String? = null,
    /** The word before the upapada: ईषत् in ईषदाढ्यंकर. */
    val outer: String? = null,
    /** The affix the word has, where a sūtra leaves the words to usage (दृश्यन्ते, बहुलम्). Only forms with it are given. */
    val affix: String? = null,
)

/** One word: its stem, the sūtra that gave the affix, and the affix. [spelling] is the optional sūtra at the join that this form has and the next one lacks (उन्नाय, उद्नाय). */
data class KrtSenseForm(val stem: String, val sutra: String, val affix: String, val derivation: DerivationResult, val spelling: String? = null,
    /** 3.4.46: the root that the finite verb beside the word must have: जीवनाशं नश्यति. */
    val anuprayoga: String? = null)

/**
 * The sūtras of 3.2 and 3.3 pick the affix from the root, the words before it and the sense. A sūtra that names the root or the words keeps the
 * general one away, unless it is optional (विभाषा); several that name the same root each give a form (जिष्णु, जयिन्, जित्वर).
 */
class KrtSenseEngine(private val krdanta: KrdantaEngine = KrdantaEngine()) {
    private data class Affix(val sutra: String, val upadesha: String, val upapadaForm: String?, val ready: Boolean = false, val apart: Boolean = false, val derive: () -> List<DerivationResult>)

    fun deriveAll(request: KrtSenseRequest): List<KrtSenseForm> {
        require(DerivationalEnvironment.YAD_ANAKANKSHA !in request.environments || request.meaning != DerivationalMeaning.SAHAKRIYA) { "3.4.23 allows no क्त्वा or णमुल् with यद् when nothing more is expected." }
        require((request.upapada == null) == (request.relation == null)) { "An upapada is stated with its relation to the root." }
        return affixes(request).filter { request.affix == null || it.upadesha == request.affix }.ifEmpty { error("No sūtra gives ${request.affix} here: $request") }.flatMap { affix -> affix.derive().flatMap { result ->
            joined(request, affix, result).map { (stem, spelling) -> KrtSenseForm(stem, affix.sutra, affix.upadesha, result, spelling, KashadishuSutra.followedBy(affix.sutra, request.dhatu)) } }
        }.distinctBy { it.stem }
    }

    private fun affixes(request: KrtSenseRequest): List<Affix> {
        val words = KrtWords(request.upapada, request.relation, request.upasargas, request.outer, request.affix)
        val state = krdanta.initialState(plain(request, Samjna.DHATU), words)
        val named = teaching.filter { it.matches(state) }
        val special = named.filter { !it.general }.let { given -> given.filter { rule -> given.none { rule.sutra in it.bars || it !== rule && "*" in it.bars } } }
        val chosen = special.flatMap { given(request, it, words, state) }
        // 3.1.94: the general affix the speaker states is not kept away by one of another shape: क्षेपक beside क्षिप.
        if (request.affix != null && chosen.none { it.upadesha == request.affix }) {
            val open = (named.filter { it.general }.flatMap { given(request, it, words, state) } + general(request))
                .filter { given -> given.upadesha == request.affix && special.all { VasarupoStriyamSutra.leaves(given.upadesha, it, request.meaning) } }
            if (open.isNotEmpty()) return open.distinctBy { it.upadesha }
        }
        val wide = if (special.all { rule -> dev.panini.ashtadhyayi.KrtAsk.of(state)?.let(rule::leavesGeneral) ?: rule.vibhasha }) named.filter { it.general }.flatMap { given(request, it, words, state) }.ifEmpty { general(request) } else emptyList()
        return (chosen + wide.filter { it.upadesha !in chosen.map(Affix::upadesha) }).ifEmpty { error("No sūtra gives a kṛt affix here: $request") }
    }

    private fun given(request: KrtSenseRequest, rule: KrtAffixSutra, words: KrtWords, state: DerivationState): List<Affix> {
        val action = action(request)
        if (rule.sutra == "3.3.19" && action != null) return listOf(action) // 3.3.56–3.3.58 and 3.3.90 are exceptions to 3.3.19 too: कर, यज्ञ
        val ask = requireNotNull(dev.panini.ashtadhyayi.KrtAsk.of(state))
        val form = rule.upapadaForm(ask)
        rule.readyForms(ask).takeIf { it.isNotEmpty() }?.let { words -> return words.map { word -> Affix(rule.sutra, rule.affixes.first(), form, ready = true) { listOf(readyMade(state, rule, word)) } } }
        return rule.affixesFor(ask).flatMap { affix -> rule.rootForms(ask, affix).map { root -> Affix(rule.sutra, affix, form, apart = request.upapada != null && rule.staysApart(affix)) {
            krdanta.deriveGiven(plain(request, Samjna.DHATU), words, rule, affix, root) } } }
    }

    /** The affix of a sense when no sūtra names the root: the older rules, asked for by the name of their affix. */
    private fun general(request: KrtSenseRequest): List<Affix> = when (request.meaning) {
        // 3.2.76 gives क्विप् after any upapada, when that is the affix stated: शास्त्रकृत्, मित्रशिस्.
        DerivationalMeaning.KARTR -> if (request.affix == "क" && request.upapada == null && Ashtadhyayi.requireExecutable("3.1.135").matches(krdanta.initialState(plain(request, Samjna.KA), null)))
            listOf(named(request, "3.1.135", "क", Samjna.KA)) // क्षिप, बुध, ज्ञ
        else if (request.affix == "क्विप्") listOf(named(request, "3.2.76", "क्विप्", Samjna.KVIP)) else if (request.upapada != null) emptyList() else listOf(named(request, "3.1.133", "ण्वुल्", Samjna.NVUL), named(request, "3.1.133", "तृच्", Samjna.TRC))
        // 3.4.21, and 3.4.22 for an act done again and again (भोजं भोजं व्रजति).
        DerivationalMeaning.SAHAKRIYA -> if (request.upapada != null) emptyList() else if (DerivationalEnvironment.ABHIKSHNYA in request.environments)
            listOf(named(request, "3.4.22", "णमुल्", Samjna.NAMUL), named(request, "3.4.22", "क्त्वा", Samjna.KTVA)) else listOf(named(request, "3.4.21", "क्त्वा", Samjna.KTVA))
        // 3.1.97 and 3.1.124 divide the roots between them; तव्यत् and अनीयर् (3.1.96) stand beside them by 3.1.94 and come when stated.
        DerivationalMeaning.KRTYA -> when {
            request.affix == "तव्यत्" -> listOf(named(request, "3.1.96", "तव्यत्", Samjna.TAVYA))
            request.affix == "अनीयर्" -> listOf(named(request, "3.1.96", "अनीयर्", Samjna.ANIYAR))
            vowelFinal(request) -> listOf(named(request, "3.1.97", "यत्", Samjna.YAT))
            else -> listOf(named(request, "3.1.124", "ण्यत्", Samjna.NYAT))
        }
        DerivationalMeaning.BHAVA -> listOf(action(request) ?: named(request, "3.3.18", "घञ्", Samjna.GHAN))
        DerivationalMeaning.STRI_BHAVA -> listOf(named(request, "3.3.94", "क्तिन्", Samjna.KTIN))
        DerivationalMeaning.KRCCHRAKRCCHRA -> listOf(named(request, "3.3.126", "खल्", Samjna.KHAL))
        else -> emptyList()
    }

    /** 3.1.97 अचो यत्, but 3.1.124 ऋहलोर्ण्यत् for ऋ and ॠ. */
    private fun vowelFinal(request: KrtSenseRequest) = request.nic || request.sanadi != null ||
        krdanta.initialState(plain(request, Samjna.DHATU), null).terms.first { it.kind == dev.panini.derivation.TermKind.DHATU }.varnas.last().let { it is Svara && it != Svara.R && it != Svara.RR }

    /** नङ्, नन् and अप् of 3.3.57, 3.3.58, 3.3.90, 3.3.91 for the roots they name. */
    private fun action(request: KrtSenseRequest): Affix? = listOf(
        Triple("3.3.90", "नङ्", Samjna.NANG_PRATYAYA), Triple("3.3.91", "नन्", Samjna.NAN_PRATYAYA), Triple("3.3.58", "अप्", Samjna.AP), Triple("3.3.57", "अप्", Samjna.AP),
    ).firstOrNull { (number, _, samjna) -> !request.nic && request.sanadi == null && Ashtadhyayi.requireExecutable(number).matches(krdanta.initialState(plain(request, samjna), null)) }
        ?.let { (number, affix, samjna) -> named(request, number, affix, samjna) }

    private fun named(request: KrtSenseRequest, sutra: String, affix: String, samjna: Samjna) = Affix(sutra, affix, null, false) { listOf(krdanta.derive(plain(request, samjna))) }

    private fun plain(request: KrtSenseRequest, samjna: Samjna) = KrdantaDerivationRequest(request.dhatu, samjna, request.upasargas.lastOrNull(),
        listOfNotNull("णिच्".takeIf { request.nic }, request.sanadi), request.meaning, request.environments)

    /** A word that [rule] gives as it stands. */
    private fun readyMade(state: DerivationState, rule: KrtAffixSutra, word: String): DerivationResult {
        val final = DerivationState(listOf(DerivationTerm("stem", word, TermKind.PRATIPADIKA, upadesha = word, createdBySutra = rule.sutra)), context = state.context).recordAppliedSutra(rule.sutra, false)
        return DerivationResult(state, final, listOf(DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope, rule.renderTrace(), state, final,
            "${rule.sutra} gives $word ready-made.")), emptyList())
    }

    private fun joined(request: KrtSenseRequest, affix: Affix, result: DerivationResult): List<Pair<String, String?>> {
        if (affix.ready) return listOf(result.final.surface to null)
        // 2.2.20 and 2.2.21 leave the upapada a word of its own here: अलं कृत्वा, अग्रे भोजम्.
        if (affix.apart) return joined(request.copy(upapada = null, relation = null), affix.copy(apart = false), result).map { (stem, spelling) ->
            SandhiEngine().join(requireNotNull(request.upapada), stem).final.terms.filter { it.surface.isNotEmpty() }.joinToString(" ") { it.surface } to spelling }
        val before = request.upapada?.let { affix.upapadaForm ?: upapadaBefore(it, affix.upadesha) }
        val long = request.upasargas.singleOrNull()?.takeIf { before == null && teaching.any { rule -> rule.sutra == affix.sutra && rule.longUpasarga } }?.let(::lengthened)
        val stems = if (request.sanadi in KrdantaEngine.nominalSanadi) listOf(result.final.surface to null) else if (long != null) krdanta.joinedWords(request.dhatu, emptyList(), long, affix.upadesha,
                result.final.copy(terms = result.final.terms.filterNot { SamjnaAssignment(it.id, Samjna.UPASARGA) in result.final.samjnas }))
            else krdanta.joinedWords(request.dhatu, request.upasargas, before, affix.upadesha, result.final)
        // The stem of क्वसु ends in स्, whatever the pause makes of it: उपसेदिवस्.
        if (affix.upadesha == "क्वसुँ") return stems.map { (stem, spelling) -> stem.removeSuffix("र्").removeSuffix("ः").removeSuffix("स्") + "स्" to spelling }
        return stems.map { (stem, spelling) -> finished(request, affix, stem) to spelling }
    }

    private fun finished(request: KrtSenseRequest, affix: Affix, stem: String): String {
        val feminine = request.meaning == DerivationalMeaning.STRI_BHAVA && stem.toVarnas().last() == Svara.A
        if (request.outer != null) return SandhiEngine().let { it.render(it.joinSamasaMembers(request.outer, stem)) }
        // णच् and इनुण् are never without अञ् (5.4.14) and अण् (5.4.15): व्यावक्रोशी, सांराविण.
        if (affix.sutra == "3.3.43" || affix.sutra == "3.3.44") {
            val whole = TaddhitaEngine().deriveAll(TaddhitaDerivationRequest(stem, request.meaning, emptySet(), setOf(if (affix.sutra == "3.3.43") "णच्" else "इनुण्"))).first().final.surface
            return if (affix.sutra == "3.3.44") whole else StriPratyayaEngine().derive(StriPratyayaRequest(whole, Samjna.NIP, sourceSuffixUpadeshas = setOf("अञ्"))).final.surface
        }
        // The feminine action nouns in अ take टाप् (4.1.4): इच्छा, कारणा; with 7.3.44 शायिका.
        return if (feminine) StriPratyayaEngine().derive(StriPratyayaRequest(stem, Samjna.TAP, sourceSuffixUpadeshas = setOf(affix.upadesha))).final.surface else stem
    }

    /** 6.3.122 before a word in घञ्: नीवार, प्रावार. */
    private fun lengthened(upasarga: String): String {
        val context = SamasaRuleContext(listOf(SamasaPada(upasarga, samjnas = setOf(Samjna.UPASARGA)), SamasaPada("", morphologicalFeatures = setOf(SamasaMorphologicalFeature.GHAN_DERIVED))),
            SamasaType.UPAPADA_TATPURUSA, semanticRelations = setOf(dev.panini.analysis.SamasaSemanticRelation.NON_ANIMATE_REFERENT))
        return (UpasargasyaGhanyAmanusyeSutra.apply(context) as SamasaRuleResult.Formed).memberEdits.getValue(0)
    }

    /** 6.3.66 and 6.3.67 before a word in a खित् affix: नासिकंधय, प्रियंवद. */
    private fun upapadaBefore(upapada: String, affix: String): String {
        if (!affix.startsWith("ख")) return upapada
        val khit = SamasaPada("", morphologicalFeatures = setOf(SamasaMorphologicalFeature.KHIT_DERIVED))
        return listOf(KhityAnavyayasyaSutra, ArurDvisadAjantasyaMumSutra).fold(upapada) { word, rule ->
            val context = SamasaRuleContext(listOf(SamasaPada(word), khit), SamasaType.UPAPADA_TATPURUSA)
            if (rule.matches(context)) (rule.apply(context) as SamasaRuleResult.Formed).memberEdits.getValue(0) else word
        }
    }

    private companion object {
        val teaching: List<KrtAffixSutra> by lazy { Ashtadhyayi.executableSutras.filterIsInstance<KrtAffixSutra>() }
    }
}
