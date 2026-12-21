# Changelog

Changes to the PVM language and its tools, newest first. Each entry names the forms a program can now write; the
[language reference](docs/reference/language/README.md) gives each one exactly.

## 0.3.0 — 2026-12-21

- **चुरादि roots without णिच्:** the Dhātupāṭha's gaṇasūtras आस्वदः सकर्मकात् and आधृषाद्वा let the roots from ग्रस् to
  धृष् (10.0279–10.0388) also be conjugated like भ्वादि roots, so their tables list both forms: बर्हयति and बर्हति,
  वारयते and वरते, युयोज beside योजयाञ्चकार, अधावीत् beside अदूधवत्. वृञ्, धूञ्, अर्द, वद and मृष् take both padas then; the
  rest take the parasmaipada.
- **जुगुप्सते, तितिक्षते, चिकित्सति** (3.1.5) and **मीमांसते, बीभत्सते, दीदांसते, शीशांसते** (3.1.6, new): these roots take
  सन् in the senses the Kāśikā names (blaming, forbearing, treating a disease; inquiring, loathing, straightening,
  sharpening), stated with `NINDA`, `KSHAMA`, `VYADHIPRATIKARA`, `JIJNASA`, `VAIRUPYA`, `ARJAVA` and `NISHANA`. That सन् is
  not ārdhadhātuka (Kāśikā on 3.1.7), so it takes no इट्: जुगुप्सिता, अजुगुप्सिष्ट.
- **जीवतात्** (7.1.35, new): with a stated blessing (`ASHIH`), the लोट् endings तु and हि may be replaced by तातङ्:
  भवतात् beside भवतु and भव; being ङित् it takes no guṇa or ईट् (स्तुतात्, ब्रूतात्).
- **Desiderative and intensive stems in the ārdhadhātuka lakāras** corrected: बुभूषिता (was बिभविषता), अबुभूषीत् (was
  अबुभूषत्), तुतुत्सिता, अजिघत्सीत्, बोभूयिता, अबोभूयिष्ट. The इट् of तासि, स्य and सिच् now goes after the सन् or यङ्
  stem, whose अ 6.4.48 drops; 2.4.77, 3.1.55 and the सिच् vṛddhi of 7.2.1 look at the stem, not the root inside it; and
  the new 1.2.10 हलन्ताच्च makes the सन् after तुद्, भिद् and बुध् kit.
- **Causative and passive tables:** `cli --verb-table <root> all --nic` prints the causative, `--karmani` the passive. Checked
  against published tables for a sample of 414 roots, which turned up and fixed:
  - the causative āśīrliṅ (भावयिषीष्ट, क्षमयिषीष्ट; was *भाविषीष्ट), whose stem now always takes इट्;
  - the मित् roots of the Dhātupāṭha's gaṇasūtras: दलिवलिस्खलिरणिध्वनित्रपिक्षपयश्च (क्षपयति, दलयति), ग्लास्नावनुवमां च
    and ज्वलह्वलह्मलनमामनुपसर्गाद्वा with both forms (ज्वलयति, ज्वालयति), स्मरयति and नरयति; णटँ नृत्तौ is not मित् (नाटयति),
    nor the फणादि स्वन् (स्वानयति);
  - 7.4.4 (new) अपीप्यत्, 7.4.5 (new) अतिष्ठिपत्, 7.4.6 (new) अजिघ्रिपत् or अजिघ्रपत्;
  - गापयन्ति and गापयेते (the rules for गा + शप् no longer reach its causative), अद्वेषयन् (3.4.112 only for द्विष् itself);
  - the passive: भूयै, क्षीयै (3.4.92 with यक्), पाविता (the चिण्वद् vṛddhi), no चिण्वद् forms in विधिलिङ् (*भावीयेत), अक्षमि
    and अकामि (7.3.34 by the udātta upadeśa, with the vārttika for कम् and वम्), and क्रन्ता, क्रंस्यते (7.2.36, new).
- **कल्पयति** (8.2.18): the लत्व of कृप् now reaches the चुरादि कृप् too, as the Kāśikā's कृपेर्धातोः says (was कर्पयति).
- **SandhiKosh with alternatives:** branches that have reached the same last word, earlier sounds and hiatus are now
  merged, so कुतः इति अतः इति अतः आह (18 readings) and किम् ततः ततः ततः ततः इति (32) no longer run past the limit of 4,096.
- **Dividing a list** (§7.18): `सूची + अम् त्रि + धा वि + भज् + लोट् + सिप्` (सूचीं त्रिधा विभज) makes three parts, and
  `सूची + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप्` (सूचीं द्विशः विभज) makes groups of two. The result is a list of
  lists. The engine gains 5.4.43 संख्यैकवचनाच्च वीप्सायाम्, so द्विशः, त्रिशः and पञ्चशः are derived.
- **Fixed:** `त्रि + धा` was read as a repetition count, so an action with it ran three times. Only `कृत्वसुच्` and
  `सुच्` count repetitions now.
- **One sentence at a time** (§14): `cli` or `cli --repl` keeps names and procedures between entries, waits for the
  `॥` that ends a procedure, and shows each entry's result. The old prompt failed on a procedure.
- **A range is a list of its numbers** (§8.1) for counting, summing, sorting, dividing and taking a member:
  `सीमा + अम् गण् + णिच् + लोट् + सिप्` counts a declared range. Printing it still shows the range.
- **Joining a list of words** (§7): `पद + अम् सम् + डुधाञ् + लोट् + सिप्` joins each word to the next by sandhi, as
  coordinated words already were; `[राम, अवतार]` gives रामावतार.
- **Formatter** (§14): `cli --format file.pvm|directory`, and `--check` for CI.
- **Perfect participles**: a stem may be written with `क्वसुँ` (3.2.107), in any case and gender: `गम् + क्वसुँ + टा` is जग्मुषा,
  `गम् + क्वसुँ + सुँ` of a woman जग्मुषी. `क्तवतुँ` stems now form their feminine too (कृतवती).
- **Verb forms corrected** in readable output, following the Kāśikā: श्वसिति (was श्वस्ति), रोदिति,
  जाग्रति, मिमीते, नेनेक्ति, बबन्धिम, पेचिथ, जग्लौ, सस्मरतुः and many more. अस्, ब्रू and चक्ष् take भू, वच् and ख्या where the grammar asks for it
  (भविष्यति, वक्ष्यति, ख्यास्यति).
- **All ten lakāras checked**, for every root, against published verb tables, and the differences traced to their sūtras: शृणोति (was श्रवति), हिनस्ति (was हिनंस्ति), शेरते,
  पाति (was पिबति), ऋच्छति, गोपायति, कामयते, अवोचत्, अख्यत्, आस्ताम्, एधि, शाधि, पुनातु, चराणि, एधिषीयास्ताम्, म्रियते, मार्ष्टि, भङ्क्तः, तृणेढि, श्यति, यच्छति, अकुटीत्, आर्चिचत्, कीर्तयति, रजति, ईशिषे. Optional forms the grammar allows are
  listed beside them: वेद, स्तवीति, क्राम्यति, अभिदत्, नर्त्स्यति, एष्टा.
- **Verb tables:** `cli --verb-table <dhatu> [lakara|all] [--json]` prints a root's paradigm with every optional form and its accent, and the
  [verb tables](docs/reference/verb-tables.md) page shows the sūtras behind each form.
- **Documentation website:** `mkdocs.yml` and a GitHub Pages workflow build the site from `docs/`.
- The further-forms and the input, conditions and loops reference pages declare what their examples assume, and
  every example there runs; seven examples that need input, a file, or context only a loop gives are named as such.

## 0.2.0 — 2026-12-14

Everything since 0.1.1 (2026-10-29).

### 2026-12-14

- **Documentation** rearranged by purpose: [Learn PVM](docs/learn/README.md), [how-to pages](docs/how-to/README.md),
  the [language reference](docs/reference/language/README.md) split into pages by section, the
  [error codes](docs/reference/error-codes.md), [explanation](docs/explanation/README.md) and
  [internals](docs/internals/README.md). `DocumentationTest` runs every tutorial and how-to program and checks its
  shown output, parses every reference example, runs the 28 that show their output and every example on the
  collection, iteration and further-forms pages after the setup those pages show, and checks links, section
  references and error codes.
- A measure conversion (§19.11) or a pairs sentence (§19.15) may go on with `ततः`; before, each had to stand alone.
- `cli --explain CODE` prints an error code's meaning and section; error messages name it.
- Sets with ऋते and अन्य (§19.13); `न` may deny a `यद्` clause.
- Prohibitions with मा and लुङ्, checked after each sentence and in procedures; `PROHIBITED` (§19.14).
- Every pair of members with `वि + अति` (§19.15); the comparative of two with `तरप्` and `ईयसुन्` (§19.12).
- `cli --trace`, `cli --lsp`, and the standard library files `गणित` and `सूची` (§13).
- Imports (`… + ङसिँ … आङ् + णीञ्`), measure conversion and the Amarakośa's time measures (§19.11).
- Compounds of procedures: tatpuruṣa chains, dvandva, bahuvrīhi names (§19.10); deferred procedure calls (§19.3);
  addressing several parts (§19.9); search over several collections (§19.7); a failed trial restores the state in
  the compiler too (§19.5).

### 2026-12-12 to 2026-12-13

- Blocks, self-tests with `भवेत्` and `cli --test`, value phrases, natural updates, ranges as lists, questions,
  fractions, divisibility, paired placing and kośa questions; in-memory sessions.

### 2026-10-29 to 2026-12-11

See `git log` for details: documents, substring search, compiled input, liṭ and āśīrliṅ,
aorists, negative numbers, kośas, sorting by key, procedure callbacks and the algorithm examples.
