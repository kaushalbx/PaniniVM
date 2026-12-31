package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.bhaJunction
import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.Pratyahara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/**
 * 8.3.59: ādeśapratyayayoḥ.
 * Substitutes 'ṣ' for 's' if 's' is part of an ādeśa (substitute) or pratyaya (affix),
 * and is preceded by a sound in the Iṇ pratyāhāra or Ku (ka-varga).
 */
object AdesapratyayayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.59",
    text = "आदेशप्रत्यययोः",
    hindiExplanation = "इण् (इ, उ, ऋ, लृ, ए, ओ, ऐ, औ, ह, य, व, र, ल) या कु (क-वर्ग) के बाद आदेश या प्रत्यय के 'स' का 'ष' होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830059,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = findRetroflexTarget(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val target = findRetroflexTarget(context) ?: return DerivationChange(context, "8.3.59: No match found")
        return DerivationChange(
            state = context.replaceTermVarna(
                target.term.id,
                target.varnaIndex,
                listOf(Vyanjana.SSA),
                sutra,
            )
                .copy(stage = DerivationStage.FINAL),
            explanation = "8.3.59: Retroflexed 's' to 'ṣ' after Iṇ/Ku."
        )
    }

    private val unadiIsus = setOf(listOf(Svara.I, Vyanjana.SA), listOf(Svara.U, Vyanjana.SA))

    private fun findRetroflexTarget(context: DerivationState): RetroflexTarget? {
        // निबिरीस: the affix बिरीसच् is taught with its स् after ई and keeps it (5.2.32).
        if (context.allEffectiveTerms.any { it.upadesha in setOf("बिरीसच्", "सोढच्", "दूसच्", "मरीसच्") }) return null // अविसोढ (vārttika on 4.2.36) too.
        // The से of the Vedic infinitives (3.4.9): वक्षे.
        context.terms.lastOrNull()?.takeIf { it.id == "krt" && it.upadesha in setOf("से", "सेन्", "क्से") && !it.itProcessingPending && it.varnas.firstOrNull() == Vyanjana.SA }?.let { affix ->
            if (context.terms.dropLast(1).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull() in ku) return RetroflexTarget(affix, 0)
        }
        // An uṇādi affix (3.3.1): अक्षर, स्नुषा.
        context.terms.lastOrNull()?.takeIf { it.id == "krt" && it.createdBySutra == "3.3.1" && it.varnas.firstOrNull() == Vyanjana.SA }?.let { affix ->
            val before = context.terms.dropLast(1).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull()
            if (before in ku || before != null && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, before)) return RetroflexTarget(affix, 0)
        }
        val isSipLet = context.allEffectiveTerms.any { it.id == "sip-aorist" }
        val isLungSic = context.effectiveContext.rupa.lakara == Lakara.LUNG &&
            context.allEffectiveTerms.any { it.upadesha == "सिँच्" || it.upadesha == "क्स" }
        val isLabhPerfect = context.effectiveContext.rupa.lakara == Lakara.LIT &&
            context.allEffectiveTerms.any { it.kind == TermKind.DHATU && it.upadesha == "डुलभँष्" }
        val isFutureSya = context.effectiveContext.rupa.lakara in setOf(Lakara.LRT, Lakara.LRNG) &&
            context.allEffectiveTerms.any { it.upadesha == "स्य" }
        if (context.stage != DerivationStage.PADA_FORMED && context.stage != DerivationStage.FINAL &&
            !isSipLet && !isLungSic && !isLabhPerfect && !isFutureSya && !context.effectiveContext.isAshirling
        ) return null
        // हविस्, धनुस् end in the uṇādi affixes इस् and उस्, so their स् is an affix's: हविष्य.
        context.bhaJunction()?.stem?.takeIf { it.varnas.takeLast(2) in unadiIsus }?.let { return RetroflexTarget(it, it.varnas.lastIndex) }
        // So before a case ending in a vowel: हविषा, धनुषः; and across the नुम् of हवींषि (8.3.58). A root's own स् is not an affix's (सुपिस्, पिस्), and its stem names the root.
        for (i in 0 until context.terms.lastIndex) {
            val stem = context.terms[i]
            val sup = context.terms[i + 1]
            if (stem.kind != TermKind.PRATIPADIKA || stem.sourceDhatuId != null || stem.formedPadaRupa != null || sup.kind != TermKind.PRATYAYA || sup.varnas.firstOrNull() !is Svara) continue
            if (stem.varnas.lastOrNull() == Vyanjana.SA && (stem.upadesha == "दोस्" /* दमेर्डोसिः, Uṇādi 2.69 */ || stem.upadesha.toVarnas().takeLast(2) in unadiIsus)) return RetroflexTarget(stem, stem.varnas.lastIndex)
        }
        // The first स of the doubled सन् after ऊ or ई is an affix's too: ऊषिषते, ईषिषते.
        context.terms.indexOfFirst { it.id == "abhyasa" && it.createdBySutra == "6.1.2" && it.varnas.firstOrNull() == Vyanjana.SA }.takeIf { it > 0 }?.let { at ->
            if (context.terms[at - 1].varnas.singleOrNull() in setOf<Varna?>(Svara.UU, Svara.II)) return RetroflexTarget(context.terms[at], 0)
        }
        if (isSipLet) {
            val sipIndex = context.terms.indexOfFirst { it.id == "sip-aorist" && Vyanjana.SA in it.varnas }
            if (sipIndex > 0 && context.terms[sipIndex - 1].varnas.lastOrNull() == Svara.I) {
                return RetroflexTarget(context.terms[sipIndex], context.terms[sipIndex].varnas.indexOf(Vyanjana.SA))
            }
        }
        if (isLungSic) {
            val sicIndex = context.terms.indexOfFirst { it.upadesha == "सिँच्" && Vyanjana.SA in it.varnas }
            if (sicIndex > 0 && context.terms[sicIndex - 1].varnas.lastOrNull() == Svara.I) {
                return RetroflexTarget(context.terms[sicIndex], context.terms[sicIndex].varnas.indexOf(Vyanjana.SA))
            }
        }
        // Āśīrliṅ: the स् of सीयुट् and of सुट् are pratyaya sounds (āgamas of the ending): एधिषीष्ट, कृषीष्ट.
        if (context.effectiveContext.isAshirling) {
            for (i in context.terms.indices) {
                val term = context.terms[i]
                if (term.id !in setOf("siyut", "lin-sut") || term.itProcessingPending || term.varnas.firstOrNull() != Vyanjana.SA) continue
                if (context.terms.drop(i + 1).all { it.varnas.isEmpty() } && term.varnas.size == 1) continue
                val preceding = context.terms.subList(0, i).lastOrNull { it.varnas.isNotEmpty() }?.varnas?.lastOrNull() ?: continue
                if (Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, preceding) || preceding in ku) return RetroflexTarget(term, 0)
            }
        }
        if (isLabhPerfect) {
            val endingIndex = context.terms.indexOfFirst { it.upadesha == "थास्" && Vyanjana.SA in it.varnas }
            if (endingIndex > 0 && context.terms[endingIndex - 1].varnas.lastOrNull() == Svara.I) {
                return RetroflexTarget(context.terms[endingIndex], context.terms[endingIndex].varnas.indexOf(Vyanjana.SA))
            }
        }

        val engine = Ashtadhyayi.pratyaharaEngine
        // 6.1.64 धात्वादेः षः सः: the initial स of a ṣopadeśa root is an ādeśa, so after a reduplicating abhyāsa ending
        // in iṇ it is ṣ again: सु + स्वाप → सुष्वाप, सि + सेव → सिषेव.
        for (i in 1 until context.terms.size) {
            val root = context.terms[i]
            val abhyasa = context.terms[i - 1]
            if (root.kind != TermKind.DHATU || root.id == "abhyasa" || abhyasa.id != "abhyasa") continue
            if (root.varnas.firstOrNull() != Vyanjana.SA || !isShopadesha(root) || context.shatvaForbidden(root, 0)) continue
            val preceding = abhyasa.varnas.lastOrNull() ?: continue
            if (engine.contains(Pratyahara.IN, preceding) || preceding in ku) return RetroflexTarget(root, 0)
        }
        // An ādeśa s can be inside the stem, not only inside a pratyaya.
        // Require an exact recorded s-substitution at this current occurrence.
        for (term in context.terms.filter { it.kind != TermKind.PRATYAYA &&
            it.itProcessingPhase == ItProcessingPhase.PROCESSED && it.itDesignations.isEmpty() && it.deferredItDesignations.isEmpty() }) {
            for (index in 1 until term.varnas.size) {
                if (term.varnas[index] != Vyanjana.SA || context.isPadaFinalVarna(term, index)) continue
                val substitutedS = context.substitutions.any {
                    it.targetId == term.id && it.sourceVarnaIndex == index && it.replacementVarnas == listOf(Vyanjana.SA)
                }
                val preceding = term.varnas[index - 1]
                if (substitutedS && (engine.contains(Pratyahara.IN, preceding) || preceding in ku))
                    return RetroflexTarget(term, index)
            }
        }
        for (i in 0 until context.terms.size) {
            val term = context.terms[i]
            if (term.kind != TermKind.PRATYAYA) continue
            if (term.itProcessingPhase != ItProcessingPhase.PROCESSED) continue
            if (term.itDesignations.isNotEmpty() || term.deferredItDesignations.isNotEmpty()) continue
            val sIndex = term.varnas.indexOf(Vyanjana.SA)
            if (sIndex == -1 || context.shatvaForbidden(term, sIndex)) continue

            // 8.3.55: apādāntasya - target must not be at the end of the word
            val isAtEnd = term.varnas.drop(sIndex + 1).isEmpty() &&
                context.terms.drop(i + 1).all { it.varnas.isEmpty() }
            val followsStandaloneTanadiU = i > 0 &&
                context.terms[i - 1].id == "tanadi-u" && context.terms[i - 1].varnas == listOf(Svara.U)
            if (isAtEnd && !followsStandaloneTanadiU) continue

            val precedingVarna = if (sIndex == 0) {
                if (i == 0) continue
                context.terms[i - 1].varnas.lastOrNull() ?: continue
            } else {
                term.varnas[sIndex - 1]
            }

            val isInIn = engine.contains(Pratyahara.IN, precedingVarna)
            val isInKu = precedingVarna in ku

            if (isInIn || isInKu) return RetroflexTarget(term, sIndex)
        }
        // A pratyaya merged into the term before it (सिप् with its ईट् after ब्रव्) still owns its sounds: they begin at
        // its first vowel, whose place from the end the merge records, or at the स् just before it: ब्रवीषि.
        for (merged in context.droppedTerms) {
            if (merged.kind != TermKind.PRATYAYA || !merged.upadesha.startsWith("स")) continue
            val host = context.terms.firstOrNull { it.id == merged.mergedIntoTermId } ?: continue
            val fromEnd = merged.mergedAffixVowelFromEnd ?: continue
            val vowels = host.varnas.indices.filter { host.varnas[it] is Svara }
            val vowel = vowels.getOrNull(vowels.size - 1 - fromEnd) ?: continue
            val sIndex = ((vowel - 1).takeIf { it >= 1 && host.varnas[it] == Vyanjana.SA }
                ?: (vowel + 1 until host.varnas.lastIndex).firstOrNull { host.varnas[it] == Vyanjana.SA }) ?: continue
            if (context.shatvaForbidden(host, sIndex)) continue
            val preceding = host.varnas[sIndex - 1]
            if (engine.contains(Pratyahara.IN, preceding) || preceding in ku) return RetroflexTarget(host, sIndex)
        }
        return null
    }

    /** The Dhātupāṭha upadeśa begins with ष once its initial it-syllable (ञि, टु, डु) is set aside. */
    private fun isShopadesha(root: DerivationTerm): Boolean {
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        return listOf("ञि", "टु", "डु").fold(upadesha) { text, prefix -> text.removePrefix(prefix) }.startsWith("ष")
    }

    private data class RetroflexTarget(val term: DerivationTerm, val varnaIndex: Int)

    private val ku: Set<Varna> = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)
}
