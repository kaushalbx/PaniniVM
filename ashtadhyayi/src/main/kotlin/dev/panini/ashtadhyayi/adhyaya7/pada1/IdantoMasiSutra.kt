package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.46 इदन्तो मसि: पुनस्त्वोद्दीपयामसि, शलभान् भञ्जयामसि, त्वयि रात्रि वसामसि. */
object IdantoMasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.46", text = "इदन्तो मसि",
    hindiExplanation = "वेद में मस् के अन्त में इ होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710046,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("8.2.66"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LAT && context.terms.last().let { it.upadesha == "मस्" && it.varnas == "मस्".toVarnas() }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 2, listOf(Vyanjana.SA, Svara.I), sutra), "7.1.46 ends मस् in इ.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.46 declined.", applied = false))
}
