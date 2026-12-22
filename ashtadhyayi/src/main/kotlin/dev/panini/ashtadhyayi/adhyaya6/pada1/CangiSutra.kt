package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.toDevanagari
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.11 चङि (with 6.1.1 एकाचो द्वे प्रथमस्य): before चङ् the root is reduplicated; the abhyāsa rules 7.4.59–7.4.66
 * and 8.4.54 then reduce the copy: अचीकरत्, अशिश्रियत्, अदुद्रुवत्. In a ṇyanta root the copy is taken after 7.4.1.
 */
object CangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.11", text = "चङि",
    hindiExplanation = "चङ् परे होने पर अनभ्यास धातु का द्वित्व होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610011,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.terms.any { it.upadesha == "चङ्" && it.itDesignations.isEmpty() } &&
            context.terms.any { it.kind == TermKind.DHATU } &&
            context.terms.none { it.id == "abhyasa" } &&
            !AjaderDvitiyasyaSutra.matches(context) &&
            !dev.panini.ashtadhyayi.adhyaya7.pada4.NauCangyUpadhayaHrasvahSutra.matches(context)

    private val puYanJ = setOf("प", "फ", "ब", "भ", "म", "य", "र", "ल", "व", "ज").map { it.toVarnas().first() }.toSet()

    /**
     * An उ-final root is doubled as it was before णि (1.1.59, shown by 7.4.80): अदूधवत्. Before a labial, a यण् or ज् that उ becomes इ by 7.4.80
     * with 7.4.93, which is what the अ of the changed root also gives (अबीभवत्); by 7.4.81 स्रु, श्रु, द्रु, प्रु, प्लु and च्यु have both: अचिच्यवत्, अचुच्यवत्.
     */
    private fun uAbhyasa(context: DerivationState, dhatu: DerivationTerm): List<String?> {
        val v = dhatu.varnas
        val source = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: return listOf(null)
        val samprasarana = "6.1.31" in context.appliedSutras || "6.1.32" in context.appliedSutras // अशूशवत्, अजूहवत्
        if ("6.4.51" !in context.appliedSutras || !samprasarana && source.lastOrNull() !in setOf(Svara.U, Svara.UU) || v.size < 3 || v.takeLast(2) != "अव्".toVarnas()) return listOf(null)
        val onset = v.dropLast(2)
        val withU = (onset + Svara.U).toDevanagari()
        return if (onset.toDevanagari() in setOf("स्र्", "श्र्", "द्र्", "प्र्", "प्ल्", "च्य्")) listOf(null, withU) else if (onset.size == 1 && onset.first() in puYanJ) // अपरे: not ज्यु, अजुज्यवत्
             listOf(null) else listOf(withU)
    }

    override val hasAlternatives = true

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        uAbhyasa(state, state.terms.first { it.kind == TermKind.DHATU }).map { double(state, it) }

    private fun double(context: DerivationState, stated: String?): DerivationChange {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val dhatu = context.terms[index]
        // एकाचो द्वे प्रथमस्य: only the first syllable of a longer stem: अपपल्पूलत्, अचुकुमारत्.
        val vowels = dhatu.varnas.indices.filter { dhatu.varnas[it] is dev.panini.shiksha.Svara }
        val first = stated ?: if (vowels.size < 2) dhatu.surface else dhatu.varnas.take(vowels[1]).toDevanagari()
        val abhyasa = DerivationTerm("abhyasa", first, TermKind.DHATU, upadesha = dhatu.upadesha)
        return DerivationChange(
            context.copy(terms = context.terms.take(index) + abhyasa + context.terms.drop(index),
                stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "6.1.11 reduplicates ${dhatu.surface} before चङ्.",
        )
    }
}
