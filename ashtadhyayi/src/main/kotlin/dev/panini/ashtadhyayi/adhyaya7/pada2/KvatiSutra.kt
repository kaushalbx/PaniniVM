package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.ashtadhyayi.adhyaya5.pada3.PragdisiyaOperations
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.105 क्वाति: before अत् (5.3.12) किम् becomes क्व. */
object KvatiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.105", text = "क्वाति",
    hindiExplanation = "अत् विभक्ति परे किम् को क्व आदेश होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 2, optional = false, kramaValue = 720105,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    blocks = setOf("7.2.102", "7.2.103"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.replace(context, stem(context)!!, listOf(Vyanjana.KA, Vyanjana.VA, Svara.A), sutra)
            .copy(stage = dev.panini.derivation.DerivationStage.ANGAKARYA), "7.2.105 substitutes क्व for किम् before अत्.")

    private fun stem(context: DerivationState) = PragdisiyaOperations.stemBefore(context, setOf("किम्")) { true }
        ?.takeIf { context.terms.last().sourceTaddhitaAffix == dev.panini.core.TaddhitaAffix.AT }
}
