package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.LopaType
import dev.panini.core.ItMarker
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.dhatupatha.DhatuPatha
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TingantaEngineTest {
    // These paradigms specify the traditional retained-cluster branch.
    private val retainedClusters = DerivationConfig(optionalRulePolicy = OptionalRulePolicy.CUSTOM,
        optionalRuleSelector = { it !in setOf("8.4.64", "8.4.65") })
    @Test
    fun `kru imperative derives kuru without renderer substitution`() {
        checkRendererImperative("कृ", DhatuGana.TANADI, "कुरु")
    }

    @Test
    fun `grah imperative derives grhana without renderer substitution`() {
        checkRendererImperative("ग्रह्", DhatuGana.KRYADI, "गृहाण")
    }

    private fun checkRendererImperative(root: String, gana: DhatuGana, surface: String) {
            val result = TingantaEngine().derive(TingantaDerivationRequest(
                dhatu = root, gana = gana, vacana = Vacana.EKAVACANA,
                purusha = Purusha.MADHYAMA, lakara = Lakara.LOT,
                pada = PadaType.PARASMAIPADA,
            ))
            assertEquals(surface, result.final.surface, root)
            val required = when (root) {
                "कृ" -> setOf("3.4.87", "7.3.84", "6.4.110", "6.4.106")
                "ग्रह्" -> setOf("6.1.16", "6.1.108", "3.1.83", "6.4.105", "8.4.2")
                else -> emptySet()
            }
            assertTrue(result.applications.map { it.sutra }.containsAll(required),
                "$root requires $required; applied ${result.applications.map { it.sutra }}")
            result.final.requireCompleteItProcessing()
    }
    @Test
    fun `stha causative augment composes with present person and number endings`() {
        val engine = TingantaEngine()
        val expected = listOf(
            Triple(Purusha.PRATHAMA, Vacana.EKAVACANA, "स्थापयति"),
            Triple(Purusha.PRATHAMA, Vacana.DVIVACANA, "स्थापयतः"),
            Triple(Purusha.PRATHAMA, Vacana.BAHUVACANA, "स्थापयन्ति"),
            Triple(Purusha.MADHYAMA, Vacana.EKAVACANA, "स्थापयसि"),
            Triple(Purusha.UTTAMA, Vacana.EKAVACANA, "स्थापयामि"),
        )
        for ((person, number, surface) in expected) {
            val result = engine.derive(TingantaDerivationRequest(
                dhatu = "स्था", gana = DhatuGana.BHVADI,
                vacana = number, purusha = person, lakara = Lakara.LAT,
                pada = PadaType.PARASMAIPADA, sanadiPratyayas = listOf("णिच्"),
            ))
            assertEquals(surface, result.final.surface)
            assertEquals(1, result.applications.count { it.sutra == "7.3.36" })
            result.final.requireCompleteItProcessing()
        }
        val ordinary = engine.derive(TingantaDerivationRequest(
            dhatu = "स्था", gana = DhatuGana.BHVADI,
            lakara = Lakara.LAT, pada = PadaType.PARASMAIPADA,
        ))
        assertEquals("तिष्ठति", ordinary.final.surface)
        assertTrue(ordinary.applications.any { it.sutra == "7.3.78" })
        assertFalse(ordinary.applications.any { it.sutra == "7.3.36" })
    }
    @Test
    fun `stha causative imperative derives sthapaya through nic`() {
        val result = TingantaEngine().derive(TingantaDerivationRequest(
            dhatu = "स्था", gana = DhatuGana.BHVADI,
            vacana = Vacana.EKAVACANA, purusha = Purusha.MADHYAMA,
            lakara = Lakara.LOT, pada = PadaType.PARASMAIPADA,
            sanadiPratyayas = listOf("णिच्"),
        ))
        assertEquals("स्थापय", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "3.1.26" })
        val introduction = result.applications.first { it.sutra == "7.3.36" }
        val augment = introduction.after.terms.first { it.createdBySutra == "7.3.36" }
        assertEquals(ItProcessingPhase.RAW_UPADESHA, augment.itProcessingPhase)
        assertEquals(TermKind.AGAMA, augment.kind)
        assertTrue(result.applications.any { it.sutra == "1.1.46" })
        result.final.requireCompleteItProcessing()
    }

    @Test
    fun `tudadi kship imperative derives from root and ting ending`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest(
                dhatu = "क्षिप्",
                gana = DhatuGana.TUDADI,
                vacana = Vacana.EKAVACANA,
                purusha = Purusha.MADHYAMA,
                lakara = Lakara.LOT,
                pada = PadaType.PARASMAIPADA,
            ),
        )
        assertEquals("क्षिप", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "3.4.78" })
        result.final.requireCompleteItProcessing()
    }

    @Test
    fun `explicit gana distinguishes homonymous kship derivations`() {
        val request = TingantaDerivationRequest(
            dhatu = "क्षिप्", purusha = Purusha.MADHYAMA, lakara = Lakara.LOT,
            pada = PadaType.PARASMAIPADA, gana = DhatuGana.DIVADI,
        )
        assertEquals("क्षिप्य", TingantaEngine().derive(request).final.surface)
        assertEquals("क्षिप", TingantaEngine().derive(request.copy(gana = DhatuGana.TUDADI)).final.surface)
        assertFailsWith<IllegalArgumentException> {
            TingantaEngine().derive(request.copy(gana = DhatuGana.TANADI))
        }
    }

    @Test
    fun `dha madhyama singular imperative derives dhehi`() {
        val result = TingantaEngine().derive(TingantaDerivationRequest(dhatu = "डुधाञ्", vacana = Vacana.EKAVACANA,
            purusha = Purusha.MADHYAMA, lakara = Lakara.LOT, pada = PadaType.PARASMAIPADA))
        assertEquals("धेहि", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "6.4.119" })
    }

    @Test
    fun `da madhyama singular imperative derives dehi`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest(
                dhatu = "डुदाञ्",
                vacana = Vacana.EKAVACANA,
                purusha = Purusha.MADHYAMA,
                lakara = Lakara.LOT,
                pada = PadaType.PARASMAIPADA,
            ),
        )

        assertEquals("देहि", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "6.4.119" })
    }

    @Test
    fun `tinganta request records nic intent without synthesizing its surface`() {
        val request = TingantaDerivationRequest(
            dhatu = "युज्",
            vacana = Vacana.EKAVACANA,
            purusha = Purusha.MADHYAMA,
            lakara = Lakara.LOT,
            pada = PadaType.PARASMAIPADA,
            sanadiPratyayas = listOf("णिच्"),
        )
        val dhatu = DhatuPatha.all.first { it.upadesha == "युजिँर्" }
        val state = request.initialState(dhatu)

        assertEquals(listOf("युज्"), state.terms.map { it.surface })
        assertEquals(setOf("णिच्"), state.context.requestedSanadi)
    }

    @Test
    fun `attached nic forms a causative imperative instead of the mula dhatu vikaranam`() {
        mapOf("युज्" to "योजय", "गण" to "गणय", "मुद्र्" to "मुद्रय").forEach { (dhatu, expected) ->
            val result = TingantaEngine().derive(
                TingantaDerivationRequest(
                    dhatu = dhatu,
                    vacana = Vacana.EKAVACANA,
                    purusha = Purusha.MADHYAMA,
                    lakara = Lakara.LOT,
                    pada = PadaType.PARASMAIPADA,
                    sanadiPratyayas = listOf("णिच्"),
                ),
            )

            assertEquals(expected, result.final.surface, "$dhatu: ${result.applications.joinToString { it.sutra }}")
            val introduction = result.applications.first { it.sutra == "3.1.26" }
            assertEquals(ItProcessingPhase.RAW_UPADESHA, introduction.after.terms.first { it.upadesha == "णिच्" }.itProcessingPhase)
            assertTrue(result.applications.map { it.sutra }.containsAll(setOf("1.3.7", "1.3.3", "1.3.9")), dhatu)
            result.final.requireCompleteItProcessing()
            assertTrue(result.applications.any { it.sutra == "3.1.68" }, dhatu)
            if (dhatu == "युज्") assertTrue(result.applications.none { it.sutra == "3.1.78" })
            if (dhatu == "मुद्र्") assertTrue(result.applications.none { it.sutra == "7.3.86" })
        }
    }

    @Test
    fun `requested san and yang enter as raw upadeshas`() {
        listOf(
            Triple("सन्", "3.1.7", "बुभूषति"),
            Triple("यङ्", "3.1.22", "बोभूयते"),
        ).forEach { (sanadi, introducingSutra, expected) ->
            val result = TingantaEngine().derive(
                TingantaDerivationRequest(
                    dhatu = "भू",
                    lakara = Lakara.LAT,
                    pada = if (sanadi == "यङ्") PadaType.ATMANEPADA else PadaType.PARASMAIPADA,
                    sanadiPratyayas = listOf(sanadi),
                ),
            )

            assertEquals(expected, result.final.surface, result.applications.joinToString { it.sutra })
            val introduction = result.applications.first { it.sutra == introducingSutra }
            assertEquals(ItProcessingPhase.RAW_UPADESHA, introduction.after.terms.first { it.upadesha == sanadi }.itProcessingPhase)
            assertTrue(result.applications.any { it.sutra == "1.3.3" }, sanadi)
            assertTrue(result.applications.any { it.sutra == "1.3.9" }, sanadi)
            assertTrue(result.applications.any { it.sutra == "3.1.32" }, sanadi)
            assertTrue(result.applications.any { it.sutra == "6.1.9" }, sanadi)
            result.final.requireCompleteItProcessing()
        }
    }

    @Test
    fun `present forms follow each gana and its stem rules`() {
        val engine = TingantaEngine()
        val parasmai = PadaType.PARASMAIPADA
        val atmane = PadaType.ATMANEPADA
        data class Form(val root: String, val gana: DhatuGana, val pada: PadaType, val expected: String)
        listOf(
            Form("भू", DhatuGana.BHVADI, parasmai, "भवति"), Form("गम्", DhatuGana.BHVADI, parasmai, "गच्छति"),
            Form("क्रम्", DhatuGana.BHVADI, parasmai, "क्रामति"), Form("ष्ठिव्", DhatuGana.BHVADI, parasmai, "ष्ठीवति"),
            Form("पा", DhatuGana.BHVADI, parasmai, "पिबति"), Form("घ्रा", DhatuGana.BHVADI, parasmai, "जिघ्रति"),
            Form("ध्मा", DhatuGana.BHVADI, parasmai, "धमति"), Form("स्था", DhatuGana.BHVADI, parasmai, "तिष्ठति"),
            Form("म्ना", DhatuGana.BHVADI, parasmai, "मनति"), Form("दृश्", DhatuGana.BHVADI, parasmai, "पश्यति"),
            Form("यम्", DhatuGana.BHVADI, parasmai, "यच्छति"), Form("सद्", DhatuGana.BHVADI, parasmai, "सीदति"),
            Form("लभ्", DhatuGana.BHVADI, atmane, "लभते"),
            Form("अद्", DhatuGana.ADADI, parasmai, "अत्ति"), Form("हन्", DhatuGana.ADADI, parasmai, "हन्ति"),
            Form("ब्रू", DhatuGana.ADADI, parasmai, "ब्रवीति"), Form("शी", DhatuGana.ADADI, atmane, "शेते"),
            Form("विद्", DhatuGana.ADADI, parasmai, "वेत्ति"), Form("दुह्", DhatuGana.ADADI, parasmai, "दोग्धि"),
            Form("हु", DhatuGana.JUHOTYADI, parasmai, "जुहोति"), Form("दा", DhatuGana.JUHOTYADI, parasmai, "ददाति"),
            Form("धा", DhatuGana.JUHOTYADI, parasmai, "दधाति"), Form("भी", DhatuGana.JUHOTYADI, parasmai, "बिभेति"),
            Form("दिव्", DhatuGana.DIVADI, parasmai, "दीव्यति"), Form("जन्", DhatuGana.DIVADI, atmane, "जायते"),
            Form("क्लम्", DhatuGana.DIVADI, parasmai, "क्लाम्यति"), Form("शम्", DhatuGana.DIVADI, parasmai, "शाम्यति"),
            Form("भ्रम्", DhatuGana.DIVADI, parasmai, "भ्राम्यति"), Form("मद्", DhatuGana.DIVADI, parasmai, "माद्यति"),
            Form("सु", DhatuGana.SVADI, parasmai, "सुनोति"), Form("शक्", DhatuGana.SVADI, parasmai, "शक्नोति"),
            Form("मुच्", DhatuGana.TUDADI, parasmai, "मुञ्चति"), Form("लुप्", DhatuGana.TUDADI, parasmai, "लुम्पति"),
            Form("सिच्", DhatuGana.TUDADI, parasmai, "सिञ्चति"), Form("कृत्", DhatuGana.TUDADI, parasmai, "कृन्तति"),
            Form("इष्", DhatuGana.TUDADI, parasmai, "इच्छति"), Form("प्रच्छ्", DhatuGana.TUDADI, parasmai, "पृच्छति"),
            Form("रुध्", DhatuGana.RUDHADI, parasmai, "रुणद्धि"), Form("युज्", DhatuGana.RUDHADI, parasmai, "युनक्ति"),
            Form("भिद्", DhatuGana.RUDHADI, parasmai, "भिनत्ति"),
            Form("तन्", DhatuGana.TANADI, parasmai, "तनोति"), Form("कृ", DhatuGana.TANADI, parasmai, "करोति"),
            Form("क्री", DhatuGana.KRYADI, parasmai, "क्रीणाति"), Form("ग्रह्", DhatuGana.KRYADI, parasmai, "गृह्णाति"),
            Form("ज्ञा", DhatuGana.KRYADI, parasmai, "जानाति"), Form("बन्ध्", DhatuGana.KRYADI, parasmai, "बध्नाति"),
        ).forEach { form ->
            assertEquals(form.expected, engine.derive(TingantaDerivationRequest(dhatu = form.root,
                vacana = Vacana.EKAVACANA, purusha = Purusha.PRATHAMA, lakara = Lakara.LAT,
                pada = form.pada, gana = form.gana)).final.surface, form.root)
        }
    }

    @Test
    fun `causatives are available for every root rather than a declared list`() {
        val engine = TingantaEngine()

        listOf("युज्", "गण", "मुद्र्").forEach {
            assertTrue(engine.supportsSanadi(it, listOf("णिच्"), PadaType.PARASMAIPADA), it)
        }
        assertTrue(engine.supportsSanadi("हु", listOf("णिच्"), PadaType.PARASMAIPADA))
        assertTrue(engine.supportsSanadi("मूल्", listOf("णिच्"), PadaType.PARASMAIPADA))
        assertTrue(engine.supportsSanadi("भू", listOf("सन्"), PadaType.PARASMAIPADA))
        assertTrue(engine.supportsSanadi("पच्", listOf("सन्"), PadaType.PARASMAIPADA))
        assertTrue(engine.supportsSanadi("जि", listOf("सन्"), PadaType.PARASMAIPADA))
        assertTrue(engine.supportsSanadi("भू", listOf("यङ्"), PadaType.ATMANEPADA))
    }

    @Test
    fun `ji desiderative lengthens its anga before san`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest("जि", lakara = Lakara.LAT, sanadiPratyayas = listOf("सन्")),
        )

        assertEquals("जिगीषति", result.final.surface, result.applications.joinToString { it.sutra })
        assertTrue(result.applications.any { it.sutra == "6.4.16" })
        assertTrue(result.applications.any { it.sutra == "7.3.57" })
        assertTrue(result.applications.any { it.sutra == "8.3.59" })
        result.final.requireCompleteItProcessing()
    }

    @Test
    fun `sanadi affixes complete their lifecycle across supported present paradigms`() {
        listOf(
            Triple("भू", "सन्", PadaType.PARASMAIPADA),
            Triple("भू", "यङ्", PadaType.ATMANEPADA),
            Triple("भू", "णिच्", PadaType.PARASMAIPADA),
            Triple("कृ", "णिच्", PadaType.PARASMAIPADA),
            Triple("पच्", "णिच्", PadaType.PARASMAIPADA),
        ).forEach { (dhatu, sanadi, pada) ->
            TingAffix.entries.filter { it.pada == pada }.forEach { affix ->
                val request = TingantaDerivationRequest(
                        dhatu = dhatu,
                        vacana = affix.vacana,
                        purusha = affix.purusha,
                        lakara = Lakara.LAT,
                        pada = pada,
                        sanadiPratyayas = listOf(sanadi),
                    )
                val result = if (sanadi == "णिच्") TingantaEngine().deriveExplicitSanadi(request) else TingantaEngine().derive(request)
                assertTrue(result.applications.any { it.sutra == "3.1.32" }, "$sanadi $affix")
                result.final.requireCompleteItProcessing()
            }
        }
    }

    @Test
    fun `Kryadi imperative uses shna without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("डुक्रीञ्", pada = PadaType.PARASMAIPADA, lakara = Lakara.LOT)
        val atmanepada = engine.deriveSupportedParadigm("डुक्रीञ्", pada = PadaType.ATMANEPADA, lakara = Lakara.LOT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any { it.upadesha == "श्ना" })
        }
    }

    @Test
    fun `Kryadi present uses shna without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("डुक्रीञ्", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        val atmanepada = engine.deriveSupportedParadigm("डुक्रीञ्", pada = PadaType.ATMANEPADA, lakara = Lakara.LAT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any { it.upadesha == "श्ना" })
        }
    }

    @Test
    fun `Rudhadi present uses shnam without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("रुधिँर्", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        val atmanepada = engine.deriveSupportedParadigm("रुधिँर्", pada = PadaType.ATMANEPADA, lakara = Lakara.LAT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.droppedTerms.any { it.upadesha == "श्नम्" })
        }
    }

    @Test
    fun `Juhotyadi present uses shap shlu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("हु", lakara = Lakara.LAT)

        paradigm.forms.values.forEach { result ->
            assertTrue(result.final.droppedTerms.any { it.upadesha == "शप्" && it.deletionType == LopaType.SHLU })
        }
    }

    @Test
    fun `Curadi present uses nic and shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("चुरँ", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        val atmanepada = engine.deriveSupportedParadigm("चुरँ", pada = PadaType.ATMANEPADA, lakara = Lakara.LAT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.any { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any { it.upadesha == "णिच्" })
        }
    }

    @Test
    fun `Curadi non-light-ik roots derive successfully`() {
        val engine = TingantaEngine()
        val paradigmMudr = engine.deriveSupportedParadigm("मुद्रँ", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        assertEquals(9, paradigmMudr.forms.size)

        val paradigmPresh = engine.deriveSupportedParadigm("प्रेषँ", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        assertEquals(9, paradigmPresh.forms.size)

        val paradigmGan = engine.deriveSupportedParadigm("गण", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        assertEquals(9, paradigmGan.forms.size)
    }

    @Test
    fun `Tanadi present uses u without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("तनुँ", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        val atmanepada = engine.deriveSupportedParadigm("तनुँ", pada = PadaType.ATMANEPADA, lakara = Lakara.LAT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any { it.id == "tanadi-u" && it.upadesha == "उ" })
        }
    }

    @Test
    fun `Svadi present uses shnu without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("षुञ्", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        val atmanepada = engine.deriveSupportedParadigm("षुञ्", pada = PadaType.ATMANEPADA, lakara = Lakara.LAT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any {
                it.upadesha == "श्नु" && it.createdBySutra == "3.1.73"
            })
            assertTrue(result.applications.any { it.sutra == "1.3.8" })
            assertTrue(result.applications.any { it.sutra == "1.3.9" })
        }
    }

    @Test
    fun `Tudadi present uses sha without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("तुद्", pada = PadaType.PARASMAIPADA, lakara = Lakara.LAT)
        val atmanepada = engine.deriveSupportedParadigm("तुद्", pada = PadaType.ATMANEPADA, lakara = Lakara.LAT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any {
                it.upadesha == "श" && it.createdBySutra == "3.1.77"
            })
            assertTrue(result.applications.any { it.sutra == "1.3.8" })
            assertTrue(result.applications.any { it.sutra == "1.3.9" })
        }
    }

    @Test
    fun `Tudadi imperative uses sha without shap`() {
        val engine = TingantaEngine()
        val parasmaipada = engine.deriveSupportedParadigm("तुद्", PadaType.PARASMAIPADA, Lakara.LOT)
        val atmanepada = engine.deriveSupportedParadigm("तुद्", PadaType.ATMANEPADA, Lakara.LOT)

        (parasmaipada.forms.values + atmanepada.forms.values).forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any { it.upadesha == "श" })
        }
    }

    @Test
    fun `all ganas derive every LOT LANG and LING slot`() {
        val roots = mapOf(
            DhatuGana.BHVADI to "भू",
            DhatuGana.ADADI to "अद्",
            DhatuGana.JUHOTYADI to "हु",
            DhatuGana.DIVADI to "दिव्",
            DhatuGana.SVADI to "षुञ्",
            DhatuGana.TUDADI to "नुद्",
            DhatuGana.RUDHADI to "रुधिँर्",
            DhatuGana.TANADI to "तनुँ",
            DhatuGana.KRYADI to "डुक्रीञ्",
            DhatuGana.CURADI to "चुरँ",
        )

        roots.forEach { (gana, root) ->
            val dhatu = DhatuPatha.all.first { it.gana == gana && (it.upadesha == root || it.derivationalSurface == root) }
            val padas = when (dhatu.pada) {
                PadaType.UBHAYAPADA -> listOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA)
                else -> listOf(requireNotNull(dhatu.pada))
            }
            padas.forEach { pada ->
                listOf(Lakara.LOT, Lakara.LANG, Lakara.LING).forEach { lakara ->
                    val paradigm = try {
                        TingantaEngine().deriveSupportedParadigm(root, pada, lakara)
                    } catch (error: IllegalArgumentException) {
                        throw AssertionError("$gana $lakara $pada: ${error.message}", error)
                    }
                    assertEquals(9, paradigm.forms.size, "$gana $lakara $pada")
                }
            }
        }
    }

    @Test
    fun `all ganas derive complete representative parasmaipada presents`() {
        val expected = mapOf(
            "भू" to "भवति भवतः भवन्ति भवसि भवथः भवथ भवामि भवावः भवामः",
            "द्विषँ" to "द्वेष्टि द्विष्टः द्विषन्ति द्वेक्षि द्विष्ठः द्विष्ठ द्वेष्मि द्विष्वः द्विष्मः",
            "हु" to "जुहोति जुहुतः जुह्वति जुहोषि जुहुथः जुहुथ जुहोमि जुहुवः जुहुमः",
            "दिव्" to "दीव्यति दीव्यतः दीव्यन्ति दीव्यसि दीव्यथः दीव्यथ दीव्यामि दीव्यावः दीव्यामः",
            "षुञ्" to "सुनोति सुनुतः सुन्वन्ति सुनोषि सुनुथः सुनुथ सुनोमि सुनुवः सुनुमः",
            "नुद्" to "नुदति नुदतः नुदन्ति नुदसि नुदथः नुदथ नुदामि नुदावः नुदामः",
            "रुधिँर्" to "रुणद्धि रुन्द्धः रुन्धन्ति रुणत्सि रुन्द्धः रुन्द्ध रुणध्मि रुन्ध्वः रुन्ध्मः",
            "तनुँ" to "तनोति तनुतः तन्वन्ति तनोषि तनुथः तनुथ तनोमि तनुवः तनुमः",
            "डुक्रीञ्" to "क्रीणाति क्रीणीतः क्रीणन्ति क्रीणासि क्रीणीथः क्रीणीथ क्रीणामि क्रीणीवः क्रीणीमः",
            "चुरँ" to "चोरयति चोरयतः चोरयन्ति चोरयसि चोरयथः चोरयथ चोरयामि चोरयावः चोरयामः",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine(config = retainedClusters)
                .deriveSupportedParadigm(root, PadaType.PARASMAIPADA, Lakara.LAT)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `all ganas derive complete representative atmanepada presents`() {
        val expected = mapOf(
            "एधँ" to "एधते एधेते एधन्ते एधसे एधेथे एधध्वे एधे एधावहे एधामहे",
            "द्विषँ" to "द्विष्टे द्विषाते द्विषते द्विक्षे द्विषाथे द्विड्ढ्वे द्विषे द्विष्वहे द्विष्महे",
            "डुभृञ्" to "बिभृते बिभ्राते बिभ्रते बिभृषे बिभ्राथे बिभृध्वे बिभ्रे बिभृवहे बिभृमहे",
            "दूङ्" to "दूयते दूयेते दूयन्ते दूयसे दूयेथे दूयध्वे दूये दूयावहे दूयामहे",
            "षुञ्" to "सुनुते सुन्वाते सुन्वते सुनुषे सुन्वाथे सुनुध्वे सुन्वे सुनुवहे सुनुमहे",
            "तुदँ" to "तुदते तुदेते तुदन्ते तुदसे तुदेथे तुदध्वे तुदे तुदावहे तुदामहे",
            "रुधिँर्" to "रुन्द्धे रुन्धाते रुन्धते रुन्त्से रुन्धाथे रुन्द्ध्वे रुन्धे रुन्ध्वहे रुन्ध्महे",
            "तनुँ" to "तनुते तन्वाते तन्वते तनुषे तन्वाथे तनुध्वे तन्वे तनुवहे तनुमहे",
            "डुक्रीञ्" to "क्रीणीते क्रीणाते क्रीणते क्रीणीषे क्रीणाथे क्रीणीध्वे क्रीणे क्रीणीवहे क्रीणीमहे",
            "चुरँ" to "चोरयते चोरयेते चोरयन्ते चोरयसे चोरयेथे चोरयध्वे चोरये चोरयावहे चोरयामहे",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine(config = retainedClusters)
                .deriveSupportedParadigm(root, PadaType.ATMANEPADA, Lakara.LAT)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `LAT handles vowel consonant irregular and ubhayapada roots`() {
        val expected = listOf(
            Triple("णीञ्", PadaType.PARASMAIPADA, "नयति नयतः नयन्ति नयसि नयथः नयथ नयामि नयावः नयामः"),
            Triple("णीञ्", PadaType.ATMANEPADA, "नयते नयेते नयन्ते नयसे नयेथे नयध्वे नये नयावहे नयामहे"),
            Triple("डुपचँष्", PadaType.PARASMAIPADA, "पचति पचतः पचन्ति पचसि पचथः पचथ पचामि पचावः पचामः"),
            Triple("डुपचँष्", PadaType.ATMANEPADA, "पचते पचेते पचन्ते पचसे पचेथे पचध्वे पचे पचावहे पचामहे"),
            Triple("गमॢँ", PadaType.PARASMAIPADA, "गच्छति गच्छतः गच्छन्ति गच्छसि गच्छथः गच्छथ गच्छामि गच्छावः गच्छामः"),
            Triple("स्रन्भुँ", PadaType.PARASMAIPADA, "स्रम्भति स्रम्भतः स्रम्भन्ति स्रम्भसि स्रम्भथः स्रम्भथ स्रम्भामि स्रम्भावः स्रम्भामः"),
            Triple("स्रन्भुँ", PadaType.ATMANEPADA, "स्रम्भते स्रम्भेते स्रम्भन्ते स्रम्भसे स्रम्भेथे स्रम्भध्वे स्रम्भे स्रम्भावहे स्रम्भामहे"),
        )

        expected.forEach { (root, pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm(root, pada, Lakara.LAT).assertSurfaces(surfaces)
        }

        TingantaEngine().deriveSupportedParadigm("गमॢँ", lakara = Lakara.LAT).forms.values.forEach { result ->
            assertTrue(result.applications.map { it.sutra }.containsAll(setOf("7.3.77", "6.1.73", "8.4.40")))
        }
    }

    @Test
    fun `LOT handles vowel consonant irregular and ubhayapada roots`() {
        val expected = listOf(
            Triple("णीञ्", PadaType.PARASMAIPADA, "नयतु नयताम् नयन्तु नय नयतम् नयत नयानि नयाव नयाम"),
            Triple("णीञ्", PadaType.ATMANEPADA, "नयताम् नयेताम् नयन्ताम् नयस्व नयेथाम् नयध्वम् नयै नयावहै नयामहै"),
            Triple("डुपचँष्", PadaType.PARASMAIPADA, "पचतु पचताम् पचन्तु पच पचतम् पचत पचानि पचाव पचाम"),
            Triple("डुपचँष्", PadaType.ATMANEPADA, "पचताम् पचेताम् पचन्ताम् पचस्व पचेथाम् पचध्वम् पचै पचावहै पचामहै"),
            Triple("गमॢँ", PadaType.PARASMAIPADA, "गच्छतु गच्छताम् गच्छन्तु गच्छ गच्छतम् गच्छत गच्छानि गच्छाव गच्छाम"),
            Triple("स्रन्भुँ", PadaType.PARASMAIPADA, "स्रम्भतु स्रम्भताम् स्रम्भन्तु स्रम्भ स्रम्भतम् स्रम्भत स्रम्भाणि स्रम्भाव स्रम्भाम"),
            Triple("स्रन्भुँ", PadaType.ATMANEPADA, "स्रम्भताम् स्रम्भेताम् स्रम्भन्ताम् स्रम्भस्व स्रम्भेथाम् स्रम्भध्वम् स्रम्भै स्रम्भावहै स्रम्भामहै"),
        )

        expected.forEach { (root, pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm(root, pada, Lakara.LOT).assertSurfaces(surfaces)
        }

        TingantaEngine().deriveSupportedParadigm("गमॢँ", lakara = Lakara.LOT).forms.values.forEach { result ->
            assertTrue(result.applications.map { it.sutra }.containsAll(setOf("7.3.77", "6.1.73", "8.4.40")))
        }
    }

    @Test
    fun `LANG handles vowel consonant irregular and ubhayapada roots`() {
        val expected = listOf(
            Triple("णीञ्", PadaType.PARASMAIPADA, "अनयत् अनयताम् अनयन् अनयः अनयतम् अनयत अनयम् अनयाव अनयाम"),
            Triple("णीञ्", PadaType.ATMANEPADA, "अनयत अनयेताम् अनयन्त अनयथाः अनयेथाम् अनयध्वम् अनये अनयावहि अनयामहि"),
            Triple("डुपचँष्", PadaType.PARASMAIPADA, "अपचत् अपचताम् अपचन् अपचः अपचतम् अपचत अपचम् अपचाव अपचाम"),
            Triple("डुपचँष्", PadaType.ATMANEPADA, "अपचत अपचेताम् अपचन्त अपचथाः अपचेथाम् अपचध्वम् अपचे अपचावहि अपचामहि"),
            Triple("गमॢँ", PadaType.PARASMAIPADA, "अगच्छत् अगच्छताम् अगच्छन् अगच्छः अगच्छतम् अगच्छत अगच्छम् अगच्छाव अगच्छाम"),
            Triple("स्रन्भुँ", PadaType.PARASMAIPADA, "अस्रम्भत् अस्रम्भताम् अस्रम्भन् अस्रम्भः अस्रम्भतम् अस्रम्भत अस्रम्भम् अस्रम्भाव अस्रम्भाम"),
            Triple("स्रन्भुँ", PadaType.ATMANEPADA, "अस्रम्भत अस्रम्भेताम् अस्रम्भन्त अस्रम्भथाः अस्रम्भेथाम् अस्रम्भध्वम् अस्रम्भे अस्रम्भावहि अस्रम्भामहि"),
        )

        expected.forEach { (root, pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm(root, pada, Lakara.LANG).assertSurfaces(surfaces)
        }

        TingantaEngine().deriveSupportedParadigm("गमॢँ", lakara = Lakara.LANG).forms.values.forEach { result ->
            assertTrue(result.applications.map { it.sutra }.containsAll(setOf("7.3.77", "6.1.73", "8.4.40")))
        }
    }

    @Test
    fun `LING handles vowel consonant irregular and ubhayapada roots`() {
        val expected = listOf(
            Triple("णीञ्", PadaType.PARASMAIPADA, "नयेत् नयेताम् नयेयुः नयेः नयेतम् नयेत नयेयम् नयेव नयेम"),
            Triple("णीञ्", PadaType.ATMANEPADA, "नयेत नयेयाताम् नयेरन् नयेथाः नयेयाथाम् नयेध्वम् नयेय नयेवहि नयेमहि"),
            Triple("डुपचँष्", PadaType.PARASMAIPADA, "पचेत् पचेताम् पचेयुः पचेः पचेतम् पचेत पचेयम् पचेव पचेम"),
            Triple("डुपचँष्", PadaType.ATMANEPADA, "पचेत पचेयाताम् पचेरन् पचेथाः पचेयाथाम् पचेध्वम् पचेय पचेवहि पचेमहि"),
            Triple("गमॢँ", PadaType.PARASMAIPADA, "गच्छेत् गच्छेताम् गच्छेयुः गच्छेः गच्छेतम् गच्छेत गच्छेयम् गच्छेव गच्छेम"),
            Triple("स्रन्भुँ", PadaType.PARASMAIPADA, "स्रम्भेत् स्रम्भेताम् स्रम्भेयुः स्रम्भेः स्रम्भेतम् स्रम्भेत स्रम्भेयम् स्रम्भेव स्रम्भेम"),
            Triple("स्रन्भुँ", PadaType.ATMANEPADA, "स्रम्भेत स्रम्भेयाताम् स्रम्भेरन् स्रम्भेथाः स्रम्भेयाथाम् स्रम्भेध्वम् स्रम्भेय स्रम्भेवहि स्रम्भेमहि"),
        )

        expected.forEach { (root, pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm(root, pada, Lakara.LING).assertSurfaces(surfaces)
        }

        TingantaEngine().deriveSupportedParadigm("गमॢँ", lakara = Lakara.LING).forms.values.forEach { result ->
            assertTrue(result.applications.map { it.sutra }.containsAll(setOf("7.3.77", "6.1.73", "8.4.40")))
        }
    }

    @Test
    fun `LRT handles vowel consonant irregular and ubhayapada roots`() {
        val expected = listOf(
            Triple("णीञ्", PadaType.PARASMAIPADA, "नेष्यति नेष्यतः नेष्यन्ति नेष्यसि नेष्यथः नेष्यथ नेष्यामि नेष्यावः नेष्यामः"),
            Triple("णीञ्", PadaType.ATMANEPADA, "नेष्यते नेष्येते नेष्यन्ते नेष्यसे नेष्येथे नेष्यध्वे नेष्ये नेष्यावहे नेष्यामहे"),
            Triple("डुपचँष्", PadaType.PARASMAIPADA, "पक्ष्यति पक्ष्यतः पक्ष्यन्ति पक्ष्यसि पक्ष्यथः पक्ष्यथ पक्ष्यामि पक्ष्यावः पक्ष्यामः"),
            Triple("डुपचँष्", PadaType.ATMANEPADA, "पक्ष्यते पक्ष्येते पक्ष्यन्ते पक्ष्यसे पक्ष्येथे पक्ष्यध्वे पक्ष्ये पक्ष्यावहे पक्ष्यामहे"),
            Triple("गमॢँ", PadaType.PARASMAIPADA, "गमिष्यति गमिष्यतः गमिष्यन्ति गमिष्यसि गमिष्यथः गमिष्यथ गमिष्यामि गमिष्यावः गमिष्यामः"),
            Triple("स्रन्भुँ", PadaType.PARASMAIPADA, "स्रम्भिष्यति स्रम्भिष्यतः स्रम्भिष्यन्ति स्रम्भिष्यसि स्रम्भिष्यथः स्रम्भिष्यथ स्रम्भिष्यामि स्रम्भिष्यावः स्रम्भिष्यामः"),
            Triple("स्रन्भुँ", PadaType.ATMANEPADA, "स्रम्भिष्यते स्रम्भिष्येते स्रम्भिष्यन्ते स्रम्भिष्यसे स्रम्भिष्येथे स्रम्भिष्यध्वे स्रम्भिष्ये स्रम्भिष्यावहे स्रम्भिष्यामहे"),
        )

        expected.forEach { (root, pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm(root, pada, Lakara.LRT).assertSurfaces(surfaces)
        }

        TingantaEngine().deriveSupportedParadigm("गमॢँ", lakara = Lakara.LRT).forms.values.forEach { result ->
            val sutras = result.applications.map { it.sutra }
            assertTrue("7.2.58" in sutras)
            assertTrue(sutras.none { it in setOf("7.3.77", "6.1.73", "8.4.40") })
        }
    }

    @Test
    fun `LRNG handles vowel consonant irregular and ubhayapada roots`() {
        val expected = listOf(
            Triple("णीञ्", PadaType.PARASMAIPADA, "अनेष्यत् अनेष्यताम् अनेष्यन् अनेष्यः अनेष्यतम् अनेष्यत अनेष्यम् अनेष्याव अनेष्याम"),
            Triple("णीञ्", PadaType.ATMANEPADA, "अनेष्यत अनेष्येताम् अनेष्यन्त अनेष्यथाः अनेष्येथाम् अनेष्यध्वम् अनेष्ये अनेष्यावहि अनेष्यामहि"),
            Triple("डुपचँष्", PadaType.PARASMAIPADA, "अपक्ष्यत् अपक्ष्यताम् अपक्ष्यन् अपक्ष्यः अपक्ष्यतम् अपक्ष्यत अपक्ष्यम् अपक्ष्याव अपक्ष्याम"),
            Triple("डुपचँष्", PadaType.ATMANEPADA, "अपक्ष्यत अपक्ष्येताम् अपक्ष्यन्त अपक्ष्यथाः अपक्ष्येथाम् अपक्ष्यध्वम् अपक्ष्ये अपक्ष्यावहि अपक्ष्यामहि"),
            Triple("गमॢँ", PadaType.PARASMAIPADA, "अगमिष्यत् अगमिष्यताम् अगमिष्यन् अगमिष्यः अगमिष्यतम् अगमिष्यत अगमिष्यम् अगमिष्याव अगमिष्याम"),
            Triple("स्रन्भुँ", PadaType.PARASMAIPADA, "अस्रम्भिष्यत् अस्रम्भिष्यताम् अस्रम्भिष्यन् अस्रम्भिष्यः अस्रम्भिष्यतम् अस्रम्भिष्यत अस्रम्भिष्यम् अस्रम्भिष्याव अस्रम्भिष्याम"),
            Triple("स्रन्भुँ", PadaType.ATMANEPADA, "अस्रम्भिष्यत अस्रम्भिष्येताम् अस्रम्भिष्यन्त अस्रम्भिष्यथाः अस्रम्भिष्येथाम् अस्रम्भिष्यध्वम् अस्रम्भिष्ये अस्रम्भिष्यावहि अस्रम्भिष्यामहि"),
        )

        expected.forEach { (root, pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm(root, pada, Lakara.LRNG).assertSurfaces(surfaces)
        }

        TingantaEngine().deriveSupportedParadigm("गमॢँ", lakara = Lakara.LRNG).forms.values.forEach { result ->
            val sutras = result.applications.map { it.sutra }
            assertTrue("7.2.58" in sutras)
            assertTrue(sutras.none { it in setOf("7.3.77", "6.1.73", "8.4.40") })
        }
    }

    @Test
    fun `all ganas derive complete representative parasmaipada imperfects`() {
        val expected = mapOf(
            "भू" to "अभवत् अभवताम् अभवन् अभवः अभवतम् अभवत अभवम् अभवाव अभवाम",
            "द्विषँ" to "अद्वेट् अद्विष्टाम् अद्विषन् अद्वेट् अद्विष्टम् अद्विष्ट अद्वेषम् अद्विष्व अद्विष्म",
            "हु" to "अजुहोत् अजुहुताम् अजुहवुः अजुहोः अजुहुतम् अजुहुत अजुहवम् अजुहुव अजुहुम",
            "नृतीँ" to "अनृत्यत् अनृत्यताम् अनृत्यन् अनृत्यः अनृत्यतम् अनृत्यत अनृत्यम् अनृत्याव अनृत्याम",
            "षुञ्" to "असुनोत् असुनुताम् असुन्वन् असुनोः असुनुतम् असुनुत असुनवम् असुनुव असुनुम",
            "नुद्" to "अनुदत् अनुदताम् अनुदन् अनुदः अनुदतम् अनुदत अनुदम् अनुदाव अनुदाम",
            "रुधिँर्" to "अरुणत् अरुन्द्धाम् अरुन्धन् अरुणत् अरुन्द्धम् अरुन्द्ध अरुणधम् अरुन्ध्व अरुन्ध्म",
            "तनुँ" to "अतनोत् अतनुताम् अतन्वन् अतनोः अतनुतम् अतनुत अतनवम् अतनुव अतनुम",
            "डुक्रीञ्" to "अक्रीणात् अक्रीणीताम् अक्रीणन् अक्रीणाः अक्रीणीतम् अक्रीणीत अक्रीणाम् अक्रीणीव अक्रीणीम",
            "चुरँ" to "अचोरयत् अचोरयताम् अचोरयन् अचोरयः अचोरयतम् अचोरयत अचोरयम् अचोरयाव अचोरयाम",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine(config = retainedClusters)
                .deriveSupportedParadigm(root, PadaType.PARASMAIPADA, Lakara.LANG)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `all ganas derive complete representative atmanepada imperfects`() {
        val expected = mapOf(
            "एधँ" to "ऐधत ऐधेताम् ऐधन्त ऐधथाः ऐधेथाम् ऐधध्वम् ऐधे ऐधावहि ऐधामहि",
            "द्विषँ" to "अद्विष्ट अद्विषाताम् अद्विषत अद्विष्ठाः अद्विषाथाम् अद्विड्ढ्वम् अद्विषि अद्विष्वहि अद्विष्महि",
            "डुभृञ्" to "अबिभृत अबिभ्राताम् अबिभ्रत अबिभृथाः अबिभ्राथाम् अबिभृध्वम् अबिभ्रि अबिभृवहि अबिभृमहि",
            "दूङ्" to "अदूयत अदूयेताम् अदूयन्त अदूयथाः अदूयेथाम् अदूयध्वम् अदूये अदूयावहि अदूयामहि",
            "षुञ्" to "असुनुत असुन्वाताम् असुन्वत असुनुथाः असुन्वाथाम् असुनुध्वम् असुन्वि असुनुवहि असुनुमहि",
            "तुदँ" to "अतुदत अतुदेताम् अतुदन्त अतुदथाः अतुदेथाम् अतुदध्वम् अतुदे अतुदावहि अतुदामहि",
            "रुधिँर्" to "अरुन्द्ध अरुन्धाताम् अरुन्धत अरुन्द्धाः अरुन्धाथाम् अरुन्द्ध्वम् अरुन्धि अरुन्ध्वहि अरुन्ध्महि",
            "तनुँ" to "अतनुत अतन्वाताम् अतन्वत अतनुथाः अतन्वाथाम् अतनुध्वम् अतन्वि अतनुवहि अतनुमहि",
            "डुक्रीञ्" to "अक्रीणीत अक्रीणाताम् अक्रीणत अक्रीणीथाः अक्रीणाथाम् अक्रीणीध्वम् अक्रीणि अक्रीणीवहि अक्रीणीमहि",
            "चुरँ" to "अचोरयत अचोरयेताम् अचोरयन्त अचोरयथाः अचोरयेथाम् अचोरयध्वम् अचोरये अचोरयावहि अचोरयामहि",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine(config = retainedClusters)
                .deriveSupportedParadigm(root, PadaType.ATMANEPADA, Lakara.LANG)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `all ganas derive complete representative parasmaipada imperatives`() {
        val expected = mapOf(
            "भू" to "भवतु भवताम् भवन्तु भव भवतम् भवत भवानि भवाव भवाम",
            "अद्" to "अत्तु अत्ताम् अदन्तु अद्धि अत्तम् अत्त अदानि अदाव अदाम",
            "हु" to "जुहोतु जुहुताम् जुह्वतु जुहुधि जुहुतम् जुहुत जुहवानि जुहवाव जुहवाम",
            "दिव्" to "दीव्यतु दीव्यताम् दीव्यन्तु दीव्य दीव्यतम् दीव्यत दीव्यानि दीव्याव दीव्याम",
            "षुञ्" to "सुनोतु सुनुताम् सुन्वन्तु सुनु सुनुतम् सुनुत सुनवानि सुनवाव सुनवाम",
            "नुद्" to "नुदतु नुदताम् नुदन्तु नुद नुदतम् नुदत नुदानि नुदाव नुदाम",
            "रुधिँर्" to "रुणद्धु रुन्द्धाम् रुन्धन्तु रुन्द्धि रुन्द्धम् रुन्द्ध रुणधानि रुणधाव रुणधाम",
            "तनुँ" to "तनोतु तनुताम् तन्वन्तु तनु तनुतम् तनुत तनवानि तनवाव तनवाम",
            "डुक्रीञ्" to "क्रीणातु क्रीणीताम् क्रीणन्तु क्रीणीहि क्रीणीतम् क्रीणीत क्रीणानि क्रीणाव क्रीणाम",
            "चुरँ" to "चोरयतु चोरयताम् चोरयन्तु चोरय चोरयतम् चोरयत चोरयाणि चोरयाव चोरयाम",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine(config = retainedClusters)
                .deriveSupportedParadigm(root, PadaType.PARASMAIPADA, Lakara.LOT)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `all ganas derive complete representative atmanepada imperatives`() {
        val expected = mapOf(
            "एधँ" to "एधताम् एधेताम् एधन्ताम् एधस्व एधेथाम् एधध्वम् एधै एधावहै एधामहै",
            "द्विषँ" to "द्विष्टाम् द्विषाताम् द्विषताम् द्विक्ष्व द्विषाथाम् द्विड्ढ्वम् द्वेषै द्वेषावहै द्वेषामहै",
            "डुभृञ्" to "बिभृताम् बिभ्राताम् बिभ्रताम् बिभृष्व बिभ्राथाम् बिभृध्वम् बिभरै बिभरावहै बिभरामहै",
            "दूङ्" to "दूयताम् दूयेताम् दूयन्ताम् दूयस्व दूयेथाम् दूयध्वम् दूयै दूयावहै दूयामहै",
            "षुञ्" to "सुनुताम् सुन्वाताम् सुन्वताम् सुनुष्व सुन्वाथाम् सुनुध्वम् सुनवै सुनवावहै सुनवामहै",
            "तुदँ" to "तुदताम् तुदेताम् तुदन्ताम् तुदस्व तुदेथाम् तुदध्वम् तुदै तुदावहै तुदामहै",
            "रुधिँर्" to "रुन्द्धाम् रुन्धाताम् रुन्धताम् रुन्त्स्व रुन्धाथाम् रुन्द्ध्वम् रुणधै रुणधावहै रुणधामहै",
            "तनुँ" to "तनुताम् तन्वाताम् तन्वताम् तनुष्व तन्वाथाम् तनुध्वम् तनवै तनवावहै तनवामहै",
            "डुक्रीञ्" to "क्रीणीताम् क्रीणाताम् क्रीणताम् क्रीणीष्व क्रीणाथाम् क्रीणीध्वम् क्रीणै क्रीणावहै क्रीणामहै",
            "चुरँ" to "चोरयताम् चोरयेताम् चोरयन्ताम् चोरयस्व चोरयेथाम् चोरयध्वम् चोरयै चोरयावहै चोरयामहै",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine(config = retainedClusters)
                .deriveSupportedParadigm(root, PadaType.ATMANEPADA, Lakara.LOT)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `all ganas derive complete representative parasmaipada optatives`() {
        val expected = mapOf(
            "भू" to "भवेत् भवेताम् भवेयुः भवेः भवेतम् भवेत भवेयम् भवेव भवेम",
            "अद्" to "अद्यात् अद्याताम् अद्युः अद्याः अद्यातम् अद्यात अद्याम् अद्याव अद्याम",
            "हु" to "जुहुयात् जुहुयाताम् जुहुयुः जुहुयाः जुहुयातम् जुहुयात जुहुयाम् जुहुयाव जुहुयाम",
            "दिव्" to "दीव्येत् दीव्येताम् दीव्येयुः दीव्येः दीव्येतम् दीव्येत दीव्येयम् दीव्येव दीव्येम",
            "षुञ्" to "सुनुयात् सुनुयाताम् सुनुयुः सुनुयाः सुनुयातम् सुनुयात सुनुयाम् सुनुयाव सुनुयाम",
            "नुद्" to "नुदेत् नुदेताम् नुदेयुः नुदेः नुदेतम् नुदेत नुदेयम् नुदेव नुदेम",
            "रुधिँर्" to "रुन्ध्यात् रुन्ध्याताम् रुन्ध्युः रुन्ध्याः रुन्ध्यातम् रुन्ध्यात रुन्ध्याम् रुन्ध्याव रुन्ध्याम",
            "तनुँ" to "तनुयात् तनुयाताम् तनुयुः तनुयाः तनुयातम् तनुयात तनुयाम् तनुयाव तनुयाम",
            "डुक्रीञ्" to "क्रीणीयात् क्रीणीयाताम् क्रीणीयुः क्रीणीयाः क्रीणीयातम् क्रीणीयात क्रीणीयाम् क्रीणीयाव क्रीणीयाम",
            "चुरँ" to "चोरयेत् चोरयेताम् चोरयेयुः चोरयेः चोरयेतम् चोरयेत चोरयेयम् चोरयेव चोरयेम",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine()
                .deriveSupportedParadigm(root, PadaType.PARASMAIPADA, Lakara.LING)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `all ganas derive complete representative atmanepada optatives`() {
        val expected = mapOf(
            "एधँ" to "एधेत एधेयाताम् एधेरन् एधेथाः एधेयाथाम् एधेध्वम् एधेय एधेवहि एधेमहि",
            "द्विषँ" to "द्विषीत द्विषीयाताम् द्विषीरन् द्विषीथाः द्विषीयाथाम् द्विषीध्वम् द्विषीय द्विषीवहि द्विषीमहि",
            "डुभृञ्" to "बिभ्रीत बिभ्रीयाताम् बिभ्रीरन् बिभ्रीथाः बिभ्रीयाथाम् बिभ्रीध्वम् बिभ्रीय बिभ्रीवहि बिभ्रीमहि",
            "दूङ्" to "दूयेत दूयेयाताम् दूयेरन् दूयेथाः दूयेयाथाम् दूयेध्वम् दूयेय दूयेवहि दूयेमहि",
            "षुञ्" to "सुन्वीत सुन्वीयाताम् सुन्वीरन् सुन्वीथाः सुन्वीयाथाम् सुन्वीध्वम् सुन्वीय सुन्वीवहि सुन्वीमहि",
            "तुदँ" to "तुदेत तुदेयाताम् तुदेरन् तुदेथाः तुदेयाथाम् तुदेध्वम् तुदेय तुदेवहि तुदेमहि",
            "रुधिँर्" to "रुन्धीत रुन्धीयाताम् रुन्धीरन् रुन्धीथाः रुन्धीयाथाम् रुन्धीध्वम् रुन्धीय रुन्धीवहि रुन्धीमहि",
            "तनुँ" to "तन्वीत तन्वीयाताम् तन्वीरन् तन्वीथाः तन्वीयाथाम् तन्वीध्वम् तन्वीय तन्वीवहि तन्वीमहि",
            "डुक्रीञ्" to "क्रीणीत क्रीणीयाताम् क्रीणीरन् क्रीणीथाः क्रीणीयाथाम् क्रीणीध्वम् क्रीणीय क्रीणीवहि क्रीणीमहि",
            "चुरँ" to "चोरयेत चोरयेयाताम् चोरयेरन् चोरयेथाः चोरयेयाथाम् चोरयेध्वम् चोरयेय चोरयेवहि चोरयेमहि",
        )

        expected.forEach { (root, surfaces) ->
            TingantaEngine()
                .deriveSupportedParadigm(root, PadaType.ATMANEPADA, Lakara.LING)
                .assertSurfaces(surfaces)
        }
    }

    @Test
    fun `Curadi atmanepada optative contracts late shap plus siyut`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest(
                "चुरँ", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LING,
                pada = PadaType.ATMANEPADA,
            ),
        )

        assertEquals("चोरयेत", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "6.1.66" })
    }

    @Test
    fun `Divadi present uses shyan and lengthens div`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("दिव्", lakara = Lakara.LAT)

        paradigm.forms.values.forEach { result ->
            assertTrue(result.applications.none { it.sutra == "3.1.68" })
            assertTrue(result.final.terms.any {
                it.upadesha == "श्यन्" && it.createdBySutra == "3.1.69"
            })
            assertTrue(result.applications.any { it.sutra == "1.3.8" })
            assertTrue(result.applications.any { it.sutra == "1.3.3" })
            assertTrue(result.applications.any { it.sutra == "1.3.9" })
            assertTrue(result.applications.any { it.sutra == "8.2.77" })
        }
    }

    @Test
    fun `Adadi present uses shap luk`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("अद्", lakara = Lakara.LAT)

        paradigm.forms.values.forEach { result ->
            assertTrue(result.final.droppedTerms.any { it.upadesha == "शप्" && it.deletionType == LopaType.LUK })
        }
        listOf(TingAffix.TIP, TingAffix.TAS, TingAffix.SIP, TingAffix.THAS, TingAffix.THA).forEach { affix ->
            assertTrue(paradigm.forms.getValue(affix).applications.any { it.sutra == "8.4.55" })
        }
    }

    @Test
    fun `ubhayapada roots derive both padas across every supported lakara`() {
        val engine = TingantaEngine()

        Lakara.entries.forEach { lakara ->
            listOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA).forEach { pada ->
                val paradigm = engine.deriveSupportedParadigm("स्रम्भ्", pada = pada, lakara = lakara)
                val expectedAffixes = TingAffix.entries.filter { it.pada == pada }.toSet()

                assertEquals(expectedAffixes, paradigm.forms.keys, "$lakara $pada")
                assertEquals(9, paradigm.surfaces.size, "$lakara $pada")
            }
        }
    }

    @Test
    fun `tinganta requests reject a pada unavailable to the root`() {
        val engine = TingantaEngine()

        assertFailsWith<IllegalArgumentException> {
            engine.derive(TingantaDerivationRequest("भू", pada = PadaType.ATMANEPADA))
        }
        assertFailsWith<IllegalArgumentException> {
            engine.derive(TingantaDerivationRequest("एध्", pada = PadaType.PARASMAIPADA))
        }
    }

    @Test
    fun `present paradigm reports derived coverage`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LAT)

        paradigm.coverage.forEach { row ->
            assertTrue("3.4.78" in row.appliedSutras, "Form for ${row.affix} is missing 3.4.78")
            assertEquals("derived", row.note)
        }
    }

    @Test
    fun `conjugation engine derives complete future paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LRT)
        paradigm.assertSurfaces("भविष्यति भविष्यतः भविष्यन्ति भविष्यसि भविष्यथः भविष्यथ भविष्यामि भविष्यावः भविष्यामः")

        paradigm.coverage.forEach { row ->
            assertTrue("3.1.33" in row.appliedSutras, "Form for ${row.affix} is missing 3.1.33")
            assertTrue("8.3.59" in row.appliedSutras, "Form for ${row.affix} is missing 8.3.59")
        }
        val syaIntroduction = paradigm.forms.getValue(TingAffix.TIP).applications.first { it.sutra == "3.1.33" }
            .after.terms.single { it.id == "sya" }
        assertEquals("3.1.33", syaIntroduction.createdBySutra)
    }

    @Test
    fun `conjugation engine derives complete atmanepada future paradigm for labh`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("लभ्", lakara = Lakara.LRT)

        paradigm.assertSurfaces("लप्स्यते लप्स्येते लप्स्यन्ते लप्स्यसे लप्स्येथे लप्स्यध्वे लप्स्ये लप्स्यावहे लप्स्यामहे")

        paradigm.forms.values.forEach { result ->
            assertTrue(result.applications.any { it.sutra == "8.4.55" })
        }
    }

    @Test
    fun `conjugation engine rejects unknown dhatu`() {
        assertFailsWith<IllegalArgumentException> {
            TingantaEngine().derive(TingantaDerivationRequest("unknown_dhatu"))
        }
    }

    @Test
    fun `conjugation engine derives complete vidhi ling paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LING)
        paradigm.assertSurfaces("भवेत् भवेताम् भवेयुः भवेः भवेतम् भवेत भवेयम् भवेव भवेम")
        assertTrue(paradigm.forms.getValue(TingAffix.TAS).applications.any { it.sutra == "3.4.101" })
        assertTrue(paradigm.forms.getValue(TingAffix.JHI).applications.any { it.sutra == "3.4.108" })

        val result = paradigm.forms.getValue(TingAffix.TIP)
        val applied = result.applications.map { it.sutra }
        assertTrue(applied.containsAll(setOf("3.3.161", "3.4.103", "7.2.80", "7.3.84")))
        assertTrue("7.2.79" !in applied)
        val termsAfterShap = result.applications.first { it.sutra == "3.1.68" }.after.terms
        assertTrue(termsAfterShap.indexOfFirst { it.id == "shap" } < termsAfterShap.indexOfFirst { it.id == "yasut" })
        assertTrue(applied.indexOf("3.3.161") < applied.indexOf("3.4.78"))
        assertTrue(applied.indexOf("3.4.78") < applied.indexOf("3.4.103"))
        assertTrue(applied.indexOf("3.4.103") < applied.indexOf("7.2.80"))
        val yasutIntroduction = result.applications.first { it.sutra == "3.4.103" }
            .after.terms.single { it.id == "yasut" }
        assertEquals("3.4.103", yasutIntroduction.createdBySutra)
        assertEquals("यासुट्", yasutIntroduction.upadesha)
        assertEquals("यास्ट्", yasutIntroduction.surface)
        assertEquals("ु", yasutIntroduction.nonOperativeUpadeshaSegments.single().text)
        assertTrue(ItMarker.NGIT in yasutIntroduction.itMarkers)
        val yasutDesignation = result.applications.first { application ->
            application.sutra == "1.3.3" && application.after.terms.any { term ->
                term.id == "yasut" && term.itDesignations.any { it.sutra == "1.3.3" }
            }
        }.after.terms.single { it.id == "yasut" }.itDesignations.single { it.sutra == "1.3.3" }
        assertEquals("ट्", yasutDesignation.designatedText)
        val processedYasut = result.applications.first { application ->
            application.sutra == "1.3.9" && application.after.terms.any { it.id == "yasut" && it.surface == "यास्" }
        }.after.terms.single { it.id == "yasut" }
        assertTrue(processedYasut.hasEffectiveMarker(ItMarker.NGIT))
    }

    @Test
    fun `conjugation engine derives complete atmanepada vidhi ling paradigm for labh`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("लभ्", lakara = Lakara.LING)
        paradigm.assertSurfaces("लभेत लभेयाताम् लभेरन् लभेथाः लभेयाथाम् लभेध्वम् लभेय लभेवहि लभेमहि")
        assertTrue(paradigm.forms.getValue(TingAffix.TA).applications.map { it.sutra }.containsAll(setOf("3.4.102", "7.2.79")))
        val taResult = paradigm.forms.getValue(TingAffix.TA)
        val siyutIntroduction = taResult.applications.first { it.sutra == "3.4.102" }
            .after.terms.single { it.id == "siyut" }
        assertEquals("3.4.102", siyutIntroduction.createdBySutra)
        assertEquals("सीयुट्", siyutIntroduction.upadesha)
        assertEquals("सीय्ट्", siyutIntroduction.surface)
        assertEquals("ु", siyutIntroduction.nonOperativeUpadeshaSegments.single().text)
        assertFalse(ItMarker.NGIT in siyutIntroduction.itMarkers)
        val siyutDesignation = taResult.applications.first { application ->
            application.sutra == "1.3.3" && application.after.terms.any { term ->
                term.id == "siyut" && term.itDesignations.any { it.sutra == "1.3.3" }
            }
        }.after.terms.single { it.id == "siyut" }.itDesignations.single { it.sutra == "1.3.3" }
        assertEquals("ट्", siyutDesignation.designatedText)
        assertTrue(paradigm.forms.getValue(TingAffix.JHA).applications.any { it.sutra == "3.4.105" })
        assertTrue(paradigm.forms.getValue(TingAffix.IT).applications.any { it.sutra == "3.4.106" })
        val thasRules = paradigm.forms.getValue(TingAffix.THAS_A).applications.map { it.sutra }
        val thasTrace = paradigm.forms.getValue(TingAffix.THAS_A).applications.joinToString("\n") {
            "${it.sutra}: ${it.after.terms.map { term -> term.id to term.surface }} exempt=${it.after.halantyamExemptTermIds}"
        }
        assertTrue(thasRules.containsAll(setOf("1.3.4", "8.2.66", "8.3.15")), thasTrace)
    }

    @Test
    fun `conjugation engine derives complete conditional paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LRNG)
        paradigm.assertSurfaces("अभविष्यत् अभविष्यताम् अभविष्यन् अभविष्यः अभविष्यतम् अभविष्यत अभविष्यम् अभविष्याव अभविष्याम")
    }

    @Test
    fun `conjugation engine derives complete atmanepada conditional paradigm for labh`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("लभ्", lakara = Lakara.LRNG)

        paradigm.assertSurfaces("अलप्स्यत अलप्स्येताम् अलप्स्यन्त अलप्स्यथाः अलप्स्येथाम् अलप्स्यध्वम् अलप्स्ये अलप्स्यावहि अलप्स्यामहि")

        paradigm.forms.values.forEach { result ->
            assertTrue(result.applications.any { it.sutra == "8.4.55" })
        }
    }

    @Test
    fun `conjugation engine derives complete perfect paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LIT)
        paradigm.assertSurfaces("बभूव बभूवतुः बभूवुः बभूविथ बभूवथुः बभूव बभूव बभूविव बभूविम")

        val required = setOf("3.2.115", "6.1.8", "6.4.88", "7.4.59", "7.4.73", "8.4.54")
        listOf(TingAffix.TIP, TingAffix.JHI).forEach { affix ->
            val applied = paradigm.forms.getValue(affix).applications.map { it.sutra }.toSet()
            assertTrue(applied.containsAll(required), "$affix is missing ${required - applied}")
        }
    }

    @Test
    fun `conjugation engine derives complete atmanepada perfect paradigm for labh`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("लभ्", lakara = Lakara.LIT)

        paradigm.assertSurfaces("लेभे लेभाते लेभिरे लेभिषे लेभाथे लेभिध्वे लेभे लेभिवहे लेभिमहे")

        paradigm.forms.values.forEach { result ->
            assertTrue(result.applications.any { it.sutra == "6.4.120" })
        }
    }

    @Test
    fun `perfect handles vowel-final ubhayapada root ni`() {
        listOf(
            PadaType.PARASMAIPADA to "निनाय निन्यतुः निन्युः निनेथ निन्यथुः निन्य निनय निन्यिव निन्यिम",
            PadaType.ATMANEPADA to "निन्ये निन्याते निन्यिरे निन्यिषे निन्याथे निन्यिढ्वे निन्ये निन्यिवहे निन्यिमहे",
        ).forEach { (pada, surfaces) ->
            TingantaEngine().deriveSupportedParadigm("णीञ्", pada, Lakara.LIT).assertSurfaces(surfaces)
        }

        val weak = TingantaEngine().derive(
            TingantaDerivationRequest("णीञ्", Vacana.DVIVACANA, Purusha.PRATHAMA, Lakara.LIT),
        ).applications.map { it.sutra }
        assertTrue(weak.containsAll(setOf("1.2.5", "6.4.82")))
    }

    @Test
    fun `conjugation engine derives complete periphrastic future paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LUT)
        paradigm.assertSurfaces("भविता भवितारौ भवितारः भवितासि भवितास्थः भवितास्थ भवितास्मि भवितास्वः भवितास्मः")

        assertTrue(paradigm.forms.getValue(TingAffix.TIP).applications.any { it.sutra == "6.4.143" })
        // The स् of तास् goes before स् by 7.4.50 and before र् by 7.4.51 रि च.
        mapOf(TingAffix.TAS to "7.4.51", TingAffix.JHI to "7.4.51", TingAffix.SIP to "7.4.50").forEach { (affix, sutra) ->
            assertTrue(paradigm.forms.getValue(affix).applications.any { it.sutra == sutra }, affix.name)
        }
        val tasiIntroduction = paradigm.forms.getValue(TingAffix.TIP).applications.first { it.sutra == "3.1.33" }
            .after.terms.single { it.id == "tasi" }
        assertEquals("3.1.33", tasiIntroduction.createdBySutra)
    }

    @Test
    fun `conjugation engine derives complete atmanepada periphrastic future paradigm for edh`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("एध्", lakara = Lakara.LUT)

        paradigm.assertSurfaces("एधिता एधितारौ एधितारः एधितासे एधितासाथे एधिताध्वे एधिताहे एधितास्वहे एधितास्महे")

    }

    @Test
    fun `conjugation engine derives complete root aorist paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LUNG)
        paradigm.assertSurfaces("अभूत् अभूताम् अभूवन् अभूः अभूतम् अभूत अभूवम् अभूव अभूम")

        paradigm.forms.values.forEach { result ->
            assertTrue(result.applications.any { it.sutra == "2.4.77" })
        }
    }

    @Test
    fun `conjugation engine derives Ksa aorist for dis`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest("दिश्", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LUNG)
        )
        assertTrue(result.applications.any { it.sutra == "3.1.45" })
    }

    @Test
    fun `conjugation engine derives Ang aorist for pus`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest("पुष्", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LUNG,
                gana = DhatuGana.DIVADI)
        )
        assertTrue(result.applications.any { it.sutra == "3.1.55" })
    }

    @Test
    fun `conjugation engine derives Sic Vrddhi aorist for hr`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest("हृ", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LUNG)
        )
        assertTrue(result.applications.any { it.sutra == "7.2.1" })
    }

    @Test
    fun `conjugation engine derives complete atmanepada s aorist paradigm for labh`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("लभ्", lakara = Lakara.LUNG)

        paradigm.assertSurfaces("अलब्ध अलप्साताम् अलप्सत अलब्धाः अलप्साथाम् अलब्ध्वम् अलप्सि अलप्स्वहि अलप्स्महि")

    }

    @Test
    fun `conjugation engine derives complete Vedic subjunctive paradigm for bhu`() {
        val paradigm = TingantaEngine().deriveSupportedParadigm("भू", lakara = Lakara.LET)

        paradigm.assertSurfaces("भवात् भवातः भवान् भवाः भवाथः भवाथ भवानि भवाव भवाम")

    }

    @Test
    fun `LET exposes the alternative at augment branch`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest(
                "भू", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LET,
                letAugment = LetAugment.AT,
            )
        )

        assertEquals("भवत्", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "3.4.94" && "अट्" in it.explanation })
    }

    @Test
    fun `LET derives atmanepada ai forms under 3 4 95 and 96`() {
        val obligatoryDual = TingantaEngine().derive(
            TingantaDerivationRequest(
                "लभ्", Vacana.DVIVACANA, Purusha.PRATHAMA, Lakara.LET,
                letAugment = LetAugment.AT,
            )
        )
        val optionalSingular = TingantaEngine().derive(
            TingantaDerivationRequest(
                "लभ्", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LET,
                letEOption = LetEOption.AI,
            )
        )

        assertEquals("लभैते", obligatoryDual.final.surface)
        assertTrue(obligatoryDual.applications.any { it.sutra == "3.4.95" })
        assertEquals("लभातै", optionalSingular.final.surface)
        assertTrue(optionalSingular.applications.any { it.sutra == "3.4.96" })
    }

    @Test
    fun `LET inserts sip for the attested aorist subjunctive of tr`() {
        val result = TingantaEngine().derive(
            TingantaDerivationRequest(
                "तॄ", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LET,
                letAugment = LetAugment.AT,
                letFormation = LetFormation.SIP_AORIST,
            )
        )

        assertEquals("तारिषत्", result.final.surface)
        assertTrue(result.final.substitutions.any { it.sutra == "3.1.34" })
        assertTrue(result.applications.map { it.sutra }.containsAll(
            setOf("3.1.34", "1.3.2", "1.3.3", "1.3.9", "3.4.94", "7.2.35", "8.3.59")
        ))
    }

    private fun TingantaParadigm.assertSurfaces(expected: String) {
        val affixes = TingAffix.entries.filter { it.pada == pada }
        val expectedSurfaces = expected.trim().split(Regex("\\s+"))
        assertEquals(affixes.size, expectedSurfaces.size, "Expected one surface for each $pada slot")
        val expectedByAffix = affixes.zip(expectedSurfaces).toMap()
        val traces = forms.filter { (affix, result) -> expectedByAffix[affix] != result.final.surface }
            .entries.joinToString("\n\n") { (affix, result) ->
                "$affix:\n" + result.applications.joinToString("\n") {
                    val terms = it.after.terms.joinToString { term ->
                        val designations = (term.itDesignations + term.deferredItDesignations)
                            .joinToString { designation -> "${designation.sutra}:${designation.start}..${designation.endExclusive}" }
                        "${term.id}=${term.surface}[${term.upadesha};${term.itProcessingPhase};$designations]"
                    }
                    "${it.sutra}: ${it.before.surface} -> ${it.after.surface} {$terms; exempt=${it.after.halantyamExemptTermIds}}"
                }
            }
        assertEquals(expectedByAffix, surfaces, traces)
    }


    @Test
    fun `causative forms follow mit, yuk, puk and atva rules`() {
        val engine = TingantaEngine()
        for ((root, gana, expected) in listOf(
            Triple("गम्", null, "गमय"), Triple("शम्", dev.panini.core.DhatuGana.DIVADI, "शमय"), Triple("क्रम्", null, "क्रमय"),
            Triple("जन्", dev.panini.core.DhatuGana.DIVADI, "जनय"), Triple("घट्", null, "घटय"), Triple("रम्", null, "रमय"),
            Triple("अम्", null, "आमय"), Triple("चम्", null, "चामय"), Triple("पच्", null, "पाचय"), Triple("भू", null, "भावय"),
            Triple("नी", null, "नायय"), Triple("कृ", null, "कारय"), Triple("श्रु", null, "श्रावय"), Triple("गै", null, "गापय"),
            Triple("ध्यै", null, "ध्यापय"), Triple("पा", null, "पायय"), Triple("ह्वे", null, "ह्वायय"), Triple("दा", null, "दापय"),
            Triple("धा", null, "धापय"), Triple("जि", null, "जापय"), Triple("ज्ञा", dev.panini.core.DhatuGana.KRYADI, "ज्ञापय"), Triple("दृश्", null, "दर्शय"), Triple("अद्", null, "आदय"), Triple("सु", dev.panini.core.DhatuGana.SVADI, "सावय"), Triple("हु", null, "हावय"), Triple("क्री", null, "क्रापय"),
        )) {
            kotlin.test.assertEquals(expected, engine.derive(TingantaDerivationRequest(dhatu = root,
                vacana = dev.panini.core.Vacana.EKAVACANA, purusha = dev.panini.core.Purusha.MADHYAMA,
                lakara = dev.panini.core.Lakara.LOT, pada = PadaType.PARASMAIPADA,
                sanadiPratyayas = listOf("णिच्"), gana = gana)).final.surface, root)
        }
    }
}
