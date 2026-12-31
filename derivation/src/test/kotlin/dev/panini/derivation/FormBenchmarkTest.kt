package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.SamasaType
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Whole declensions, conjugations and kṛdantas of common words, against `form-benchmark/`. The forms there were written from the grammars
 * and never from what the engine gives. A form is right when it is one of those listed for its place. With `PANINI_FORM_REPORT` set to a
 * file, the wrong forms are written there too.
 */
abstract class FormBenchmark {
    private fun rows(name: String) = javaClass.getResource("/form-benchmark/$name")!!.readText().lines().filter { it.isNotBlank() && !it.startsWith("#") }

    protected fun check(name: String, part: String = "", places: (List<String>) -> List<Triple<String, String, () -> String>>) {
        val all = rows(name).flatMap { places(it.split("|")) }.filter { it.second != "-" }
        val wrong = all.parallelStream().map { (place, wanted, form) ->
            val got = runCatching(form).getOrElse { "! ${it.message?.take(160)}" }
            if (got in wanted.split("/")) "" else "$place: $got, not $wanted"
        }.toList().filter(String::isNotEmpty)
        System.getenv("PANINI_FORM_REPORT")?.let { java.io.File("$it-$part$name").writeText("${all.size - wrong.size} of ${all.size}\n" + wrong.joinToString("\n") + "\n") }
        assertEquals(emptyList(), wrong)
    }
}

class FormBenchmarkTest : FormBenchmark() {
    @Test fun `nouns and pronouns`() {
        val engine = SubantaEngine()
        check("nouns.txt") { (stem, linga, affix, forms, address) ->
            fun request(sup: SupAffix, sambodhana: Boolean = false) = SubantaDerivationRequest(stem.substringBefore("<"), sup.vibhakti, sup.vacana, Linga.valueOf(linga), pratipadikaUpadesha = stem.substringAfter("<"),
                environments = DerivationalEnvironment.entries.filter { it.name == affix }.toSet(),
                sourceSuffixUpadeshas = setOf(affix.substringAfter(" ")).filter { it.isNotEmpty() && it[0] !in 'A'..'Z' }.toSet(), sourceDhatuId = affix.substringBefore(" ", "").ifEmpty { null }, sambodhana = sambodhana)
            SupAffix.entries.zip(forms.split(" ")).map { (sup, form) -> Triple("$stem $linga $sup", form) { engine.derive(request(sup)).final.surface } } +
                listOf(address).filter(String::isNotEmpty).map { Triple("हे $stem $linga", it) { engine.derive(request(SupAffix.SU, true)).final.surface } }
        }
    }

    @Test fun taddhitas() {
        val engine = TaddhitaEngine()
        check("taddhitas.txt") { (stem, sense, said, forms) ->
            val meaning = DerivationalMeaning.entries.firstOrNull { it.name == sense }
            fun request() = TaddhitaDerivationRequest(stem, requireNotNull(meaning), said.split(" ").filter { it.isNotEmpty() && it[0] != '+' }.map { DerivationalEnvironment.valueOf(it) }.toSet(),
                said.split(" ").filter { it.startsWith("+") }.map { it.drop(1) }.toSet())
            val all = forms.split("&")
            listOf(Triple("$stem $sense", all.joinToString("/")) { (if (meaning != null) engine.derive(request()) else engine.derive(stem, Samjna.valueOf(sense), said.split(" ").filter(String::isNotEmpty).map { DerivationalEnvironment.valueOf(it) }.toSet())).final.surface }) +
                all.filter { all.size > 1 }.map { form -> Triple("$stem $sense, all forms", form) { engine.deriveAll(request()).map { it.final.surface }.let { if (form in it) form else it.joinToString(" ") } } }
        }
    }

    @Test fun feminines() {
        val engine = StriPratyayaEngine()
        check("feminines.txt") { (stem, members, said, forms) ->
            val words = said.split(" ").filter(String::isNotEmpty)
            listOf(Triple("$stem $said", forms.split(" ").sorted().joinToString(" ")) {
                engine.forms(StriPratyayaRequest(stem, sourceSuffixUpadeshas = words.filter { it[0] == '+' }.map { it.drop(1) }.toSet(),
                    sourceAffixItMarkers = if ("+ष्वुन्" in words) setOf(dev.panini.core.ItMarker.SH) else emptySet(),
                    sourceDhatuId = words.firstOrNull { it[0] == '@' }?.drop(1), environments = words.filter { it[0] !in "+@" }.map(DerivationalEnvironment::valueOf).toSet(),
                    purvapada = members.substringBefore(" ").ifEmpty { null }, uttarapada = members.substringAfter(" ", "").ifEmpty { null }))
                    .map { it.stem }.distinct().sorted().joinToString(" ")
            })
        }
    }

    @Test fun samasas() {
        val engine = SamasaEngine()
        check("samasas.txt") { (members, type, linga, forms) ->
            val padas = members.split(" ").map { member ->
                val words = member.split(":").drop(1)
                val said = words.firstOrNull { w -> Linga.entries.any { it.name == w } }.orEmpty()
                dev.panini.analysis.SamasaPada(member.substringBefore(":"), dev.panini.core.Vibhakti.entries.firstOrNull { it.name in words } ?: dev.panini.core.Vibhakti.PRATHAMA,
                    linga = Linga.entries.firstOrNull { it.name == said },
                    stemFormation = if (said == "STRI" && member.substringBefore(":").endsWith("ा")) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED,
                    vacana = dev.panini.core.Vacana.entries.firstOrNull { it.name in words }, krtAffix = dev.panini.core.KrtAffix.entries.firstOrNull { it.name in words },
                    morphologicalFeatures = dev.panini.analysis.SamasaMorphologicalFeature.entries.filter { it.name in words }.toSet(), masculineCounterpart = words.firstOrNull { it.first() !in 'A'..'Z' })
            }
            fun derived(sup: SupAffix?) = engine.derive(padas, dev.panini.core.SamasaType.valueOf(type.substringBefore(" ")), Linga.entries.firstOrNull { it.name == linga }, outputVacana = sup?.vacana,
                semanticRelations = type.split(" ").drop(1).map { dev.panini.analysis.SamasaSemanticRelation.valueOf(it) }.toSet(), outputVibhakti = sup?.vibhakti)
            fun made(sup: SupAffix?) = derived(sup).final.surface
            // "&": the sūtras allow each of these, the first by default. "=": the stem of the compound. "!": the sūtra refuses the compound.
            if (forms.startsWith("!")) return@check listOf(Triple("$members $type", forms) { runCatching { made(null) }.exceptionOrNull()?.message?.substringBefore(" ")?.let { "!$it" } ?: made(null) })
            if (forms.startsWith("=")) return@check listOf(Triple("$members $type", forms) { "=" + derived(null).samasaResolution!!.compoundStem })
            if ("&" in forms) return@check listOf(Triple("$members $type", forms.substringBefore("&")) { made(null) }) + forms.split("&").map { form -> Triple("$members $type, all forms", form) {
                derived(null).samasaResolution!!.alternatives.map { it.surface }.let { all -> all.firstOrNull { it in form.split("/") } ?: all.joinToString("+") } } }
            if (" " in forms) SupAffix.entries.zip(forms.split(" ")).map { (sup, form) -> Triple("$members $type $sup", form) { made(sup) } }
            else listOf(Triple("$members $type", forms) { made(null) })
        }
    }

    @Test fun krdantas() {
        val engine = KrdantaEngine()
        check("krdantas.txt") { (gana, root, krt, upasarga, forms) ->
            listOf(Triple("$gana $root $krt $upasarga", forms) {
                val id = DhatuPatha.preferRoots(DhatuPatha.all.filter { it.gana == DhatuGana.valueOf(gana) &&
                    (it.id == root || it.derivationalSurface == root || it.sourceSurface == root) }).first().id
                engine.derive(KrdantaDerivationRequest(id, Samjna.valueOf(krt), upasarga = upasarga.ifEmpty { null })).final.surface
            })
        }
    }
}

/** Verbs, nouns and kṛt stems with their accents. */
class AccentFormBenchmarkTest : FormBenchmark() {
    private val accent = WordAccent()

    private fun accented(text: String) = AccentedWord.of(text.substringBefore(":"), text.substringAfter(":").toInt())

    private fun said(word: AccentedWord) = word.surface + ":" + word.accents.withIndex().filter { it.value != AccentType.ANUDATTA }
        .joinToString("+") { "${it.index}" + if (it.value == AccentType.SVARITA) "s" else "" }

    @Test fun accents() = check("accents.txt") { (kind, word, said, forms) ->
        val w = word.split(" ")
        val each = forms.split(" ")
        when (kind) {
            "VERB" -> {
                val (sanadi, sense) = said.split(" ")
                TingAffix.entries.filter { it.pada == PadaType.valueOf(w[3]) }.zip(each).map { (ending, form) -> Triple("$word $said $ending", form) {
                    val all = accent.tinanta(TingantaDerivationRequest(w[1], ending.vacana, ending.purusha, Lakara.valueOf(w[2]), pada = ending.pada.takeIf { sense != "KARMANI" }, gana = DhatuGana.valueOf(w[0]),
                        sanadiPratyayas = listOf(sanadi).filter(String::isNotEmpty), prayoga = if (sense == "KARMANI") Prayoga.KARMANI else Prayoga.KARTARI))
                    said(all.first().word)
                } }
            }
            "NOUN" -> SupAffix.entries.zip(each).map { (sup, form) -> Triple("$word $sup", form) {
                said(accent.inflect(AccentedWord.of(w[0].substringBefore(":"), w[0].substringAfter(":").toInt()), sup.vibhakti, sup.vacana, Linga.valueOf(w[1]),
                    stemFormation = if (said == "AP") NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED,
                    sourceSuffixUpadeshas = if (said == "UNG") setOf("ऊङ्") else emptySet()).first().word) } }
            "COMPOUND" -> {
                val senses = said.split(" ").drop(1)
                val kind = senses.firstNotNullOfOrNull { s -> PurvapadaKind.entries.firstOrNull { it.name == s } }
                listOf(Triple("$word $said", forms) {
                    said(accent.compound(forms.substringBefore(":"), accented(w[0]), w[1].substringBefore(":"), SamasaType.valueOf(said.split(" ").first()), kind,
                        senses.filter { it != kind?.name }.map(SamasaSense::valueOf).toSet(), w[1].takeIf { ":" in it }?.let(::accented)).first().word) })
            }
            "TADDHITA" -> listOf(Triple("$word $said", forms) { said(accent.taddhita(forms.substringBefore(":"), accented(word), said).first().word) })
            else -> listOf(Triple("$word $said", forms) {
                val id = DhatuPatha.preferRoots(DhatuPatha.all.filter { it.derivationalSurface == word || it.sourceSurface == word }).first().id
                said(accent.krdanta(KrdantaDerivationRequest(id, Samjna.valueOf(said))).first().word) })
        }
    }
}

/** The padas of 1.3.12–1.3.93: all that the rules allow, and no other. */
class PadaFormBenchmarkTest : FormBenchmark() {
    private fun anusvara(form: String) = form.replace(Regex("ङ्(?=[कखगघ])|ञ्(?=[चछजझ])|न्(?=[तथदध])|म्(?=[पफबभ])"), "ं")

    @Test fun padas() {
        val engine = TingantaEngine()
        val sandhi = SandhiEngine()
        check("padas.txt") { row ->
            val (upasargas, root, lakara, sanadi, said) = row
            val forms = row[5]
            val before = upasargas.split("+").filter(String::isNotEmpty)
            val words = said.split(" ").filter(String::isNotEmpty)
            listOf(Triple("$upasargas $root $lakara $sanadi $said", anusvara(forms)) {
                listOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA).mapNotNull { pada ->
                    val request = TingantaDerivationRequest(root, if ("pl" in words) dev.panini.core.Vacana.BAHUVACANA else dev.panini.core.Vacana.EKAVACANA, dev.panini.core.Purusha.PRATHAMA, Lakara.valueOf(lakara), pada = pada,
                        sanadiPratyayas = listOf(sanadi).filter(String::isNotEmpty), ashis = "ASHIS" in words, upasargas = before,
                        environments = (words - "pl" - "ASHIS").map(DerivationalEnvironment::valueOf).toSet())
                    val form = try { engine.derive(request).final.surface } catch (refused: IllegalArgumentException) {
                        if ("only" in refused.message.orEmpty()) null else throw refused
                    }
                    form?.let { anusvara(before.foldRight(it) { upasarga, rest ->
                        sandhi.joinPrefix(if (upasarga == "आङ्") "आ" else upasarga, rest, DhatuPatha.all.first { it.id == root }) }
                        // Of the two pausal forms (8.4.56) the one the verb was derived with.
                        .let { joined -> if (joined.endsWith("द्")) joined.dropLast(2) + "त्" else joined }) }
                }.joinToString(" ")
            })
        }
    }
}

/** The verbs in parts, so that they run at the same time; the last has every lakāra the others do not. */
abstract class VerbFormBenchmark(private vararg val lakaras: Lakara, private val padas: List<PadaType> = PadaType.entries) : FormBenchmark() {
    @Test fun verbs() {
        val engine = TingantaEngine()
        check("verbs.txt", lakaras.joinToString("") { "$it-" } + padas.joinToString("") { "$it-" }) { row ->
            val (gana, root, pada, lakara, sanadi) = row
            val senses = row[5].split(",")
            if (Lakara.valueOf(lakara) !in lakaras || PadaType.valueOf(pada) !in padas) emptyList() else TingAffix.entries.filter { it.pada == PadaType.valueOf(pada) }.zip(row[6].split(" ")).map { (ending, form) ->
                Triple("$gana $root $pada $lakara $sanadi ${row[5]} $ending", form) {
                    engine.derive(TingantaDerivationRequest(root, ending.vacana, ending.purusha, Lakara.valueOf(lakara), pada = ending.pada.takeIf { "KARMANI" !in senses }, gana = DhatuGana.valueOf(gana),
                        sanadiPratyayas = listOf(sanadi).filter(String::isNotEmpty), ashis = "ASHIS" in senses,
                        prayoga = if ("KARMANI" in senses) Prayoga.KARMANI else Prayoga.KARTARI)).final.surface
                }
            }
        }
    }
}

/** The forms of the Veda and of the sūtras that allow several: each one listed must be among all that are derived. */
class VedicFormBenchmarkTest : FormBenchmark() {
    @Test fun verbs() {
        val engine = TingantaEngine()
        check("vedic.txt") { row ->
            val (gana, root, place, lakara, sanadi) = row
            val said = row[5].split(" ").filter(String::isNotEmpty)
            val ending = TingAffix.valueOf(place)
            val all by lazy {
                engine.deriveAll(TingantaDerivationRequest(root, ending.vacana, ending.purusha, Lakara.valueOf(lakara), pada = ending.pada, gana = DhatuGana.valueOf(gana),
                    sanadiPratyayas = listOf(sanadi).filter(String::isNotEmpty), chandas = "CHANDAS" in said || "MANTRA" in said,
                    environments = (said - "CHANDAS").map(DerivationalEnvironment::valueOf).toSet())).map { it.final.surface }.distinct()
            }
            row[6].split("&").map { forms -> Triple("$gana $root $lakara $place $sanadi ${row[5]}", forms) { all.firstOrNull { it in forms.split("/") } ?: all.joinToString(" ") } }
        }
    }
}

class LatFormBenchmarkTest : VerbFormBenchmark(Lakara.LAT)
class LangParasmaiFormBenchmarkTest : VerbFormBenchmark(Lakara.LANG, padas = listOf(PadaType.PARASMAIPADA))
class LangAtmaneFormBenchmarkTest : VerbFormBenchmark(Lakara.LANG, padas = PadaType.entries - PadaType.PARASMAIPADA)
class LingParasmaiFormBenchmarkTest : VerbFormBenchmark(Lakara.LING, padas = listOf(PadaType.PARASMAIPADA))
class LingAtmaneFormBenchmarkTest : VerbFormBenchmark(Lakara.LING, padas = PadaType.entries - PadaType.PARASMAIPADA)
class LotFormBenchmarkTest : VerbFormBenchmark(Lakara.LOT)
class OtherLakaraFormBenchmarkTest : VerbFormBenchmark(*(Lakara.entries - setOf(Lakara.LAT, Lakara.LANG, Lakara.LING, Lakara.LOT)).toTypedArray())
