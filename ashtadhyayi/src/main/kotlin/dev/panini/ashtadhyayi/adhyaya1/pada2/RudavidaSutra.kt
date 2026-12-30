package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.toDevanagari
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 1.2.8 रुदविदमुषग्रहिस्वपिप्रच्छः संश्च: सन् (and क्त्वा, which 1.2.18 reads) after रुद्, विद्, मुष्, ग्रह्, स्वप् and
 * प्रच्छ् is kit even with इट्: रुरुदिषति, विविदिषति, मुमुषिषति, जिघृक्षति, सुषुप्सति, पिपृच्छिषति.
 */
object RudavidaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.8",
    text = "रुदविदमुषग्रहिस्वपिप्रच्छः संश्च",
    hindiExplanation = "रुद्, विद्, मुष्, ग्रह्, स्वप् और प्रच्छ् धातुओं के बाद सन् (और क्त्वा) कित् माना जाता है, जैसे रुरुदिषति।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120008,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val roots = setOf("रुदिँर्", "विदँ", "मुषँ", "ग्रहँ", "ञिष्वपँ", "प्रच्छँ", "प्रछँ")

    private fun san(context: DerivationState) = context.terms.withIndex().firstOrNull { (_, t) ->
        t.kind == TermKind.PRATYAYA && t.upadesha == "सन्" && !t.itProcessingPending
    }?.takeIf { (index, t) ->
        val root = context.terms.subList(0, index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val upadesha = root?.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root?.upadesha
        upadesha in roots && sutra !in t.establishedBySutras
    }?.value

    override fun matches(context: DerivationState) = san(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(san(context))
        return DerivationChange(context.replaceTerm(affix.id, affix.copy(establishedBySutras = affix.establishedBySutras + sutra)),
            "1.2.8 treats सन् after this root as kit.")
    }

    private val ktvaRoots = setOf("रुद्", "विद्", "मुष्", "ग्रह्", "स्वप्", "प्रच्छ्")

    internal fun namesForKtva(root: DerivationTerm) = root.varnas.toDevanagari() in ktvaRoots || root.taughtVarnas().toDevanagari() in ktvaRoots
}
