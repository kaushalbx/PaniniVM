package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.86 गुरोरनृतोऽनन्त्यस्याप्येकैकस्य प्राचाम्: in a call from afar, in the view of the eastern teachers, a heavy
 * vowel other than ऋ may be pluta even when it is not the last, one at a time. Kāśikā: दे३वदत्त, देवद३त्त, देवदत्त३;
 * य३ज्ञदत्त, यज्ञद३त्त; कृष्णमि३त्र (not the ऋ). Optional: declining keeps the last-vowel pluta of 8.2.84.
 */
object GurorAnrtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.86", text = "गुरोरनृतोऽनन्त्यस्याप्येकैकस्य प्राचाम्",
    hindiExplanation = "दूर से बुलाने में प्राचीन आचार्यों के मत से ऋ से भिन्न अनन्त्य गुरु वर्ण को भी एक-एक करके प्लुत होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820086,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    private val long = setOf(Svara.AA, Svara.II, Svara.UU, Svara.LL, Svara.E, Svara.AI, Svara.O, Svara.AU)
    private fun term(state: DerivationState) = if (!state.env(DerivationalEnvironment.DURAD_DHUTA)) null
        else state.terms.lastOrNull { it.surface.isNotEmpty() }?.takeIf { t -> state.samjnas.any { it.targetId == t.id && it.samjna == Samjna.Phono.PLUTA } }
    private fun candidates(term: DerivationTerm): List<Int> {
        val v = term.varnas
        val last = v.indexOfLast { it is Svara }
        return v.indices.filter { i ->
            val s = v[i]
            i < last && s is Svara && s != Svara.R && s != Svara.RR &&
                (s in long || (v.getOrNull(i + 1).let { it != null && it !is Svara } && v.getOrNull(i + 2).let { it != null && it !is Svara }))
        }
    }
    override fun matches(context: DerivationState) = term(context)?.let { candidates(it).isNotEmpty() } == true
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val term = requireNotNull(term(state))
        val keepLast = DerivationChange(state.copy(samjnas = state.samjnas - SamjnaAssignment(term.id, Samjna.Phono.PLUTA) + SamjnaAssignment("${term.id}@last", Samjna.Phono.PLUTA)),
            "$sutra: the last vowel of ${term.surface} stays pluta (8.2.84).")
        return listOf(keepLast) + candidates(term).map { i ->
            DerivationChange(state.copy(samjnas = state.samjnas - SamjnaAssignment(term.id, Samjna.Phono.PLUTA) + vowelPluta(term, i)),
                "$sutra: the heavy ${term.varnas[i].devanagari} of ${term.surface} is pluta instead of its last vowel.")
        }
    }
    override fun apply(context: DerivationState) = applyAll(context).first()
}
