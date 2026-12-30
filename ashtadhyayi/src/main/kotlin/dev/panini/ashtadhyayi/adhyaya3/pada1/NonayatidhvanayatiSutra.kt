package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.51 नोनयतिध्वनयत्येलयत्यर्दयतिभ्यः: काममूनयीः, ध्वनयीत्, ऐलयीत्, आर्दयीत्; in ordinary speech औनिनत्, अदिध्वनत्, ऐलिलत्, आर्दिदत्. */
object NonayatidhvanayatiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.51", text = "नोनयतिध्वनयत्येलयत्यर्दयतिभ्यः",
    hindiExplanation = "वेद में ऊनि, ध्वनि, एलि, अर्दि से पर च्लि को चङ् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 3, pada = 1, optional = false, kramaValue = 310051,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) &&
        context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("10.0430", "10.0431", "10.0167", "10.0365") }

    /** 3.1.48 asks it, and सिच् (3.1.44) stays. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "3.1.51: no चङ् in the Veda after ऊनि, ध्वनि, एलि, अर्दि.")
}
