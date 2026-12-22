package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.82: एरनेकाचोऽसंयोगपूर्वस्य. */
object ErAnekacoAsamyogapurvasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.82",
    text = "एरनेकाचोऽसंयोगपूर्वस्य",
    hindiExplanation = "अनेकाच् अङ्ग के असंयोगपूर्व इवर्णान्त धातु को अजादि प्रत्यय परे होने पर यण् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640082,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra, dev.panini.ashtadhyayi.vakya.VakyaSutra {
    /**
     * The sentence: the इवर्ण-final aṅga of more than one vowel, with no cluster before that इवर्ण, takes यण् before a
     * vowel-initial affix (निन्यतुः, but यवक्रियौ keeps इयङ्).
     * अचि and धातोः come from 6.4.77, यण् from 6.4.81 इणो यण्.
     */
    override val vakya = dev.panini.ashtadhyayi.vakya.Vakya(
        sthani = dev.panini.ashtadhyayi.vakya.Sthani(dev.panini.ashtadhyayi.vakya.Sthana.ANTYA,
            antya = setOf(Svara.I, Svara.II), anekac = true, asamyogapurva = true),
        para = dev.panini.ashtadhyayi.vakya.ParaNimitta(adi = dev.panini.pratyahara.Pratyahara.AC),
        karya = dev.panini.ashtadhyayi.vakya.Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) धातोः अचि (6.4.77) यण् (6.4.81) एः अनेकाचः असंयोगपूर्वस्य",
    )

    private val iVowels = setOf(Svara.I, Svara.II)

    /** A stem that is a root in इ or ई before a vowel-initial सुप्: ग्रामण्यौ, ग्रामण्यः; not सुधी (6.4.85). */
    private fun nominal(context: DerivationState) = context.dhatuStemBeforeAc()?.first?.takeIf {
        it.varnas.lastOrNull() in iVowels && anekacAsamyogapurvaStem(it.varnas) && !NaBhuSudhiyohSutra.forbids(it) }

    override fun matches(context: DerivationState): Boolean {
        if (nominal(context) != null) return true
        // The युट् of 6.4.63 is not asiddha here, because it is taught (विधानसामर्थ्यात्, Kāśikā): दिदीये.
        if ("6.4.63" in context.appliedSutras) return false
        val dhatuIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (dhatuIndex < 0) return false
        // Outside the reduplicated लिट् the aṅga is a many-vowel root itself before इट्: चिरि + इत → चिर्यित.
        val anekacRoot = context.terms.getOrNull(dhatuIndex + 1)?.id == "it-agama" &&
            context.terms[dhatuIndex].varnas.count { it is Svara } > 1
        if (context.terms.none { it.id == "abhyasa" } && !anekacRoot && "7.4.9" !in context.appliedSutras) return false
        val dhatu = context.terms[dhatuIndex]
        val following = context.terms.getOrNull(dhatuIndex + 1) ?: return false
        val final = dhatu.varnas.lastOrNull() ?: return false
        if (context.effectiveContext.rupa.lakara == Lakara.LIT &&
            context.terms.lastOrNull()?.establishedBySutras?.contains("1.2.5") != true
        ) return false
        val isReadyAffix = following.kind == TermKind.AGAMA || following.varnas in readyAffixes
        return final in iVowels &&
            !isConjunctPreceded(dhatu.varnas) &&
            isReadyAffix &&
            following.varnas.firstOrNull() is Svara
    }

    override fun apply(context: DerivationState): DerivationChange {
        nominal(context)?.let { stem -> return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.YA), sutra),
            "6.4.82 puts य् for the final इवर्ण of the root stem ${stem.surface} before a सुप्.") }
        val dhatuIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val dhatu = context.terms[dhatuIndex]
        val following = context.terms[dhatuIndex + 1]
        return DerivationChange(
            context.replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(Vyanjana.YA), sutra)
                .concatenateFollowingTerm(dhatu.id, following.id, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            "6.4.82 substitutes यण् for the non-conjunct-preceded final i-vowel of the many-vowel aṅga.",
        )
    }

    private fun isConjunctPreceded(varnas: List<Varna>): Boolean =
        varnas.size >= 3 && varnas[varnas.lastIndex - 1] is Vyanjana && varnas[varnas.lastIndex - 2] is Vyanjana

    private val readyAffixes: Set<List<Varna>> = setOf(
        listOf(Svara.A),
        listOf(Svara.A, Vyanjana.TA, Svara.U, Vyanjana.SA),
        listOf(Svara.U, Vyanjana.SA),
        listOf(Svara.A, Vyanjana.THA, Svara.U, Vyanjana.SA),
        listOf(Svara.E),
        listOf(Svara.AA, Vyanjana.TA, Svara.E),
        listOf(Svara.I, Vyanjana.RA, Svara.E),
        listOf(Svara.AA, Vyanjana.THA, Svara.E),
    )
}
