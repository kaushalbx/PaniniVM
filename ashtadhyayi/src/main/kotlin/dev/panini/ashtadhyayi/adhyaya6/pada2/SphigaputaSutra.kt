package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.187 स्फिगपूतवीणाऽञ्जोऽध्वकुक्षिसीरनामनाम च: अ॒प॒वी॒णम्, अ॒पा॒ध्वा, अ॒प॒ला॒ङ्ग॒लम् (Kāśikā).
 */
object SphigaputaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.187",
    text = "स्फिगपूतवीणाऽञ्जोऽध्वकुक्षिसीरनामनाम च",
    hindiExplanation = "अप से परे स्फिग, पूत, वीणा, अञ्जस्, अध्वन्, कुक्षि, हल के नाम और नामन् अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620187,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.first == "अप" && s.second in setOf("स्फिग", "पूत", "वीणा", "वीण", "अञ्जस्", "अध्वन्", "कुक्षि", "सीर", "हल", "लाङ्गल", "नामन्")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.187: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
