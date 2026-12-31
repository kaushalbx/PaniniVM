package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.saidWithMang
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.TaddhitaAffix
import dev.panini.core.TingAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.vyakaranam.ast.Vikarana
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.lastVarna
import dev.panini.shiksha.replaceLastVarna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.ashtadhyayi.adhyaya6.pada4.upasargaWaitsForLyap
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.1.87: a/ā + ac -> guṇa. */
object AdGunaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.87",
    text = "आद्गुणः",
    hindiExplanation = "अ या आ के बाद अच् आए तो पूर्व और पर के स्थान पर एक गुणादेश होता है।",
    type = SutraType.UTSARGA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610087,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.POST_RUTVA,
    blocks = setOf("6.1.77"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // Before चङ् the root is doubled first (6.1.11, 1.1.59): अदधत्, not अधत्.
        if (context.terms.any { it.upadesha == "चङ्" } && context.terms.none { it.id == "abhyasa" }) return false
        if (context.stage == DerivationStage.INITIAL || context.stage == DerivationStage.PRATYAYA_SELECTED) return false
        if (utvaTarget(context) != null) return true
        if (context.terms.size < 2) return false
        if (context.effectiveContext.rupa.lakara == Lakara.LOT && context.terms.last().hasCurrentAffix(TingAffix.JHI)) return false
        val engine = Ashtadhyayi.pratyaharaEngine
        return context.terms.indices.any { index ->
            if (index == context.terms.lastIndex) return@any false
            val leftTerm = context.terms[index]
            val rightTerm = context.terms[index + 1]
            if (rightTerm.upadesha == "इट्" && rightTerm.varnas.lastOrNull() == Vyanjana.TTA) return@any false
            if (abhyasaWaits(context, leftTerm)) return@any false
            if (leftToOthers(context, rightTerm)) return@any false
            if (VrddhirEciSutra.isNumeralPair(leftTerm, rightTerm)) return@any false
            if (context.upasargaWaitsForLyap(leftTerm)) return@any false
            // The अट् or आट् of लङ् comes before यक् joins the ending: ऐज्येताम्.
            if (leftTerm.upadesha == "यक्" && context.effectiveContext.rupa.lakara == Lakara.LANG && !context.saidWithMang() && context.allEffectiveTerms.none { it.id == "at-agama" }) return@any false
            // An upasarga with a root in अ or आ is 6.1.101: प्रात्य.
            if (leftTerm.id == "upasarga_1" && rightTerm.varnas.firstOrNull() in setOf(Svara.A, Svara.AA)) return@any false
            // वह् with संप्रसारण still has its ह् to become ढ् (8.2.31), so the upasarga joins the finished word: उपोढ, and प्रौढ by the vārttika on 6.1.89.
            if (leftTerm.id == "upasarga_1" && rightTerm.kind == TermKind.DHATU && rightTerm.sourceDhatuId == "01.1159" && rightTerm.varnas.firstOrNull() in setOf(Svara.U, Svara.UU)) return@any false
            // 6.1.90 is the rule for आट्: ऐरिरत्.
            if (leftTerm.upadesha == "आट्" && leftTerm.createdBySutra == "6.4.72") return@any false
            // आ + the अ of शप् is 6.1.101: गाते of गाङ्.
            if (leftTerm.kind == TermKind.DHATU && leftTerm.varnas.lastOrNull() == Svara.AA && (rightTerm.id == "shap" || rightTerm.id == "let-at-agama")) return@any false
            // आम् joins its root only after 2.4.81 has deleted the लिट् after it: बुभूषा + आम् is then 6.1.101.
            if (rightTerm.upadesha == "आम्" && index + 1 != context.terms.lastIndex) return@any false
            // A prakṛtibhāva (6.1.125, 6.1.128) keeps both vowels at this boundary.
            if (context.isBlockedAtBoundary(sutra, leftTerm.id, rightTerm.id)) return@any false
            val isTaddhita = "4.1.76" in context.activeAdhikaras ||
                TaddhitaAffix.entries.any(rightTerm::hasCurrentAffix)
            // प्र + इमन्: 6.4.163 keeps the अ of a stem of one vowel, and it joins here: प्रेमन्.
            if (isTaddhita && !context.isBlockedAtBoundary("6.4.148", leftTerm.id, rightTerm.id)) return@any false
            val right = rightTerm.varnas.firstOrNull() ?: return@any false
            val leftVarnas = leftTerm.varnas
            val isA = leftVarnas.lastOrNull() in setOf(Svara.A, Svara.AA)
            val previousEndsInEc = index > 0 && !context.isSentence && context.terms[index - 1].varnas.lastOrNull()?.let {
                engine.contains(Pratyahara.EC, it)
            } == true
            val isFutureSya = leftTerm.kind == TermKind.PRATYAYA && leftTerm.upadesha == Vikarana.SYA.upadesha &&
                context.effectiveContext.rupa.lakara in setOf(Lakara.LRT, Lakara.LRNG)
            val isAdadiShap = leftTerm.id == "shap" && context.terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.ADADI }
            !isAdadiShap && (!previousEndsInEc || isFutureSya || leftTerm.id == "shyan" || leftTerm.upadesha == "यक्") &&
                (leftTerm.kind == TermKind.PRATIPADIKA || leftVarnas.getOrNull(leftVarnas.lastIndex - 1) != Vyanjana.NA) &&
                isA && engine.contains(Pratyahara.AC, right)
        }
    }

    /** In a sentence a word in अ, आ or an एच् belongs to 6.1.101 or 6.1.88, whichever boundary it stands at. */
    private fun leftToOthers(context: DerivationState, right: dev.panini.derivation.DerivationTerm): Boolean = context.isSentence &&
        right.varnas.firstOrNull()?.let { it == Svara.A || Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, it) || it == Svara.AA } == true

    /**
     * The vowel of a लिट् abhyāsa meets the root only once the root has its final form: ऋ + णल् first takes vṛddhi
     * (7.2.115) or guṇa (7.4.11), and 3.4.82 has not yet replaced तिप् by णल् while the parasmaipada ending is unsubstituted.
     */
    private fun abhyasaWaits(context: DerivationState, left: dev.panini.derivation.DerivationTerm): Boolean {
        if (left.id != "abhyasa" || context.effectiveContext.rupa.lakara != Lakara.LIT) return false
        if (dev.panini.ashtadhyayi.adhyaya7.pada4.RcchatyrtamSutra.target(context) != null) return true
        val ending = context.terms.lastOrNull() ?: return true
        return ending.id == "lit" || ending.kind != TermKind.PRATYAYA ||
            (ending.upadesha in parasmaipadaTin && "3.4.82" !in context.appliedSutras)
    }

    private val parasmaipadaTin = setOf("तिप्", "तस्", "झि", "सिप्", "थस्", "थ", "मिप्", "वस्", "मस्")

    /** Rules that leave an उ right after अ inside one term: रुँ → उ (6.1.113, 6.1.114) and षष् → षउ (6.3.109-v1). */
    private val utvaSources = setOf("6.1.113", "6.1.114", "6.3.109-v1", "vartika:6.3.109:dhasu")

    /** The term that holds such an अउ. In a long numeral it may wait while the other members (another त्रयस्, 8.2.7) take their turn. */
    private fun utvaTarget(context: DerivationState): dev.panini.derivation.DerivationTerm? {
        val last = context.substitutions.lastOrNull()?.takeIf { it.sutra in utvaSources }?.targetId
        return context.terms.firstOrNull { term ->
            term.varnas.takeLast(2) == listOf(Svara.A, Svara.U) && (term.id == last ||
                context.samjnas.any { it.targetId == term.id && it.samjna == dev.panini.shiksha.Samjna.SANKHYA } &&
                context.substitutions.any { it.targetId == term.id && it.sutra in utvaSources })
        }
    }

    override fun apply(context: DerivationState): DerivationChange {
        utvaTarget(context)?.let { target ->
            return DerivationChange(
                state = context.replaceTermVarnaRange(target.id, target.varnas.size - 2, 2,
                    listOf(Svara.O), annotationSources = mapOf(0 to 0), sutra = sutra)
                    .copy(stage = DerivationStage.PADA_FORMED),
                explanation = "6.1.87: Guṇa substitution ओ for अ + उ (from रुँ, or the उ of षष् before दश)."
            )
        }
        val terms = context.terms
        val index = terms.indices.first { position ->
            position < terms.lastIndex &&
                terms[position].varnas.lastOrNull() in setOf(Svara.A, Svara.AA) &&
                !(terms[position].id == "upasarga_1" && terms[position + 1].varnas.firstOrNull() in setOf(Svara.A, Svara.AA)) &&
                !abhyasaWaits(context, terms[position]) &&
                !leftToOthers(context, terms[position + 1]) &&
                !(context.isSentence && context.isBlockedAtBoundary(sutra, terms[position].id, terms[position + 1].id)) &&
                !VrddhirEciSutra.isNumeralPair(terms[position], terms[position + 1]) &&
                !(terms[position].upadesha == "आट्" && terms[position].createdBySutra == "6.4.72") &&
                !(terms[position + 1].upadesha == "आम्" && position + 1 != terms.lastIndex) &&
                !(terms[position].id == "shap" && terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.ADADI }) &&
                !(terms[position + 1].upadesha == "इट्" && terms[position + 1].varnas.lastOrNull() == Vyanjana.TTA) &&
                (context.isBlockedAtBoundary("6.4.148", terms[position].id, terms[position + 1].id) || !("4.1.76" in context.activeAdhikaras ||
                    TaddhitaAffix.entries.any(terms[position + 1]::hasCurrentAffix))) &&
                (terms[position].kind == TermKind.PRATIPADIKA ||
                    terms[position].varnas.let { it.getOrNull(it.lastIndex - 1) != Vyanjana.NA }) &&
                (position == 0 || context.isSentence ||
                    terms[position - 1].varnas.lastOrNull()?.let {
                        !Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, it)
                    } != false ||
                    terms[position].id == "shyan" || terms[position].upadesha == "यक्" || (terms[position].kind == TermKind.PRATYAYA && terms[position].upadesha == Vikarana.SYA.upadesha &&
                        context.effectiveContext.rupa.lakara in setOf(Lakara.LRT, Lakara.LRNG))) &&
                terms[position + 1].varnas.firstOrNull()?.let {
                    Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AC, it)
                } == true
        }
        val leftTerm = terms[index]
        val rightTerm = terms[index + 1]

        val leftVarnas = leftTerm.varnas
        val rightVarnas = rightTerm.varnas
        val leftVowel = leftVarnas.last() as Svara
        val rightVowel = rightVarnas.first() as Svara
        val substitute = Varnamala.getGuna(rightVowel) ?: listOf(Svara.A)
        val isBeginningAugment = leftTerm.kind == TermKind.AGAMA &&
            !leftTerm.mergeIntoAugmentTarget &&
            leftTerm.augmentTargetId == rightTerm.id &&
            "1.1.46" in leftTerm.establishedBySutras

        if (isBeginningAugment) {
            val replaced = if (substitute == listOf(leftVowel)) context else
                context.replaceTermVarna(leftTerm.id, leftVarnas.lastIndex, substitute, sutra)
            val composed = replaced.deleteTermVarnas(rightTerm.id, 0, 1, sutra)
                .concatenatePrecedingAugment(rightTerm.id, leftTerm.id, sutra)
            return DerivationChange(
                state = composed.copy(stage = DerivationStage.PADA_FORMED),
                explanation = "6.1.87: Guṇa substitution (${substitute.toDevanagari()}) for ${leftVowel.devanagari} + ${rightVowel.devanagari}.",
            )
        }
        val replaced = if (substitute == listOf(leftVowel)) context else
            context.replaceTermVarna(leftTerm.id, leftVarnas.lastIndex, substitute, sutra)
        val composed = replaced.deleteTermVarnas(rightTerm.id, 0, 1, sutra)
            .concatenateAfterInitialVowelCoalescence(leftTerm.id, rightTerm, sutra,
                transferDeferredDesignations = true,
                coalescedLeftVarnaIndices = leftVarnas.lastIndex until leftVarnas.lastIndex + substitute.size)

        return DerivationChange(
            state = composed.copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.1.87: Guṇa substitution (${substitute.toDevanagari()}) for ${leftVowel.devanagari} + ${rightVowel.devanagari}."
        )
    }
}
