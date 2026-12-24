package dev.panini.sankhya

import dev.panini.core.Linga
import dev.panini.core.Vibhakti
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.derivation.SubantaEngine
import dev.panini.execution.SankhyaResultRenderer

/** Renders the conventional counting form required by VM result values; this is not a full sup paradigm. */
class SankhyaCountingFormRenderer(
    private val cardinalDeriver: CardinalSankhyaDeriver = CardinalSankhyaDeriver(),
    private val expressionBuilder: SankhyaExpressionBuilder = SankhyaExpressionBuilder(),
) : SankhyaResultRenderer {
    companion object {
        /** One table for all renderers: a number word's nominative is the same whichever VM asks for it. */
        private val nominatives = java.util.concurrent.ConcurrentHashMap<Pair<PrimitiveSankhya, Linga>, String>()

        @JvmStatic
        fun init() {
            if (SankhyaResultRenderer.defaultRenderer !is SankhyaCountingFormRenderer) {
                SankhyaResultRenderer.defaultRenderer = SankhyaCountingFormRenderer()
            }
        }
    }

    override fun render(value: Long): String {
        // ऋण-त्रीणि: a debt (ऋण) of three is shown as the compound before its magnitude.
        if (value < 0L && value != Long.MIN_VALUE) return "ऋण-" + render(-value)
        // The pieces of number words recur (every number ending in सप्तत्रिंशत् has that one), so each is derived once.
        val expression = expressionBuilder.build(value)
        return counted(expression, cardinalDeriver.surface(expression))
    }

    override fun render(value: java.math.BigInteger): String {
        val expression = expressionBuilder.build(value)
        return counted(expression, cardinalDeriver.surface(expression))
    }

    private val puranaDeriver by lazy { PuranaSankhyaDeriver(cardinalDeriver) }

    /** The ordinal by 5.2.48–5.2.56 and 5.2.54–55: द्वितीय, चतुर्थ, पञ्चम. */
    override fun ordinal(value: Long): String? = if (value < 1L) null else puranaDeriver.derive(value).final.surface

    override fun masculine(value: Long): String? = if (value < 0L) null else
        expressionBuilder.build(value).let { counted(it, cardinalDeriver.surface(it), Linga.PUMS) }

    /**
     * The head alone in the nominative, neuter where it has no gender of its own: शतम्, कोटिः, चत्वारि, षट्. Of the two forms of
     * eight (7.2.84 is optional) the counting form is अष्ट.
     */
    private fun nominative(head: PrimitiveSankhya, linga: Linga): String = nominatives.getOrPut(head to linga) {
        val request = SubantaDerivationRequest(head.pratipadika, Vibhakti.PRATHAMA, SankhyaVacana.requiredFor(head.value), head.inflectionClass.intrinsicLinga ?: linga)
        (if (head != PrimitiveSankhya.ASHTAN) SubantaEngine().derive(request) else
            SubantaEngine().deriveAll(request).first { result -> result.applications.none { it.sutra == "7.2.84" } }).final.surface
    }

    /** A compound numeral is declined at its last member; the न् of दशन् there has already gone by 8.2.7. */
    private fun counted(expression: SankhyaExpression, surface: String, linga: Linga = Linga.NAPUMSAKA): String {
        val head = expression.headPrimitive()
        return when {
            expression is SankhyaExpression.Primitive -> nominative(head, linga)
            head == PrimitiveSankhya.DASHAN -> surface
            else -> {
                // The first sound of the head may have joined the member before it: एकाशीति, अधिकायुत.
                val stem = head.pratipadika.drop(1)
                check(surface.endsWith(stem)) { "$surface does not end in its head ${head.pratipadika}." }
                surface.dropLast(stem.length) + nominative(head, linga).drop(1)
            }
        }
    }
}
