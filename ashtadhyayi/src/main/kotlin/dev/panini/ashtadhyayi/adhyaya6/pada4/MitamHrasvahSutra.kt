package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada2.MitDhatus
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.92 मितां ह्रस्वः: घटयति, शमयति, ज्ञपयति (Kāśikā). For a root with अ this package leaves the अ as it is (7.2.116); here the rule shortens the vowel of
 * चिञ् of the चुरादि gaṇa, after its vṛddhi or पुक्: चययति, चपयति.
 */
object MitamHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.92",
    text = "मितां ह्रस्वः",
    hindiExplanation = "मित् धातु की उपधा का णि परे ह्रस्व होता है: चपयति, चययति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun site(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        if (context.terms.lastOrNull()?.let { it.id == "krt" && it.upadesha == "खच्" } == true) return null // 6.4.94
        if (nic < 1 || context.terms.any { it.itProcessingPending }) return null
        // With चङ् 7.4.1 shortens the same vowel: अचीचयत्, अचीचपत्.
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG && context.terms.none { it.upadesha == "सन्" } && context.effectiveContext.rupa.prayoga !in setOf(Prayoga.KARMANI, Prayoga.BHAVE)) return null
        val root = context.terms[nic - 1]
        if (root.sourceDhatuId == "10.0124" && (root.varnas == "चै".toVarnas() || root.varnas == "चाप्".toVarnas())) return root
        // The आ of a मित् root that 6.1.45 and पुक् have made (क्षापि → क्षपयति), or that 7.2.116 lengthened in an optional one
        // (ज्वालि → ज्वलयति); in the optional ones it may stay (ज्वालयति, ग्लापयति).
        if (sutra in context.appliedSutras || "6.4.93" in context.appliedSutras) return null
        // Any मित् root whose upadhā 7.2.115 or 6.1.45 has made आ: स्मरयति (स्मृ आध्याने), नरयति, क्षपयति.
        // The आ of आकयत् is the आट् of 6.4.72, not the root's upadhā.
        if ("6.1.90" in context.appliedSutras && root.varnas.size == 2) return null
        val shortensAa = MitDhatus.isListedMit(root) && root.gana != DhatuGana.CURADI
        return root.takeIf { shortensAa && root.varnas.size >= 2 && root.varnas[root.varnas.lastIndex - 1].let { it == Svara.AA || it == Svara.E } }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context))
        if (root.sourceDhatuId != "10.0124") return DerivationChange(
            context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(if (root.varnas[root.varnas.lastIndex - 1] == Svara.E) Svara.I else Svara.A), sutra) // हिडयति (1.1.48)
           ,
            "6.4.92 shortens the upadhā of the मित् root ${root.surface} before णि.")
        val short = if (root.varnas.size == 2) listOf(Svara.A, Vyanjana.YA) else listOf(Svara.A)
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 1, short, emptyMap(), sutra), "6.4.92 shortens the upadhā of the मित् root before णि.")
    }

    /** For the roots मित् only without an upasarga, the long form stands too (ज्वालयति, ग्लापयति). */
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = site(state) ?: return listOf(apply(state))
        return if (root.sourceDhatuId in MitDhatus.optionalIds && !MitDhatus.hasUpasarga(state)) listOf(apply(state), DerivationChange(state, "6.4.92 declined: not मित् here.", applied = false))
        else listOf(apply(state))
    }
}
