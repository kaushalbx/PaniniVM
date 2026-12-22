package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.38 वॄतो वा: after वृङ्, वृञ् and the ॠ-final roots इट् is optionally long, except in लिट् (from 7.2.37):
 * अस्तरीष्ट / अस्तरिष्ट, वरीता / वरिता. 7.2.39 न लिङि excludes लिङ्, and 7.2.40 सिचि च परस्मैपदेषु the parasmaipada
 * सिच्: अस्तारीत् only.
 */
object VrtoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.38", text = "वॄतो वा",
    hindiExplanation = "वृ धातु और ॠकारान्त धातुओं से उत्तर इट् को विकल्प से दीर्घ होता है, लिट् को छोड़कर।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = true, kramaValue = 720038,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.IT_PROCESSING,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val lakara = context.effectiveContext.rupa.lakara
        // लेट् is Vedic and keeps its attested short इट्: तारिषत्.
        // The इट् of सन् is lengthened in any lakāra: विवरीषेत.
        val beforeSan = context.terms.getOrNull(context.terms.indexOfFirst { it.id == "it-agama" } + 1)?.upadesha == "सन्"
        if ((lakara == Lakara.LIT || lakara == Lakara.LING) && !beforeSan || lakara == Lakara.LET || sutra in context.appliedSutras ||
            "7.2.75" in context.appliedSutras) return false // not wanted there (Kāśikā on 7.2.75): चिकरिषति
        val index = context.terms.indexOfFirst { it.id == "it-agama" }
        if (index < 1 || context.terms[index].varnas != listOf(Svara.I)) return false
        val root = context.terms[index - 1].takeIf { it.kind == TermKind.DHATU } ?: return false
        val upadesha = rootUpadesha(root)
        if (upadesha !in setOf("वृङ्", "वृञ्") && !(upadesha.contains("ॄ") && upadesha != "कॄतँ") && upadesha != "ॠ") return false
        val sic = context.terms.getOrNull(index + 1)
        val parasmaipadaSic = sic?.upadesha == "सिँच्" && context.terms.last().sourceTingAffix?.pada == PadaType.PARASMAIPADA
        return !parasmaipadaSic // 7.2.40
    }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.replaceTermVarna("it-agama", 0, listOf(Svara.II), sutra),
        "7.2.38 optionally lengthens the इट् after वृ or an ॠ-final root.",
    )
}
