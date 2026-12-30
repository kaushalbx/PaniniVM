package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.17 परिमाणान्तस्यासंज्ञाशाणयोः: द्विनैष्किक. The Kāśikā on 5.1.55 leaves out कुलिज too. The first member keeps its vowel, so 7.2.117 and 7.2.118 stand aside. */
object ParimanantasyasamjnashanayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.17", text = "परिमाणान्तस्यासंज्ञाशाणयोः",
    hindiExplanation = "संख्या के बाद परिमाणवाची के आदि अच् को वृद्धि होती है, संज्ञा और शाण में नहीं।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730017,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra, StandingNishedha {
    /** Where the later member has its first vowel. */
    private fun target(state: DerivationState): Pair<TaddhitaJunction, Int>? {
        val at = state.taddhitaJunction()?.takeIf { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && state.says(DerivationalEnvironment.DVIGU) } ?: return null
        val stem = at.stem.varnas
        if (!state.says(DerivationalEnvironment.PARIMANA_VACANA) || state.says(DerivationalEnvironment.SAMJNA_VISHAYA) || at.stem.endsWith("शाण") || at.stem.endsWith("कुलिज")) return null
        val first = listOf("द्वि", "त्रि", "बहु", "अध्यर्ध").map { it.toVarnas() }.firstOrNull { stem.size > it.size && stem.take(it.size) == it } ?: return null
        val start = first.size
        return at to start + stem.drop(start).indexOfFirst { it is Svara }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (at, index) = requireNotNull(target(context))
        val kept = (setOf("7.2.117", "7.2.118") - context.blockedSutras.keys).fold(context) { state, other -> state.blockSutra(other, number) }
        val vowel = at.stem.varnas[index] as Svara
        val long = requireNotNull(Varnamala.getVrddhi(vowel))
        return DerivationChange(if (long == listOf<Varna>(vowel)) kept else kept.replaceTermVarna(at.stem.id, index, long, sutra), "7.3.17 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
