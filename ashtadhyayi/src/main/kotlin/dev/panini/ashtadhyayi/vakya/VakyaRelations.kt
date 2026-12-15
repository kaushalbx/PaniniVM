package dev.panini.ashtadhyayi.vakya

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * Relations between sūtras worked out from their sentences, not listed by hand.
 *
 * येन नाप्राप्ते यो विधिरारभ्यते स तस्य बाधकः: a rule taught for a domain where another rule would always apply
 * overrides it there. So Q is P's apavāda when every state Q's sentence admits is one P's sentence admits too,
 * and the reverse does not hold.
 */
object VakyaRelations {
    fun isApavada(q: Vakya, p: Vakya): Boolean = q.adhikara == p.adhikara && within(q, p) && !within(p, q)

    /** Whether every state [inner] admits is one [outer] admits. */
    fun within(inner: Vakya, outer: Vakya): Boolean =
        sthaniWithin(inner.sthani, outer.sthani) && paraWithin(inner.para, outer.para)

    private fun sthaniWithin(inner: Sthani, outer: Sthani): Boolean {
        // Rules acting at different places (the final sound, the upadhā) do not take each other's place.
        if (inner.sthana != outer.sthana) return false
        // A sentence read on any term before an affix (1.4.13) is wider than one read on the root alone.
        if (inner.anga == AngaScope.PURVA && outer.anga == AngaScope.DHATU) return false
        val innerRoots = inner.dhatuUpadeshas
        if (outer.dhatuUpadeshas != null && (innerRoots == null || !outer.dhatuUpadeshas.containsAll(innerRoots))) return false
        if (!outer.alsoAffixes.containsAll(inner.alsoAffixes)) return false
        if (outer.anekac && !inner.anekac || outer.asamyogapurva && !inner.asamyogapurva) return false
        if (outer.anidit && !inner.anidit && (innerRoots == null || innerRoots.any { it.endsWith("िँ") })) return false
        return soundsWithin(inner.antya, outer.antya, innerRoots) { it.lastOrNull() } &&
            soundsWithin(inner.upadha, outer.upadha, innerRoots) { it.getOrNull(it.lastIndex - 1) }
    }

    /**
     * A sound condition of the outer sentence holds for the inner one if the inner states the same or a narrower
     * set, or names roots whose Dhātupāṭha forms all satisfy it.
     */
    private fun soundsWithin(inner: Set<Varna>?, outer: Set<Varna>?, innerRoots: Set<String>?, at: (List<Varna>) -> Varna?): Boolean {
        if (outer == null) return true
        if (inner != null && outer.containsAll(inner)) return true
        if (innerRoots == null) return false
        val forms = DhatuPatha.all.filter { it.upadesha in innerRoots }.map { it.sourceVarnas }
        return forms.isNotEmpty() && forms.all { form -> at(form)?.let { it in outer && (inner == null || it in inner) } == true }
    }

    private fun paraWithin(inner: ParaNimitta?, outer: ParaNimitta?): Boolean {
        if (outer == null) return true
        if (inner == null) return false
        if (outer.adi != null && (inner.adi == null || !pratyaharaWithin(inner.adi, outer.adi))) return false
        // A named affix widens a sentence beyond क्ङिति; the inner may name only what the outer names.
        if (!outer.orAffixes.containsAll(inner.orAffixes)) return false
        if (outer.kngit && !inner.kngit) return false
        if (outer.notKngit && !inner.notKngit) return false
        if (outer.nnit && !inner.nnit) return false
        return inner.notAffixes.containsAll(outer.notAffixes)
    }

    private fun pratyaharaWithin(inner: Pratyahara, outer: Pratyahara): Boolean =
        (Svara.entries + Vyanjana.entries).filter { Ashtadhyayi.pratyaharaEngine.contains(inner, it) }
            .all { Ashtadhyayi.pratyaharaEngine.contains(outer, it) }
}
