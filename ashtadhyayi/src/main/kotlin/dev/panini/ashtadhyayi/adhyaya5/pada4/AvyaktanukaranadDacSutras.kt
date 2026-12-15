package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

private fun anukarana(state: DerivationState): DerivationTerm? = state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }
    ?.takeIf { term -> state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.AVYAKTANUKARANA } }

/**
 * 5.4.57 अव्यक्तानुकरणाद् द्व्यजवरार्धादनितौ डाच् (कृभ्वस्तियोगे from 5.4.50): after the imitation of an inarticulate
 * sound whose half is at least two vowels, not followed by इति, डाच् is added in construction with कृ, भू or अस्.
 * Kāśikā: पटपटा करोति, दमदमा करोति; अनितौ excludes पटिति करोति; द्व्यजवरार्धात् excludes श्रत् करोति.
 * The imitation saṃjñā and the kriyāyoga are supplied by the caller.
 */
object AvyaktanukaranadDacSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.57", text = "अव्यक्तानुकरणाद् द्व्यजवरार्धादनितौ डाच्",
    hindiExplanation = "कृ, भू, अस् के योग में, इति परे न हो तो, कम से कम दो अच् वाले अव्यक्त-अनुकरण से डाच् प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540057,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL) return false
        if (context.terms.any { it.kind == TermKind.PRATYAYA }) return false
        if (DerivationalEnvironment.KRIYAYOGA !in context.effectiveContext.environments) return false
        val stem = anukarana(context) ?: return false
        return stem.varnas.count { it is Svara } >= 2
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dac = DerivationTerm("dac_pratyaya", "डाच्", TermKind.PRATYAYA, upadesha = "डाच्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(context.copy(terms = context.terms + dac, stage = DerivationStage.PRATYAYA_SELECTED)
            .withSamjnas(setOf(SamjnaAssignment(dac.id, Samjna.PRATYAYA), SamjnaAssignment(dac.id, Samjna.TADDHITA))),
            "5.4.57 adds डाच् after the imitation ${anukarana(context)?.surface}.")
    }
}

/**
 * Vārttika on 5.4.57 डाचि बहुलं द्वे भवतः: before डाच् the imitation is said twice (पटत् पटत्), the second being
 * its āmreḍita (8.1.2), so 6.1.100 can act. Kāśikā: पटपटा करोति.
 */
object DaciDveSutra : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.4.57:daci-dve", text = "डाचि बहुलं द्वे भवतः",
    hindiExplanation = "डाच् परे होने पर अनुकरण का द्वित्व होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540057,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = sutra !in context.appliedSutras &&
        anukarana(context) != null && context.terms.any { it.upadesha == "डाच्" }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(anukarana(context))
        val doubled = stem.varnas + stem.varnas
        val text = doubled.toDevanagari()
        return DerivationChange(context.replaceTerm(stem.id, DerivationTerm(stem.id, text, stem.kind, upadesha = text, createdBySutra = sutra)),
            "डाचि द्वे: ${stem.surface} is said twice before डाच्.")
    }
}
