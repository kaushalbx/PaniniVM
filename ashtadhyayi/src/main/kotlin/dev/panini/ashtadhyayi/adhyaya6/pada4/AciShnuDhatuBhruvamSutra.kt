package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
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
 * 6.4.77 अचि श्नुधातुभ्रुवां य्वोरियङुवङौ: the final इ/ई or उ/ऊ of श्नु, of a dhātu, or of भ्रू becomes इय्/उव् (ङित्,
 * so only the last sound, 1.1.53) before a vowel-initial affix: स्तुवन्ति, ब्रुवन्ति, शक्नुवन्ति, तुष्टुवतुः.
 *
 * Read only where nothing stronger applies: a kit/ṅit affix (elsewhere 7.3.84 guṇa, being para, takes the vowel:
 * नयति, स्तवानि), and none of its apavādas — 6.4.81 इणो यण् (यन्ति), 6.4.82 एरनेकाचोऽसंयोगपूर्वस्य (निन्यतुः,
 * बिभ्यति), 6.4.87 हुश्नुवोः सार्वधातुके (जुह्वति, सुन्वन्ति), 6.4.88 भुवो वुग्लुङ्लिटोः (बभूवतुः).
 */
object AciShnuDhatuBhruvamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.77", text = "अचि श्नुधातुभ्रुवां य्वोरियङुवङौ",
    hindiExplanation = "अजादि प्रत्यय परे श्नु, धातु और भ्रू के इवर्ण-उवर्ण को इयङ्-उवङ् आदेश होते हैं।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640077,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra, dev.panini.ashtadhyayi.vakya.VakyaSutra {
    /**
     * अङ्गस्य (6.4.1) श्नुधातुभ्रुवां य्वोः इयङुवङौ अचि. भ्रू is a nominal stem the engine does not derive here, so the
     * sentence names श्नु and the dhātu.
     */
    override val vakya = dev.panini.ashtadhyayi.vakya.Vakya(
        sthani = dev.panini.ashtadhyayi.vakya.Sthani(dev.panini.ashtadhyayi.vakya.Sthana.ANTYA,
            antya = setOf(Svara.I, Svara.II, Svara.U, Svara.UU), alsoAffixes = setOf("श्नु")),
        para = dev.panini.ashtadhyayi.vakya.ParaNimitta(adi = dev.panini.pratyahara.Pratyahara.AC),
        karya = dev.panini.ashtadhyayi.vakya.Karya.ADESHA,
        anuvrtti = "अङ्गस्य (6.4.1) अचि श्नुधातुभ्रुवां य्वोः इयङुवङौ",
    )

    private val iVarna = setOf(Svara.I, Svara.II)
    private val uVarna = setOf(Svara.U, Svara.UU)

    private fun target(context: DerivationState): DerivationTerm? {
        if ("6.4.63" in context.appliedSutras) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        // आम् is not kit, so the root has guṇa before it: अयाञ्चक्रे.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.any { it.upadesha == "आम्" || it.sourceDhatuId == "04.0038" }) return null
        val shnu = context.terms.firstOrNull { it.kind == TermKind.PRATYAYA && it.matchesUpadesha("श्नु") }
        val term = shnu ?: root
        val final = term.varnas.lastOrNull() as? Svara ?: return null
        // In लिङ् झ is रन् (3.4.105), which begins with no vowel: अश्नुवीरन्.
        if (context.effectiveContext.rupa.lakara == Lakara.LING && context.terms.last().upadesha == "झ" && "3.4.105" !in context.appliedSutras) return null
        if (final !in iVarna && final !in uVarna) return null
        // The सीयुट् with its इट् after कुटादि is ṅit (1.2.1): कुविषीष्ट.
        if (term === root && dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.governs(root) && context.terms.any { it.id == "siyut" } &&
            context.terms.getOrNull(context.terms.indexOf(root) + 1)?.let { it.id == "it-agama" && it.varnas == listOf(Svara.I) } == true) return root
        // The ṅit यासुट् with the ईट् of 7.3.95: स्तुवीयात्.
        if (term === root && context.yasutAfter(root)?.varnas?.firstOrNull() == Svara.II) return root
        val following = context.followingAffix(term) ?: return null
        // 7.3.88 keeps guṇa from सू before a tiṅ, so the उवङ् has its place there: सुवै.
        if (following.firstVarna !is Svara || !context.isKngit(following.affix) &&
            !dev.panini.ashtadhyayi.adhyaya7.pada3.BhusuvosTingiSutra.forbidsSu(root, following.affix)) return null
        val lakara = context.effectiveContext.rupa.lakara
        val sarvadhatuka = following.affix.sourceTingAffix != null && lakara != null &&
            (lakara !in setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG) || "3.4.117" in context.appliedSutras && lakara == Lakara.LIT) || following.affix.id == "krt" && following.affix.upadesha in dev.panini.ashtadhyayi.shitKrt // सुन्वत्
        if (term === root) {
            if (root.sourceDhatuId != "02.0041" && root.upadesha in setOf("इण्", "इ") && root.varnas == listOf(Svara.I)) return null              // 6.4.81
            if (final in iVarna && (ErAnekacoAsamyogapurvasyaSutra.matches(context) || anekacAsamyogapurva(context, root))) return null // 6.4.82
            if (sarvadhatuka && HushnuvohSarvadhatukeSutra.takesYan(context, root)) return null // जुह्वति
            if (root.matchesUpadesha("भू") && (lakara == Lakara.LIT || lakara == Lakara.LUNG)) return null  // 6.4.88
        } else {
            if (sarvadhatuka && HushnuvohSarvadhatukeSutra.takesYan(context, term)) return null // सुन्वन्ति
        }
        return term
    }

    /** A root stem in इ, ई, उ, ऊ before a vowel-initial सुप् where 6.4.82–6.4.83 do not reach (one vowel, a cluster, or 6.4.85): श्रियौ, भ्रुवौ, स्वभुवौ. */
    private fun nominal(context: DerivationState): DerivationTerm? = context.dhatuStemBeforeAc()?.first?.takeIf { stem ->
        val last = stem.varnas.lastOrNull()
        (last in iVarna || last in uVarna) && (NaBhuSudhiyohSutra.forbids(stem) || !anekacAsamyogapurvaStem(stem.varnas)) }

    override fun matches(context: DerivationState): Boolean = context.appliedSutras.none { it == "6.4.84" || it == "6.4.86" } && nominal(context) != null || sutra !in context.appliedSutras &&
        // Before the सन् with इट् the root is doubled and takes guṇa instead: शिश्रयिषति.
        !(context.terms.any { it.upadesha == "सन्" } && context.terms.none { it.id == "abhyasa" }) && target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = nominal(context) ?: requireNotNull(target(context))
        val final = term.varnas.last()
        val replacement = if (final in iVarna) listOf(Svara.I, Vyanjana.YA) else listOf(Svara.U, Vyanjana.VA)
        return DerivationChange(
            context.replaceTermVarnaRange(term.id, term.varnas.lastIndex, 1, replacement, emptyMap(), sutra),
            "6.4.77 substitutes ${if (final in iVarna) "इय्" else "उव्"} for the final vowel before a vowel-initial affix.")
    }
}

/** 6.4.82's aṅga: more than one vowel (abhyāsa included) and no consonant cluster before the final इवर्ण (बिभ्यति). */
private fun anekacAsamyogapurva(context: DerivationState, root: DerivationTerm): Boolean {
    val anga = context.terms.take(context.terms.indexOf(root) + 1).filter { it.kind == TermKind.DHATU }.flatMap { it.varnas }
    val beforeFinal = anga.dropLast(1)
    return anga.count { it is Svara } > 1 && !(beforeFinal.lastOrNull() is Vyanjana && beforeFinal.getOrNull(beforeFinal.lastIndex - 1) is Vyanjana)
}
