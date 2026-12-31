package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.102 उपरिस्विदासीदिति च: the ṭi of उपरि स्विदासीत् is pluta: उपरि स्विदासी३त्. */
object UparisvidasidSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.102", text = "उपरिस्विदासीदिति च",
    hindiExplanation = "उपरि स्विदासीत् की टि को अनुदात्त प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820102,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    override val plutaSvara = dev.panini.derivation.AccentType.ANUDATTA

    private val phrase = listOf("उपरि", "स्वित्", "आसीत्").map { it.toVarnas() }
    private fun same(a: List<Varna>, b: List<Varna>) = a == b || (a.size == b.size && a.dropLast(1) == b.dropLast(1) && a.last() == Vyanjana.DA && b.last() == Vyanjana.TA)
    private fun target(state: DerivationState) = state.terms.windowed(3).firstOrNull { w ->
        w.indices.all { same(w[it].word(), phrase[it]) } && unmarked(state, w[2])
    }?.get(2)
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in उपरि स्विदासीत्", sutra)
}
