package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.119: घ्वसोरेद्धावभ्यासलोपश्च. */
object GhvasorEddhavabhyasalopashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.119",
    text = "घ्वसोरेद्धावभ्यासलोपश्च",
    hindiExplanation = "हि परे होने पर घु-संज्ञक दा को एकार आदेश होता है और अभ्यास का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640119,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LOT) return false
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        // The same operation prescribes abhyāsa-lopa, so let the juhotyādi
        // reduplication be introduced before this rule consumes it.
        if (dhatu.gana == dev.panini.core.DhatuGana.JUHOTYADI && context.terms.none { it.id == "abhyasa" }) return false
        val ending = context.terms.lastOrNull { it.kind != TermKind.DHATU }
        // एद्धौ: ए before हि (3.4.87 gives हि; दा is vowel-final, so 6.4.101 does not make it धि).
        val dhiEnvironment = ending?.varnas == hi || ending?.varnas == dhi ||
            context.allEffectiveTerms.any { it.upadesha == "सिप्" && it.varnas.isEmpty() }
        // हौ: the root stands directly before हि; a णिच् or vikaraṇa between them (धापय) is not this site.
        val beforeEnding = context.terms.getOrNull(context.terms.indexOf(ending) - 1)
        return beforeEnding === dhatu && dhatu.upadesha in juhotyadiGhu && !completed(dhatu.varnas) && dhiEnvironment
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val ending = context.terms.lastOrNull { it.kind != TermKind.DHATU }
        val endingSurvives = ending?.varnas == dhi || ending?.varnas == hi
        var state = context.substituteTermVarnas(
            dhatu.id,
            if (endingSurvives) listOf(dhatu.varnas.first(), Svara.E) else listOf(dhatu.varnas.first(), Svara.E, Vyanjana.HA, Svara.I),
            Svara.AA,
            listOf(Svara.E),
            sutra,
        )
        if (ending != null && ending.varnas != hi) {
            state = state.substituteTermVarnas(
                ending.id,
                if (endingSurvives) listOf(Vyanjana.HA, Svara.I) else emptyList(),
                Vyanjana.DHA,
                if (endingSurvives) listOf(Vyanjana.HA) else emptyList(),
                sutra,
            )
        }
        if (state.terms.any { it.id == "abhyasa" }) state = state.removeTerm("abhyasa", sutra = sutra)
        return DerivationChange(state, "6.4.119 forms देहि, धेहि from the ghu roots दा, धा before हि.")
    }

    private val dhi = listOf(Vyanjana.DHA, Svara.I)
    private val hi = listOf(Vyanjana.HA, Svara.I)
    /** 1.1.20 दाधा घ्वदाप्: the ghu roots of the juhotyādi class, where श्लु leaves the root directly before हि. */
    private val juhotyadiGhu = setOf("डुदाञ्", "डुधाञ्")

    /** दे, धे or देहि, धेहि: the ए already stands, with or without the ending. */
    private fun completed(varnas: List<dev.panini.shiksha.Varna>) = varnas.size >= 2 && varnas[1] == Svara.E &&
        (varnas.size == 2 || varnas.drop(2) == listOf(Vyanjana.HA, Svara.I))
}
