package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.taddhitaIsGiven
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.rawTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.core.FrequencyAffix
import dev.panini.sankhya.SankhyaResolver
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.Ayogavaha

/**
 * 5.4.17: संख्यायाः क्रियाअभ्यावृत्तिगणने कृत्वसुच्.
 * Introduces Taddhita suffix 'कृत्वसुच्' (कृत्वः - kṛtvas) after numerals to denote repetition/frequency of action.
 * Examples: पञ्चकृत्वः (pañcakṛtvaḥ - 5 times), दशकृत्वः (daśakṛtvaḥ - 10 times), शतकृत्वः (śatakṛtvaḥ).
 */
object SankhyayahKriyaAbhyavrttiKrtvasucSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.17",
    text = "संख्यायाः क्रियाअभ्यावृत्तिगणने कृत्वसुच्",
    hindiExplanation = "क्रिया की आवृत्ति गणना अर्थ में संख्या प्रातिपदिक से 'कृत्वसुच्' (कृत्वः) तद्धित प्रत्यय होता है (उदा. पञ्चकृत्वः)।",
    type = SutraType.UTSARGA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540017,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.PRATYAYA_SELECTION,
), DerivationSutra {

    override fun matches(context: DerivationState): Boolean {
        if (context.samjnas.any { it.samjna == Samjna.PURANA || it.samjna == Samjna.DHATU }) return false
        if (context.terms.any { it.kind == TermKind.DHATU }) return false
        if (context.taddhitaIsGiven() || context.context.requestedMeaning != null) return false // another taddhita was asked for: शतिक, पञ्चक.
        val requested = context.samjnas.map { it.samjna }.toSet()
        val hasTaddhitaRequest = Samjna.KRTVASUC in requested ||
            (Samjna.TADDHITA in requested && requested.none { it in specializedSankhyaTaddhitas })
        if (!hasTaddhitaRequest) return false
        val lastTerm = context.terms.lastOrNull() ?: return false
        val isAlreadyApplied = context.terms.any { it.upadesha == FrequencyAffix.KRTVASUC.upadesha || it.varnas == pronouncedKrtvas }
        return !isAlreadyApplied && SankhyaResolver.isSankhya(lastTerm.upadesha, context.samjnas.map { it.samjna }.toSet())
    }

    private val specializedSankhyaTaddhitas = setOf(Samjna.KRTVASUC, Samjna.SUC, Samjna.DHA, Samjna.SHAS)
    private val pronouncedKrtvas = listOf(Vyanjana.KA, Svara.R, Vyanjana.TA, Vyanjana.VA, Svara.A, Ayogavaha.VISARGA)

    override fun apply(context: DerivationState): DerivationChange {
        val krtvasTerm = FrequencyAffix.KRTVASUC.rawTerm("taddhita_krtvasuc", sutra)
        return DerivationChange(
            state = context.copy(terms = context.terms + krtvasTerm,
                samjnas = context.samjnas + SamjnaAssignment(krtvasTerm.id, Samjna.TADDHITA)),
            explanation = "$text: added raw कृत्वसुच्; उ is pronunciation-only, च् awaits इत् processing."
        )
    }
}
