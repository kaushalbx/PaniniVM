package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.TingantaPada

/** Morphological recognition of the unprefixed imperative तिष्ठ, or भावे स्थीयताम्, used inside a loop. */
object NaturalLoopStop {
    fun matches(invocation: Invocation): Boolean {
        val head = invocation.vakya.padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return false
        return invocation.vakya.padas.size == 1 &&
            head.dhatu.mulaDhatu == "स्था" &&
            head.dhatu.sanadiPratyayas.isEmpty() &&
            head.upasargas.isEmpty() &&
            head.lakara == Lakara.LOT &&
            (head.ting.text == "सिप्" || head.isBhaveImperative())
    }

    const val RETIRED_CODE: String = "RETIRED_LOOP_EXIT"

    /**
     * The older loop exit वि + स्था + लोट् + सिप् (वितिष्ठ) is retired: plain तिष्ठ leaves the loop. The fix rewrites
     * the word without वि.
     */
    fun retiredDiagnostic(invocation: Invocation): ScriptStopDiagnostic? {
        val head = invocation.vakya.padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return null
        if (invocation.vakya.padas.size != 1 || head.dhatu.mulaDhatu != "स्था" || head.dhatu.sanadiPratyayas.isNotEmpty() ||
            head.upasargas != listOf("वि") || head.lakara != Lakara.LOT || head.ting.text != "सिप्") return null
        val span = head.sourceSpan
        val corrections = if (span != null) listOf(dev.panini.vyakaranam.ast.SourceCorrection(span, "स्था + लोट् + सिप्",
            "वि इति अपनय (remove वि)")) else emptyList()
        return ScriptStopDiagnostic(
            code = RETIRED_CODE,
            message = "'वि + स्था + लोट् + सिप्' इति पुराणं रूपम्; आवृत्तेः निर्गन्तुं 'स्था + लोट् + सिप्' (तिष्ठ) लिखत। " +
                "(The older loop exit is retired: write स्था + लोट् + सिप्.)",
            span = span, offendingText = head.sourceText, corrections = corrections,
        )
    }
}

/** 3.4.69 भावे: the impersonal imperative of an akarmaka root, always third person singular ātmanepada: स्थीयताम्. */
internal fun TingantaPada.isBhaveImperative(): Boolean =
    vikarana == dev.panini.vyakaranam.ast.Vikarana.YAK && lakara == Lakara.LOT && ting.affix == dev.panini.core.TingAffix.TA
