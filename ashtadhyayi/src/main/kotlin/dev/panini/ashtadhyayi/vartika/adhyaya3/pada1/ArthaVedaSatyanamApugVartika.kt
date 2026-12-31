package dev.panini.ashtadhyayi.vartika.adhyaya3.pada1

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 3.1.25: अर्थापयति, वेदापयति, सत्यापयति. The टि stays, or the आपुक् would be taught for nothing (Kāśikā). */
object ArthaVedaSatyanamApugVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:3.1.25:apuk", text = "अर्थवेदसत्यानामापुग् वक्तव्यः",
    hindiExplanation = "णिच् परे अर्थ, वेद और सत्य को आपुक् आगम होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310025,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val source = SutraSource.Vartika("3.1.25", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/3/3.1.25.htm")
    private val stems = setOf("अर्थ", "वेद", "सत्य").map { it.toVarnas() }

    private fun stem(state: DerivationState) = state.terms.takeIf { it.size == 2 && sutra !in state.appliedSutras && it[1].upadesha == "णिच्" }?.first()
        ?.takeIf { it.kind == TermKind.PRATIPADIKA && it.varnas in stems }

    override fun matches(context: DerivationState) = VartikaSetting.on && (stem(context) != null)

    /** 6.1.101: the final अ and the आ of आपुक् are one आ. */
    override fun apply(context: DerivationState) = requireNotNull(stem(context)).let { stem ->
        DerivationChange(context.replaceTermVarnaRange(stem.id, stem.varnas.lastIndex, 1, listOf(Svara.AA, Vyanjana.PA), mapOf(0 to 0), sutra),
            "The vārttika on 3.1.25 gives ${stem.surface} the augment आपुक्.") }
}
