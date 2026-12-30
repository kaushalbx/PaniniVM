package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.16 वर्षस्याभविष्यति: द्विवार्षिक. The first member keeps its vowel, so 7.2.117 and 7.2.118 stand aside. */
object VarshasyabhavishyatiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.16", text = "वर्षस्याभविष्यति",
    hindiExplanation = "संख्या के बाद वर्ष के आदि अच् को वृद्धि होती है, भविष्यत् में नहीं।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730016,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra, StandingNishedha {
    /** Where the later member has its first vowel. */
    private fun target(state: DerivationState): Pair<TaddhitaJunction, Int>? {
        val at = state.taddhitaJunction()?.takeIf { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && state.says(DerivationalEnvironment.DVIGU) } ?: return null
        val stem = at.stem.varnas
        if (state.says(DerivationalEnvironment.BHAVISHYATI)) return null
        val members = listOf("वर्ष".toVarnas())
        val start = members.firstOrNull { member -> stem.size > member.size && stem.takeLast(member.size).drop(2) == member.drop(2) && stem.takeLast(member.size).first() == member.first() }?.let { stem.size - it.size } ?: return null
        return at to start + stem.drop(start).indexOfFirst { it is Svara }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (at, index) = requireNotNull(target(context))
        val kept = (setOf("7.2.117", "7.2.118") - context.blockedSutras.keys).fold(context) { state, other -> state.blockSutra(other, number) }
        val vowel = at.stem.varnas[index] as Svara
        val long = requireNotNull(Varnamala.getVrddhi(vowel))
        return DerivationChange(if (long == listOf<Varna>(vowel)) kept else kept.replaceTermVarna(at.stem.id, index, long, sutra), "7.3.16 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
