package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationState
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/**
 * The स् that begins a verbal form after an upasarga ending in इण् (8.3.57), when the form's root is
 * one of [roots] by Dhātupāṭha upadeśa. With [throughAt] the स् may also stand after the अट् augment (8.3.63
 * प्राक्सितादड्व्यवायेऽपि: अभ्यषुणोत्, न्यषिञ्चत्); the upasarga is then judged by its own final, which yaṇ
 * replaces (नि + अ → न्य). Returns the verb term and the index of the स्.
 */
internal fun DerivationState.rootInitialSaIndex(roots: Set<String>, excluding: Set<String> = emptySet(),
    onlyAfter: Set<String>? = null, throughAt: Boolean = false): Pair<String, Int>? =
    (0 until terms.lastIndex).firstNotNullOfOrNull { i ->
        val prefix = terms[i]
        val verb = terms[i + 1]
        if (samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA }) return@firstNotNullOfOrNull null
        if (prefix.upadesha in excluding || (onlyAfter != null && prefix.upadesha !in onlyAfter)) return@firstNotNullOfOrNull null
        val root = verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha ?: it } ?: return@firstNotNullOfOrNull null
        if (root !in roots) return@firstNotNullOfOrNull null
        val last = prefix.varnas.lastOrNull() ?: return@firstNotNullOfOrNull null
        val ownLast = prefix.upadesha.toVarnas().lastOrNull()
        when {
            verb.varnas.firstOrNull() == Vyanjana.SA && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, last) ->
                verb.id to 0
            throughAt && verb.varnas.take(2) == listOf(Svara.A, Vyanjana.SA) && ownLast != null &&
                Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, ownLast) -> verb.id to 1
            else -> null
        }?.takeUnless { (_, index) -> shatvaForbidden(verb, index) }
    }

internal fun DerivationState.rootInitialSa(roots: Set<String>, excluding: Set<String> = emptySet(),
    onlyAfter: Set<String>? = null): String? =
    rootInitialSaIndex(roots, excluding, onlyAfter)?.first

internal val sivadi = setOf("षिवुँ", "षहँ", "ष्टुञ्", "ष्वन्जँ")

internal val pariNiVi = setOf("परि", "नि", "वि")
