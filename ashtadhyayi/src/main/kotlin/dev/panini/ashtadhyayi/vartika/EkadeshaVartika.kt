package dev.panini.ashtadhyayi.vartika

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * A vārttika of 6.1.84–6.1.111 on two words that meet: a final अ or आ and the vowel after it give place to one vowel, against 6.1.87 and 6.1.88.
 * [Result.VRDDHI] gives the vṛddhi of the later vowel, [Result.PARARUPA] that vowel itself.
 */
abstract class EkadeshaVartika(
    slug: String, private val on: String, text: String, hindi: String, private val result: Result, vibhasha: Boolean = false,
) : Sutra<DerivationState, DerivationChange>(
    number = "vartika:$on:$slug", text = text, hindiExplanation = hindi, type = if (vibhasha) SutraType.VIBHASHA else SutraType.APAVADA, chapter = 6, pada = 1,
    optional = vibhasha, kramaValue = 610000 + on.substringAfterLast('.').toInt(), role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA, blocks = setOf("6.1.87", "6.1.88", "6.1.94", "6.1.101"),
), DerivationSutra {
    enum class Result { VRDDHI, PARARUPA }

    override val source = SutraSource.Vartika(on, text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/$on.htm")

    /** Whether the vārttika names these two words. */
    protected abstract fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState): Boolean

    /** The two vowels it is about: अ and any vowel after it, where nothing else is said. */
    protected open fun meets(left: Varna?, right: Varna?) = left in setOf(Svara.A, Svara.AA) && right is Svara

    protected fun DerivationState.inCompound() = context.has(DerivationalEnvironment.SAMASA_PURVAPADA)

    protected fun DerivationTerm.isWord(vararg words: String) = words.any { varnas == it.toVarnas() }

    /** The word begins with [starts], whatever ending follows: ऊहिनी, ऊहिन्याः. */
    protected fun DerivationTerm.beginsWith(vararg starts: String) = starts.any { start -> start.toVarnas().let { varnas.take(it.size) == it } }

    private fun target(state: DerivationState): Pair<DerivationTerm, DerivationTerm>? = if (state.stage == DerivationStage.FINAL) null
        else state.terms.zipWithNext().firstOrNull { (left, right) ->
            meets(left.varnas.lastOrNull(), right.varnas.firstOrNull()) && !state.isBlockedAtBoundary(sutra, left.id, right.id) &&
                names(left, right, state) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (left, right) = requireNotNull(target(context))
        if (result == Result.PARARUPA) return DerivationChange(context.pararupaAtBoundary(left.id, right.id, sutra).copy(stage = DerivationStage.PADA_FORMED),
            "$text: ${left.surface} and ${right.surface} join in the later vowel.")
        val long = requireNotNull(Varnamala.getVrddhi(right.varnas.first() as Svara))
        val joined = context.replaceTermVarna(left.id, left.varnas.lastIndex, long, sutra).deleteTermVarnas(right.id, 0, 1, sutra)
            .concatenateAfterInitialVowelCoalescence(left.id, right, sutra, transferDeferredDesignations = true,
                coalescedLeftVarnaIndices = left.varnas.lastIndex until left.varnas.lastIndex + long.size)
        return DerivationChange(joined.copy(stage = DerivationStage.PADA_FORMED), "$text: ${left.surface} and ${right.surface} join in vṛddhi.")
    }
}
