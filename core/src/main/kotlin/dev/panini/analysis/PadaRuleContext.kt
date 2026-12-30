package dev.panini.analysis

import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Upasarga
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.Dhatu

/** What the pada rules of 1.3 look at: the root, what stands before and after it, and the senses the speaker states. */
data class PadaRuleContext(
    val dhatu: Dhatu,
    val upasargas: List<Upasarga?> = emptyList(),
    val lakara: Lakara = Lakara.LAT,
    val ashis: Boolean = false,
    val sanadi: List<String> = emptyList(),
    val prayoga: Prayoga = Prayoga.KARTARI,
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /** The pada the Dhātupāṭha's marks give the root: ātmanepada for an anudātta or ङ् इत्, both for a svarita or ञ् इत्. */
    val marked: PadaType = dhatu.pada ?: PadaType.UBHAYAPADA,
    /** 1.3.63: the pada of the root that took आम्, when this root is the कृ that follows it. */
    val amPada: PadaType? = null,
) {
    fun says(sense: DerivationalEnvironment) = sense in environments
    fun isRoot(vararg ids: String) = dhatu.id in ids && sanadi.isEmpty()
    fun causative(vararg ids: String) = dhatu.id in ids && sanadi == listOf("णिच्")

    /** Whether the verb is used without an object; null where nobody has said. */
    val akarmaka: Boolean? get() = when {
        says(DerivationalEnvironment.AKARMAKA) -> true
        says(DerivationalEnvironment.SAKARMAKA) -> false
        else -> null
    }

    /** Before an affix with an इत् श्: the lakāras that take a vikaraṇa. */
    val beforeShit: Boolean get() = sanadi.isEmpty() && (lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LET) || lakara == Lakara.LING && !ashis)
}

data class PadaRuleResult(val padas: Set<PadaType>)
