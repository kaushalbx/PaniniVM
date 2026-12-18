package dev.panini.derivation

import dev.panini.core.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** The ṣatva sūtras 8.3.55–8.3.118: the vidhis with their examples, and the prohibitions 8.3.110–8.3.118. */
class ShatvaSutrasTest {
    private val sandhi = SandhiEngine()
    private fun root(upadesha: String, artha: String? = null) = DhatuPatha.all.first {
        it.upadesha == upadesha && (if (artha == null) it.operations.isEmpty() else it.artha.contains(artha))
    }

    private fun compound(left: String, right: String, vararg env: DerivationalEnvironment) =
        sandhi.joinSamasaMembers(left, right, environments = env.toSet()).final.surface

    private fun compoundAll(left: String, right: String, vararg env: DerivationalEnvironment) = sandhi.joinAll(listOf(
        SandhiEngine.Pada(DerivationTerm("l", left, TermKind.PRATIPADIKA, upadesha = left)),
        SandhiEngine.Pada(DerivationTerm("r", right, TermKind.PRATIPADIKA, upadesha = right))),
        environments = env.toSet() + DerivationalEnvironment.SAMASA_PURVAPADA).map { it.final.surface }.toSet()

    private fun prefixAll(prefix: String, verb: String, dhatu: dev.panini.dhatupatha.Dhatu, vararg env: DerivationalEnvironment) =
        sandhi.joinAll(listOf(
            SandhiEngine.Pada(DerivationTerm("l", prefix, TermKind.PRATIPADIKA, upadesha = prefix), samjnas = setOf(Samjna.UPASARGA)),
            SandhiEngine.Pada(DerivationTerm("r", verb, TermKind.PRATIPADIKA, upadesha = verb, sourceDhatuId = dhatu.id))),
            environments = env.toSet() + DerivationalEnvironment.KRIYAYOGA).map { it.final.surface }
            // 8.4.47 doubles the sibilant as a further option; only the ṣatva choice is under test.
            .filterNot { "ष्ष" in it || "स्स" in it }.toSet()

    @Test
    fun `upasarga rules 8_3_69 to 8_3_76 and 8_3_87`() {
        val svan = root("स्वनँ")
        assertEquals("विष्वणति", sandhi.joinPrefix("वि", "स्वनति", svan, setOf(DerivationalEnvironment.BHOJANA)))
        assertEquals("विस्वनति", sandhi.joinPrefix("वि", "स्वनति", svan))
        val syand = root("स्यन्दूँ")
        assertEquals(setOf("अनुष्यन्दते", "अनुस्यन्दते"), prefixAll("अनु", "स्यन्दते", syand, DerivationalEnvironment.APRANI))
        assertEquals(setOf("अनुस्यन्दते"), prefixAll("अनु", "स्यन्दते", syand))
        val skand = root("स्कन्दिँर्")
        assertEquals(setOf("विष्कन्ता", "विस्कन्ता"), prefixAll("वि", "स्कन्ता", skand))
        assertEquals(setOf("विस्कन्नः"), prefixAll("वि", "स्कन्नः", skand))
        assertEquals(setOf("परिष्कन्ता", "परिस्कन्ता"), prefixAll("परि", "स्कन्ता", skand))
        assertEquals(setOf("परिस्कन्दः"), prefixAll("परि", "स्कन्दः", skand, DerivationalEnvironment.PRACYA_BHARATA))
        assertEquals(setOf("विष्फुरति", "विस्फुरति"), prefixAll("वि", "स्फुरति", root("स्फुरँ")))
        val asBhuvi = root("असँ", "भुवि")
        assertEquals("अभिषन्ति", sandhi.joinPrefix("अभि", "सन्ति", asBhuvi))
        assertEquals("निष्युः", sandhi.joinPrefix("नि", "स्युः", asBhuvi))
    }

    @Test
    fun `compound rules 8_3_80 to 8_3_100`() {
        assertEquals("अङ्गुलिषङ्गः", compound("अङ्गुलि", "सङ्गः"))
        assertEquals("भीरुष्ठानम्", compound("भीरु", "स्थानम्"))
        assertEquals("अग्निष्टोमः", compound("अग्नि", "स्तोमः"))
        assertEquals("अग्नीषोमौ", compound("अग्नी", "सोमौ"))
        assertEquals("मातृष्वसा", compound("मातृ", "स्वसा"))
        assertEquals("पितृष्वसा", compound("पितृ", "स्वसा"))
        assertEquals("गविष्ठिरः", compound("गवि", "स्थिरः"))
        assertEquals("युधिष्ठिरः", compound("युधि", "स्थिरः"))
        assertEquals("कुष्ठलम्", compound("कु", "स्थलम्"))
        assertEquals("अम्बष्ठः", compound("अम्ब", "स्थः"))
        assertEquals("गोष्ठः", compound("गो", "स्थः"))
        assertEquals("परमेष्ठी", compound("परमे", "स्थी"))
        assertEquals("गोस्थानम्", compound("गो", "स्थानम्"))
        assertEquals("कपिष्ठलः", compound("कपि", "स्थलः", DerivationalEnvironment.GOTRA))
        assertEquals("कपिस्थलः", compound("कपि", "स्थलः"))
        assertEquals("हरिषेणः", compound("हरि", "सेनः", DerivationalEnvironment.SAMJNA))
        assertEquals("हरिसेनः", compound("हरि", "सेनः"))
        assertEquals(setOf("रोहिणिषेणः", "रोहिणिसेनः"), compoundAll("रोहिणि", "सेनः", DerivationalEnvironment.SAMJNA))
        assertEquals("सुषामा", compound("सु", "सामा"))
        assertEquals("जलाषाहम्", compound("जला", "साहम्"))
        assertEquals("सुष्ठु", compound("सु", "स्थु"))
    }

    @Test
    fun `vedic rules 8_3_105 to 8_3_109`() {
        // 8.3.106 holds in the view of some teachers only (Kāśikā: एकेषामिति च): both forms.
        assertEquals(setOf("त्रिषन्धिः", "त्रिसन्धिः"), compoundAll("त्रि", "सन्धिः", DerivationalEnvironment.CHANDAS)
            .filterNot { "ष्ष" in it || "स्स" in it }.toSet())
        assertEquals("गोषाः", compound("गो", "साः", DerivationalEnvironment.CHANDAS))
        assertEquals("गोसनिम्", compound("गो", "सनिम्", DerivationalEnvironment.CHANDAS))
        assertEquals("पृतनाषाहम्", compound("पृतना", "साहम्", DerivationalEnvironment.CHANDAS))
    }

    @Test
    fun `prohibitions 8_3_113 to 8_3_118`() {
        val sidhGati = root("षिधँ", "गत्याम्")
        assertEquals("विसेधति", sandhi.joinPrefix("वि", "सेधति", sidhGati))
        assertEquals("विषेधति", sandhi.joinPrefix("वि", "सेधति", root("षिधूँ")))
        val stambh = root("स्तन्भुँ")
        assertEquals("प्रतिस्तब्धः", sandhi.joinPrefix("प्रति", "स्तब्धः", stambh))
        assertEquals("परिसोढः", sandhi.joinPrefix("परि", "सोढः", root("षहँ")))
        val su = root("षुञ्")
        assertEquals("अभिसोष्यति", sandhi.joinPrefix("अभि", "सोष्यति", su))
        assertEquals("अभिषुणोति", sandhi.joinPrefix("अभि", "सुनोति", su))
        assertEquals("निषसाद", sandhi.joinPrefix("नि", "ससाद", root("षदॢँ"), abhyasaLength = 2))
    }
}
