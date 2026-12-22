package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.81 स्रवतिशृणोतिद्रवतिप्रवतिप्लवतिच्यवतीनां वा: before सन् the उ in the abhyāsa of these roots is optionally इ when a यण् with अ follows:
 * सिस्रावयिषति or सुस्रावयिषति, चिच्यावयिषति or चुच्यावयिषति (Kāśikā).
 */
object SravatiShrnotiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.81",
    text = "स्रवतिशृणोतिद्रवतिप्रवतिप्लवतिच्यवतीनां वा",
    hindiExplanation = "अवर्णपरक यण् परे रहते स्रु, श्रु, द्रु, प्रु, प्लु, च्यु के अभ्यास के उ को सन् में विकल्प से इ होता है: सिस्रावयिषति, सुस्रावयिषति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740081,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val yan = setOf<Varna>(Vyanjana.YA, Vyanjana.RA, Vyanjana.LA, Vyanjana.VA)
    private val roots = setOf("स्रु", "श्रु", "द्रु", "प्रु", "प्लु", "च्यु").map { it.toVarnas() }

    override val hasAlternatives = true

    private fun abhyasa(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.allEffectiveTerms.none { it.upadesha == "सन्" }) return null
        val index = context.terms.indexOfFirst { it.id == "abhyasa" }
        val root = context.terms.getOrNull(index + 1)?.takeIf { index >= 0 } ?: return null
        val listed = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas } ?: return null
        return context.terms[index].takeIf { listed in roots && it.varnas.size == 2 && it.varnas[1] == Svara.U &&
            root.varnas.getOrNull(1) in yan && root.varnas.getOrNull(2) in setOf(Svara.A, Svara.AA) }
    }

    override fun matches(context: DerivationState) = abhyasa(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val abhyasa = requireNotNull(abhyasa(state))
        return listOf(DerivationChange(state.replaceTermVarna(abhyasa.id, 1, listOf(Svara.I), sutra), "7.4.81: the abhyāsa's उ becomes इ."),
            DerivationChange(state.retainTermVarna(abhyasa.id, 1, Svara.U, sutra), "7.4.81 is optional: the abhyāsa keeps its उ."))
    }
}
