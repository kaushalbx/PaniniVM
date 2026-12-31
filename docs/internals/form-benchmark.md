# The form benchmark

Whole declensions and conjugations of common words, with the right forms written from the grammars. The forms never come from the engine, so a wrong rule shows up as a wrong form.

| Part | File | Size | Right (2026-12-31) | First run |
| --- | --- | --- | --- | --- |
| Nouns, pronouns, numerals | `derivation/src/test/resources/form-benchmark/nouns.txt` | 5,328 forms of 256 declensions | 5,328 | 4,051 of 4,213, then 986 of 1,031 added |
| Verbs in ten lakāras, causatives, passives, desideratives, intensives | `derivation/src/test/resources/form-benchmark/verbs.txt` | 32,725 forms | 32,725 | 17,512 of 17,683, then 8,865 of 8,964 added; every wrong one of the last 702 rows was a mistake in the row |
| Kṛdantas | `derivation/src/test/resources/form-benchmark/krdantas.txt` | 446 words | 446 | 425, then 444 of 446 |
| Taddhitas | `derivation/src/test/resources/form-benchmark/taddhitas.txt` | 2,008 rows, 2,684 checks | 2,684 | 103 of the first 137, then 354 of 466, 707 of 731, 1,243 of 1,344, 1,907 of 1,999 and 2,634 of 2,677 |
| Feminines of 4.1.3–4.1.81 | `derivation/src/test/resources/form-benchmark/feminines.txt` | 327 rows | 327 | 265 |
| Compounds | `derivation/src/test/resources/form-benchmark/samasas.txt` | 724 rows, 948 checks | 948 | 78 of the first 105, then 387 of 435 and 799 of 843; 6 of the 25 words of 5.4.77 |
| Accents of verbs, nouns, kṛdantas, taddhitas and compounds | `derivation/src/test/resources/form-benchmark/accents.txt` | 1,119 words | 1,119 | 992 of 997, then 1,040 of 1,049 |
| Which pada a verb takes (1.3.12–1.3.93) | `derivation/src/test/resources/form-benchmark/padas.txt` | 183 rows | 183 | not kept |
| Vedic verbs | `derivation/src/test/resources/form-benchmark/vedic.txt` | 19 rows, 32 checks | 32 | not kept |
| Kṛt words by sense, with the sūtra that gives each | `KrtSensesTest` | 1,037 rows | 1,037 | not kept |
| Forms by the sūtra that makes them (1.2, 5.2, 6.4, 7.1–7.3) | `AngaFormsTest` | 400 rows | 400 | not kept |
| PVM words and sentences | `execution/src/test/resources/pvm_form_benchmark.txt` | 134 | 134 | 128 |
| Prose | `execution/src/test/resources/prose_benchmark.txt` | 160 sentences: 573 words, 340 kārakas | 573 and 340 | 502 of 577 and 274 of 343 |
| Fresh prose | `execution/src/test/resources/prose_benchmark_fresh.txt` | 101 sentences: 396 words, 243 kārakas | 396 and 243 | 344 of 394 and 198 of 243 |
| Third prose set | `execution/src/test/resources/prose_benchmark_third.txt` | 99 sentences: 397 words, 219 kārakas | 397 and 219 | 382 of 397 and 189 of 219 |
| Fourth prose set | `execution/src/test/resources/prose_benchmark_fourth.txt` | 67 sentences: 294 words, 166 kārakas | 294 and 161 | 274 of 294 and 141 of 167 |
| Fifth prose set (śāstra prose and dialogue) | `execution/src/test/resources/prose_benchmark_fifth.txt` | 62 sentences: 231 words, 119 kārakas | 231 and 119 | 171 of 230 and 83 of 118 |
| Sixth prose set | `execution/src/test/resources/prose_benchmark_sixth.txt` | 68 sentences: 246 words, 158 kārakas | 246 and 158 | 229 of 246 and 144 of 158 |
| Seventh prose set (letters and a story) | `execution/src/test/resources/prose_benchmark_seventh.txt` | 52 sentences: 250 words, 145 kārakas | 250 and 144 | 202 of 249 and 110 of 145 |
| Eighth prose set (verse and technical books) | `execution/src/test/resources/prose_benchmark_eighth.txt` | 47 sentences: 210 words, 95 kārakas | 210 and 91 | 195 of 210 and 80 of 97 |
| Ninth prose set (court, kitchen, road, stage and school) | `execution/src/test/resources/prose_benchmark_ninth.txt` | 51 sentences: 194 words, 119 kārakas | 194 and 119 | 171 of 193 and 103 of 120 |
| Tenth prose set (four longer passages) | `execution/src/test/resources/prose_benchmark_tenth.txt` | 48 sentences: 277 words, 138 kārakas | 271 and 132 | 220 of 277 and 112 of 138 |
| The Kāśikā's sentences on case and relation | `execution/src/test/resources/kashika_sentences.txt` | 53 sentences | 53 | 22 of 52 |
| The Kāśikā's examples on sandhi, ṣatva and ṇatva | `derivation/src/test/resources/form-benchmark/kashika_sandhi.txt` | 313 rows | 313 | not kept |
| The Kāśikā's examples of verbs, kṛt words and taddhitas | `derivation/src/test/resources/form-benchmark/kashika_forms.txt` | 1,797 rows | 1,797 | not kept, but 48 of 77 for the sūtras noted as done in part and 99 of 123 for the vārttikas no test had used |

The first runs are not a pure measure of the engine: some of those misses were mistakes in the data. Those were corrected only where a sūtra decides the matter:

- लम्भनीय and not लभनीय (7.1.64), गामक and not गमक (गम् is not उदात्तोपदेश, 7.3.34);
- पुंभ्याम् and संभूय beside पुम्भ्याम् and सम्भूय (8.4.59);
- निज्भ्याम् beside निड्भ्याम् (both in the Siddhāntakaumudī);
- roots that share a name are given by their number (हा, व्रश्च्, शंस्);
- अच्छिद्यत and not अछिद्यत (6.1.73), मानव्य and not मानव for a later descendant of मनु (4.1.105), अश्विक and not आश्विक (4.4.10);
- सुवर्णमय beside सौवर्ण (4.3.143), and मारीचि beside मारीच, since मरीचि stands in the बाह्वादि list while the Kāśikā on 4.1.122 has मारीच;
- चञ्चुरिता and not चञ्चूरिता (8.2.77);
- ग्रैष्म as well as ग्रैष्मक (4.3.46), मौद्ग only where food is meant (4.3.143), अपान्नप्त्रिय (8.4.58);
- यौवनक beside यौवन (5.1.133), हैमन beside हैमन्त in every sense (4.3.22), श्यैनम्पात as well as श्यैनंपात (8.4.58);
- शत्रुघ्न and not शत्रुघ्ण (8.4.22), which two older tests had wrong.

Many first misses among the taddhitas and compounds were rows that did not state what the speaker has to: that दन्त is a part of the body, that विनता ends in टाप्, or
that जल is neuter. The rows state it now.

Some rows were wrong and were changed where a sūtra says so. The larger changes:

- 24 rows with a causative in the ātmanepada went from `verbs.txt`: 1.3.86 and 1.3.87 allow those roots the parasmaipada only;
- गुण्य beside गुणवत् (5.2.120, vārttika), देवकीय beside दैव (4.2.138, vārttika) and पश्चिम beside पाश्चात्त्य (4.3.23, vārttika);
- उत्साहवल beside उत्साहवत् and उत्साहिन् (5.2.112, vārttika);
- धृष्ट needs the sense of boldness to go without इट् (7.2.19), else धर्षित;
- the singular बदरामलकम् only when there are many of each fruit (2.4.12, vārttika), which one older test had left out.

The rows of `KrtSensesTest` and `AngaFormsTest` list all the forms. Where the engine gave an option that the row lacked and a sūtra allows it, the row was extended, so those two show that the
rules act as the Kāśikā says and are weaker evidence than forms written blind.

## Ordinary prose

The other parts take the words the rules are taught with. `prose_benchmark.txt` takes sentences of simple stories, in the manner of the Hitopadeśa, the Pañcatantra and the epics, put down from memory. Words and kārakas
were written before the engine saw them. The first run had 502 of 577 words and 274 of 343 kārakas right. Correcting mistakes in the data alone gave 535 of 573 and 288 of 340; the rest were faults of the engine.
The last two, लोभेन पङ्के अपतत् (a reason and no means) and गजः शुण्डया वृक्षम् उन्मूलयति (a limb and no agent), have been put right since.

The engine was corrected after these sentences were seen, so the present figures say what has been fixed, not how new prose would fare. The first run is the better guide to that.

`prose_benchmark_fresh.txt` is a second set of 101 sentences, written after the first set had been used up for corrections. Its first run had 344 of 394 words and 198 of 243 kārakas right: that is how new prose fared on
2026-12-30, and after corrections it is 396 of 396 and 243 of 243. The three sentences left open at first were put right later:

- यः परिश्रमम् करोति सः सुखम् लभते: two finite verbs joined only by यद् and तद् are now read as one sentence;
- कुक्कुरः अपरिचितम् जनम् भषति: भष् now takes the one barked at as its object;
- विद्यया विना मनुष्यः पशुना समः अस्ति: which instrumental goes with विना and which with समः is settled by the word beside each.

`prose_benchmark_third.txt` is a third set, written on the same day before the engine was run on any of it: relative clauses, participles, gerunds, infinitives, causatives, passives, questions and daily talk. Its first run had
382 of 397 words (96%) and 189 of 219 kārakas (86%) right. After corrections to the engine and to six rows of the data it is 397 of 397 and 219 of 219. In पठितुं पाठशालां गच्छति the school is where one goes, since the Amarakośa names it a place.

`prose_benchmark_fourth.txt` is a fourth set of 67 sentences, chosen to be harder: several gerunds and participles in one sentence, the word order of verse, comparisons, passives. Its first run had 274 of 294 words (93%)
and 141 of 167 kārakas (84%) right. After corrections to the engine and to six rows of the data it is 294 of 294 and 161 of 166. Left open is

an accusative that two actions could take (पठन् … वचनं शृणोति, त्वां द्रष्टुम् आगतः), where the engine shows both readings and does not choose.

`prose_benchmark_fifth.txt` is of another kind: the prose of the śāstras (grammar, logic, medicine, law) and talk between teacher and pupil. Its first run had 171 of 230 words (74%) and 83 of 118 kārakas (70%) right,
**and that is the figure to go by for prose of a new kind**. About half of the misses were rows not written as the language writes them (विधिलिङ् for लिङ्, a root that several gaṇas share). The rest were faults of the
engine, since put right: the vocative said without its own form (भगवन्), इति and हे left out of the words, प्रणिनाय without its ण (8.4.14), objects joined by च, two joined subjects of a कृत्य (माता पिता च पूजनीयौ),
a participle written before its noun or after it (गुरुणा शिष्यः पृष्टः तूष्णीम् अतिष्ठत्), and adjectives such as हित, स्पष्ट and all in तरप् and तमप्. It is now 231 of 231 and 119 of 119. Left open at first, and settled since:

- अन्नात् प्राणः भवति: 1.4.30 holds if भू means being born, which only the sense tells;
- दण्डेन चक्रं भ्रमयति: भ्रमुँ is in two gaṇas, with an object and without;
- भ्यस् beside हित and पर, where the engine leaves the case open;
- त्वत् विद्यां लब्धुम् इच्छामि: the ablative that goes with an infinitive;
- अल्पाक्षर, a word of the grammarians, which the engine takes for a noun.

`prose_benchmark_sixth.txt` is a sixth set of 68 sentences: daily talk, birds and craftsmen, more words of the Uṇādipāṭha. Its first run had 229 of 246 words (93%) and 144 of 158 kārakas (91%) right. Six rows were not
written as the language writes them or left out a second right form, and the header of the file names them. The faults of the engine, since put right, were उद्डीयते for उड्डीयते (8.4.41), पूर्वस्मिन् for पूर्वस्याम्
beside a word for a quarter, a hammer taken for the doer of ताडयति, and the one left or drawn from in नीडेभ्यः उड्डीयन्ते and पुष्पेभ्यः मधु सञ्चिन्वन्ति. It is now 246 of 246 and 158 of 158.

`prose_benchmark_seventh.txt` is a seventh set of 52 sentences: letters, and one longer story told through. Its first run had 202 of 249 words (81%) and 110 of 145 kārakas (76%) right, the lowest since the fifth, because one word that
is not read loses its whole sentence. Four rows were corrected, and the header names them. The faults of the engine, since put right, were indeclinables it did not know (प्रतिदिनम्, चित्, कुतस्), नवम् read as nine, `यदि … तदा`, an
ātmanepada verb in a यद् clause, and the kārakas of telling, writing, sending and giving out of something. After वद् a short list
of words such as सत्य and कथा says what is told, which is a judgement and not a rule. It is now 250 of 250 and 144 of 145. One is left open: in नौभिः वस्त्राणि आनीयन्ताम् the words do not say whether the boats are the means or the doers.

`prose_benchmark_eighth.txt` is an eighth set of 47 sentences of a new kind: verse, whose words stand in no set order, and the language of medicine, astronomy, measuring and building. Its first run had 195 of 210 words (93%) and 80 of
97 kārakas (82%) right. Six rows were corrected, and the header names them. The faults of the engine, since put right, were three or more objects said without च, a locative beside a causative whose root is one of several of that
name, the active क्त of 3.4.72 with an object (देहम् आश्रितः), and the gender of सर्वे, भद्राणि, अपराणि and अन्यानि. It is now 210 of 210 and 91 of 95: nine is written `नवन्`, so नवानि can be new ones. Four kārakas
are left open. In क्षीरेण सिक्तम्, गुणनेन लभ्यते, छायया ज्ञायते, ताम्रेण निर्मीयते a passive does not say whether its instrumental is the doer or the means, and the engine takes the doer. That milk does nothing itself is known of the world. `करण` after the word says it.

`prose_benchmark_ninth.txt` is a ninth set of 51 sentences: the court and the state, the kitchen, the road, the stage, the sick-room and the school, with verbs made of nouns among them. Its first run had 171 of 193 words (89%)
and 103 of 120 kārakas (86%) right. Rows were corrected where the Dhātupāṭha or a sūtra decides, and the header names them. The faults of the engine, since put right, were `किन्तु` between two sentences, what is taken with
अप and हृ or what one is freed from (गृहात् अपाहरत्, व्याधेः विमुच्यते), the place with निषीदति, the dative plural with स्पृह, the gender of स्वानि and पङ्किलाः, an object after सूर्ये अस्तं गते, and वर्षासु read as the group
among which and not as when. One kāraka is no longer asked: दुःखेन पीड्यन्ते does not say whether grief is the doer or the means.

`prose_benchmark_tenth.txt` is a tenth set of 48 sentences in four passages, each told through with its pronouns, relative clauses and absolutives: the mongoose, the elephants and the hares, the teacher and his pupils, and the farmer's day.
Its first run had 220 of 277 words (79%) and 112 of 138 kārakas (81%) right. A sentence that is not read at all counts every word as wrong, and seven sentences were not. Four rows were corrected, and the header names them. The faults of the engine,
since put right, were `ततः` at the head of a sentence, `यतः` between two, उपरि, a time or an adverb after यः taken for a list, यावत् and तावत् left out of what is said, सर्व after its noun, अन्य before one, what a participle with अस् has of its
own, `इषँ + णिच्` read as the root of wishing, and अध्यैयत. It is now 271 of 277 and 132 of 138. Three sentences are left open: a program refuses इव (§19.4), so पुत्रम् इव is not read; विद्यां लब्धुम् आगताः has one accusative and two actions
that could take it; and in गजैः शशकाः हताः the elephants may be the doers or the means.

`kashika_sentences.txt` has the sentences the Kāśikā gives under the sūtras and vārttikas of 2.3 and 1.4, with the kāraka of a word or the sūtra of its case. It tests rules on a sentence, which a table of words cannot.

## Which sūtras the tests use

Each sūtra that changed something while the tests ran was written down. Of the 3,983 sūtras, 704 recorded no action, and 79 of those were named in no test either. The 704 are for the most part definitions, headings and rules of
reading, which do their work through other sūtras and make no change of their own. The 79 were read one by one, and nearly all with an example in the Kāśikā now have it in a table under their number: the definitions of 1.1 and 1.4, the
tenses of 3.3.135–3.3.138, the accents of 6.1.175, 6.1.182 and 6.1.183, the case not kept in 6.3.19 and 6.3.20, and the feminines of 6.3.37–6.3.41, where the engine was found to be wrong before पाश and कल्प (माथुरीपाशा came out
as माथुरपाशा) and was put right. What is left are headings and remarks without an example (1.2.53–1.2.57, 1.4.56, 2.1.1, 3.1.92, 3.4.1), 3.3.141, which governs the sūtras after it, and 6.3.55, whose पच्छस् stands in the
taddhita table without the number.

## How it is run

```
./gradlew :derivation:test --tests "*FormBenchmarkTest"
./gradlew :execution:test --tests "*PvmFormBenchmarkTest" --tests "*ProseBenchmarkTest"
```

They are ordinary tests, so a form that goes wrong fails the suite. With `PANINI_FORM_REPORT` set to a file name, the first also writes each part's wrong forms to files with that name.

## Rules for the data

- Write the form from a grammar. Never copy what the engine gives.
- `&` separates forms that must all come out, `/` forms that are all right, `-` marks a form that does not exist. The benchmark asks only for the engine's first form; it does not check that every optional form is given.
- When the engine and the data differ, the Kāśikā decides which one is changed.

## What it does not cover

Eleven compounds are declined in every case, and the others are asked only in the nominative. Accents are asked of 28 rows of
taddhitas and 24 of compounds. Most of the rows for a taddhita rule are the Kāśikā's own examples of it, so they show that the rule is there, and not how far it carries. Outside the prose part the words are those the rules are taught with, and in 755 sentences of prose there is much that does not occur; other words may still go wrong.
