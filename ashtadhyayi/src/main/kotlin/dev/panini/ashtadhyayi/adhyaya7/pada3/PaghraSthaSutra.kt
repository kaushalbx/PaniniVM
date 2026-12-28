package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.shiksha.toVarnas
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.Varna
import dev.panini.sutra.*

/** 7.3.78: पिब, जिघ्र, धम, तिष्ठ, मन, यच्छ, पश्य, ऋच्छ, धाव, शीय and सीद before an adjacent śit vikaraṇa. */
object PaghraSthaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.78",
    text = "पाघ्राध्मास्थाम्नादाण्दृश्यर्तिसर्तिशदसदां पिबजिघ्रधमतिष्ठमनयच्छपश्यर्च्छधौशीयसीदाः",
    hindiExplanation = "शित् प्रत्यय परे स्था को तिष्ठ आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false,
    kramaValue = 730078, role = SutraRole.Vidhi, action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val stha: List<Varna> = listOf(Vyanjana.SA, Vyanjana.THA, Svara.AA)
    private val tistha: List<Varna> = listOf(Vyanjana.TA, Svara.I, Vyanjana.SSA, Vyanjana.TTHA, Svara.A)
    private val others: Map<List<Varna>, List<Varna>> = mapOf("पा" to "पिब", "घ्रा" to "जिघ्र", "ध्मा" to "धम", "म्ना" to "मन",
        "दृश्" to "पश्य", "सद्" to "सीद", "शद्" to "शीय", "ऋ" to "ऋच्छ", "सृ" to "धाव")
        .map { (root, stem) -> root.toVarnas() to stem.toVarnas() }.toMap()

    private val sr = "सृ".toVarnas()

    /** दाण् alone of the दा roots: यच्छति. */
    private fun isDan(root: dev.panini.derivation.DerivationTerm) = root.sourceDhatuId == "01.1079" && root.varnas == "दा".toVarnas()

    /** आ + ऋ (6.1.90) before the ऋच्छ of this rule: आर्च्छत्. */
    private fun withAt(root: dev.panini.derivation.DerivationTerm) =
        root.sourceDhatuId == "01.1086" && root.varnas == "आर्".toVarnas()

    override fun matches(context: DerivationState): Boolean {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        if (index < 0) return false
        val root = context.terms[index]
        // लुग्विकरणालुग्विकरणयोरलुग्विकरणस्यैव ग्रहणम्: पा रक्षणे keeps its form (पाति).
        if (root.gana == dev.panini.core.DhatuGana.ADADI || root.gana == dev.panini.core.DhatuGana.JUHOTYADI) return false
        // सर्तेर्वेगितायां गतौ धावादेशमिच्छन्ति (Kāśikā); otherwise सरति.
        if (root.varnas == sr && dev.panini.derivation.DerivationalEnvironment.VEGA !in context.effectiveContext.environments) return false
        val following = context.terms.getOrNull(index + 1)
        return (((root.matchesUpadesha("ष्ठा") || root.sourceDhatuId in setOf("01.1077", "01.9901") || root.matchesUpadesha("स्थाञँ")) && root.varnas == stha) || root.varnas in others || withAt(root) || isDan(root)) &&
            following?.upadesha in setOf("शप्", "श") &&
            context.substitutions.none { it.targetId == root.id && it.sutra == sutra }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU }
        if (withAt(root)) return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "आर्च्छ".toVarnas(), emptyMap(), sutra)
            .copy(stage = DerivationStage.ANGAKARYA), "7.3.78 puts ऋच्छ for ऋ, here with its आट्.")
        if (isDan(root)) return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "यच्छ".toVarnas(), emptyMap(), sutra)
            .copy(stage = DerivationStage.ANGAKARYA), "7.3.78 puts यच्छ for दाण्.")
        return DerivationChange(
            (others[root.varnas]?.let { context.replaceTermVarnaRange(root.id, 0, root.varnas.size, it, emptyMap(), sutra) }
                ?: context.replaceTermVarnaRange(root.id, 0, root.varnas.size, tistha, mapOf(1 to 2), sutra))
                .copy(stage = DerivationStage.ANGAKARYA),
            "7.3.78 replaces the root by its listed stem before the adjacent śit stem-forming suffix.",
        )
    }
}
