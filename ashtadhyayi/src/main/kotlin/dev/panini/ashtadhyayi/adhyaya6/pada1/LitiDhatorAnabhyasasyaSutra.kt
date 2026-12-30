package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.8: लिटि धातोरनभ्यासस्य. */
object LitiDhatorAnabhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.8", text = "लिटि धातोरनभ्यासस्य",
    hindiExplanation = "लिट् परे होने पर अनभ्यास धातु का द्विर्वचन होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610008,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = "3.4.117" !in context.appliedSutras && !DashvanSahvanMidhvamsSutra.governs(context) && doubles(context)

    internal fun doubles(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara == Lakara.LIT &&
            context.terms.any { it.kind == TermKind.DHATU } &&
            // लिटि: the लिट् (or क्वसु for it) stands after the root, so that the options of आम् are read first.
            context.terms.any { it.kind == TermKind.PRATYAYA } &&
            context.terms.none { it.id == "abhyasa" } &&
            context.appliedSutras.none { it in setOf("6.4.120", "6.4.121", "6.4.122", "6.4.123", "6.4.124", "6.4.125", "7.4.9") } &&
            // After आम् the लिट् goes (2.4.81): विदाञ्चकार. Only 3.1.39 doubles, as before श्लु (6.1.10).
            context.allEffectiveTerms.none { it.upadesha == "आम्" } &&
            // 3.1.35 gives a sanādi-ending root आम् instead, and 2.4.81 deletes the लिट्: योजयाञ्चकार.
            context.effectiveContext.requestedSanadi.isEmpty() &&
            context.terms.none { term -> term.kind == TermKind.PRATYAYA && dev.panini.core.SanadiAffix.entries.any { term.matchesAffix(it) } } &&
            // 3.1.36 आम् stands between such a root and लिट्, and 2.4.81 deletes the लिट्: nothing reduplicates (एधाञ्चक्रे).
            context.terms.none { it.kind == TermKind.DHATU && (dev.panini.ashtadhyayi.adhyaya3.pada1.takesIjadiAm(it) ||
                dev.panini.ashtadhyayi.adhyaya3.pada1.DayayasashCaSutra.governs(it) ||
                // 3.1.35 कासप्रत्ययादाममन्त्रे लिटि: कास् too (कासाञ्चक्रे).
                it.upadesha == "कास्" || it.surface == "कास्") }

    override fun apply(context: DerivationState): DerivationChange {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val dhatu = context.terms[index]
        // ऊर्णु has two syllables and begins with a vowel: its second syllable is doubled without the र् (6.1.2, 6.1.3), and the
        // ण् that र् had made of न् is न् again: ऊर् + नु + नु (ऊर्णुनाव).
        if (dhatu.sourceDhatuId == "02.0034") {
            val nu = listOf(dev.panini.shiksha.Vyanjana.NA, dev.panini.shiksha.Svara.U)
            val trimmed = context.replaceTermVarnaRange(dhatu.id, 0, dhatu.varnas.size, nu, emptyMap(), sutra)
            val head = DerivationTerm("ajadi", "ऊर्", TermKind.AUGMENT, upadesha = dhatu.upadesha, createdBySutra = sutra,
                itProcessingPhase = dev.panini.derivation.ItProcessingPhase.PROCESSED)
            val abhyasa = DerivationTerm("abhyasa", "नु", TermKind.DHATU, upadesha = dhatu.upadesha)
            return DerivationChange(trimmed.copy(terms = trimmed.terms.take(index) + head + abhyasa + trimmed.terms.drop(index)),
                "6.1.8 doubles the second syllable of ऊर्णु (6.1.2), leaving out its र् (6.1.3).")
        }
        val abhyasa = DerivationTerm("abhyasa", dhatu.surface, TermKind.DHATU, upadesha = dhatu.upadesha)
        return DerivationChange(context.copy(terms = context.terms.take(index) + abhyasa + context.terms.drop(index)), "6.1.8 duplicates ${dhatu.surface} as the preliminary abhyāsa in लिट्.")
    }
}
