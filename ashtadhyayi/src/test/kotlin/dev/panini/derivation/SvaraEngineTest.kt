package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import java.nio.file.Path
import kotlin.io.path.readText

class SvaraEngineTest {
    @Test
    fun `svara sutras are executable registry members and renderer contains no rule table`() {
        val rules = dev.panini.ashtadhyayi.Ashtadhyayi.executableSutrasAt(dev.panini.sutra.SutraStage.SVARA)
        assertEquals(setOf("3.1.3", "3.1.4", "6.1.158", "6.1.174", "6.1.197", "8.2.4", "8.2.5", "8.2.6", "8.4.66",
            "6.1.159", "6.1.161", "6.1.162", "6.1.163", "6.1.168", "6.1.177", "6.1.179", "6.1.180", "6.1.185", "6.1.186", "6.1.189", "6.1.190", "6.1.192", "6.1.193",
            "6.1.196", "6.1.198", "6.1.213", "6.1.217", "6.1.223", "6.1.164", "6.1.165", "6.1.166", "6.1.171", "6.1.172", "6.1.173", "6.1.176", "6.1.188",
            "6.1.169", "6.1.170", "6.1.187", "6.1.195", "6.1.200", "6.1.222",
            "6.1.167", "6.1.178", "6.1.181", "6.1.184", "6.1.191", "6.1.194", "6.1.199", "6.1.211", "6.1.212", "6.1.218",
            "6.1.160", "6.1.201", "6.1.202", "6.1.203", "6.1.204", "6.1.205", "6.1.206", "6.1.207", "6.1.208", "6.1.209", "6.1.210", "6.1.214", "6.1.215", "6.1.216",
            "6.1.219", "6.1.220", "6.1.221",
            "8.1.1", "8.1.3") + (17..74).map { "8.1.$it" } +
            listOf(51, 52, 53, 80, 199, 140, 141, 142).plus(listOf(1, 2, 3, 4, 5, 6, 7, 11, 13, 15, 16, 17, 18, 19, 20, 22, 23, 26, 29, 30, 35, 38, 40, 41, 43, 44, 45, 46, 47, 48,
                49, 50, 54, 55, 57, 58, 59, 62, 63, 66, 67, 68, 70, 71, 72, 78, 79, 82, 83, 84, 89, 93, 95, 96, 98, 99, 100, 101, 102, 106,
                107, 108, 112, 113, 114, 115, 116, 117, 118, 121, 122, 123, 126, 127, 128, 129, 130, 132, 133, 136, 139, 144, 145, 152, 153, 154, 163, 165, 167, 168,
                172, 175, 176, 178, 185, 186, 194, 197))
                .plus(listOf(8, 9, 10, 12, 14, 21, 24, 25, 27, 28, 31, 32, 33, 34, 36, 37, 39, 42, 56, 60, 61, 65, 69, 73, 74, 75, 76, 77, 81, 85, 86, 87, 88, 90, 91, 94, 97, 103, 104, 105, 109, 110, 119, 120, 124, 125, 131, 134, 135, 137, 138, 146, 147, 148, 149, 150, 151, 155, 156, 157, 158, 159, 160, 161, 162, 164, 166, 169, 170, 171, 173, 174, 177, 179, 180, 181, 182, 183, 184, 187, 188, 189, 190, 191, 192, 193, 195, 196, 198))
                .map { "6.2.$it" }, rules.map { it.sutra }.toSet())

        val source = sequenceOf(
            Path.of("derivation", "src", "main", "kotlin", "dev", "panini", "derivation", "SvaraEngine.kt"),
            Path.of("..", "derivation", "src", "main", "kotlin", "dev", "panini", "derivation", "SvaraEngine.kt"),
        ).first { it.toFile().isFile }.readText()
        listOf("3.1.3", "3.1.4", "6.1.158", "6.1.174", "6.1.197", "8.2.4", "8.2.5", "8.2.6", "8.4.66").forEach { assertFalse(it in source) }
    }


    @Test
    fun `test 6 1 158 single udatta rule for agni`() {
        val result = SvaraEngine.computeSvara("अग्नि", SvaraContext(listOf(SvaraTrigger(SvaraTriggerKind.EXPLICIT_UDATTA, "lexeme", vowelIndex = 0, lexicalSource = "lexicon:test"))))
        assertEquals(2, result.vowels.size, "agni should have 2 vowels")
        val udattaVowels = result.vowels.filter { it.accent == AccentType.UDATTA }
        assertEquals(1, udattaVowels.size, "Rule 6.1.158 dictates exactly 1 udatta per word")
        val anudattaVowels = result.vowels.filter { it.accent == AccentType.ANUDATTA }
        assertEquals(1, anudattaVowels.size, "Remaining vowels are anudatta")
        assertTrue(result.rulesApplied.any { it.contains("6.1.158") })
    }

    @Test
    fun `test 6 1 197 adyudatta for nnit affixes`() {
        val result = SvaraEngine.computeSvara(
            "गार्ग्य",
            SvaraContext(listOf(SvaraTrigger(SvaraTriggerKind.NYIT_OR_NIT, "suffix", dev.panini.core.ItMarker.NYIT, "1.3.3", 1))),
        )
        // गार्ग्यः॑ (Kāśikā): the first vowel of the whole word, not of the affix.
        assertEquals(0, result.udattaVowelIndex, "6.1.197 accents the first vowel of the word")
        assertEquals(AccentType.UDATTA, result.vowels[0].accent)
        assertTrue(result.rulesApplied.any { it.contains("6.1.197") })
    }

    @Test
    fun `test 3 1 4 anudatta for sup and pit affixes`() {
        val result = SvaraEngine.computeSvara(
            "अग्निना",
            SvaraContext(listOf(SvaraTrigger(SvaraTriggerKind.PIT_OR_SUP, "sup", vowelIndex = 2))),
        )
        assertTrue(result.rulesApplied.any { it.contains("3.1.4") })
    }

    @Test
    fun `test formatted devanagari contains anudatta underbar`() {
        val result = SvaraEngine.computeSvara(
            "अग्नि",
            SvaraContext(listOf(SvaraTrigger(SvaraTriggerKind.NYIT_OR_NIT, "suffix", dev.panini.core.ItMarker.NYIT, "1.3.3", 1))),
        )
        assertTrue(result.formattedDevanagari.contains("\u0952"), "Anudatta vowel must be formatted with underbar \\u0952")
    }

    @Test
    fun `test derivation result automatically contains svaraResult`() {
        val state = DerivationState(
            terms = listOf(
                DerivationTerm("pratipadika", "अग्नि", TermKind.PRATIPADIKA, upadesha = "अग्नि"),
                DerivationTerm("pratyaya", "अ", TermKind.PRATYAYA, upadesha = "अ"),
            ),
            stage = DerivationStage.INITIAL
        )
        val result = DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras).derive(state)
        val svaraResult = result.svaraResult
        kotlin.test.assertNotNull(svaraResult, "DerivationResult must automatically attach svaraResult")
        assertTrue(svaraResult.rulesApplied.any { it.contains("6.1.158") })
        assertTrue(result.applications.any { it.sutra == "3.1.3" })
        assertTrue(result.applications.any { it.sutra == "6.1.158" })
    }

    @Test
    fun `svara context carries exact designation provenance and does not treat arbitrary pratyaya as sup`() {
        val arbitrary = DerivationState(
            terms = listOf(
                DerivationTerm(
                    "krt", "अ", TermKind.PRATYAYA,
                    upadesha = "अ",
                    itMarkerProvenance = setOf(ItMarkerProvenance(dev.panini.core.ItMarker.NYIT, "1.3.3", "ञ्")),
                ),
            ),
        )

        val context = SvaraContext.from(arbitrary)

        assertEquals("1.3.3", context.triggers.single { it.kind == SvaraTriggerKind.NYIT_OR_NIT }.designationSutra)
        assertFalse(context.triggers.any { it.kind == SvaraTriggerKind.PIT_OR_SUP })
    }

    @Test
    fun `vowel loci include inherent a but not virama consonants`() {
        assertEquals(listOf(0, 3), DevanagariVowelLoci.positions("गर्ग"))
        assertTrue(DevanagariVowelLoci.positions("क्त्").isEmpty())
        val consonantOnly = DerivationState(listOf(DerivationTerm("pada", "क्त्", TermKind.PRATIPADIKA)))
        assertEquals(null, SvaraEngine.derive(consonantOnly).result)
    }

    @Test
    fun `lexical udatta keeps lexical source and only 6 1 158 is traced`() {
        val state = DerivationState(listOf(DerivationTerm(
            "dhatu", "भू", TermKind.DHATU,
            lexicalAccent = dev.panini.shiksha.Accent.UDATTA,
            lexicalAccentSource = "Dhātupāṭha:test",
            lexicalAccentVowelIndex = 0,
        )))
        val result = SvaraEngine.derive(state)
        assertEquals(SvaraAssignmentSource.Lexical("Dhātupāṭha:test"), result.state.svaraAssignments.single().source)
        assertFalse(result.applications.any { it.sutra == "3.1.3" })
    }

    @Test
    fun `dhatupatha accent metadata reaches the exact derivation term locus`() {
        val dhatu = kotlin.test.assertNotNull(dev.panini.dhatupatha.DhatuPatha.find("01.0001"))
        val term = DerivationTerm.fromDhatu(dhatu)

        assertEquals(dev.panini.shiksha.Accent.UDATTA, term.lexicalAccent)
        assertEquals("Dhātupāṭha:01.0001", term.lexicalAccentSource)
        assertEquals(0, term.lexicalAccentVowelIndex)
        val result = SvaraEngine.derive(DerivationState(listOf(term)))
        assertEquals(SvaraAssignmentSource.Lexical("Dhātupāṭha:01.0001"), result.state.svaraAssignments.single().source)
    }

    @Test
    fun `all populated dhatupatha accents retain catalog provenance without guessed loci`() {
        val accented = dev.panini.dhatupatha.DhatuPatha.all.filter { it.svara != null }
        assertTrue(accented.isNotEmpty())
        accented.forEach { dhatu ->
            val term = DerivationTerm.fromDhatu(dhatu)
            assertEquals(dhatu.svara, term.lexicalAccent)
            assertEquals("Dhātupāṭha:${dhatu.id}", term.lexicalAccentSource)
            val vowelCount = DevanagariVowelLoci.positions(dhatu.derivationalSurface).size
            assertEquals(if (vowelCount == 1) 0 else null, term.lexicalAccentVowelIndex)
        }
    }

    @Test
    fun `zero surface affix marker cannot target a nonexistent vowel`() {
        val state = DerivationState(listOf(
            DerivationTerm("stem", "अग्नि", TermKind.PRATIPADIKA),
            DerivationTerm(
                "zero-affix", "", TermKind.PRATYAYA, upadesha = "अण्",
                itMarkerProvenance = setOf(ItMarkerProvenance(dev.panini.core.ItMarker.NYIT, "1.3.3", "ञ्")),
            ),
        ))

        val context = SvaraContext.from(state)
        assertFalse(context.triggers.any { it.kind == SvaraTriggerKind.NYIT_OR_NIT || it.kind == SvaraTriggerKind.PRATYAYA })
        assertEquals(null, SvaraEngine.derive(state).result)
    }

    @Test
    fun `whole affix replacement preserves or clears svara provenance by policy`() {
        val affix = DerivationTerm(
            "affix", "अप्", TermKind.PRATYAYA, upadesha = "अप्",
            itMarkerProvenance = setOf(ItMarkerProvenance(dev.panini.core.ItMarker.P, "1.3.3", "प्")),
        )
        val preserved = affix.replaceWholeAffix(
            "यप्", "यप्", "test-preserve",
            WholeAffixDesignationPolicy.PreserveAndRemap(emptyList()),
        )
        val fresh = affix.replaceWholeAffix(
            "णिच्", "णिच्", "test-fresh",
            WholeAffixDesignationPolicy.FreshUpadesha,
        )

        assertTrue(SvaraContext.from(DerivationState(listOf(preserved))).triggers.any { it.kind == SvaraTriggerKind.PIT_OR_SUP })
        assertFalse(SvaraContext.from(DerivationState(listOf(fresh))).triggers.any { it.kind == SvaraTriggerKind.PIT_OR_SUP })
    }

    @Test
    fun `pit provenance on a non affix cannot trigger 3 1 4`() {
        val stem = DerivationTerm(
            "stem", "अप्", TermKind.PRATIPADIKA,
            itMarkerProvenance = setOf(ItMarkerProvenance(dev.panini.core.ItMarker.P, "1.3.3", "प्")),
        )
        assertFalse(SvaraContext.from(DerivationState(listOf(stem))).triggers.any { it.kind == SvaraTriggerKind.PIT_OR_SUP })
    }

    @Test
    fun `phonological term merge retains the exact surviving affix vowel locus`() {
        val state = DerivationState(listOf(
            DerivationTerm("stem", "पच्", TermKind.DHATU),
            DerivationTerm(
                "affix", "अ", TermKind.PRATYAYA,
                itMarkerProvenance = setOf(ItMarkerProvenance(dev.panini.core.ItMarker.NYIT, "1.3.3", "ञ्")),
            ),
        )).mergeTermsByVarnaSubstitution("stem", "affix", "पच", 'अ', "अ", "test-merge")

        val trigger = SvaraContext.from(state).triggers.single { it.kind == SvaraTriggerKind.NYIT_OR_NIT }
        assertEquals(1, trigger.vowelIndex)
        val result = SvaraEngine.derive(state)
        assertEquals(0, result.result?.udattaVowelIndex)
        assertTrue(result.applications.any { it.sutra == "6.1.197" })

        val expandedStem = state.substituteTermSurface("stem", "पापच", 'प', "पाप", "test-prefix-change")
        assertEquals(
            2,
            SvaraContext.from(expandedStem).triggers.single { it.kind == SvaraTriggerKind.NYIT_OR_NIT }.vowelIndex,
        )
    }
}
