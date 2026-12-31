package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.matchesAffix
import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varnamala
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.115: aco ñṇiti.
 * The final vowel (ac) of an aṅga gets vṛddhi substitution when followed by
 * a ñit (marked with ñ) or ṇit (marked with ṇ) affix.
 */
object AcoNnitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.115",
    text = "अचो ञ्णिति",
    hindiExplanation = "ञित् या णित् प्रत्यय परे होने पर अजन्त अङ्ग के अन्त्य स्वर को वृद्धि होती है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720115,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1"),
    blocks = setOf("7.3.84"),
), DerivationSutra, dev.panini.ashtadhyayi.vakya.VakyaSutra {
    /** अङ्गस्य (6.4.1) अचः ञ्णिति वृद्धिः (7.2.114): the final vowel (1.1.52) takes vṛddhi before a ñit or ṇit affix. */
    override val vakya = dev.panini.ashtadhyayi.vakya.Vakya(
        sthani = dev.panini.ashtadhyayi.vakya.Sthani(dev.panini.ashtadhyayi.vakya.Sthana.ANTYA, antya = Svara.entries.toSet()),
        para = dev.panini.ashtadhyayi.vakya.ParaNimitta(nnit = true),
        karya = dev.panini.ashtadhyayi.vakya.Karya.VRDDHI,
        anuvrtti = "अङ्गस्य (6.4.1) मृजेर्वृद्धिः (7.2.114) अचः ञ्णिति",
    )

    override fun matches(context: DerivationState): Boolean {
        if ("7.4.1" in context.appliedSutras || "7.4.3" in context.appliedSutras) return false
        // उपदेशेऽशिति (6.1.45): दो before णि is first दा: दापयति.
        if ((context.effectiveContext.requestedKrt.isNotEmpty() || context.terms.any { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) }) && dev.panini.ashtadhyayi.adhyaya6.pada1.AdecaUpadeshaNicSutra.matches(context)) return false
        // 3.1.36 gives आम् to the listed root first: अराञ्चकार, अयाञ्चक्रे.
        if (dev.panini.ashtadhyayi.adhyaya3.pada1.IjashChaSutra.matches(context)) return false
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.effectiveContext.requestedKrt.isNotEmpty() && context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("02.0071", "02.0072") }) return false // 1.1.6: दीध्यक
        val stemIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (stemIndex < 0) return false
        val stem = context.terms[stemIndex]
        val affix = dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.gradingAffix(context.terms, stemIndex) ?: return false
        if ((affix.hasEffectiveMarker(ItMarker.KIT) && !affix.hasEffectiveMarker(ItMarker.NYIT)) ||
            affix.hasEffectiveMarker(ItMarker.NGIT)) return false

        val isNniti = affix.hasEffectiveMarker(ItMarker.NYIT) ||
                      affix.hasEffectiveMarker(ItMarker.NIT) ||
                      // 6.4.62: an affix the root treats as चिण् gives the vṛddhi taught before that ṇit affix.
                      dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in affix.establishedBySutras
        if (!isNniti) return false
        // The चिण्वद्भाव grades the root while its इट् still stands apart; once that इट् has joined the stem, its इ is
        // not the root's final vowel (चायिष्यते, अदायिषाताम्).
        // The इट् may have been placed before the lakāra became तास् or स्य, so it is found by place, not by target (पाविता).
        val affixIndex = context.terms.indexOfFirst { it.id == affix.id }
        val itBefore = context.terms.any { it.id == "it-agama" && it.augmentTargetId == affix.id } || context.terms.getOrNull(affixIndex - 1)?.id == "it-agama"
        if (!itBefore && dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in affix.establishedBySutras &&
            !affix.hasEffectiveMarker(ItMarker.NYIT) && !affix.hasEffectiveMarker(ItMarker.NIT)) return false

        val final = stem.varnas.lastOrNull() as? Svara ?: return false
        val replacement = Varnamala.getVrddhi(final) ?: return false
        return replacement != listOf(final)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val source = stem.varnas.last() as Svara
        val replacement = requireNotNull(Varnamala.getVrddhi(source))

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.2.115 applies vṛddhi before a ñit/ṇit affix."
        )
    }
}
