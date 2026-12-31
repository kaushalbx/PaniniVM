package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.matchesAffix
import dev.panini.core.SanadiAffix
import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.116: अत उपधायाः.
 * The penultimate 'a' (short) of an aṅga gets lengthened (vṛddhi) before a ñit or ṇit suffix.
 */
object AtaUpadhayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.116",
    text = "अत उपधायाः",
    hindiExplanation = "ञित् या णित् प्रत्यय परे होने पर उपधा के ह्रस्व अकार को वृद्धि (दीर्घ आकार) होती है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720116,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra, dev.panini.ashtadhyayi.vakya.VakyaSutra {
    /** अङ्गस्य (6.4.1) वृद्धिः (7.2.114) ञ्णिति (7.2.115) अतः उपधायाः: the अ of the upadhā takes vṛddhi before a ñit or ṇit affix. */
    override val vakya = dev.panini.ashtadhyayi.vakya.Vakya(
        sthani = dev.panini.ashtadhyayi.vakya.Sthani(dev.panini.ashtadhyayi.vakya.Sthana.UPADHA, upadha = setOf(Svara.A)),
        para = dev.panini.ashtadhyayi.vakya.ParaNimitta(nnit = true),
        karya = dev.panini.ashtadhyayi.vakya.Karya.VRDDHI,
        anuvrtti = "अङ्गस्य (6.4.1) मृजेर्वृद्धिः (7.2.114) अचो ञ्णिति (7.2.115) अत उपधायाः",
    )

    override fun matches(context: DerivationState): Boolean {
        if ("vartika:6.4.24:ranjer-nau" in context.appliedSutras) return false // रजयति
        val stemIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (stemIndex < 0) return false
        val stem = context.terms[stemIndex]
        val affix = dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.gradingAffix(context.terms, stemIndex) ?: return false

        if (context.appliedSutras.any { it in setOf("6.4.28", "6.4.29", "6.4.94", "6.4.96", "6.4.97") }) return false // स्यद, प्रश्रथ, परंतप
        // 6.4.92 मितां ह्रस्वः: a मित् root stays short before ṇic (गमयति, संक्रमय्य), so the net result is no lengthening.
        if (context.terms.any { it.matchesAffix(SanadiAffix.NIC) } && MitDhatus.isMitIn(context, stem)) return false
        // Nor after 6.4.92 has shortened it (ज्वलयति, ग्लपयति).
        if ("6.4.92" in context.appliedSutras) return false
        // After 6.4.51 the मित् root is still the one before णि: शमिष्यते beside the शामिष्यते of 6.4.93.
        if ("6.4.51" in context.appliedSutras && MitDhatus.isMitIn(context, stem)) return false
        // 1.1.57: an अ deleted by 6.4.48 stands in its place for this rule on the preceding vowel (कथयति, not काथयति).
        // 7.4.1 shortens what this rule lengthened; it does not lengthen it again.
        if ("7.4.1" in context.appliedSutras || "7.4.3" in context.appliedSutras) return false
        if ("6.4.48" in context.appliedSutras || "6.4.155" in context.appliedSutras || stem.blocksNicGuna) return false
        if (dev.panini.ashtadhyayi.adhyaya7.pada3.NodattopadeshasyaMantasyaSutra.forbids(context, stem, affix) ||
            "7.3.35" !in context.blockedSutras && dev.panini.ashtadhyayi.adhyaya7.pada3.JanivadhyoshCaSutra.forbids(stem, affix)) return false
        // The नुम् of 7.1.61, 7.1.63 and 7.1.64 leaves the अ no upadhā: रन्धक, जम्भक, रम्भक, लम्भक. (लाभ has none by 7.1.67.)
        if (dev.panini.ashtadhyayi.adhyaya7.pada1.takesNumBeforeAcKrt(stem, affix)) return false
        // The guṇa of 7.3.85 is not lengthened again: जागरयति (Kāśikā on 7.3.85).
        if ("7.3.85" in context.appliedSutras && stem.sourceDhatuId == "02.0067") return false
        val isUpadhaA = penultimateAIndex(stem.varnas) != null
        val isNniti = affix.hasEffectiveMarker(ItMarker.NYIT) ||
                      affix.hasEffectiveMarker(ItMarker.NIT) ||
                      // 6.4.62: an affix treated as चिण् (घानिष्यते, ग्राहिष्यते).
                      dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in affix.establishedBySutras

        return isUpadhaA && isNniti
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stemIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val stem = context.terms[stemIndex]
        val locus = requireNotNull(penultimateAIndex(stem.varnas))
        return DerivationChange(
            state = context.replaceTermVarna(stem.id, locus, listOf(Svara.AA), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.2.116: Lengthened penultimate 'अ' in ${stem.surface} to 'आ' before ñit/ṇit suffix."
        )
    }

    private fun penultimateAIndex(varnas: List<dev.panini.shiksha.Varna>): Int? =
        varnas.lastIndex.takeIf { it > 0 && varnas[it] is Vyanjana && varnas[it - 1] == Svara.A }?.minus(1)
}
