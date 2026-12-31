package dev.panini.ashtadhyayi

import dev.panini.ashtadhyayi.TaddhitaJunction
import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.ashtadhyayi.adhyaya7.pada3.NaYvabhyamPadantabhyamSutra
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Where the later member of a compound begins, and the ways in which the first vowels of the two members take vṛddhi: (first, later). */
internal class MemberVrddhi(val start: Int, vararg val ways: Pair<Boolean, Boolean>)

/** A sūtra of 7.3.10 उत्तरपदस्य: before a taddhita with ञ्, ण् or क् it gives vṛddhi by member, in place of 7.2.117–7.2.118. */
abstract class UttarapadaVrddhiSutra internal constructor(number: String, text: String, hindi: String, bars: Set<String> = emptySet()) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi,
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730000 + number.substringAfterLast('.').toInt(),
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.117", "7.2.118", "7.3.20") + bars,
), DerivationSutra {
    internal abstract fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi?

    /** What another sūtra does to the first member on the way. */
    internal open fun prepared(state: DerivationState, stem: DerivationTerm): DerivationState = state

    override val hasAlternatives = true

    private fun target(state: DerivationState): Pair<TaddhitaJunction, MemberVrddhi>? = state.taddhitaJunction()?.takeIf {
        sutra !in state.appliedSutras && NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) }?.let { at -> place(at.stem.varnas, state)?.let { at to it } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (at, place) = requireNotNull(target(state))
        val kept = (setOf("7.2.117", "7.2.118") - state.blockedSutras.keys).fold(prepared(state, at.stem)) { now, other -> now.blockSutra(other, number) }
        val sounds = at.stem.varnas
        val spots = listOf(sounds.indexOfFirst { it is Svara }, (place.start until sounds.size).first { sounds[it] is Svara })
        return place.ways.map { (first, later) ->
            // The later vowel is changed first, so that the earlier one keeps its place.
            val changed = spots.zip(listOf(first, later)).filter { it.second }.map { it.first }.sortedDescending().fold(kept) { now, index ->
                // न य्वाभ्यां (7.3.3) holds for the later member too (vārttika): पूर्वत्रैयलिन्द.
                val glide = sounds.getOrNull(index - 1)
                if (index != spots[0] && state.says(DerivationalEnvironment.PADANTA_YAN) && (glide == Vyanjana.YA || glide == Vyanjana.VA)) return@fold now.replaceTermVarna(at.stem.id, index - 1,
                    listOf(if (glide == Vyanjana.YA) Svara.AI else Svara.AU, glide), "7.3.3")
                val long = requireNotNull(Varnamala.getVrddhi(sounds[index] as Svara))
                if (long == listOf(sounds[index])) now else now.replaceTermVarna(at.stem.id, index, long, sutra) }
            DerivationChange(changed.retaining(sutra), "$number gives vṛddhi by member in ${at.stem.surface}.")
        }
    }

    internal companion object {
        val LATER = arrayOf(false to true)
        val BOTH = arrayOf(true to true)
        val FIRST_OPTIONAL = arrayOf(true to true, false to true)
        val DIK = listOf("पूर्व", "अपर", "दक्षिण", "उत्तर")

        /** The start of the later member, the longest of [members] that ends [stem]. */
        fun later(stem: List<Varna>, members: Collection<String>): Int? = members.map { it.toVarnas() }.filter { stem.size > it.size && stem.takeLast(it.size) == it }.maxOfOrNull { it.size }?.let { stem.size - it }

        /** The start of what follows the longest of [members] that begins [stem]. Where the last अ of it has run into the next vowel, that vowel is the start: पूर्वेषुकामशमी. */
        fun after(stem: List<Varna>, members: Collection<String>): Int? = members.map { it.toVarnas() }.mapNotNull { member ->
            if (stem.size > member.size && stem.take(member.size) == member) member.size
            else if (stem.size > member.size && stem.take(member.size - 1) == member.dropLast(1) && stem[member.size - 1] is Svara) member.size - 1 else null }.maxOrNull()
    }
}
