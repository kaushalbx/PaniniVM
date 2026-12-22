package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 7.3.110: ṛto ṅi-sarvanāmasthānayoḥ.
 * Applies guṇa ('a' + 'r' = 'ar') to ṛ-ending stems ('pitṛ', 'mātṛ', 'dātṛ') before sarvanāmasthāna affixes or locative singular 'ṅi'.
 */
object RtoNgiSarvanamasthanayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.110",
    text = "ऋतो ङिसर्वनामस्थानयोः",
    hindiExplanation = "ऋकारान्त अङ्ग को गुण (अर्) होता है ङि और सर्वनामस्थान विभक्तियों के परे होने पर।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730110,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // In the neuter सु and अम् are gone (7.1.23), and शि is not such an ending for a ऋ stem: कर्तृ, कर्तॄणि.
        if (context.effectiveContext.rupa.linga == dev.panini.core.Linga.NAPUMSAKA) return false
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        if (stem.varnas.lastOrNull() != Svara.R) return false

        val isEligibleAffix = affix.id in setOf("sup-su", "sup-au", "sup-jas", "sup-am", "sup-aut", "sup-ngi") ||
            affix.upadesha in setOf("सुँ", "औ", "जस्", "अम्", "औट्", "ङि")
        return isEligibleAffix
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val guna = listOf(Svara.A, Vyanjana.RA)
        val result = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, guna, sutra)

        return DerivationChange(
            state = result
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.110: Applied guṇa 'ar' to ṛ-stem '${stem.surface}' before sarvanāmasthāna/ṅi (becoming ${result.terms.first { it.id == stem.id }.surface})."
        )
    }
}
