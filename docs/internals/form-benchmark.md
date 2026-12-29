# The form benchmark

Whole declensions and conjugations of common words, with the right forms written from the grammars. The forms never come from the engine, so a wrong rule shows up as a wrong form.

| Part | File | Size | Right (2026-12-29) | First run |
| --- | --- | --- | --- | --- |
| Nouns, pronouns, numerals | `derivation/src/test/resources/form-benchmark/nouns.txt` | 5,244 forms of 252 declensions | 5,244 | 4,051 of 4,213, then 986 of 1,031 added |
| Verbs in ten lakāras, causatives, passives, desideratives, intensives | `derivation/src/test/resources/form-benchmark/verbs.txt` | 32,929 forms | 32,929 | 17,512 of 17,683, then 8,865 of 8,964 added; every wrong one of the last 702 rows was a mistake in the row |
| Kṛdantas | `derivation/src/test/resources/form-benchmark/krdantas.txt` | 434 words | 434 | 425 |
| Taddhitas | `derivation/src/test/resources/form-benchmark/taddhitas.txt` | 1,104 rows, 1,373 checks | 1,373 | 103 of the first 137, then 354 of 466, 707 of 731 and 1,243 of 1,344 |
| Compounds | `derivation/src/test/resources/form-benchmark/samasas.txt` | 284 rows, 434 checks | 434 | 78 of the first 105, then 387 of 435 |
| Accents of verbs, nouns, kṛdantas, taddhitas and compounds | `derivation/src/test/resources/form-benchmark/accents.txt` | 1,049 words | 1,049 | 992 of 997, then 1,040 of 1,049 |
| PVM words and sentences | `execution/src/test/resources/pvm_form_benchmark.txt` | 134 | 134 | 128 |
| Prose | `execution/src/test/resources/prose_benchmark.txt` | 160 sentences: 573 words, 340 kārakas | 572 and 338 | 502 of 577 and 274 of 343 |

The first runs are not a pure measure of the engine: some of those misses were mistakes in the data. Those were corrected only where a sūtra decides the matter:

- लम्भनीय and not लभनीय (7.1.64), गामक and not गमक (गम् is not उदात्तोपदेश, 7.3.34);
- पुंभ्याम् and संभूय beside पुम्भ्याम् and सम्भूय (8.4.59);
- निज्भ्याम् beside निड्भ्याम् (both in the Siddhāntakaumudī);
- roots that share a name are given by their number (हा, व्रश्च्, शंस्);
- अच्छिद्यत and not अछिद्यत (6.1.73), मानव्य and not मानव for a later descendant of मनु (4.1.105), अश्विक and not आश्विक (4.4.10);
- सुवर्णमय beside सौवर्ण (4.3.143), and मारीचि beside मारीच, since मरीचि stands in the बाह्वादि list while the Kāśikā on 4.1.122 has मारीच;
- चञ्चुरिता and not चञ्चूरिता (8.2.77);
- ग्रैष्म as well as ग्रैष्मक (4.3.46), मौद्ग only where food is meant (4.3.143), अपान्नप्त्रिय (8.4.58);
- शत्रुघ्न and not शत्रुघ्ण (8.4.22), which two older tests had wrong.

Many first misses among the taddhitas and compounds were rows that did not state what the speaker has to: that दन्त is a part of the body, that विनता ends in टाप्, or
that जल is neuter. The rows state it now.

## Ordinary prose

The other parts take the words the rules are taught with. `prose_benchmark.txt` takes sentences of simple stories, in the manner of the Hitopadeśa, the Pañcatantra and the epics, put down from memory. Words and kārakas
were written before the engine saw them. The first run had 502 of 577 words and 274 of 343 kārakas right. Correcting mistakes in the data alone gave 535 of 573 and 288 of 340; the rest were faults of the engine. Three
rows are left open:

- सूर्यः पूर्वस्याम् दिशि उदेति: the engine gives पूर्वायाम्, for the source does not say that पूर्व is a pronoun there, as it is of a direction (1.1.34);
- लोभेन पङ्के अपतत्: लोभ is a cause (2.3.23) and no kāraka, and the engine takes it for the instrument;
- गजः शुण्डया वृक्षम् उन्मूलयति: the engine takes the trunk for the agent of the causative, and not for the instrument.

The engine was corrected after these sentences were seen, so the present figures say what has been fixed, not how new prose would fare. The first run is the better guide to that.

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
taddhitas and 24 of compounds. Outside the prose part the words are those the rules are taught with, and in 160 sentences of prose there is much that does not occur; other words may still go wrong.
