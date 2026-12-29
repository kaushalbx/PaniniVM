package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.isDhatuStem
import dev.panini.ashtadhyayi.adhyaya1.pada3.YathasamkhyamSutra
import dev.panini.core.Linga
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.1.12: ṭā-ṅasi-ṅasām-ina-āt-syāḥ.
 * For an a-ending stem, the affixes ṭā, ṅasi, and ṅas are replaced by ina, āt, and sya respectively.
 * Uses 1.3.10 (Yathāsaṃkhyam) logic for ordered mapping.
 */
object TangasingsamInatsyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.12",
    text = "टाङसिङसामिनात्स्याः",
    hindiExplanation = "अकारान्त अङ्ग के बाद टा, ङसि और ङस् के स्थान पर क्रमशः इन, आत् और स्य आदेश होते हैं।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710012,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    dependencies = setOf("6.4.1", "1.3.10")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // Jurisdictional check: Must be in Aṅga section
        if ("6.4.1" !in context.activeAdhikaras) return false

        if (context.terms.size < 2) return false
        if (context.effectiveContext.rupa.linga == Linga.STRI) return false
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // 1. Stem must end in 'a'
        if (stem.varnas.lastOrNull() != Svara.A || // अतः: short अ alone
            dev.panini.ashtadhyayi.adhyaya8.pada2.NaMuNeSutra.named(stem) && affix.sourceSupAffix == dev.panini.core.SupAffix.TA || // अमुना
            stem.isDhatuStem()) return false

        if (affix.varnas in SupSubstitutionVarnas.pronounEndings) return false

        val replacement = YathasamkhyamSutra.map(affix.upadesha, sources, targets) ?: return false
        return affix.varnas != replacement
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        val replacement = requireNotNull(YathasamkhyamSutra.map(affix.upadesha, sources, targets))

        // Genitive 'sya' often triggers immediate merger in simplified logic,
        // but here we keep them as distinct terms for the engine to process normally.
        val newState = context.replaceWholeAffix(affix.id, replacement, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume)

        return DerivationChange(
            state = newState,
            explanation = "7.1.12: Substituted ${YathasamkhyamSutra.map(affix.upadesha, sources, targetLabels)} for ${affix.upadesha} after a-stem (Yathāsaṃkhyam)."
        )
    }

    private val sources = listOf("टा", "ङसि", "ङस्")
    private val targets: List<List<Varna>> = listOf(
        listOf(Svara.I, Vyanjana.NA, Svara.A),
        listOf(Svara.AA, Vyanjana.TA),
        listOf(Vyanjana.SA, Vyanjana.YA, Svara.A),
    )
    private val targetLabels = listOf("इन", "आत्", "स्य")
}
