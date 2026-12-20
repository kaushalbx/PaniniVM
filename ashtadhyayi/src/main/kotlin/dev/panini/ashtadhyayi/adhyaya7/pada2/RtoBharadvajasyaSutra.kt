package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.63 ऋतो भारद्वाजस्य. 7.2.61 and 7.2.62 deny इट् before थल् to an aniṭ root that ends in a vowel or has अ in
 * upadeśa; in Bhāradvāja's view that denial holds only for ṛ-final roots, so for the others इट् is optional:
 * उवोढ or उवहिथ, ददाथ or ददिथ. The engine keeps the denial by default; this rule is the optional इट्.
 */
object RtoBharadvajasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.63",
    text = "ऋतो भारद्वाजस्य",
    hindiExplanation = "भारद्वाज के मत में थल् में इट् का निषेध केवल ऋकारान्त धातुओं के लिए है, अतः अन्य अनिट् धातुओं से थल् में इट् विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = true,
    kramaValue = 720063,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState): Boolean = targetIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val index = requireNotNull(targetIndex(state))
        val target = state.terms[index]
        val itAgama = DerivationTerm(
            "it-agama", "इट्", TermKind.AGAMA,
            upadesha = "इट्",
            createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = target.id,
            mergeIntoAugmentTarget = false,
        )
        return listOf(
            DerivationChange(state.copy(terms = state.terms.take(index) + itAgama + state.terms.drop(index),
                stage = maxOf(state.stage, DerivationStage.IT_PROCESSED)),
                "7.2.63 inserts the optional इट् before थल् (Bhāradvāja)."),
            DerivationChange(state, "7.2.63 declined: 7.2.61/7.2.62 keep थल् aniṭ.", applied = false),
        )
    }

    private fun targetIndex(context: DerivationState): Int? {
        if (sutra in context.appliedSutras) return null
        if (context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        if ((context.allEffectiveTerms + context.droppedTerms).any { it.upadesha == "इट्" }) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0 || rootIndex != context.terms.lastIndex - 1) return null
        val root = context.terms[rootIndex]
        val ending = context.terms.last()
        if (ending.upadesha != "थल्" || ending.varnas.firstOrNull() != Vyanjana.THA || ending.itProcessingPending) return null
        if (root.itStatus != ItStatus.ANIT) return null
        // Read the root as listed: guṇa has already made कृ into कर्.
        val source = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: return null
        // 7.2.13 keeps the eight krādi roots aniṭ throughout liṭ: शुश्रोथ.
        val surface = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceSurface }
        if (surface in setOf("कृ", "सृ", "भृ", "वृ", "स्तु", "द्रु", "स्रु", "श्रु")) return null
        val last = source.lastOrNull() ?: return null
        if (last == Svara.R || last == Svara.RR) return null
        // 7.2.61 अचस्तास्वत्: a vowel-final root; 7.2.62 उपदेशेऽत्वतः: a root with अ in upadeśa.
        val vowelFinal = last is Svara
        val hasA = source.any { it == Svara.A }
        return if (vowelFinal || hasA) rootIndex + 1 else null
    }
}
