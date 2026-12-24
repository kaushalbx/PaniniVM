package dev.panini.execution

import dev.panini.sankhya.SankhyaGenerator
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadikaIdentity
import dev.panini.vyakaranam.ast.ParyantaRangePada
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.Quotation
import dev.panini.vyakaranam.ast.SankhyaBoundaryPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.core.Vibhakti

/** एकस्मात् पञ्चपर्यन्तम् इति सीमा अस्ति: one reading of a सीमा declaration for documents and procedure bodies. */
object RangeDeclarationReading {
    /** A सीमा whose first bound is above its last. */
    const val REVERSED: String = "REVERSED_RANGE"

    /** The bounds of a written सीमा declaration, or null when [node] declares no range. */
    fun boundary(node: ProgramNode): ParyantaRangePada? {
        val quotation = node as? Quotation ?: return null
        val reporting = (quotation.reporting as? Invocation)?.vakya as? AkhyataVakya ?: return null
        if (reporting.tinganta.dhatu.mulaDhatu !in setOf("असँ", "अस्")) return null
        val marker = reporting.padas.filter { it !== reporting.tinganta }.singleOrNull() as? SubantaPada ?: return null
        if ((marker.pratipadika as? MulaPratipadika)?.lexicalIdentity != MulaPratipadikaIdentity.SIMA ||
            !marker.sup.supports(Vibhakti.PRATHAMA)) return null
        return quotation.quoted.vakya.padas.singleOrNull() as? ParyantaRangePada
    }

    fun range(node: ProgramNode): SanskritValue.Range? = boundary(node)?.let(::evaluate)

    fun evaluate(explicitRange: ParyantaRangePada): SanskritValue.Range {
        val generator = SankhyaGenerator()
        fun value(pada: SankhyaBoundaryPada): SanskritValue.Sankhya {
            val numericValue = requireNotNull(NaturalSemanticNormalizer.boundaryValue(pada)) {
                "A सीमा bound must be a numeric cardinal or ordinal."
            }
            return SanskritValue.Sankhya(numericValue, generator.cardinal(numericValue).final.surface.removeSuffix("न्"))
        }
        val lower = value(explicitRange.lowerLimit)
        val upper = value(explicitRange.upperLimit)
        if (lower.value > upper.value) throw PvmSemanticException(ExecutionDiagnostic(REVERSED,
            "सीमायाः आदिः अन्तात् अधिकः। (The range starts at ${lower.value} and ends at ${upper.value}; write the smaller bound first, " +
                "and reverse the list for a falling order.)", offendingText = explicitRange.sourceText))
        return SanskritValue.Range(lower, upper)
    }
}
