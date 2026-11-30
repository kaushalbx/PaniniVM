package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import kotlin.test.Test
import kotlin.test.assertEquals

class ConsonantStemsTest {

    @Test
    fun `regular pipeline derives masculine consonant nominative without specialized synthesis`() {
        val request = SubantaDerivationRequest("सुहृद्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS)
        val result = DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras).derive(request.initialState())
        assertEquals("सुहृत्", result.final.surface)
    }

    @Test
    fun `test specialized declensions for nadi rajan and vac`() {
        val engine = SubantaEngine()

        val nadya = engine.derive(SubantaDerivationRequest("नदी", Vibhakti.TRTIYA, Vacana.EKAVACANA, Linga.STRI))
        assertEquals("नद्या", nadya.final.surface)
        kotlin.test.assertTrue(nadya.applications.any { it.sutra == "1.4.3" })
        kotlin.test.assertTrue(nadya.applications.any { it.sutra == "6.1.77" })

        val nadibhih = engine.derive(SubantaDerivationRequest("नदी", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.STRI))
        assertEquals("नदीभिः", nadibhih.final.surface)
        kotlin.test.assertTrue(nadibhih.applications.any { it.sutra == "1.4.3" })

        val raja = engine.derive(SubantaDerivationRequest("राजन्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("राजा", raja.final.surface)
        kotlin.test.assertTrue(raja.applications.any { it.sutra == "6.4.1" })

        val rajna = engine.derive(SubantaDerivationRequest("राजन्", Vibhakti.TRTIYA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("राज्ञा", rajna.final.surface)
        kotlin.test.assertTrue(rajna.applications.any { it.sutra == "6.4.134" })
        kotlin.test.assertTrue(rajna.applications.any { it.sutra == "8.4.40" })

        val vak = engine.derive(SubantaDerivationRequest("वाच्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.STRI))
        assertEquals("वाक्", vak.final.surface)
        kotlin.test.assertTrue(vak.applications.any { it.sutra == "8.2.30" })
        val suhrt = engine.derive(SubantaDerivationRequest("सुहृद्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("सुहृत्", suhrt.final.surface)
        kotlin.test.assertTrue(suhrt.applications.any { it.sutra == "3.1.4" })
        kotlin.test.assertTrue(suhrt.applications.any { it.sutra == "6.1.158" })
        kotlin.test.assertTrue(suhrt.applications.any { it.sutra.startsWith("8.") })
        kotlin.test.assertTrue(suhrt.final.droppedTerms.any { it.matchesUpadesha("सुँ") })
        kotlin.test.assertTrue(suhrt.final.terms.none { it.id == "specialized-sup" })
        assertEquals("सुहृत्", suhrt.svaraResult?.word)

        val vaca = engine.derive(SubantaDerivationRequest("वाच्", Vibhakti.TRTIYA, Vacana.EKAVACANA, Linga.STRI))
        assertEquals("वाचा", vaca.final.surface)
        kotlin.test.assertTrue(vaca.applications.any { it.sutra == "4.1.2" })

        val vagbhih = engine.derive(SubantaDerivationRequest("वाच्", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.STRI))
        assertEquals("वाग्भिः", vagbhih.final.surface)
        kotlin.test.assertTrue(vagbhih.applications.any { it.sutra == "8.2.30" })

        // atman stem test (6.4.137 retains 'a' in an-stem after conjunct tm)
        val atma = engine.derive(SubantaDerivationRequest("आत्मन्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("आत्मा", atma.final.surface)

        val atmana = engine.derive(SubantaDerivationRequest("आत्मन्", Vibhakti.TRTIYA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("आत्मना", atmana.final.surface)

        val karmani = engine.derive(SubantaDerivationRequest("कर्मन्", Vibhakti.DVITIYA, Vacana.DVIVACANA, Linga.NAPUMSAKA))
        assertEquals("कर्मणी", karmani.final.surface)
        kotlin.test.assertTrue(karmani.applications.any { it.sutra == "7.1.19" })
        kotlin.test.assertFalse(karmani.applications.any { it.sutra == "6.4.8" })

        // go stem tests
        val gauh = engine.derive(SubantaDerivationRequest("गो", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("गौः", gauh.final.surface)
        kotlin.test.assertTrue(gauh.applications.any { it.sutra == "7.1.90" })

        val gavau = engine.derive(SubantaDerivationRequest("गो", Vibhakti.PRATHAMA, Vacana.DVIVACANA, Linga.PUMS))
        assertEquals("गावौ", gavau.final.surface)
        kotlin.test.assertTrue(gavau.applications.any { it.sutra == "7.1.90" })

        val gam = engine.derive(SubantaDerivationRequest("गो", Vibhakti.DVITIYA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("गाम्", gam.final.surface)
        kotlin.test.assertTrue(gam.applications.any { it.sutra == "6.1.93" })

        val gah = engine.derive(SubantaDerivationRequest("गो", Vibhakti.DVITIYA, Vacana.BAHUVACANA, Linga.PUMS))
        assertEquals("गाः", gah.final.surface)
        kotlin.test.assertTrue(gah.applications.any { it.sutra == "6.1.93" })

        // vidvas stem tests
        val vidvan = engine.derive(SubantaDerivationRequest("विद्वस्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("विद्वान्", vidvan.final.surface)
        kotlin.test.assertTrue(vidvan.applications.any { it.sutra == "6.4.10" })

        val vidusah = engine.derive(SubantaDerivationRequest("विद्वस्", Vibhakti.DVITIYA, Vacana.BAHUVACANA, Linga.PUMS))
        assertEquals("विदुषः", vidusah.final.surface)
        kotlin.test.assertTrue(vidusah.applications.any { it.sutra == "6.4.131" })

        val avidvan = engine.derive(
            SubantaDerivationRequest(
                "अविद्वस्",
                Vibhakti.PRATHAMA,
                Vacana.EKAVACANA,
                Linga.PUMS,
                compoundHeadUpadesha = "विद्वस्",
            ),
        )
        assertEquals("अविद्वान्", avidvan.final.surface)
        kotlin.test.assertTrue(avidvan.applications.any { it.sutra == "6.4.10" })

        // mahat stem tests
        val mahan = engine.derive(SubantaDerivationRequest("महत्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("महान्", mahan.final.surface)
        kotlin.test.assertTrue(mahan.applications.any { it.sutra == "6.4.10" })

        // pitr and matr stem tests
        val pita = engine.derive(SubantaDerivationRequest("पितृ", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS))
        assertEquals("पिता", pita.final.surface)

        val pitarau = engine.derive(SubantaDerivationRequest("पितृ", Vibhakti.PRATHAMA, Vacana.DVIVACANA, Linga.PUMS))
        assertEquals("पितरौ", pitarau.final.surface)

        val mata = engine.derive(SubantaDerivationRequest("मातृ", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.STRI))
        assertEquals("माता", mata.final.surface, mata.applications.joinToString("\n") { "${it.sutra}: ${it.explanation}" })

        // stri stem tests
        val striyam = engine.derive(SubantaDerivationRequest("स्त्री", Vibhakti.DVITIYA, Vacana.EKAVACANA, Linga.STRI))
        assertEquals("स्त्रियम्", striyam.final.surface)
        // Before अम् and शस्, इयङ् is optional by 6.4.80 वाऽम्शसोः: स्त्रियम्/स्त्रीम्, स्त्रियः/स्त्रीः.
        kotlin.test.assertTrue(striyam.applications.any { it.sutra == "6.4.80" })
        fun allForms(vibhakti: Vibhakti, vacana: Vacana) =
            engine.deriveAll(SubantaDerivationRequest("स्त्री", vibhakti, vacana, Linga.STRI)).map { it.final.surface }.toSet()
        assertEquals(setOf("स्त्रियम्", "स्त्रीम्"), allForms(Vibhakti.DVITIYA, Vacana.EKAVACANA))
        assertEquals(setOf("स्त्रियः", "स्त्रीः"), allForms(Vibhakti.DVITIYA, Vacana.BAHUVACANA))
        // Elsewhere 6.4.79 alone applies, with no option: स्त्रियौ, स्त्रिया.
        assertEquals(setOf("स्त्रियौ"), allForms(Vibhakti.DVITIYA, Vacana.DVIVACANA))
        // (8.4.57 adds its optional final nasal, स्त्रियाँ, independently.)
        kotlin.test.assertTrue(allForms(Vibhakti.TRTIYA, Vacana.EKAVACANA).all { it.startsWith("स्त्रिया") })
        assertEquals("स्त्रियः", engine.derive(SubantaDerivationRequest("स्त्री", Vibhakti.DVITIYA, Vacana.BAHUVACANA, Linga.STRI)).final.surface)

        // sraj stem tests (8.2.30 coh kuh)
        val srak = engine.derive(SubantaDerivationRequest("स्रज्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.STRI))
        assertEquals("स्रक्", srak.final.surface)
        kotlin.test.assertTrue(srak.applications.any { it.sutra == "8.2.30" })
    }
}
