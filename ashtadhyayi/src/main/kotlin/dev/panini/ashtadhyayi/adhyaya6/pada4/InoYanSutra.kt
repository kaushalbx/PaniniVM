package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.81 इणो यण्: the इ of the root इण् becomes यण् (य्) before a vowel-initial affix, the apavāda of इयङ् (6.4.77):
 * यन्ति, यन्तु, आयन्. Before an affix that is not kit or ṅit 7.3.84 guṇa, being para, takes the vowel first (अयनम्).
 * The reduplicated लिट् is left to 6.4.82 until 7.4.69 दीर्घ इणः किति is taught.
 */
object InoYanSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.81", text = "इणो यण्",
    hindiExplanation = "अजादि प्रत्यय परे होने पर इण् धातु के इकार को यण् आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640081,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, dev.panini.ashtadhyayi.vakya.VakyaSutra {
    /** अङ्गस्य (6.4.1) धातोः अचि (6.4.77) इणः यण्. */
    override val vakya = dev.panini.ashtadhyayi.vakya.Vakya(
        sthani = dev.panini.ashtadhyayi.vakya.Sthani(dev.panini.ashtadhyayi.vakya.Sthana.ANTYA,
            dhatuUpadeshas = setOf("इण्"), antya = setOf(Svara.I)),
        para = dev.panini.ashtadhyayi.vakya.ParaNimitta(adi = dev.panini.pratyahara.Pratyahara.AC),
        karya = dev.panini.ashtadhyayi.vakya.Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) धातोः अचि (6.4.77) इणः यण्",
    )

    private fun target(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.sourceDhatuId == "02.0041" || root.upadesha !in setOf("इण्", "इ") || root.varnas != listOf(Svara.I)) return null
        // The reduplicated लिट् (ईयतुः) also needs 7.4.69 दीर्घ इणः किति, not yet given: 6.4.82 still reads it there.
        if (context.terms.any { it.id == "abhyasa" }) return null
        val following = context.followingAffix(root) ?: return null
        if (following.firstVarna !is Svara || !context.isKngit(following.affix)) return null
        return root
    }

    override fun matches(context: DerivationState): Boolean = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(root.id, 0, listOf(Vyanjana.YA), sutra),
            "6.4.81 substitutes यण् for the इ of इण् before a vowel-initial affix.")
    }
}
