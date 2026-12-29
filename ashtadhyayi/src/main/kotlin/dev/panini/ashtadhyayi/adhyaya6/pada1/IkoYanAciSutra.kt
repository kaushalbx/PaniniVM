package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.TermKind
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermCompositionDomain
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.findInternalVowelJunction
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.firstVarna
import dev.panini.shiksha.lastVarna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.1.77: Substituting yan for ik vowels before an ac (vowel). */
object IkoYanAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.77",
    text = "इको यणचि",
    hindiExplanation = "इक् (इ, उ, ऋ, लृ) के स्थान पर यण् (य्, व्, र्, ल्) होता है यदि बाद में अच् (कोई स्वर) हो।",
    type = SutraType.UTSARGA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610077,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage !in setOf(DerivationStage.IT_PROCESSED, DerivationStage.ANGAKARYA, DerivationStage.PADA_FORMED)) return false
        // 3.1.36 gives आम् to the listed root first: अराञ्चकार, अयाञ्चक्रे.
        if (dev.panini.ashtadhyayi.adhyaya3.pada1.IjashChaSutra.matches(context)) return false
        if (internalTarget(context) != null) return true
        // The root before a सन् with इट् is doubled and takes guṇa first: सिस्वरिषाञ्चकार.
        if (context.terms.any { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA } && context.terms.none { it.id == "abhyasa" } &&
            context.terms.firstOrNull { it.kind == TermKind.DHATU }?.varnas?.firstOrNull() is dev.panini.shiksha.Vyanjana) return false

        val terms = context.terms
        val (leftIndex, rightIndex) = targetPair(context) ?: return false
        if (context.isBlockedAtBoundary(sutra, context.terms[leftIndex].id, context.terms[rightIndex].id)) return false
        val rightTerm = terms[rightIndex]
        val isPresentSystemTing = context.effectiveContext.rupa.lakara in setOf(
            Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LING,
        ) && TingAffix.entries.any(rightTerm::hasCurrentAffix)
        val presentStemEstablished = context.allEffectiveTerms.any {
            it.upadesha in setOf("शप्", "श्यन्", "श्नु", "श", "श्नम्", "श्ना", "उ")
        }
        if (isPresentSystemTing && !presentStemEstablished) return false
        val left = terms[leftIndex].varnas.lastOrNull() ?: return false
        val right = terms[rightIndex].varnas.firstOrNull() ?: return false
        val isGhiFirstOrSecondDual = context.effectiveContext.rupa.vacana == Vacana.DVIVACANA &&
            context.effectiveContext.rupa.vibhakti in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA) &&
            context.samjnas.any { it.targetId == terms[leftIndex].id && it.samjna == Samjna.GHI }
        if (isGhiFirstOrSecondDual) return false

        val engine = Ashtadhyayi.pratyaharaEngine
        val sankhyaPair = context.samjnas.any { it.targetId == terms[leftIndex].id && it.samjna == Samjna.SANKHYA } &&
            context.samjnas.any { it.targetId == terms[rightIndex].id && it.samjna == Samjna.SANKHYA }
        val leftIsIk = engine.contains(Pratyahara.IK, left) || (sankhyaPair && left in yan)
        val rightIsAc = engine.contains(Pratyahara.AC, right) || (sankhyaPair && right is Svara)
        return leftIsIk &&
               rightIsAc &&
               !Varnamala.areSavarna(left, right) // Savarṇa-dīrgha (6.1.101) takes precedence
    }

    override fun apply(context: DerivationState): DerivationChange {
        internalTarget(context)?.let { (term, index) ->
            val replacement = requireNotNull(yan[term.varnas[index]])
            return DerivationChange(
                context.replaceTermVarna(term.id, index, listOf(replacement), sutra),
                "6.1.77 substitutes yaṇ for the exact internal ik occurrence before a vowel.",
            )
        }
        val terms = context.terms
        val (leftIndex, rightIndex) = requireNotNull(targetPair(context))
        val leftTerm = terms[leftIndex]
        val rightTerm = terms[rightIndex]

        val leftVowel = requireNotNull(leftTerm.varnas.lastOrNull() as? Svara)
        val replacement = listOf(requireNotNull(yan[leftVowel]))
        if (rightTerm.id == "siyut") {
            return DerivationChange(
                state = context.replaceTermVarna(leftTerm.id, leftTerm.varnas.lastIndex, replacement, sutra)
                    .transferFollowingPrefix(leftTerm.id, rightTerm.id, 1, sutra)
                    .copy(stage = DerivationStage.PADA_FORMED),
                explanation = "6.1.77: substituted ${replacement.toDevanagari()} for $leftVowel before the vowel of सीयुट्.",
            )
        }

        // An upasarga before its verb keeps its own term, as it does when no vowel sandhi joins them: the ṣatva of
        // 8.3.63 ff. reads the root and the upasarga across the अट् (नि + असिञ्चत् → न्यषिञ्चत्).
        val upasargaBeforeVerb = rightTerm.sourceDhatuId != null &&
            context.samjnas.any { it.targetId == leftTerm.id && it.samjna == Samjna.UPASARGA }
        if (upasargaBeforeVerb) return DerivationChange(
            state = context.replaceTermVarna(leftTerm.id, leftTerm.varnas.lastIndex, replacement, sutra)
                .copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.1.77: substituted ${replacement.toDevanagari()} for $leftVowel before the verb's vowel.",
        )
        return DerivationChange(
            state = context.replaceTermVarna(leftTerm.id, leftTerm.varnas.lastIndex, replacement, sutra)
                .concatenateFollowingTerm(leftTerm.id, rightTerm.id, sutra)
                .copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.1.77: substituted ${replacement.toDevanagari()} for $leftVowel before vowel and merged terms."
        )
    }

    private fun internalTarget(context: DerivationState) = context.findInternalVowelJunction { left, right ->
        left in yan && right is Svara && !Varnamala.areSavarna(left, right)
    }?.takeIf { (term, _) ->
        // The उ of 8.2.80 is not there yet for this rule (8.2.1): अमुमुईचः.
        term.purvapadaUpadesha !in dev.panini.ashtadhyayi.adhyaya8.pada2.AdoAserAsiDoMahSutra.mutvaBeforeAncu
    }

    private fun targetPair(context: DerivationState): Pair<Int, Int>? {
        val siyutIndex = context.terms.indexOfFirst { it.id == "siyut" && it.varnas.isNotEmpty() }
        if (siyutIndex > 0) return (siyutIndex - 1) to siyutIndex
        if (context.terms.size < 2) return null
        // In लिट् the root's ऋ meets the इट् before the ending: जह्रिव.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT) {
            val it = context.terms.indexOfFirst { term -> term.id == "it-agama" && term.varnas.isNotEmpty() && !term.itProcessingPending }
            if (it > 0 && it < context.terms.lastIndex && context.terms[it - 1].varnas.lastOrNull() == Svara.R) return (it - 1) to it
        }
        if (context.terms.size > 2 && context.terms.all { it.compositionDomain == TermCompositionDomain.SANKHYA }) {
            return (0 until context.terms.lastIndex).firstOrNull { index ->
                context.terms[index].varnas.lastOrNull() in yan &&
                    context.terms[index + 1].varnas.firstOrNull() is Svara
            }?.let { it to it + 1 }
        }
        context.sentencePair(sutra) { left, right -> left in yan && !Varnamala.areSavarna(left, right) }?.let { return it }
        return (context.terms.lastIndex - 1) to context.terms.lastIndex
    }

    private val yan: Map<Varna, Vyanjana> = mapOf(
        Svara.I to Vyanjana.YA,
        Svara.II to Vyanjana.YA,
        Svara.U to Vyanjana.VA,
        Svara.UU to Vyanjana.VA,
        Svara.R to Vyanjana.RA,
        Svara.RR to Vyanjana.RA,
        Svara.L to Vyanjana.LA,
        Svara.LL to Vyanjana.LA,
    )
}
