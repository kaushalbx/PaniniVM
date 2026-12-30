package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.88 भूसुवोस्तिङि: अभूत्, अभूः; सुवै, सुवावहै; but भवति. */
object BhusuvosTingiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.88", text = "भूसुवोस्तिङि",
    hindiExplanation = "भू और सू को सार्वधातुक तिङ् परे गुण नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730088,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** सूतेर्लुग्विकरणस्येदं ग्रहणम्: the सू of the अदादि, right before the tiṅ. */
    fun forbidsSu(stem: DerivationTerm, affix: DerivationTerm) = stem.sourceDhatuId == "02.0025" && affix.sourceTingAffix != null

    /** भू meets the tiṅ itself once सिच् is gone (अभूत्); in the parasmaipada 2.4.77 takes it away. Before इट्-सिच् it takes guṇa (अभविषाताम्). */
    fun forbidsBhu(stem: DerivationTerm, context: DerivationState) = context.effectiveContext.rupa.lakara == Lakara.LUNG && stem.matchesUpadesha("भू") &&
        (context.terms.none { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() } || context.terms.lastOrNull()?.sourceTingAffix?.pada == PadaType.PARASMAIPADA)

    /** 7.3.84 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.88 acts through 7.3.84.")
}
