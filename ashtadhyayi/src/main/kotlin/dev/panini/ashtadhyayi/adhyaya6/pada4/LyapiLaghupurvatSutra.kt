package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada2.MitDhatus
import dev.panini.core.KrtAffix
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.isDirgha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.56 ल्यपि लघुपूर्वात्: णि after a light vowel and one consonant becomes अय् before ल्यप् (प्रणमय्य, विगणय्य). */
object LyapiLaghupurvatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.56", text = "ल्यपि लघुपूर्वात्",
    hindiExplanation = "लघु वर्ण जिसके पूर्व हो, उस वर्ण से उत्तर णि को ल्यप् परे होने पर अय् आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640056,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    // काशिका: the short vowel and the अ-lopa rest on णि, this rule on ल्यप्; with different causes 6.4.22 does not hide them.
    visibility = dev.panini.sutra.SutraVisibility.NORMAL,
    dependencies = setOf("6.4.1"), blocks = setOf("6.4.51"),
), DerivationSutra {
    private fun nic(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        if (index < 1 || context.terms.getOrNull(index + 1)?.matchesAffix(KrtAffix.LYAP) != true) return null
        val root = context.terms[index - 1].takeIf { it.kind == TermKind.DHATU } ?: return null
        val vowel = root.varnas.getOrNull(root.varnas.lastIndex - 1) as? Svara ?: return null
        if (root.varnas.last() !is Vyanjana || vowel.isDirgha) return null
        // The vowel is light only when 7.2.116 and 7.3.86 leave it so: an अदन्त root (6.4.48, 1.1.57), a मित्
        // root (6.4.92) or one whose guṇa is barred.
        val staysLight = dev.panini.ashtadhyayi.adhyaya1.pada1.AcahParasminPurvavidhauSutra.standsBetween(context, "6.4.48") ||
            (if (vowel == Svara.A) (root.sourceDhatuId == "10.0124" || MitDhatus.isMit(root.surface) || MitDhatus.isMitIn(context, root)) else root.blocksNicGuna)
        return context.terms[index].takeIf { staysLight }
    }

    override fun matches(context: DerivationState) = "6.4.1" in context.activeAdhikaras && nic(context) != null

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.replaceTermVarna(requireNotNull(nic(context)).id, 0, listOf(Svara.A, Vyanjana.YA), sutra)
            .copy(stage = DerivationStage.ANGAKARYA),
        "6.4.56 substitutes अय् for णि after a light syllable before ल्यप्.",
    )
}
