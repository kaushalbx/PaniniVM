package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.40 भियो हेतुभये षुक्: when the causer himself is what is feared (`HETUBHAYA`), भी takes षुक् before णि: मुण्डो भीषयते. It belongs to the
 * भी with ई, not to the भा of 6.1.56 (Kāśikā).
 */
object BhiyoHetubhayeShukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.40",
    text = "भियो हेतुभये षुक्",
    hindiExplanation = "प्रयोजक ही भय का कारण हो तो णि परे रहते भी को षुक् आगम होता है: भीषयते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730040,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        if (nic < 1 || DerivationalEnvironment.HETUBHAYA !in context.effectiveContext.environments || "6.1.56" in context.appliedSutras) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "03.0002" && it.varnas.lastOrNull() == Svara.II }
    }

    override fun matches(context: DerivationState) = root(context) != null &&
        context.allEffectiveTerms.none { it.createdBySutra == sutra }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.addTerm(DerivationTerm(id = "${root.id}-shuk", surface = "षुँक्", upadesha = "षुँक्", kind = TermKind.AGAMA,
            createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = root.id)), "7.3.40 introduces षुक् after भी before णि.")
    }
}
