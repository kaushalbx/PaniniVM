package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.vartika.adhyaya6.pada4.NavIshthavatVartika
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.157 प्रियस्थिरस्फिरोरुबहुलगुरुवृद्धतृप्रदीर्घवृन्दारकाणां प्रस्थस्फवर्बंहिगर्वर्षित्रप्द्राघिवृन्दाः: प्रेमन्, गरिमन्, वरिमन्, द्राघिमन्, बंहिमन्. */
object PriyasthiraAdeshaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.157", text = "प्रियस्थिरस्फिरोरुबहुलगुरुवृद्धतृप्रदीर्घवृन्दारकाणां प्रस्थस्फवर्बंहिगर्वर्षित्रप्द्राघिवृन्दाः",
    hindiExplanation = "प्रिय आदि को प्र आदि आदेश होते हैं इष्ठन्, इमनिच्, ईयसुन् परे।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640157,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.155", "6.4.146", "6.4.148", "6.4.161"),
), DerivationSutra {
    private val adesha = mapOf("प्रिय" to "प्र", "स्थिर" to "स्थ", "स्फिर" to "स्फ", "उरु" to "वर्", "बहुल" to "बंहि", "गुरु" to "गर्", "वृद्ध" to "वर्षि",
        "तृप्र" to "त्रप्", "दीर्घ" to "द्राघि", "वृन्दारक" to "वृन्द")

    private fun target(state: DerivationState): TaddhitaJunction? = (state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas } ?: NavIshthavatVartika.junction(state))?.takeIf { it.stem.surface in adesha }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, adesha.getValue(at.stem.surface).toVarnas(), emptyMap(), sutra), "6.4.157 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
