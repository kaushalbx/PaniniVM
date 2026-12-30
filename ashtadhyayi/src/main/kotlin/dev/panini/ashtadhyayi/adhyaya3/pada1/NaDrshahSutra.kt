package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.47 न दृशः: अदर्शत् by अङ् (3.1.57), or अद्राक्षीत्. */
object NaDrshahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.47", text = "न दृशः",
    hindiExplanation = "दृश् से पर च्लि को क्स नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 3, pada = 1, optional = false, kramaValue = 310047,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(root: DerivationTerm) = root.varnas == listOf(Vyanjana.DA, Svara.R, Vyanjana.SHA)

    /** 3.1.45 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "3.1.47: no क्स after दृश्.")
}
