package dev.panini.execution

import dev.panini.pratyahara.PratyaharaEngine
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari

/**
 * A pratyāhāra is a saṃjñā (1.1.71 आदिरन्त्येन सहेता), so its name does not denote its own form
 * (1.1.68 स्वं रूपं शब्दस्याशब्दसंज्ञा) but the varṇas it covers: अच् is the group of vowels.
 */
object PratyaharaMembership {
    private val engine = PratyaharaEngine()

    /** 1.1.69 अणुदित्सवर्णस्य चाप्रत्ययः: a short अण् vowel also stands for its long savarṇa. ऌ has none. */
    private val dirgha = mapOf(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU, Svara.R to Svara.RR)

    private val named = java.util.concurrent.ConcurrentHashMap<String, List<Varna>>()

    /** The varṇas named [name], in Māheśvara order with each long savarṇa after its short vowel. */
    fun sounds(name: String): List<Varna>? = named[name] ?: derived(name)?.also { named[name] = it }

    private fun derived(name: String): List<Varna>? {
        val pratyahara = engine.named(name) ?: return null
        return engine.derive(pratyahara).flatMap { listOfNotNull(it, dirgha[it]) }.distinct()
    }

    /** The group a pratyāhāra name denotes, each varṇa written alone (अ, आ, इ, …). */
    fun group(name: String): SanskritValue.Gana? = sounds(name)?.let { varnas ->
        SanskritValue.Gana(varnas.map { SanskritValue.Shabda(listOf(it).toDevanagari(), setOf(Samjna.SHABDA)) })
    }
}
