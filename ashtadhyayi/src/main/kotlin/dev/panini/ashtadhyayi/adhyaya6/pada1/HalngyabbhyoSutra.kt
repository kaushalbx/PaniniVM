package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.isDhatuStem
import dev.panini.derivation.TermKind
import dev.panini.core.Lakara
import dev.panini.core.SamasaType
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.hasApFormation
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.68: hal-ṅy-ābbhyo dīrghāt sutisy-apṛktaṃ hal.
 */
object HalngyabbhyoSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.68",
    text = "हल्ङ्याब्भ्यो दीर्घात्सुतिस्यपृक्तं हल्",
    hindiExplanation = "हल्, ङी (ई) और आप् (आ) के बाद सु, ति और सि के अपृक्त हल् (एकल व्यञ्जन) का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610068,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // Sup in an avyayībhāva is governed by 2.4.82–2.4.83 after the
        // compound's neuter hrasva; 6.1.68 must not consume that affix first.
        if (context.effectiveContext.samasaType == SamasaType.AVYAYIBHAVA) return false
        if (context.effectiveContext.rupa.lakara == Lakara.LET &&
            context.allEffectiveTerms.any { it.id == "sip-aorist" } &&
            "3.4.94" !in context.appliedSutras) return false
        if (context.terms.size < 2) return false
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        if (stem.id in setOf("yasut", "shna")) return false
        // 7.3.96 gives the ending ईट् after सिच् and अस्, so it is no longer apṛkta: अपठीत्, आसीत्.
        if (dev.panini.ashtadhyayi.adhyaya7.pada3.AstiSicoPrkteSutra.matches(context)) return false

        val hasPlacedBeginningAugment = context.allEffectiveTerms.any {
            it.augmentTargetId == affix.id && "1.1.46" in it.establishedBySutras
        }
        if (hasPlacedBeginningAugment) return false
        val isApṛktaHal = affix.varnas.firstOrNull() is Vyanjana &&
            (affix.varnas.size == 1 || affix.varnas.drop(1) == listOf(Svara.A))
        if (!isApṛktaHal) return false

        val isEligibleAffix = affix.matchesAnyAffix(SupAffix.SU, TingAffix.TIP, TingAffix.SIP)
        if (!isEligibleAffix) return false

        val final = stem.varnas.lastOrNull() ?: return false
        val endsInHal = final is Vyanjana
        // ङी and आप् are feminine affixes: a root-final ई or आ (अयात्, अदात्) is neither.
        // A feminine ई is ङी (नदी) except in the stems the Siddhāntakaumudī names on this sūtra:
        // अवीतन्त्रीस्तरीलक्ष्मीह्रीधीश्रीणामुणादितः। सप्तानामपि शब्दानां सुलोपो न कदाचन॥ (लक्ष्मीः, श्रीः).
        // A stated ङी affix or a ङी formation is ङी whatever its spelling.
        val ngiFormed = stem.sourceSuffixUpadeshas.any { it in setOf("ङीप्", "ङीष्", "ङीन्") } ||
            // also as a compound's final member: राजलक्ष्मीः
            nonNgiIiStems.none { it.size <= stem.varnas.size && stem.varnas.takeLast(it.size) == it }
        val endsInDirghaFeminine = stem.kind != TermKind.DHATU && !stem.isDhatuStem() && // ग्रामणीः, गोपाः
            // The आ of आप् is feminine; that of राः or पन्थाः is not (Kāśikā).
            (final == Svara.AA && (stem.hasApFormation() || context.effectiveContext.rupa.linga == dev.panini.core.Linga.STRI ||
                stem.upadeshaVarnas.lastOrNull() == Svara.AA) || (final == Svara.II && ngiFormed))

        return endsInHal || endsInDirghaFeminine
    }

    /** The ई-final stems formed by Uṇādi affixes, not ङी, in the verse quoted above (स्तरी also read तरी). */
    private val nonNgiIiStems = listOf("अवी", "तन्त्री", "स्तरी", "तरी", "लक्ष्मी", "ह्री", "धी", "श्री").map { it.toVarnas() }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        val stem = context.terms[context.terms.lastIndex - 1]
        val state = context.removeTerm(affix.id, sutra)
        // Deleting the ending does not erase the established pada designation
        // of the sup/tiṅ-ending whole; its surviving carrier is now the stem.
        val padaAssignments = context.samjnas.filter {
            it.targetId == affix.id && it.samjna == dev.panini.shiksha.Samjna.PADA
        }.map { it.copy(targetId = stem.id) }.toSet()
        return DerivationChange(
            state = state.withSamjnas(padaAssignments).copy(stage = DerivationStage.FINAL),
            explanation = "6.1.68: Deleted the single-consonant affix after hal/ī/ā."
        )
    }
}
