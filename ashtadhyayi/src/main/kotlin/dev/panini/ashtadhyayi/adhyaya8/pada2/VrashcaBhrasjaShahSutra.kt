package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.shiksha.toVarnas
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.36 व्रश्चभ्रस्जसृजमृजयजराजभ्राजच्छशां षः (with 8.2.30's झलि and अन्ते): the final of यज्, राज्, भ्राज्, सृज्,
 * मृज् and of श-final roots becomes ष् before झल् or at the end of the pada. It sets aside 8.2.30 for these roots:
 * यज् + क्त gives इष्ट, सृज् + क्त सृष्ट, दिश् + क्त दिष्ट.
 *
 * भ्रस्ज् and व्रश्च् lose their स् by 8.2.29 (भ्रष्टा, व्रष्टा), and the तुक् of a छ-final root goes with its छ् (प्रष्टा). The niṣṭhā
 * न of 8.2.45 counts as already there for this rule (vārttika on 8.2.3), so व्रश्च् takes 8.2.30 instead: वृक्ण.
 * A क्विबन्त stem counts as the root. For नश् at the pada's end, 8.2.63 नशेर्वा gives a कवर्ग sound as the other option.
 */
object VrashcaBhrasjaShahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.36", text = "व्रश्चभ्रस्जसृजमृजयजराजभ्राजच्छशां षः",
    hindiExplanation = "व्रश्च्, भ्रस्ज्, सृज्, मृज्, यज्, राज्, भ्राज् तथा छकारान्त और शकारान्त के अन्त्य को झल् परे अथवा पदान्त में ष् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val jRoots = setOf("यजँ", "राजृँ", "टुभ्राजृँ", "भ्राजृँ", "सृजँ", "सृजीँ", "मृजूँ", "मृजँ", "भ्रस्जँ", "ओँव्रस्चूँ")

    /** The root (not an abhyāsa) whose final 8.2.36 replaces, if one stands before झल् or at the pada's end. */
    fun target(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { (it.kind == TermKind.DHATU && it.id != "abhyasa") || it.isKvibantaDhatu() || it.varnas.lastOrNull() == Vyanjana.SHA && it == context.rootlessStem() }
        if (index < 0) return null
        val root = context.terms[index]
        if (!isEligible(root)) return null
        if (OditashCaSutra.matches(context)) return null
        val next = context.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull()
        return root.takeIf {
            next == null || (next is Vyanjana && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, next))
        }
    }

    /** A क्विबन्त prātipadika is the dhātu itself (विश् + क्विप् → विट्, जीवनश् → जीवनट्), as in 8.2.64. */
    private fun DerivationTerm.isKvibantaDhatu() = kind == TermKind.PRATIPADIKA && sourceDhatuId != null &&
        dev.panini.core.KrtAffix.KVIP.upadesha in sourceSuffixUpadeshas

    /** 8.2.63 नशेर्वा: at the pada's end नश् may take a कवर्ग sound instead of ष् (Kāśikā: जीवनक्, जीवनट्). */
    private fun isNashPadanta(context: DerivationState, root: DerivationTerm): Boolean {
        val index = context.terms.indexOf(root)
        return (root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha) == "णशँ" &&
            context.terms.drop(index + 1).all { it.varnas.isEmpty() }
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val shatva = apply(state)
        val root = requireNotNull(target(state))
        if (!isNashPadanta(state, root)) return listOf(shatva)
        // श् is aghoṣa and mahāprāṇa, so the कवर्ग sound nearest to it is ख्; 8.2.39 and 8.4.56 then give ग्/क्.
        return listOf(shatva, DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.KHA), "8.2.63"),
            "8.2.63 नशेर्वा: the pada-final श् of नश् takes a कवर्ग sound (the other option)."))
    }

    fun isEligible(root: DerivationTerm): Boolean {
        val final = root.varnas.lastOrNull()
        if (final == Vyanjana.SHA || final == Vyanjana.CHA) return true
        if (final != Vyanjana.JA && final != Vyanjana.CA) return false
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        // The Uṇādi sūtra परौ व्रजेः षः पदान्ते: परिव्राट्.
        return upadesha in jRoots || upadesha == "व्रजँ" && "परिव्राज्".toVarnas().let { root.varnas.takeLast(it.size) == it }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        return DerivationChange(
            if (root.varnas.takeLast(2) == listOf(Vyanjana.CA, Vyanjana.CHA))
                context.replaceTermVarnaRange(root.id, root.varnas.lastIndex - 1, 2, listOf(Vyanjana.SSA), mapOf(0 to 1), sutra)
            else context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.SSA), sutra),
            "8.2.36 replaces the root's final ${root.varnas.last()} with ष् before झल् or at the end of the pada.",
        )
    }
}
