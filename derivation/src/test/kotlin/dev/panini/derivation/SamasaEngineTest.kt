package dev.panini.derivation

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class SamasaEngineTest {
    private val engine = SamasaEngine()

    @Test
    fun `optional transformations expose both applied and omitted derivations`() {
        val result = engine.derive(
            listOf(SamasaPada("कु"), SamasaPada("पुरुष")),
            SamasaType.TATPURUSA,
            outputLinga = dev.panini.core.Linga.PUMS,
        )
        val alternatives = requireNotNull(result.samasaResolution).alternatives
        assertEquals(setOf("कापुरुष", "कुपुरुष"), alternatives.map { it.compoundStem }.toSet())
        assertTrue(alternatives.any { "6.3.106" in it.transformationSutras })
        assertTrue(alternatives.any { "6.3.106" !in it.transformationSutras })
        assertEquals(result.final.surface, result.svaraResult?.word)
        assertTrue(result.final.svaraAssignments.isNotEmpty())
    }

    @Test
    fun `overlapping optional transformations expose the competing canonical rule`() {
        val result = engine.derive(
            listOf(
                SamasaPada(
                    "नदी",
                    morphologicalFeatures = setOf(
                        SamasaMorphologicalFeature.NADI,
                        SamasaMorphologicalFeature.UGIT_DERIVED,
                    ),
                ),
                SamasaPada("रूप"),
            ),
            SamasaType.TATPURUSA,
            outputLinga = dev.panini.core.Linga.PUMS,
        )
        val alternatives = requireNotNull(result.samasaResolution).alternatives

        assertTrue(alternatives.any { "6.3.45" in it.transformationSutras })
        assertTrue(alternatives.any { "6.3.44" in it.transformationSutras })
    }

    @Test
    fun `stem transformation precedes samasanta in ordered pipeline`() {
        val result = engine.derive(
            listOf(
                SamasaPada("सह", Vibhakti.TRTIYA),
                SamasaPada("उरस्", Vibhakti.PRATHAMA),
            ),
            SamasaType.BAHUVRIHI,
            outputLinga = dev.panini.core.Linga.PUMS,
        )
        val resolution = requireNotNull(result.samasaResolution)
        assertEquals(listOf("6.3.82", "5.4.151"), resolution.transformationSutras)
        assertEquals("सोरस्क", resolution.compoundStem)
        assertTrue(result.applications.indexOfFirst { it.sutra == "6.3.82" } < result.applications.indexOfFirst { it.sutra == "5.4.151" })
        assertEquals(mapOf(0 to "स"),resolution.operations.first { it.sutra=="6.3.82" }.memberEdits)
        assertEquals("क",resolution.operations.first { it.sutra=="5.4.151" }.samasantaSuffix)
    }

    @Test
    fun `optional samasanta keeps applied and omitted trace branches for a jhay ending`() {
        val result=engine.derive(
            listOf(SamasaPada("उप"),SamasaPada("समिध्")),
            SamasaType.AVYAYIBHAVA,
            outputLinga=dev.panini.core.Linga.NAPUMSAKA,
        )
        val alternatives=requireNotNull(result.samasaResolution).alternatives
        assertTrue(alternatives.any { "5.4.111" in it.transformationSutras })
        assertTrue(alternatives.any { "5.4.111" !in it.transformationSutras })
    }

    @Test
    fun `three member compounds retain boundaries until materialization`() {
        val result=engine.derive(
            listOf(SamasaPada("राजन्",Vibhakti.SASTHI),SamasaPada("देव"),SamasaPada("पुरुष")),
            SamasaType.TATPURUSA,
            outputLinga=dev.panini.core.Linga.PUMS,
        )
        assertEquals("राजदेवपुरुष",requireNotNull(result.samasaResolution).compoundStem)
        assertEquals("राजदेवपुरुषः",result.final.terms.last().surface)
    }

    @Test
    fun `samasanta prohibitions are explicit in the resolution trace`() {
        val result=engine.derive(
            listOf(SamasaPada("नञ्"),SamasaPada("पथिन्")),
            SamasaType.NAN_TATPURUSA,
            outputLinga=dev.panini.core.Linga.PUMS,
        )
        assertTrue("5.4.71" in requireNotNull(result.samasaResolution).prohibitedSutras)
    }

    @Test
    fun `consonant-initial member does not trigger destructive external sandhi`() {
        val result = engine.derive(
            listOf(SamasaPada("सर्प", Vibhakti.PANCHAMI), SamasaPada("भय", Vibhakti.PRATHAMA)),
            SamasaType.TATPURUSA,
            outputLinga = dev.panini.core.Linga.NAPUMSAKA,
        )
        assertEquals("सर्पभयम्", result.final.terms.last().surface)
    }

    @Test
    fun `strict derivation accepts explicitly licensed karmadharaya`() {
        val result = engine.derive(
            SamasaDerivationRequest(
                padas = listOf(SamasaPada("नील"), SamasaPada("उत्पल")),
                type = SamasaType.KARMADHARAYA,
                semanticRelations = setOf(
                    SamasaSemanticRelation.SAMARTHYA,
                    SamasaSemanticRelation.QUALIFIER_QUALIFIED,
                ),
                outputLinga = dev.panini.core.Linga.NAPUMSAKA,
                strictSemantics = true,
            ),
        )
        assertEquals("नीलोत्पलम्", result.final.terms.last().surface)
    }

    @Test
    fun `strict derivation rejects unlicensed bahuvrihi`() {
        val error = assertFailsWith<IllegalArgumentException> {
            engine.derive(
                SamasaDerivationRequest(
                    padas = listOf(SamasaPada("पीत"), SamasaPada("अम्बर")),
                    type = SamasaType.BAHUVRIHI,
                    semanticRelations = setOf(SamasaSemanticRelation.SAMARTHYA),
                    strictSemantics = true,
                ),
            )
        }
        assertTrue(error.message.orEmpty().contains("EXTERNAL_REFERENT"))
    }

    @Test
    fun `test Avyayibhava compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("उप", Vibhakti.PRATHAMA, samjnas = setOf(Samjna.AVYAYA)),
                SamasaPada("कृष्ण", Vibhakti.PRATHAMA),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertEquals("उपकृष्णम्", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "1.2.46" })
        assertTrue(result.applications.any { it.sutra == "2.4.71" })
        assertTrue(result.applications.any { it.sutra == "2.1.6" })
    }

    @Test
    fun `test Shashthi Tatpurusha compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("राजन्", Vibhakti.SASTHI),
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("राजपुरुषः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "1.2.46" })
        assertTrue(result.applications.any { it.sutra == "2.4.71" })
        assertTrue(result.applications.any { it.sutra == "2.2.8" })
        assertTrue(result.applications.any { it.sutra == "8.2.7" })
    }

    @Test
    fun `test Dvitiya Tatpurusha compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कृष्ण", Vibhakti.DVITIYA),
                SamasaPada("श्रित", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("कृष्णश्रितः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.24" })
    }

    @Test
    fun `test Bahuvrihi compound derivation with Sandhi`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पीत", Vibhakti.PRATHAMA),
                SamasaPada("अम्बर", Vibhakti.PRATHAMA),
            ),
            SamasaType.BAHUVRIHI,
        )
        assertEquals("पीताम्बरः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.24" })
    }

    @Test
    fun `test Dvandva compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("राम", Vibhakti.PRATHAMA),
                SamasaPada("लक्ष्मण", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVANDVA,
        )
        assertEquals("रामलक्ष्मणौ", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.29" || it.sutra == "2.2.34" })
    }

    @Test
    fun `test Caturthi Tatpurusha compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("यूप", Vibhakti.CHATURTHI),
                SamasaPada("दारु", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("यूपदारुः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.36" })
    }

    @Test
    fun `test Saptami Tatpurusha compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("अक्ष", Vibhakti.SAPTAMI),
                SamasaPada("शौण्ड", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("अक्षशौण्डः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.40" })
    }

    @Test
    fun `test Karmadharaya compound derivation with Sandhi`() {
        val result = engine.derive(
            listOf(
                SamasaPada("नील", Vibhakti.PRATHAMA),
                SamasaPada("उत्पल", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
            outputLinga = dev.panini.core.Linga.NAPUMSAKA,
        )
        assertEquals("नीलोत्पलम्", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.57" })
    }

    @Test
    fun `test Dvigu compound derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("त्रि", Vibhakti.PRATHAMA, samjnas = setOf(Samjna.SANKHYA)),
                SamasaPada("भुवन", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVIGU,
        )
        val actual = result.final.terms.last().surface
        val apps = result.applications.joinToString("; ") { "${it.sutra}: ${it.explanation}" }
        assertEquals("त्रिभुवनम्", actual, "Failed! Actual: '$actual', Applications: $apps")
        assertTrue(result.applications.any { it.sutra == "2.1.52" })
    }

    @Test
    fun `test Nanj Tatpurusha compound derivation for consonant-initial stem`() {
        val result = engine.derive(
            listOf(
                SamasaPada("न", Vibhakti.PRATHAMA),
                SamasaPada("ब्राह्मण", Vibhakti.PRATHAMA),
            ),
            SamasaType.NAN_TATPURUSA,
        )
        assertEquals("अब्राह्मणः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.6" })
    }

    @Test
    fun `test Nanj Tatpurusha compound derivation for vowel-initial stem`() {
        val result = engine.derive(
            listOf(
                SamasaPada("न", Vibhakti.PRATHAMA),
                SamasaPada("अश्व", Vibhakti.PRATHAMA),
            ),
            SamasaType.NAN_TATPURUSA,
        )
        assertEquals("अनश्वः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.6" })
    }

    @Test
    fun `test Upamana Karmadharaya compound derivation (2 1 55)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("घन", Vibhakti.PRATHAMA),
                SamasaPada("श्याम", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertEquals("घनश्यामः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.55" })
        assertEquals("2.1.55", result.samasaResolution?.classificationSutra)
    }

    @Test
    fun `test Upamita Karmadharaya compound derivation (2 1 56)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
                SamasaPada("व्याघ्र", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertEquals("पुरुषव्याघ्रः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.56" })
    }

    @Test
    fun `test Upapada Tatpurusha compound derivation (2 2 19)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कुम्भ", Vibhakti.DVITIYA),
                SamasaPada("कार", Vibhakti.PRATHAMA),
            ),
            SamasaType.UPAPADA_TATPURUSA,
        )
        assertEquals("कुम्भकारः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.19" })
    }

    @Test
    fun `test Upapada Tatpurusha compound derivation for Samaga (2 2 19)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("साम", Vibhakti.DVITIYA),
                SamasaPada("ग", Vibhakti.PRATHAMA),
            ),
            SamasaType.UPAPADA_TATPURUSA,
        )
        assertEquals("सामगः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.19" })
    }

    @Test
    fun `test Aluk Tatpurusha compound derivation for Yudhishthira (6 3 9)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("युध्", Vibhakti.SAPTAMI),
                SamasaPada("स्थिर", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.PROPER_NAME),
        )
        assertEquals("युधिष्ठिरः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "6.3.9" })
    }

    @Test
    fun `test Aluk Tatpurusha compound derivation for Atmanepadam (6 3 7)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("आत्मने", Vibhakti.CHATURTHI),
                SamasaPada("पद", Vibhakti.PRATHAMA),
            ),
            SamasaType.ALUK_TATPURUSA,
            outputLinga = dev.panini.core.Linga.NAPUMSAKA,
        )
        assertEquals("आत्मनेपदम्", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "6.3.7" })
    }

    @Test
    fun `test Mayuravyamsakadi compound derivation (2 1 72)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("मयूर", Vibhakti.PRATHAMA),
                SamasaPada("व्यंसका", Vibhakti.PRATHAMA),
            ),
            SamasaType.MAYURAVYAMSAKADI,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.72" || it.sutra == "2.1.106" })
    }

    @Test
    fun `test Bahuvrihi Saha to Sa substitution (2 2 28, 6 3 82)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("सह", Vibhakti.TRTIYA),
                SamasaPada("पुत्र", Vibhakti.PRATHAMA),
            ),
            SamasaType.BAHUVRIHI,
        )
        assertEquals("सपुत्रः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "6.3.82" || it.sutra == "2.2.28" })
    }

    @Test
    fun `test Bahuvrihi Urahprabhrti Kap pratyaya (5 4 151)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("व्यूढ", Vibhakti.PRATHAMA),
                SamasaPada("उरस्", Vibhakti.PRATHAMA),
            ),
            SamasaType.BAHUVRIHI,
        )
        assertEquals("व्यूढोरस्कः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "5.4.151" })
    }

    @Test
    fun `test Bahuvrihi Nadyrta Kap pratyaya (5 4 153)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("बहु", Vibhakti.PRATHAMA),
                SamasaPada("कुमारी", Vibhakti.PRATHAMA, samjnas = setOf(Samjna.NADI)),
            ),
            SamasaType.BAHUVRIHI,
        )
        assertEquals("बहुकुमारीकः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "5.4.153" })
    }

    @Test
    fun `5 4 153 does not infer Nadi designation from a long i ending`() {
        val result = engine.derive(
            listOf(
                SamasaPada("बहु", Vibhakti.PRATHAMA),
                SamasaPada("गौरी", Vibhakti.PRATHAMA),
            ),
            SamasaType.BAHUVRIHI,
        )

        assertTrue(result.applications.none { it.sutra == "5.4.153" })
    }

    @Test
    fun `test Dvandva Ajadyadantam order (2 2 33)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कृष्ण", Vibhakti.PRATHAMA),
                SamasaPada("ईश", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVANDVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.2.33" })
    }

    @Test
    fun `test Dvandva Alpactaram order (2 2 34)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("केशव", Vibhakti.PRATHAMA),
                SamasaPada("शिव", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVANDVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.2.34" })
    }

    @Test
    fun `test Dvandva Praniturya Samahara (2 4 2)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पाणि", Vibhakti.PRATHAMA),
                SamasaPada("पाद", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVANDVA,
        )
        assertEquals("पाणिपादम्", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.4.2" })
    }

    @Test
    fun `test Dvandva JatirApraninam Samahara (2 4 6)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("बदर", Vibhakti.PRATHAMA),
                SamasaPada("आमलक", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVANDVA,
            // Fruits take the singular when there are many of each (2.4.12, vārttika): of two fruits बदरामलके.
            semanticRelations = setOf(dev.panini.analysis.SamasaSemanticRelation.MANY_OF_EACH),
        )
        assertTrue(result.applications.any { it.sutra == "2.4.6" })
        assertEquals("बदरामलकम्", result.final.terms.last().surface)
    }

    @Test
    fun `2 4 6 rejects a mixed nonliving and living dvandva`() {
        val result = engine.derive(
            listOf(
                SamasaPada("धाना", Vibhakti.PRATHAMA),
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVANDVA,
        )

        assertTrue(result.applications.none { it.sutra == "2.4.6" })
    }

    @Test
    fun `2 4 collective rules do not leak into non dvandva compounds`() {
        val result = engine.derive(
            listOf(
                SamasaPada("धाना", Vibhakti.PRATHAMA),
                SamasaPada("शष्कुलि", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )

        assertTrue(result.applications.none { it.sutra == "2.4.2" || it.sutra == "2.4.6" })
    }

    @Test
    fun `test Avyayibhava ApapariBahirAncavah (2 1 12)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("बहिर्", Vibhakti.PANCHAMI),
                SamasaPada("ग्राम", Vibhakti.PANCHAMI),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.12" })
    }

    @Test
    fun `test Avyayibhava AngMaryadabhividhyoh (2 1 13)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("आ", Vibhakti.PANCHAMI),
                SamasaPada("मुक्ति", Vibhakti.PANCHAMI),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.13" })
    }

    @Test
    fun `test Avyayibhava LaksanenAbhiprati (2 1 14)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("अग्नि", Vibhakti.PRATHAMA),
                SamasaPada("अभि", Vibhakti.PRATHAMA),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.14" })
    }

    @Test
    fun `test Avyayibhava PareMadhye (2 1 18)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पारे", Vibhakti.SASTHI),
                SamasaPada("गङ्गा", Vibhakti.SASTHI),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.18" })
    }

    @Test
    fun `test Avyayibhava SankhyaVamsyena (2 1 19)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("द्वि", Vibhakti.PRATHAMA),
                SamasaPada("मुनि", Vibhakti.PRATHAMA),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.19" })
    }

    @Test
    fun `test Avyayibhava extent selects Yasya Chayamah (2 1 16)`() {
        val result = engine.derive(
            SamasaDerivationRequest(
                padas = listOf(SamasaPada("अनु"), SamasaPada("गङ्गा")),
                type = SamasaType.AVYAYIBHAVA,
                semanticRelations = setOf(SamasaSemanticRelation.MEASURE_DIMENSION),
            ),
        )
        assertTrue(result.applications.any { it.sutra == "2.1.16" })
        assertTrue(result.applications.none { it.sutra == "2.1.15" })
    }

    @Test
    fun `test Avyayibhava numeral river name (2 1 21)`() {
        val result = engine.derive(
            listOf(SamasaPada("पञ्च"), SamasaPada("गङ्गा")),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(
            result.applications.any { it.sutra == "2.1.21" },
            "selected ${result.samasaResolution?.classificationSutra}",
        )
    }

    @Test
    fun `test Karmadharaya Purvakaladi (2 1 49)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("एक", Vibhakti.PRATHAMA),
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertEquals("एकपुरुषः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.49" })
    }

    @Test
    fun `test Karmadharaya KtenaNanjVisistena (2 1 60)`() {
        val krta = SamasaPada("कृत", Vibhakti.PRATHAMA, krtAffix = dev.panini.core.KrtAffix.KTA)
        val result = engine.derive(
            listOf(
                krta,
                SamasaPada("अकृत", Vibhakti.PRATHAMA, nanjBase = krta),
            ),
            SamasaType.KARMADHARAYA,
            outputLinga = dev.panini.core.Linga.NAPUMSAKA,
        )
        assertEquals("कृताकृतम्", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.60" })
    }

    @Test
    fun `test Shrenyadi Karmadharaya (2 1 59)`() {
        val result = engine.derive(
            listOf(SamasaPada("श्रेणि"), SamasaPada("कृत")),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.59" })
    }

    @Test
    fun `test Karmadharaya SanMahatParamottama (2 1 61)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("महत्", Vibhakti.PRATHAMA),
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertEquals("महापुरुषः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.61" })
    }

    @Test
    fun `test Karmadharaya PapakeKutsitaih (2 1 54)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पाप", Vibhakti.PRATHAMA),
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertEquals("पापपुरुषः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.54" })
    }

    @Test
    fun `test Tatpurusha Yajakadibhishcha (2 2 9)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("ब्राह्मण", Vibhakti.SASTHI),
                SamasaPada("याजक", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("ब्राह्मणयाजकः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.9" })
    }

    @Test
    fun `test Dvitiya Tatpurusha Sritatita (2 1 24)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कष्ट", Vibhakti.DVITIYA),
                SamasaPada("श्रित", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("कष्टश्रितः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.24" })
    }

    @Test
    fun `test Trtiya Tatpurusha Tatkrtarthena (2 1 30)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("शङ्कुला", Vibhakti.TRTIYA),
                SamasaPada("खण्ड", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("शङ्कुलाखण्डः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.30" })
    }

    @Test
    fun `test Trtiya Tatpurusha KartrkaraneKrta (2 1 32)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("हरि", Vibhakti.TRTIYA),
                SamasaPada("त्रात", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("हरित्रातः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.32" })
    }

    @Test
    fun `test Saptami Tatpurusha Siddhasuska (2 1 41)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("आतप", Vibhakti.SAPTAMI),
                SamasaPada("शुष्क", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("आतपशुष्कः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.41" })
    }

    @Test
    fun `test Karmadharaya VisesanamVisesyena (2 1 57)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कृष्ण", Vibhakti.PRATHAMA),
                SamasaPada("सर्प", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertEquals("कृष्णसर्पः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.57" })
    }

    @Test
    fun `test Dvitiya Tatpurusha KalaAtyantasamyoge (2 1 28)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("मास", Vibhakti.DVITIYA),
                SamasaPada("कल्याणी", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("मासकल्याणी", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.28" })
    }

    @Test
    fun `test Trtiya Tatpurusha AnnasenaVyanjanam (2 1 34)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("दधि", Vibhakti.TRTIYA),
                SamasaPada("ओदन", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("दध्योदनः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.34" })
    }

    @Test
    fun `test Pancami Tatpurusha ApetaApodha (2 1 38)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("सुख", Vibhakti.PANCHAMI),
                SamasaPada("अपेत", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("सुखापेतः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.1.38" })
    }

    @Test
    fun `test Pancami Tatpurusha Stokantika (2 1 39)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("स्तोक", Vibhakti.PANCHAMI),
                SamasaPada("मुक्त", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("स्तोकाद्मुक्तः", result.final.terms.last().surface) // or स्तोकान्मुक्तः, by the option of 8.4.45
        assertTrue(result.applications.any { it.sutra == "2.1.39" })
    }

    @Test
    fun `test Ekadesin Tatpurusha Purvaparakadharottaram (2 2 1)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पूर्व", Vibhakti.PRATHAMA),
                SamasaPada("काय", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertEquals("पूर्वकायः", result.final.terms.last().surface)
        assertTrue(result.applications.any { it.sutra == "2.2.1" })
    }

    @Test
    fun `test Svayam Tatpurusha (2 1 25)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("स्वयम्", Vibhakti.PRATHAMA),
                SamasaPada("कृत", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.25" })
    }

    @Test
    fun `test Bhaksyena Mishrikaranam Tatpurusha (2 1 35)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("गुड", Vibhakti.TRTIYA),
                SamasaPada("मिश्र", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.35" })
    }

    @Test
    fun `test Yuva Khalati Karmadharaya (2 1 67)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("युवा", Vibhakti.PRATHAMA),
                SamasaPada("खलति", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.67" })
    }

    @Test
    fun `test Kumara Shramanadi Karmadharaya (2 1 70)`() {
        val result = engine.derive(
            listOf(SamasaPada("कुमार"), SamasaPada("श्रमणा")),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.70" })
    }

    @Test
    fun `test quadruped Garbhini Karmadharaya (2 1 71)`() {
        val result = engine.derive(
            listOf(SamasaPada("गो"), SamasaPada("गर्भिणी")),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.71" })
    }

    @Test
    fun `test Nitya Kridajivikayoh Tatpurusha (2 2 17)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("दन्त", Vibhakti.SASTHI),
                SamasaPada("लेखक", Vibhakti.PRATHAMA, krtAffix = dev.panini.core.KrtAffix.NVUL),
            ),
            SamasaType.TATPURUSA,
            semanticRelations = setOf(dev.panini.analysis.SamasaSemanticRelation.LIVELIHOOD),
        )
        assertTrue(result.applications.any { it.sutra == "2.2.17" })
    }

    @Test
    fun `test KuGatiPradayah Tatpurusha (2 2 18)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कु", Vibhakti.PRATHAMA),
                SamasaPada("पुरुष", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.2.18" })
    }

    @Test
    fun `test KrtyairRne Tatpurusha (2 1 43)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("मास", Vibhakti.SAPTAMI),
                SamasaPada("देय", Vibhakti.PRATHAMA, krtAffix=dev.panini.core.KrtAffix.YAT),
            ),
            SamasaType.TATPURUSA,
            semanticRelations=setOf(SamasaSemanticRelation.DEBT_OR_OBLIGATION),
        )
        assertTrue(result.applications.any { it.sutra == "2.1.43" })
    }

    @Test
    fun `test KataraKatambhau Karmadharaya (2 1 63)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("कतर", Vibhakti.PRATHAMA),
                SamasaPada("कठ", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.63" })
    }

    @Test
    fun `test TatraTenedamitiSarupe Bahuvrihi (2 2 27)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("केश", Vibhakti.PRATHAMA),
                SamasaPada("केश", Vibhakti.PRATHAMA),
            ),
            SamasaType.BAHUVRIHI,
        )
        assertTrue(result.applications.any { it.sutra == "2.2.27" })
    }

    @Test
    fun `test Purva Sadrsha Trtiya Tatpurusha (2 1 31)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पितृ", Vibhakti.TRTIYA),
                SamasaPada("सदृश", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.31" })
    }

    @Test
    fun `test Taddhitartha Uttarapada Samahara Dvigu (2 1 51)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पञ्च", Vibhakti.PRATHAMA),
                SamasaPada("कपाल", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVIGU,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.51" || it.sutra == "2.1.52" })
    }

    @Test
    fun `test Prasamsavacanaisca Karmadharaya (2 1 66)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("गो", Vibhakti.PRATHAMA),
                SamasaPada("प्रकाण्ड", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.66" })
    }

    @Test
    fun `test Kalah Dvitiya Tatpurusha (2 1 28)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada1.KalaAtyantasamyogeSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("मास", Vibhakti.DVITIYA),
                SamasaPada("कल्याणी", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `test Kutsitani Kutsitaih Karmadharaya (2 1 53)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("वैयाकरण", Vibhakti.PRATHAMA),
                SamasaPada("खसूचि", Vibhakti.PRATHAMA),
            ),
            SamasaType.KARMADHARAYA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.53" })
    }

    @Test
    fun `test Na Nirdhare Shashthi Prohibition (2 2 10)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.NaNirdhareSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                dev.panini.analysis.SamasaPada("नृ", dev.panini.core.Vibhakti.SASTHI),
                dev.panini.analysis.SamasaPada("द्विज", dev.panini.core.Vibhakti.PRATHAMA),
            ),
            samasaType = dev.panini.core.SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.NIRDHARANA),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.NotApplicable)
    }

    @Test
    fun `test Upasarjanam Purvam (2 2 30)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.UpasarjanamPurvamSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                dev.panini.analysis.SamasaPada("राज", dev.panini.core.Vibhakti.SASTHI),
                dev.panini.analysis.SamasaPada("पुरुष", dev.panini.core.Vibhakti.PRATHAMA),
            ),
            samasaType = dev.panini.core.SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Khatva Ksepe Dvitiya Tatpurusha (2 1 26)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("खट्वा", Vibhakti.DVITIYA),
                SamasaPada("आरूढ", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.26" })
    }

    @Test
    fun `test Sami Tatpurusha (2 1 27)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("सामि", Vibhakti.PRATHAMA),
                SamasaPada("कृत", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.27" })
    }

    @Test
    fun `test Ksepe Prasamsayam Saptami Tatpurusha (2 1 47)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पात्र", Vibhakti.SAPTAMI),
                SamasaPada("सम्मित", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.47" })
    }

    @Test
    fun `test Karmani Cha Prohibition (2 2 14)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.KarmaniChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("गो", Vibhakti.SASTHI),
                SamasaPada("दोह", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.OBJECT_RELATION),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.NotApplicable)
    }

    @Test
    fun `test Amaivavyayena Tatpurusha (2 2 20)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("स्वादुम्", Vibhakti.PRATHAMA,
                    upapadaAffixPrescription = dev.panini.analysis.UpapadaAffixPrescription("3.4.26", setOf(dev.panini.core.KrtAffix.NAMUL))),
                SamasaPada("कारम्", Vibhakti.PRATHAMA, samjnas = setOf(Samjna.AVYAYA), krtAffix = dev.panini.core.KrtAffix.NAMUL),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.2.20" })
    }

    @Test
    fun `test Yatha Sadrshye Avyayibhava (2 1 7)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("यथा", Vibhakti.PRATHAMA),
                SamasaPada("शक्ति", Vibhakti.DVITIYA),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.7" })
    }

    @Test
    fun `test Anur Yat Samaya Avyayibhava (2 1 15)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("अनु", Vibhakti.PRATHAMA),
                SamasaPada("वन", Vibhakti.SASTHI),
            ),
            SamasaType.AVYAYIBHAVA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.15" })
    }

    @Test
    fun `test Ksepe Saptami Tatpurusha (2 1 47)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada1.KsepePrasamsayamChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("गेहे", Vibhakti.SAPTAMI),
                SamasaPada("क्षेडी", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Ktena Cha Pujayam Prohibition (2 2 12)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.KtenaChAPujayamSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("राजन्", Vibhakti.SASTHI),
                SamasaPada("पूजित", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.WORSHIP),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.NotApplicable)
    }

    @Test
    fun `test Adhikaranavacinas Cha Prohibition (2 2 13)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.AdhikaranavacinasChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("राजन्", Vibhakti.SASTHI),
                SamasaPada("मत", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.LOCATIVE_RELATION),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.NotApplicable)
    }

    @Test
    fun `test Yasya Chayamah Avyayibhava (2 1 10)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada1.YasyaChayamahSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("अनु", Vibhakti.PRATHAMA),
                SamasaPada("गङ्गा", Vibhakti.SASTHI),
            ),
            samasaType = SamasaType.AVYAYIBHAVA,
            semanticRelations = setOf(SamasaSemanticRelation.MEASURE_DIMENSION),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `test Trjjakabhyam Kartari Prohibition (2 2 15)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.TrjjakabhyamKartariSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("त्रिभुवन", Vibhakti.SASTHI),
                SamasaPada(
                    "स्रष्टृ",
                    Vibhakti.PRATHAMA,
                    morphologicalFeatures = setOf(SamasaMorphologicalFeature.TRC_AKA_DERIVED),
                ),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.AGENT_RELATION),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.NotApplicable)
    }

    @Test
    fun `test Kartari Cha Prohibition (2 2 16)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.KartariChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("भवत्", Vibhakti.SASTHI),
                SamasaPada(
                    "शायिका",
                    Vibhakti.PRATHAMA,
                    morphologicalFeatures = setOf(SamasaMorphologicalFeature.KRIT_DERIVED),
                ),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.AGENT_RELATION),
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.NotApplicable)
    }

    @Test
    fun `test Atyanta Samyoge Cha Tatpurusha (2 1 29)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("मुहूर्त", Vibhakti.DVITIYA),
                SamasaPada("सुख", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.29" || it.sutra == "2.1.28" })
    }

    @Test
    fun `test Praptapanne Cha Dvitiyaya Tatpurusha (2 2 5)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.PraptapanneChADvitiyayaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("प्राप्त", Vibhakti.PRATHAMA),
                SamasaPada("जीविका", Vibhakti.DVITIYA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `test Trtiyaprabhrtiny Anyatarasyam Avyayibhava (2 2 21)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.TrtiyaprabhrtinyAnyatarasyamSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("उप", Vibhakti.PRATHAMA),
                SamasaPada("कृष्णा", Vibhakti.TRTIYA),
            ),
            samasaType = SamasaType.AVYAYIBHAVA,
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `test Krta Trtiya Tatpurusha (2 1 32)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("अहि", Vibhakti.TRTIYA),
                SamasaPada("हत", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.32" })
    }

    @Test
    fun `test Rajadantadisu Tatpurusha (2 2 31)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.RajadantadisuSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("राज", Vibhakti.PRATHAMA),
                SamasaPada("दन्त", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `test Saptami Visesane Bahuvrihi (2 2 35)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.SaptamiVisesaneBahuvrihauSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("कण्ठे", Vibhakti.SAPTAMI),
                SamasaPada("काल", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.BAHUVRIHI,
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `2 2 conditional rules reject contexts missing their stated condition`() {
        fun context(type: SamasaType, firstCase: Vibhakti, secondCase: Vibhakti) =
            dev.panini.analysis.SamasaRuleContext(
                padas = listOf(
                    SamasaPada("केश", firstCase),
                    SamasaPada("दण्ड", secondCase),
                ),
                samasaType = type,
            )

        assertTrue(
            !dev.panini.ashtadhyayi.adhyaya2.pada2.PraptapanneChADvitiyayaSutra.matches(
                context(SamasaType.TATPURUSA, Vibhakti.PRATHAMA, Vibhakti.PRATHAMA),
            ),
        )
        assertTrue(
            !dev.panini.ashtadhyayi.adhyaya2.pada2.TrtiyaprabhrtinyAnyatarasyamSutra.matches(
                context(SamasaType.AVYAYIBHAVA, Vibhakti.PRATHAMA, Vibhakti.PRATHAMA),
            ),
        )
        assertTrue(
            !dev.panini.ashtadhyayi.adhyaya2.pada2.TatraTenedamitiSarupeSutra.matches(
                context(SamasaType.BAHUVRIHI, Vibhakti.PRATHAMA, Vibhakti.PRATHAMA),
            ),
        )
        assertTrue(
            !dev.panini.ashtadhyayi.adhyaya2.pada2.SaptamiVisesaneBahuvrihauSutra.matches(
                context(SamasaType.BAHUVRIHI, Vibhakti.PRATHAMA, Vibhakti.PRATHAMA),
            ),
        )
    }

    @Test
    fun `test Nistha Bahuvrihi (2 2 36)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.NisthaBahuvrihauSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("कृत", Vibhakti.PRATHAMA, krtAffix=dev.panini.core.KrtAffix.KTA),
                SamasaPada("कृत्य", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.BAHUVRIHI,
        )
        assertTrue(sutra.matches(context))
        val res = sutra.apply(context)
        assertTrue(res is dev.panini.analysis.SamasaRuleResult.Formed)
    }

    @Test
    fun `test Dvitiya Tatpurusha fallback does not use artificial rule number`() {
        val result = engine.derive(
            listOf(
                SamasaPada("गहन", Vibhakti.DVITIYA),
                SamasaPada("कठिन", Vibhakti.PRATHAMA),
            ),
            SamasaType.TATPURUSA,
        )
        assertTrue(result.applications.any { it.sutra == "2.1.24" })
        assertTrue(result.applications.none { it.sutra == "2.1.91" })
    }

    @Test
    fun `test Vahitagnyadisu Bahuvrihi (2 2 37)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.VahitagnyadisuSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("आहिताग्नि", Vibhakti.PRATHAMA),
                SamasaPada("अग्निहित", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.BAHUVRIHI,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Kadaradah Karmadharaye (2 2 38)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya2.pada2.KadaradahKarmadharayeSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("कडार", Vibhakti.PRATHAMA),
                SamasaPada("हाटक", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.KARMADHARAYA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test RkPurAbDhurPatham (5 4 74)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.RkPurAbDhurPathamSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("विष्णु", Vibhakti.PRATHAMA),
                SamasaPada("पुर्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test AksnoAdarsanat (5 4 76)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.AksnoAdarsanatSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("पर", Vibhakti.PRATHAMA),
                SamasaPada("अक्षि", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.AVYAYIBHAVA,
            semanticRelations = setOf(SamasaSemanticRelation.NOT_LITERAL_EYE),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test PancamyahStokadibhyah (6 3 2)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.PancamyahStokadibhyahSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("स्तोक", Vibhakti.PANCHAMI),
                SamasaPada("मुक्त", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.ALUK_TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test NaPujanat (5 4 69)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.NaPujanatSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("सु", Vibhakti.PRATHAMA),
                SamasaPada("राजन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.PRAISE),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test KimanhKsepe (5 4 70)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.KimanhKsepeSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("किम्", Vibhakti.PRATHAMA),
                SamasaPada("राजन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
            semanticRelations = setOf(SamasaSemanticRelation.CENSURE),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Manasah Samjnayam (6 3 4)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.ManasahSamjnayamSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("मनसि", Vibhakti.SAPTAMI),
                SamasaPada("ज", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.ALUK_TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `6 3 22 applies only to aluk tatpurusa before putra`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.PutreNyatarasyamSutra
        val aluk = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("देवयान्याः", Vibhakti.SASTHI),
                SamasaPada("पुत्र", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.ALUK_TATPURUSA,
        )
        val ordinary = aluk.copy(samasaType = SamasaType.TATPURUSA)

        assertTrue(sutra.matches(aluk))
        assertTrue(!sutra.matches(ordinary))
    }

    @Test
    fun `test Ahno Hna Etebhyah (5 4 88)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.AhnoHnaEtebhyahSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("सर्व", Vibhakti.PRATHAMA),
                SamasaPada("अहन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Na Samkhyader Ahnah (5 4 89)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.NaSamkhyaderAhnahSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("द्वि", Vibhakti.PRATHAMA),
                SamasaPada("अहन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVIGU,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Uttama Ekabhyam (5 4 90)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.UttamaEkabhyamChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("उत्तम", Vibhakti.PRATHAMA),
                SamasaPada("अहन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Rajahah Sakhibhyas Tac (5 4 91)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.RajahahSakhibhyasTacSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("महा", Vibhakti.PRATHAMA),
                SamasaPada("राजन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }


    @Test
    fun `test Ardhac Cha (5 4 100)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.ArdhacChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("अर्ध", Vibhakti.PRATHAMA),
                SamasaPada("नौ", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Kharyah Pracam (5 4 101)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.KharyahPracamSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("अर्ध", Vibhakti.PRATHAMA),
                SamasaPada("खारी", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.TATPURUSA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Dvitribhyam Anjaleh (5 4 102)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.DvitribhyamAnjalehSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("द्वि", Vibhakti.PRATHAMA),
                SamasaPada("अञ्जलि", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVIGU,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Id Agnes Somavarunayoh (6 3 27)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.IdAgnehSomavarunayohSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("अग्नि", Vibhakti.PRATHAMA),
                SamasaPada("सोम", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVANDVA,
            semanticRelations = setOf(SamasaSemanticRelation.DEVATA_COORDINATION),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Divas Cha (6 3 30)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.DivasChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("दिव्", Vibhakti.PRATHAMA),
                SamasaPada("पृथ्वी", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVANDVA,
            semanticRelations = setOf(SamasaSemanticRelation.DEVATA_COORDINATION),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Usasa Usasah (6 3 31)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.UsasaUsasahSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("उषस्", Vibhakti.PRATHAMA),
                SamasaPada("नक्ता", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVANDVA,
            semanticRelations = setOf(SamasaSemanticRelation.DEVATA_COORDINATION),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Matari Pitari Cha (6 3 32)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.MatariPitariChaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("मातृ", Vibhakti.PRATHAMA),
                SamasaPada("पितृ", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVANDVA,
        )
        assertTrue(sutra.matches(context))
    }






    @Test
    fun `test Pitra Mata (6 3 33)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.PitramataSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("पितृ", Vibhakti.PRATHAMA),
                SamasaPada("मातृ", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.DVANDVA,
            semanticRelations = setOf(SamasaSemanticRelation.VEDIC_REGISTER),
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Bahuvrihau Sakthyaksnoh (5 4 113)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.BahuvrihauSakthyaksnohSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("कमल", Vibhakti.PRATHAMA),
                SamasaPada("अक्षि", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.BAHUVRIHI,
        )
        assertTrue(sutra.matches(context))
    }





    @Test
    fun `test Mahatah Samanadhikarana (6 3 46)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya6.pada3.MahatahSamanadhikaranaSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("महत्", Vibhakti.PRATHAMA),
                SamasaPada("राजन्", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.KARMADHARAYA,
        )
        assertTrue(sutra.matches(context))
    }

    @Test
    fun `test Suhrd Durhrdau Mitramitrayoh (5 4 150)`() {
        val sutra = dev.panini.ashtadhyayi.adhyaya5.pada4.SuhrdDurhrdauMitramitrayohSutra
        val context = dev.panini.analysis.SamasaRuleContext(
            padas = listOf(
                SamasaPada("सु", Vibhakti.PRATHAMA),
                SamasaPada("हृदय", Vibhakti.PRATHAMA),
            ),
            samasaType = SamasaType.BAHUVRIHI,
        )
        assertTrue(sutra.matches(context))
    }
}
