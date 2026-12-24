package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalMeaning
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.3.24 इदमस्थमुः: थमु after इदम्, setting aside थाल्: इत्थम्. एतद् takes it too (Kāśikā on 5.3.5: थमुप्रत्ययः पुनरेतद उपसंख्येयः). */
object IdamasThamuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.24", text = "इदमस्थमुः",
    hindiExplanation = "प्रकार अर्थ में इदम् से थमु प्रत्यय होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530024,
    role = SutraRole.Apavada, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    blocks = setOf("5.3.23"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        PragdisiyaOperations.awaitsAffix(context, setOf(DerivationalMeaning.PRAKARA), setOf("इदम्", "एतद्"))

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        PragdisiyaOperations.add(context, TaddhitaAffix.THAMU, sutra), "5.3.24 prescribes ${TaddhitaAffix.THAMU.upadesha}.")
}
