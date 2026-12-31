package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.matchesAnyAffix
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.matchesAffix
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.66: lopo vyor vali. Deletes eligible व् or य् before val (not y). */
object LopoVyorValiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.66",
    text = "लोपो व्योर्वलि",
    hindiExplanation = "वल् परे होने पर व् और य् का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610066,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.VARNA,
    blocks = setOf("6.1.87"),
    stage = dev.panini.sutra.SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        for (index in 0 until context.terms.lastIndex) {
            val leftTerm = context.terms[index]
            if (leftTerm.matchesAffix(SanadiAffix.NIC)) continue
            val rightTerm = context.terms[index + 1]
            val hasPadaScope = context.samjnas.any { it.targetId == leftTerm.id && it.samjna == Samjna.PADA }
            if (hasPadaScope && DivaUtSutra.isDiv(leftTerm)) continue // 6.1.131 दिव उत् is its apavāda
            val isLateLingVikarana = context.effectiveContext.rupa.lakara == Lakara.LING &&
                leftTerm.upadesha in setOf("शप्", "श्यन्", "श") &&
                TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            val isLingSiyut = context.effectiveContext.rupa.lakara == Lakara.LING &&
                leftTerm.id == "siyut" && TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            val isLingYasut = context.effectiveContext.rupa.lakara == Lakara.LING &&
                leftTerm.matchesUpadesha("यासुट्") && TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            val isMergedLingYasut = context.effectiveContext.rupa.lakara == Lakara.LING &&
                context.droppedTerms.any { it.matchesUpadesha("यासुट्") } &&
                TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            if (!hasPadaScope && !rootYBeforeNistha(context, leftTerm, rightTerm) &&
                !(rightTerm.createdBySutra == "3.3.1" && leftTerm.varnas.lastOrNull() == Vyanjana.YA) /* स्त्री, Uṇādi 4.165 */ && !isLateLingVikarana && !isLingSiyut && !isLingYasut && !isMergedLingYasut) continue
            if (context.effectiveContext.rupa.lakara == Lakara.LUNG &&
                leftTerm.id == "vuk" && rightTerm.upadesha in setOf("च्लि", "सिँच्")
            ) continue
            if (context.effectiveContext.rupa.lakara == Lakara.LING &&
                rightTerm.matchesUpadesha("मिप्") &&
                context.allEffectiveTerms.any { it.matchesUpadesha("यासुट्") }
            ) continue
            val right = rightTerm.varnas.firstOrNull() as? Vyanjana ?: continue
            if (leftTerm.varnas.lastOrNull() in setOf(Vyanjana.VA, Vyanjana.YA) &&
                Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.VAL, right)
            ) return true
        }
        return false
    }

    override fun apply(context: DerivationState): DerivationChange {
        for (index in 0 until context.terms.lastIndex) {
            val left = context.terms[index]
            if (left.matchesAffix(SanadiAffix.NIC)) continue
            val rightTerm = context.terms[index + 1]
            val hasPadaScope = context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.PADA }
            if (hasPadaScope && DivaUtSutra.isDiv(left)) continue // 6.1.131 दिव उत् is its apavāda
            val isLateLingVikarana = context.effectiveContext.rupa.lakara == Lakara.LING &&
                left.upadesha in setOf("शप्", "श्यन्", "श") &&
                TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            val isLingSiyut = context.effectiveContext.rupa.lakara == Lakara.LING &&
                left.id == "siyut" && TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            val isLingYasut = context.effectiveContext.rupa.lakara == Lakara.LING &&
                left.matchesUpadesha("यासुट्") && TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            val isMergedLingYasut = context.effectiveContext.rupa.lakara == Lakara.LING &&
                context.droppedTerms.any { it.matchesUpadesha("यासुट्") } &&
                TingAffix.entries.any { it.upadesha == rightTerm.upadesha }
            if (!hasPadaScope && !rootYBeforeNistha(context, left, rightTerm) &&
                !(rightTerm.createdBySutra == "3.3.1" && left.varnas.lastOrNull() == Vyanjana.YA) && !isLateLingVikarana && !isLingSiyut && !isLingYasut && !isMergedLingYasut) continue
            if (context.effectiveContext.rupa.lakara == Lakara.LUNG &&
                left.id == "vuk" && rightTerm.upadesha in setOf("च्लि", "सिँच्")
            ) continue
            if (context.effectiveContext.rupa.lakara == Lakara.LING &&
                rightTerm.matchesUpadesha("मिप्") &&
                context.allEffectiveTerms.any { it.matchesUpadesha("यासुट्") }
            ) continue
            val right = rightTerm.varnas.firstOrNull() as? Vyanjana ?: continue
            val source = left.varnas.lastOrNull()
            if (source in setOf(Vyanjana.VA, Vyanjana.YA) &&
                Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.VAL, right)
            ) {
                return DerivationChange(
                    context.deleteTermVarnas(left.id, left.varnas.lastIndex, 1, sutra),
                    "6.1.66 deletes the final ${requireNotNull(source).devanagari} before val.",
                )
            }
        }
        return DerivationChange(context, "6.1.66 found no eligible व् or य्.")
    }
}

/**
 * A य्-final root before क्त, क्तवतु or क्त्वा with no इट् (the ईदित् ऊयी, पूयी, क्ष्मायी: 7.2.14): ऊतः, पूतः, क्ष्मातः.
 * A व्-final root there takes 6.4.19's ऊठ् instead (द्यूत, धौत).
 */
private fun rootYBeforeNistha(context: DerivationState, left: dev.panini.derivation.DerivationTerm, right: dev.panini.derivation.DerivationTerm) =
    left.kind == dev.panini.derivation.TermKind.DHATU && left.varnas.lastOrNull() == Vyanjana.YA &&
        right.matchesAnyAffix(dev.panini.core.KrtAffix.KTA, dev.panini.core.KrtAffix.KTAVATU, dev.panini.core.KrtAffix.KTVA, dev.panini.core.KrtAffix.KTIN) &&
        context.terms.none { it.id == "it-agama" }
