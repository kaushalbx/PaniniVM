package dev.panini.execution

import dev.panini.core.StriAffix
import dev.panini.derivation.StriPratyayaEngine
import dev.panini.derivation.StriPratyayaRequest
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.vyakaranam.ast.SankhyaPuranaPada

/** Shares actual affix licensing between agreement analysis and readable generation. */
object OrdinalFeminineDerivation {
    private val feminine = StriPratyayaEngine()

    /**
     * An ordinal agreeing with a feminine noun but written without a strī affix: the affix is the one a sūtra licenses,
     * trying the apavāda first (4.1.15 टिड्ढाणञ्… ङीप् for the टित् मट्, पञ्चमी) before the utsarga 4.1.4 अजाद्यतष्टाप् (द्वितीया).
     */
    fun agreeing(pada: SankhyaPuranaPada): Pair<StriAffix, String> {
        pada.striAffix?.let { return it to derive(pada) }
        for (affix in listOf(StriAffix.NGIP, StriAffix.TAP)) {
            runCatching { derive(pada.copy(striAffix = affix)) }.getOrNull()?.let { return affix to it }
        }
        throw IllegalArgumentException("No sūtra licenses a feminine affix after ${pada.sourceText}.")
    }

    fun derive(pada: SankhyaPuranaPada): String {
        val affix = requireNotNull(pada.striAffix) { "An ordinal feminine derivation requires its source affix." }
        val ordinal = requireNotNull(PuranaPratyayaResolver.ordinalValue(pada)) { "Unresolved ordinal feminine base." }
        val source = PuranaPratyayaResolver.sourceDerivation(pada, ordinal)
        val samjna = when (affix) {
            StriAffix.TAP -> Samjna.TAP
            StriAffix.NGIP -> Samjna.NIP
            StriAffix.NGISH -> Samjna.NIS
            StriAffix.NGIN -> Samjna.NIN
            else -> throw IllegalArgumentException("Unsupported ordinal feminine affix: ${affix.upadesha}.")
        }
        val markers = source.final.terms.filter { it.kind == TermKind.PRATYAYA }.flatMap { it.itMarkers }.toSet()
        return feminine.derive(StriPratyayaRequest(source.final.surface, samjna, markers)).final.surface
    }
}
