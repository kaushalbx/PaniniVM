package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.19 हृद्भगसिन्ध्वन्ते पूर्वपदस्य च: सौहार्द, सौभाग्य, सौभागिनेय, साक्तुसैन्धव. This gives the later member its vowel; 7.2.117 and 7.2.118 give the first. */
object HrdbhagasindhvanteSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.19", text = "हृद्भगसिन्ध्वन्ते पूर्वपदस्य च",
    hindiExplanation = "हृद्, भग, सिन्धु अन्त वाले अङ्ग के दोनों पदों के आदि अच् को वृद्धि होती है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730019,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val members = listOf("हृद्", "हृदय", "भग", "भगा", "सिन्धु").map { it.toVarnas() }

    private fun target(state: DerivationState): Pair<TaddhitaJunction, Int>? = state.taddhitaJunction()?.takeIf { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && sutra !in state.appliedSutras }?.let { at ->
        // सुभगिन: 4.1.126 has already put इन for the last sound.
        val sounds = at.stem.varnas.dropLastWhile { it == Svara.A }
        val stem = if (sounds.takeLast(2) == listOf(Svara.I, Vyanjana.NA)) sounds.dropLast(2) + Svara.A else at.stem.varnas
        members.firstOrNull { stem.size > it.size && stem.takeLast(it.size) == it }?.let { at to stem.size - it.size + it.indexOfFirst { v -> v is Svara } }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (at, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(at.stem.id, index, requireNotNull(Varnamala.getVrddhi(at.stem.varnas[index] as Svara)), sutra),
            "7.3.19 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
