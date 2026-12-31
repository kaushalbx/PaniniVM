package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals

/** The examples of the Kāśikā on 8.2.82–8.2.107, each vowel with its accent. */
class PlutaAccentTest {
    /**
     * sūtra | situations | the words | the forms of the sentence, "&" between them. A word is form:accented vowel, -1 for none, ! before a finite verb, * before a pragṛhya.
     * In a form each vowel has its letter after the colon: u udātta, a anudātta, s svarita. Words that stay as they were are left out.
     */
    private val rows = """
        8.2.83|PRATYABHIVADA|आयुष्मान्:3 !एधि:-1 देवदत्त:-1|देवदत्त३:aaau
        8.2.83|PRATYABHIVADA|आयुष्मान्:3 !एधि:-1 अग्निभूते:-1|अग्निभूता३इ:aaauu
        8.2.83|PRATYABHIVADA|आयुष्मान्:3 !एधि:-1 पटो:-1|पटा३उ:auu
        8.2.82|PRATYABHIVADA|आयुष्मान्:3 !एधि:-1 अग्निचित्:-1|अग्निचि३त्:aau
        8.2.84|DURAD_DHUTA|!आगच्छ:0 माणवक:-1|माणवक३:aaau & मा३णवक:uaaa
        8.2.85|DURAD_DHUTA|है:0 देवदत्त:0|है३:u
        8.2.85|DURAD_DHUTA|देवदत्त:0 हे:0|हे३:u
        8.2.86|DURAD_DHUTA|!आगच्छ:0 देवदत्त:-1|देवदत्त३:aaau & दे३वदत्त:uaaa & देवद३त्त:aaua
        8.2.86|DURAD_DHUTA|!आगच्छ:0 यज्ञदत्त:-1|यज्ञदत्त३:aaau & य३ज्ञदत्त:uaaa & यज्ञद३त्त:aaua
        8.2.86|DURAD_DHUTA|!आगच्छ:0 कृष्णमित्र:-1|कृष्णमित्र३:aaau & कृष्णमि३त्र:aaua
        8.2.87|ABHYADANA|ओम्:0 अग्निम्:1|ओ३म्:u
        8.2.88|YAJNAKARMA|ये:0 !यजामहे:0|ये३:u
        8.2.89|PRANAVA|रेतांसि:0 !जिन्वति:-1|जिन्वतो३म्:aau
        8.2.90|YAJYANTA|!विधेम:-1 अग्नये:1|अग्नया३इ:aauu
        8.2.92|AGNIT_PRESHANA|आ:0 !श्रावय:0|आ३:u श्रा३वय:uaa
        8.2.93|PRSHTA_PRATIVACANA|!अकार्षम्:0 हि:0|हि३:u & हि:u
        8.2.94|NIGRHYANUYOGA|शब्दः:0 इति:0 !आत्थ:-1|आत्थ३:au & आत्थ:aa
        8.2.95|BHARTSANA|चौर:0 चौर:-1|चौर३:au & चौर३:au चौर:aa
        8.2.96|BHARTSANA|अङ्ग:0 !कूज:-1 इदानीम्:1|कूज३:au
        8.2.97|VICARYAMANA|होतव्यम्:1 गृहे:1|गृहा३इ:auu
        8.2.98|VICARYAMANA|अहिः:0 नु:0 रज्जुः:0 नु:0|नु३:u
        8.2.99|PRATISHRAVANA|अहम्:1 ते:-1 !ददामि:-1|ददामि३:aau
        8.2.100|ABHIPUJITA|शोभनः:2 माणवक:-1|माणवक३:aaaa
        8.2.100|ABHIPUJITA|भद्रम्:1 अग्निभूते:-1|अग्निभूता३इ:aaaau
        8.2.105|PRASHNANTA|!अगमः:0 पूर्वान्:0 ग्रामान्:0 अग्निभूते:-1|अगम३ः:aas पूर्वा३न्:as ग्रामा३न्:as अग्निभूता३इ:aaaau & अगम३ः:aas पूर्वा३न्:as ग्रामा३न्:as अग्निभूता३इ:aaasu
        8.2.105|PRASHNANTA|पटो:-1|पटा३उ:aau & पटा३उ:asu
        8.2.101|UPAMA|अग्नि:1 चित्:-1 !भायात्:-1|भाया३त्:aa
        8.2.102||उपरि:1 स्वित्:-1 !आसीत्:0|आसी३त्:ua
        8.2.103|KOPA|माणवक:0 माणवक:-1|माणवक३:aaas & माणवक:uaaa माणवक:aaaa
        8.2.104|KSHIYA|रथेन:0 !याति:1 उपाध्यायम्:3 !गमयति:-1|याति३:as
        8.2.104|PRAISHA|कटम्:0 !कुरु:-1 ग्रामम्:0 !गच्छ:0|कुरु३:as
        8.2.105|AKHYANA|!अगमम्:0 पूर्वान्:0 ग्रामान्:0 भोः:0|अगम३म्:aas पूर्वा३न्:as ग्रामा३न्:as भो३ः:s
        8.2.107|DURAD_DHUTA|!आगच्छ:0 विष्णुभूते:-1|विष्णुभूते३:aaau & वि३ष्णुभूते:uaaa & विष्णुभू३ते:aaua
        8.2.107|ABHIPUJITA|शोभने:2 !स्तः:-1 *खट्वे:-1|खट्वे३:aa
    """

    @Test fun `the examples of the Kashika`() {
        val wrong = rows.trimIndent().lines().filter { it.isNotBlank() }.mapNotNull { row ->
            val (sutra, situations, text, expected) = row.split("|")
            val words = text.split(" ").map { word ->
                val (form, at) = word.trimStart('!', '*').split(":")
                PlutaWord(AccentedWord.of(form, at.toInt().takeIf { it >= 0 }), "!" in word, "*" in word)
            }
            val given = PlutaAccent().all(words, situations.split(" ").filter { it.isNotEmpty() }.map(DerivationalEnvironment::valueOf).toSet()).map { sentence ->
                val changed = sentence.map { it.word }.zip(words) { word, before -> word.takeIf { "३" in it.surface || it != before.accented } }
                changed.filterNotNull().joinToString(" ") { said(it) }.ifEmpty { "-" } to sentence
            }
            val missing = expected.split(" & ").filter { wanted -> given.none { (_, sentence) -> wanted.split(" ").let { parts ->
                val all = sentence.map { said(it.word) }
                parts.all { it in all } && all.count { "३" in it } == parts.count { "३" in it } } } }
            val extra = given.size != expected.split(" & ").size
            val used = given.any { (_, sentence) -> sentence.first().applications.any { it.sutra == sutra } } || sutra in setOf("8.2.82", "8.2.107")
            if (missing.isEmpty() && !extra && used) null else "$row -> ${given.map { it.first }} ${if (used) "" else "without $sutra"}"
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    private fun said(word: AccentedWord) = word.surface + ":" + word.accents.joinToString("") { it.name.take(1).lowercase() }

    @Test fun `with no situation nothing is prolated`() = assertEquals(listOf("देवदत्त"),
        PlutaAccent().all(listOf(PlutaWord(AccentedWord.of("देवदत्त", 0))), emptySet()).single().map { it.surface })
}
