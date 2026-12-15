package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class KrdantaEngineTest {

    private val engine = KrdantaEngine()

    @Test fun `grah takes samprasarana before kit affixes and a long it`() {
        fun stem(affix: String, vararg prefixes: String) =
            engine.deriveSourceStem("ग्रहँ", affix, upasargas = prefixes.toList()).surface
        // 6.1.16 with 6.1.108, and 7.2.37 ग्रहोऽलिटि दीर्घः.
        assertEquals("गृहीत्वा", stem("क्त्वा"))
        assertEquals("गृहीत", stem("क्त"))
        assertEquals("ग्रहीतुम्", stem("तुमुँन्"))
        assertEquals("अनुगृह्य", stem("ल्यप्", "अनु"))
        assertEquals("ग्रहण", stem("ल्युट्"))
    }

    @Test fun `yajadi take samprasarana before kit krt affixes`() {
        fun stem(root: String, affix: String) = engine.deriveSourceStem(root, affix).surface
        // 6.1.15 with 6.1.108; 8.2.30 कुत्व; 8.2.36 ष् with ष्टुत्व; हो ढः, धत्व, ष्टुत्व, ढलोप and 6.3.111.
        assertEquals("उक्त", stem("वच्", "क्त"))
        assertEquals("उक्त्वा", stem("वच्", "क्त्वा"))
        assertEquals("इष्ट", stem("यज्", "क्त"))
        assertEquals("इष्ट्वा", stem("यज्", "क्त्वा"))
        assertEquals("इष्टि", stem("यज्", "क्तिन्"))
        assertEquals("सुप्त", stem("स्वप्", "क्त"))
        assertEquals("उप्त", stem("वप्", "क्त"))
        assertEquals("ऊढ", stem("वह्", "क्त"))
        assertEquals("उदित", stem("वद्", "क्त"))
        assertEquals("उदित्वा", stem("वद्", "क्त्वा"))       // kit by 1.2.7 despite iṭ
        assertEquals("उत", stem("वे", "क्त"))               // no consonant before उ: 6.4.2 does not apply
        assertEquals("वीत", stem("व्ये", "क्त"))            // 6.1.37, then 6.4.2
        assertEquals("हूत", stem("ह्वे", "क्त"))
        assertEquals("शून", stem("श्वि", "क्त"))            // 8.2.45 ओदितश्च
    }

    @Test fun `tripadi consonant rules reach kit krt affixes`() {
        fun stem(root: String, affix: String) = engine.deriveSourceStem(root, affix).surface
        assertEquals("भुक्त", stem("भुजँ", "क्त"))          // 8.2.30 (भुजँ पालनाभ्यवहारयोः)
        assertEquals("भुग्न", stem("भुजोँ", "क्त"))         // 8.2.45 (भुजोँ कौटिल्ये is odit)
        assertEquals("सृष्ट", stem("सृज्", "क्त"))          // 8.2.36
        assertEquals("दिष्ट", stem("दिश्", "क्त"))
        assertEquals("लीढ", stem("लिह्", "क्त"))            // 8.2.31
        assertEquals("दुग्ध", stem("दुहँ", "क्त"))          // 8.2.32, 8.2.40 (by form "दुह्" the bhvādi seṭ दुहँ gives दुहित)
        assertEquals("दग्ध", stem("दह्", "क्त"))
        assertEquals("क्षुधित", stem("क्षुध्", "क्त"))       // 7.2.52
    }

    @Test
    fun `marker free root does not select a prederived causative homonym`() {
        assertEquals("चरण", engine.derive(KrdantaDerivationRequest("चर्", Samjna.LYUT)).final.surface)
    }

    @Test
    fun `source upadesha and marker free root derive the same selection noun`() {
        for (root in listOf("चिञ्", "चि")) {
            val result = engine.derive(KrdantaDerivationRequest(root, Samjna.LYUT))
            assertEquals("चयन", result.final.surface)
            assertTrue(result.applications.any { it.sutra == "7.1.1" })
        }
    }

    @Test
    fun `unknown roots are not replaced with the first lexical entry`() {
        assertFailsWith<IllegalArgumentException> {
            engine.derive(KrdantaDerivationRequest("अज्ञातधातु", Samjna.LYUT))
        }
        val unresolved = assertIs<KrdantaSourceStem.Unresolved>(
            engine.deriveSourceStem("अज्ञातधातु", "ल्युट्"),
        )
        assertEquals(KrdantaSourceStem.Unresolved.Reason.UNKNOWN_DHATU, unresolved.reason)
        assertEquals("अज्ञातधातु", unresolved.surface)
    }

    @Test
    fun `ktva generates bhutva and krtva`() {
        val res1 = engine.derive(KrdantaDerivationRequest("भू", Samjna.KTVA))
        assertEquals("भूत्वा", res1.final.surface)
        assertTrue(res1.applications.any { it.sutra == "3.4.21" })

        val res2 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.KTVA))
        assertEquals("कृत्वा", res2.final.surface)
    }

    @Test
    fun `lyap generates sambhuya and anukrtya with tuk-agama`() {
        val res1 = engine.derive(KrdantaDerivationRequest("भू", Samjna.KTVA, upasarga = "सम्"))
        assertEquals("संभूय", res1.final.surface)
        assertTrue(res1.applications.any { it.sutra == "3.4.21" || it.sutra == "7.1.37" })

        val res2 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.KTVA, upasarga = "अनु"))
        assertEquals("अनुकृत्य", res2.final.surface)
        assertTrue(res2.applications.any { it.sutra == "3.4.21" || it.sutra == "7.1.37" })
        assertTrue(res2.applications.any { it.sutra == "6.1.71" })
    }

    @Test
    fun `tumun generates bhavitum and kartum`() {
        val res1 = engine.derive(KrdantaDerivationRequest("भू", Samjna.TUMUN))
        assertEquals("भवितुम्", res1.final.surface)
        assertTrue(res1.applications.any { it.sutra == "3.3.158" })
        assertTrue(res1.applications.any { it.sutra == "7.2.35" })

        val res2 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.TUMUN))
        assertEquals("कर्तुम्", res2.final.surface)
    }

    @Test
    fun `krtya affixes generate kartavya karaniya and karya`() {
        val res1 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.TAVYA))
        assertEquals("कर्तव्य", res1.final.surface)
        assertTrue(res1.applications.any { it.sutra == "3.1.96" })

        val res2 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.ANIYAR))
        assertEquals("करणीय", res2.final.surface)
        assertTrue(res2.applications.any { it.sutra == "3.1.96" })

        val res3 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.NYAT))
        assertEquals("कार्य", res3.final.surface)
        assertTrue(res3.applications.any { it.sutra == "3.1.124" })
    }

    @Test
    fun `nistha affixes generate bhuta and krta`() {
        val res1 = engine.derive(KrdantaDerivationRequest("भू", Samjna.KTA))
        assertEquals("भूत", res1.final.surface)
        assertTrue(res1.applications.any { it.sutra == "1.1.26" })

        val res2 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.KTA))
        assertEquals("कृत", res2.final.surface)
    }

    @Test
    fun `nvul trc and ghan generate bhavaka kartr and bhava`() {
        val res1 = engine.derive(KrdantaDerivationRequest("भू", Samjna.NVUL))
        assertEquals("भावक", res1.final.surface)
        assertTrue(res1.applications.any { it.sutra == "3.1.133" })

        val res2 = engine.derive(KrdantaDerivationRequest("कृ", Samjna.TRC))
        assertEquals("कर्तृ", res2.final.surface)

        val res3 = engine.derive(KrdantaDerivationRequest("भू", Samjna.GHAN))
        assertEquals("भाव", res3.final.surface)
        assertTrue(res3.applications.any { it.sutra == "3.3.18" })
    }

    @Test
    fun `ghan derives pvm action stems phonologically`() {
        val expected = mapOf(
            "युज्" to "योग",
            "शिष्" to "शेष",
            "मूल्" to "मूल",
            "भज्" to "भाग",
            "हृ" to "हार",
        )

        expected.forEach { (dhatu, surface) ->
            assertEquals(surface, engine.derive(KrdantaDerivationRequest(dhatu, Samjna.GHAN)).final.surface)
        }
    }

    @Test
    fun `lyut derives pvm action stems phonologically`() {
        val expected = mapOf(
            "युज्" to "योजन",
            "गण" to "गणन",
            "धृ" to "धरण",
            "स्था" to "स्थान",
            "जन्" to "जनन",
            "हृ" to "हरण",
        )

        expected.forEach { (dhatu, surface) ->
            val result = engine.derive(KrdantaDerivationRequest(dhatu, Samjna.LYUT))
            assertEquals(surface, result.final.surface)
            val introduction = result.applications.first { it.sutra == "3.3.115" }
            val raw = introduction.after.terms.last()
            assertEquals("ल्युट्", raw.surface)
            assertEquals(ItProcessingPhase.RAW_UPADESHA, raw.itProcessingPhase)
            assertEquals("3.3.115", raw.createdBySutra)
            assertTrue(result.applications.map { it.sutra }.containsAll(setOf("1.3.8", "1.3.3", "1.3.9", "7.1.1")),
                result.applications.joinToString("\n") { "${it.sutra}: ${it.before.surface} -> ${it.after.surface}" })
            result.final.requireCompleteItProcessing()
        }
    }

    @Test
    fun `source affixes resolve through typed krdanta capability`() {
        assertEquals("योग", engine.deriveSourceStem("युज्", "घञ्").surface)
        assertEquals("योजन", engine.deriveSourceStem("युज्", "ल्युट्").surface)
        assertEquals(
            "वियोजन",
            engine.deriveSourceStem("युज्", "ल्युट्", listOf("णिच्"), listOf("वि")).surface,
        )
        assertEquals("धरण", engine.deriveSourceStem("धृ", "अन").surface)
        assertEquals("हार", engine.deriveSourceStem("हृ", "घञ्").surface)
        assertTrue(assertIs<KrdantaSourceStem.Productive>(engine.deriveSourceStem("युज्", "घञ्")).supportsAStemDeclension)
        assertEquals("हृत", engine.deriveSourceStem("हृ", "क्त").surface)
        assertEquals("पठित", engine.deriveSourceStem("पठ्", "क्त").surface)
        assertEquals("क्षेप", engine.deriveSourceStem("क्षिप्", "घञ्").surface)
        assertEquals(
            KrdantaSourceStem.Unresolved.Reason.UNKNOWN_DHATU,
            assertIs<KrdantaSourceStem.Unresolved>(engine.deriveSourceStem("अज्ञात", "घञ्")).reason,
        )
        assertEquals(
            KrdantaSourceStem.Unresolved.Reason.UNKNOWN_KRT_AFFIX,
            assertIs<KrdantaSourceStem.Unresolved>(engine.deriveSourceStem("युज्", "अज्ञात")).reason,
        )
    }

    @Test
    fun `sanadi is processed before the krt affix with complete provenance`() {
        val result = engine.derive(
            KrdantaDerivationRequest("शुध्", Samjna.TAVYA, sanadiPratyayas = listOf("णिच्")),
        )

        assertEquals("शोधयितव्य", result.final.surface)
        assertTrue(
            result.applications.map { it.sutra }.containsAll(
                setOf("3.1.26", "3.1.96", "1.3.3", "1.3.7", "1.3.9", "7.2.35", "7.3.84", "6.1.78"),
            ),
            result.applications.joinToString { it.sutra },
        )
        assertTrue(result.final.terms.any { it.upadesha == "णिच्" })
        result.final.requireCompleteItProcessing()
        assertEquals(
            result.final.surface,
            engine.deriveSourceStem("शुध्", "तव्यत्", listOf("णिच्")).surface,
        )
    }

    @Test
    fun `nic follows the krt-specific it and lopa paths`() {
        val expected = mapOf(
            Samjna.KTA to "शोधित",
            Samjna.KTVA to "शोधयित्वा",
            Samjna.TUMUN to "शोधयितुम्",
            Samjna.TAVYA to "शोधयितव्य",
            Samjna.GHAN to "शोध",
            Samjna.LYUT to "शोधन",
        )

        expected.forEach { (samjna, surface) ->
            val result = engine.derive(KrdantaDerivationRequest("शुध्", samjna, sanadiPratyayas = listOf("णिच्")))
            assertEquals(surface, result.final.surface, samjna.toString())
            result.final.requireCompleteItProcessing()
            if (samjna in setOf(Samjna.GHAN, Samjna.LYUT)) {
                assertTrue(result.applications.any { it.sutra == "6.4.51" })
            }
        }
    }

    @Test
    fun `krdanta provenance contains only registered executable rules`() {
        val requests = listOf(
            KrdantaDerivationRequest("कृ", Samjna.KTVA, upasarga = "अनु"),
            KrdantaDerivationRequest("भू", Samjna.TUMUN),
        )

        requests.forEach { request ->
            val result = engine.derive(request)
            assertTrue(result.applications.isNotEmpty())
            result.applications.forEach { application ->
                // Kṛdanta runs every executable sūtra in one engine, so a rule needs no stage, only a place in the registry.
                assertTrue(Ashtadhyayi.executableSutras.any { it.sutra == application.sutra }, "${application.sutra} is not an executable sūtra")
            }
            assertEquals(
                result.final,
                assertIs<DerivationEvent.Completed>(result.events.last()).finalState,
            )
        }
    }

    @Test
    fun `krdanta grading and junctions remain visible in the trace`() {
        fun sutras(dhatu: String, samjna: Samjna): Set<String> {
            val result = engine.derive(KrdantaDerivationRequest(dhatu, samjna))
            result.final.requireCompleteItProcessing()
            return result.applications.mapTo(linkedSetOf()) { it.sutra }
        }

        assertTrue(sutras("भू", Samjna.TUMUN).containsAll(setOf("7.3.84", "6.1.78")))
        assertTrue("7.2.115" in sutras("कृ", Samjna.NYAT))
        assertTrue(sutras("भू", Samjna.NVUL).containsAll(setOf("7.2.115", "7.1.1", "6.1.78")))
        assertTrue(sutras("युज्", Samjna.GHAN).containsAll(setOf("7.3.86", "7.3.52")))
        assertTrue(sutras("युज्", Samjna.LYUT).containsAll(setOf("7.3.86", "7.1.1")))
    }

    @Test
    fun `6_1_45 gives aa to an ec-final root before any asit affix`() {
        // वि + नि + मेङ् + ल्यप्: मे becomes मा, so विनिमाय (6.4.70 also allows विनिमित्य).
        assertEquals("विनिमाय", engine.derive(KrdantaDerivationRequest("मे", Samjna.KTVA, "विनि")).final.surface)
        assertEquals("ध्यात", engine.derive(KrdantaDerivationRequest("ध्यै", Samjna.KTA)).final.surface)
    }

    @Test
    fun `a causative absolutive keeps the augment of its root`() {
        // 7.3.36 पुक्: स्थापयित्वा, दापयित्वा.
        for ((root, form) in listOf("स्था" to "स्थापयित्वा", "दा" to "दापयित्वा", "युज्" to "योजयित्वा")) {
            assertEquals(form, engine.derive(KrdantaDerivationRequest(root, Samjna.KTVA, null, listOf("णिच्"))).final.surface, root)
        }
    }

    @Test
    fun `an adanta curadi root deletes its final a before nic by 6_4_48`() {
        val expected = mapOf(
            "गण" to mapOf(Samjna.LYUT to "गणन", Samjna.KTVA to "गणयित्वा", Samjna.KTA to "गणित", Samjna.TUMUN to "गणयितुम्"),
            "कथ" to mapOf(Samjna.LYUT to "कथन", Samjna.TAVYA to "कथयितव्य", Samjna.KTA to "कथित", Samjna.KTAVATU to "कथितवत्"),
        )
        expected.forEach { (dhatu, forms) ->
            forms.forEach { (samjna, surface) ->
                val result = engine.derive(KrdantaDerivationRequest(dhatu, samjna, sanadiPratyayas = listOf("णिच्")))
                assertEquals(surface, result.final.surface, "$dhatu $samjna")
                // 1.1.57: the deleted अ blocks the upadhā vṛddhi of 7.2.116 and the final-vowel vṛddhi of 7.2.115.
                assertTrue(result.applications.any { it.sutra == "6.4.48" }, "$dhatu $samjna")
                assertTrue(result.applications.none { it.sutra == "7.2.116" || it.sutra == "7.2.115" }, "$dhatu $samjna")
            }
        }
    }

    @Test
    fun `a nyanta nistha takes one i whatever the root's it status`() {
        // चुर् and भू are seṭ, शुध् is aniṭ: each ṇyanta niṣṭhā has the single इ left by 6.4.52.
        mapOf("चुर्" to "चोरित", "भू" to "भावित", "शुध्" to "शोधित").forEach { (dhatu, surface) ->
            assertEquals(surface, engine.derive(KrdantaDerivationRequest(dhatu, Samjna.KTA, sanadiPratyayas = listOf("णिच्"))).final.surface)
        }
    }

    @Test
    fun `nic deleted by 6_4_51 blocks the guttural of 7_3_52`() {
        assertEquals("रच", engine.derive(KrdantaDerivationRequest("रच", Samjna.GHAN, sanadiPratyayas = listOf("णिच्"))).final.surface)
        assertEquals("पाक", engine.derive(KrdantaDerivationRequest("पच्", Samjna.GHAN)).final.surface)
    }

    @Test
    fun `the inner upasarga derives with the root and each outer one joins as a prefix`() {
        fun stem(dhatu: String, affix: String, vararg prefixes: String) =
            engine.deriveSourceStem(dhatu, affix, upasargas = prefixes.toList()).surface
        // आङ्'s ङ् is an it (1.3.3, 1.3.9).
        assertEquals("आहरण", stem("हृ", "ल्युट्", "आङ्"))
        assertEquals("उदाहरण", stem("हृ", "ल्युट्", "उद्", "आङ्"))
        assertEquals("समागमन", stem("गम्", "ल्युट्", "सम्", "आङ्"))
        assertEquals("प्रत्युदाहृत्य", stem("हृ", "ल्यप्", "प्रति", "उद्", "आङ्"))
        // ṇatva (8.4.14) still sees the inner upasarga.
        assertEquals("प्रणयन", stem("नी", "ल्युट्", "प्र"))
    }
}
