package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.99 अड् गार्ग्यगालवयोः: अरोदत्, अरोदः; अस्वपत्, अश्वसत्, प्राणत्, अजक्षत्. */
object AdGargyagalavayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.99", text = "अड् गार्ग्यगालवयोः",
    hindiExplanation = "गार्ग्य और गालव के मत में रुद् आदि से पर अपृक्त सार्वधातुक को अट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730099,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.98"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = RudashcaPancabhyahSutra.affix(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(RudashcaPancabhyahSutra.affix(context)).let { affix -> context.replaceTermVarna(affix.id, 0, listOf(Svara.A, affix.varnas.first()), sutra) }, "7.3.99 adds अट् to the ending.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.99 declined.", applied = false))
}
