package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.131: vasoḥ samprasāraṇam.
 * Before weak (bha) vowel affixes, the 'va' of a 'vasu'-ending stem ('vidvas') undergoes samprasāraṇa ('u'), yielding 'viduṣ-'.
 */
object VasohSamprasaranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.131",
    text = "वसोः सम्प्रसारणम्",
    hindiExplanation = "वसु-प्रत्ययान्त अङ्ग के वकार का सम्प्रसारण (उकार) होता है अच्-आदि भ-विभक्ति परे होने पर।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640131,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1", "1.4.18")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        if (stem.varnas.windowed(3).any { it == dus }) return false
        val isVasStem = stem.upadesha == "विद्वस्" || stem.compoundHeadUpadesha == "विद्वस्" ||
            stem.varnas.takeLast(3) == vas
        if (!isVasStem) return false

        val isBhaVowelAffix = affix.id in setOf(
            "sup-ta", "sup-nge", "sup-ngasi", "sup-ngas", "sup-os-6", "sup-os-7", "sup-am-6", "sup-ngi", "sup-sas"
        ) || affix.upadesha in setOf("शस्", "टा", "ङे", "ङसि", "ङस्", "ओस्", "आम्", "ङि")
        return isBhaVowelAffix
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        if (stem.upadesha != "विद्वस्" && stem.varnas.takeLast(4) != dvas) {
            // अकृतव्यूहाः: with व् gone the इट् never comes (पेचिवस् → पेचुष्). A stem whose root sound व् had changed
            // (जगन्वस्) cannot be undone from the stem; its इट् twin gives the same forms (जग्मुषः).
            val base = stem.varnas.dropLast(3)
            require(base.lastOrNull() != Vyanjana.NA) { "The bha forms of ${stem.surface} come from its stem with इट्." }
            val root = stem.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }?.derivationalSurface?.toVarnas()?.lastOrNull()
            require(root !in setOf(Svara.I, Svara.II)) { "The bha forms of ${stem.surface} (इयङ्/यण् before उष्) are not worked out." }
            // 6.4.88 भुवो वुग्लुङ्लिटोः: बभूवुषा.
            val vuk = if (base.lastOrNull() == Svara.UU) listOf<Varna>(Vyanjana.VA) else emptyList()
            val cut = if (base.lastOrNull() == Svara.I && "क्वसुँ" in stem.sourceSuffixUpadeshas) base.dropLast(1) else base
            return DerivationChange(context.substituteTermVarnas(stem.id, cut + vuk + listOf(Svara.U, Vyanjana.SSA), Vyanjana.VA, listOf(Svara.U), sutra)
                .copy(stage = DerivationStage.ANGAKARYA), "6.4.131 gives the वसु stem samprasāraṇa before a bha ending.")
        }
        val locus = stem.varnas.windowed(dvas.size).indexOfLast { it == dvas }
        require(locus >= 0)
        val result = stem.varnas.take(locus) + dus + stem.varnas.drop(locus + dvas.size)

        return DerivationChange(
            state = context.substituteTermVarnas(stem.id, result, Vyanjana.VA, listOf(Svara.U), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "6.4.131 & 8.3.59 applies samprasāraṇa 'u' to the 'vas' stem before a weak vowel affix."
        )
    }

    private val vas: List<Varna> = listOf(Vyanjana.VA, Svara.A, Vyanjana.SA)
    private val dvas: List<Varna> = listOf(Vyanjana.DA, Vyanjana.VA, Svara.A, Vyanjana.SA)
    private val dus: List<Varna> = listOf(Vyanjana.DA, Svara.U, Vyanjana.SSA)
}
