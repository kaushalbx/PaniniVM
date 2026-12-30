# The form benchmark

Whole declensions and conjugations of common words, with the right forms written from the grammars. The forms never come from the engine, so a wrong rule shows up as a wrong form.

| Part | File | Size | Right (2026-12-30) | First run |
| --- | --- | --- | --- | --- |
| Nouns, pronouns, numerals | `derivation/src/test/resources/form-benchmark/nouns.txt` | 5,328 forms of 256 declensions | 5,328 | 4,051 of 4,213, then 986 of 1,031 added |
| Verbs in ten lakāras, causatives, passives, desideratives, intensives | `derivation/src/test/resources/form-benchmark/verbs.txt` | 32,713 forms | 32,713 | 17,512 of 17,683, then 8,865 of 8,964 added; every wrong one of the last 702 rows was a mistake in the row |
| Kṛdantas | `derivation/src/test/resources/form-benchmark/krdantas.txt` | 434 words | 434 | 425 |
| Taddhitas | `derivation/src/test/resources/form-benchmark/taddhitas.txt` | 1,956 rows, 2,609 checks | 2,609 | 103 of the first 137, then 354 of 466, 707 of 731, 1,243 of 1,344 and 1,907 of 1,999 |
| Feminines of 4.1.3–4.1.81 | `derivation/src/test/resources/form-benchmark/feminines.txt` | 306 rows | 306 | 265 |
| Compounds | `derivation/src/test/resources/form-benchmark/samasas.txt` | 536 rows, 744 checks | 744 | 78 of the first 105, then 387 of 435 |
| Accents of verbs, nouns, kṛdantas, taddhitas and compounds | `derivation/src/test/resources/form-benchmark/accents.txt` | 1,049 words | 1,049 | 992 of 997, then 1,040 of 1,049 |
| Which pada a verb takes (1.3.12–1.3.93) | `derivation/src/test/resources/form-benchmark/padas.txt` | 177 rows | 177 | not kept |
| Vedic verbs | `derivation/src/test/resources/form-benchmark/vedic.txt` | 17 rows, 26 checks | 26 | not kept |
| Kṛt words by sense, with the sūtra that gives each | `KrtSensesTest` | 1,037 rows | 1,037 | not kept |
| Forms by the sūtra that makes them (1.2, 5.2, 6.4, 7.1–7.3) | `AngaFormsTest` | 400 rows | 400 | not kept |
| PVM words and sentences | `execution/src/test/resources/pvm_form_benchmark.txt` | 134 | 134 | 128 |
| Prose | `execution/src/test/resources/prose_benchmark.txt` | 160 sentences: 573 words, 340 kārakas | 572 and 338 | 502 of 577 and 274 of 343 |
| Fresh prose | `execution/src/test/resources/prose_benchmark_fresh.txt` | 101 sentences: 396 words, 243 kārakas | 396 and 243 | 344 of 394 and 198 of 243 |
| Third prose set | `execution/src/test/resources/prose_benchmark_third.txt` | 99 sentences: 397 words, 219 kārakas | 393 and 217 | 382 of 397 and 189 of 219 |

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
- उत्साहवल beside उत्साहवत् and उत्साहिन् (5.2.112, vārttika);
- धृष्ट needs the sense of boldness to go without इट् (7.2.19), else धर्षित;
- the singular बदरामलकम् only when there are many of each fruit (2.4.12, vārttika), which one older test had left out.

The rows of `KrtSensesTest` and `AngaFormsTest` list all the forms. Where the engine gave an option that the row lacked and a sūtra allows it, the row was extended, so those two show that the
rules act as the Kāśikā says and are weaker evidence than forms written blind.

## Ordinary prose

The other parts take the words the rules are taught with. `prose_benchmark.txt` takes sentences of simple stories, in the manner of the Hitopadeśa, the Pañcatantra and the epics, put down from memory. Words and kārakas
were written before the engine saw them. The first run had 502 of 577 words and 274 of 343 kārakas right. Correcting mistakes in the data alone gave 535 of 573 and 288 of 340; the rest were faults of the engine. Three
rows are left open:

- सूर्यः पूर्वस्याम् दिशि उदेति: the engine gives पूर्वायाम्, for the source does not say that पूर्व is a pronoun there, as it is of a direction (1.1.34);
- लोभेन पङ्के अपतत्: लोभ is a cause (2.3.23) and no kāraka, and the engine takes it for the instrument;
- गजः शुण्डया वृक्षम् उन्मूलयति: the engine takes the trunk for the agent of the causative, and not for the instrument.

The engine was corrected after these sentences were seen, so the present figures say what has been fixed, not how new prose would fare. The first run is the better guide to that.

`prose_benchmark_fresh.txt` is a second set of 101 sentences, written after the first set had been used up for corrections. Its first run had 344 of 394 words and 198 of 243 kārakas right: that is how new prose fared on
2026-12-30, and after corrections it is 396 of 396 and 243 of 243. The three sentences left open at first were put right later:

- यः परिश्रमम् करोति सः सुखम् लभते: two finite verbs joined only by यद् and तद् are now read as one sentence;
- कुक्कुरः अपरिचितम् जनम् भषति: भष् now takes the one barked at as its object;
- विद्यया विना मनुष्यः पशुना समः अस्ति: which instrumental goes with विना and which with समः is settled by the word beside each.

`prose_benchmark_third.txt` is a third set, written on the same day before the engine was run on any of it: relative clauses, participles, gerunds, infinitives, causatives, passives, questions and daily talk. Its first run had
382 of 397 words (96%) and 189 of 219 kārakas (86%) right, and that is the figure to go by for new prose now. After corrections to the engine and to six rows of the data it is 393 of 397 and 217 of 219. Left open are
पूर्वस्याम् and लोभेन as above, an एव that is dropped from the words of a statement, and पठितुं पाठशालां गच्छति.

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
taddhitas and 24 of compounds. Most of the rows for a taddhita rule are the Kāśikā's own examples of it, so they show that the rule is there, and not how far it carries. Outside the prose part the words are those the rules are taught with, and in 261 sentences of prose there is much that does not occur; other words may still go wrong.
