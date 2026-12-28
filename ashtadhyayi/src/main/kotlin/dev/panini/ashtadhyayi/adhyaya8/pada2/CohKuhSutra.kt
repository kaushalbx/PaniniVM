package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.hasSamjna
import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.30: coḥ kuḥ.
 * Substitutes ku (ka-varga) for cu (ca-varga)
 * at the end of a pada or before a jhal sound.
 */
object CohKuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.30",
    text = "चोः कुः",
    hindiExplanation = "पदान्त में या झल् वर्ण परे होने पर च-वर्ग के स्थान पर क-वर्ग आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820030,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = findMatch(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val match = findMatch(context)!!
        val targetTerm = context.terms[match.termIndex]
        val source = targetTerm.varnas[match.varnaIndex] as Vyanjana
        val replacement = kuSubstitutes.getValue(source)

        return DerivationChange(
            state = context.replaceTermVarna(targetTerm.id, match.varnaIndex, listOf(replacement), sutra),
            explanation = "8.2.30 substitutes ka-varga $replacement for ca-varga $source."
        )
    }

    private fun findMatch(context: DerivationState): Match? {
        // Kutva is done inside each pada's own derivation (वाक्). Joining finished padas does not redo it, and a
        // quoted name keeps its sound: अच्, इञ्, आदैच् stay as Pāṇini utters them (एरच्, अत इञ्).
        if (isPadaJunction(context)) return null
        val abhyasaIds = context.samjnas
            .filter { it.samjna == dev.panini.shiksha.Samjna.ABHYASA }
            .mapTo(mutableSetOf()) { it.targetId }
        val finalTermIndex = context.terms.indexOfLast { it.varnas.isNotEmpty() }
        val finalTerm = context.terms.getOrNull(finalTermIndex)
        if (finalTerm != null && finalTerm.varnas.lastOrNull() in kuSubstitutes.keys && finalTerm.id !in abhyasaIds &&
            !setAsideBy8236(finalTerm, context)) {
            return Match(finalTermIndex, finalTerm.varnas.lastIndex)
        }
        for (termIndex in 0 until context.terms.lastIndex) {
            val target = context.terms[termIndex]
            val following = context.terms[termIndex + 1]
            val final = target.varnas.lastOrNull()
            val initial = following.varnas.firstOrNull()
            if (final in kuSubstitutes.keys && target.id !in abhyasaIds && !setAsideBy8236(target, context) && initial is Vyanjana &&
                (Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, initial) || beforeTaddhita(context, target))
            ) {
                return Match(termIndex, target.varnas.lastIndex)
            }
        }
        return null
    }

    /** The stem before a consonant-initial taddhita is a pada (1.4.17): वाङ्मय, स्रग्विन्. */
    private fun beforeTaddhita(context: DerivationState, term: dev.panini.derivation.DerivationTerm) = context.taddhitaJunction()?.stem?.id == term.id &&
        context.hasSamjna(term, dev.panini.shiksha.Samjna.PADA)

    /** 8.2.36 is the apavāda of this rule for यज्, राज्, सृज् and the rest. */
    private fun setAsideBy8236(term: dev.panini.derivation.DerivationTerm, context: DerivationState) =
        (term.kind == dev.panini.derivation.TermKind.DHATU ||
            // a क्विबन्त stem is the root itself: सम्राट्
            term.kind == dev.panini.derivation.TermKind.PRATIPADIKA && term.sourceDhatuId != null && "क्विप्" in term.sourceSuffixUpadeshas) && VrashcaBhrasjaShahSutra.isEligible(term) && !OditashCaSutra.matches(context)

    private fun isPadaJunction(context: DerivationState) =
        context.samjnas.count { it.samjna == dev.panini.shiksha.Samjna.PADA } >= 2 &&
            context.allEffectiveTerms.none { it.kind == dev.panini.derivation.TermKind.DHATU || it.kind == dev.panini.derivation.TermKind.PRATYAYA } &&
            context.terms.none { it.kind == dev.panini.derivation.TermKind.ADESHA }

    private data class Match(val termIndex: Int, val varnaIndex: Int)

    private val kuSubstitutes = mapOf(
        Vyanjana.CA to Vyanjana.KA,
        Vyanjana.CHA to Vyanjana.KHA,
        Vyanjana.JA to Vyanjana.GA,
        Vyanjana.JHA to Vyanjana.GHA,
        Vyanjana.NYA to Vyanjana.NGA,
    )
}
