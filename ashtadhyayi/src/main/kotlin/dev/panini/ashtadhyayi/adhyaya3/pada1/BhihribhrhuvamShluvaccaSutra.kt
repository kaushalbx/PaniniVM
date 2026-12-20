package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.39 भीह्रीभृहुवां श्लुवच्च: भी, ह्री, भृ and हु (जुहोत्यादि) optionally take आम् before लिट्, with the doubling (6.1.10) and
 * the इ (7.4.76) of श्लु: बिभयाञ्चकार, जिह्रयाञ्चकार, बिभराञ्चकार, जुहवाञ्चकार, beside बिभाय, जिह्राय, बभार, जुहाव (Kāśikā).
 */
object BhihribhrhuvamShluvaccaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.39",
    text = "भीह्रीभृहुवां श्लुवच्च",
    hindiExplanation = "भी, ह्री, भृ और हु से लिट् परे विकल्प से आम् होता है और श्लु की तरह कार्य होता है: बिभयाञ्चकार।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310039,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState): Boolean = sutra !in context.appliedSutras && context.meansLit &&
        context.rootForAdesha("03.0001", "03.9901", "03.0002", "03.0003", "03.0006") != null &&
        context.allEffectiveTerms.none { it.upadesha == "आम्" } && context.terms.last().kind == TermKind.PRATYAYA

    override fun apply(context: DerivationState) =
        DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्")), "3.1.39 adds आम् before लिट्, as before श्लु.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.39 declined: no आम्.", applied = false))
}
