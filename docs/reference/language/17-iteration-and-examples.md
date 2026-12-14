<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§17–18). -->
# Collection iteration and worked examples

Examples on this page that use a name without declaring it assume these, and their shown output is checked with them:

```pvm setup
एक + सुँ द्वि + औ इति वामसूची + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
त्रि + जस् चतुर् + जस् इति दक्षिणसूची + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
त्रि + जस् अष्टन् + जस् एक + सुँ षष् + जस् इति सूची + सुँ असँ + लट् + तिप् ।
```

[Language reference](README.md) · [Error codes](../error-codes.md)

## 17. Collection iteration

Distributive `प्रति` runs the body once per member:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
सूची + ङस् सदस्य + अम् प्रति सदस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
एक
द्वि
त्रि
```

The genitive names the list, and the accusative before `प्रति` names the member.
The body is the rest of the sentence; it may contain clauses or chains, and the
next danda ends it.

- **Membership.** The list's membership is fixed on entry, and an empty list runs
  no body. An unselected branch does not iterate. Verbal prefix `प्रति + …` is
  unrelated.
- **Stopping.** Inside a loop, plain `स्था + लोट् + सिप्` (`तिष्ठ`) leaves the
  nearest loop; outside one it keeps its ordinary meaning. A procedure called
  inside a loop (including `यावत् … तावत्`) is inside it, so its `तिष्ठ` leaves
  that loop and ends the call. `वि + रम् + लोट् + सिप्`
  (`विरम`) ends the whole top-level script. See
  [foreach.pvm](../../../examples/control_flow/foreach.pvm).

**Position and neighbours.** Take the member with its position and neighbours as
a prior action:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम् तद् + ङस् क्रम + अम् च ग्रह् + क्त्वा
    क्रम + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
एकम्
द्वे
त्रीणि
चत्वारि
```

(`सूच्याः प्रत्येकं सदस्यं तस्य क्रमं च गृहीत्वा …`.) `तस्य` ties the position to
the member. The names are distinct and exist only in the body. `पूर्व` and
`उत्तर` add neighbours, and `क्रम` is optional:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम्
तद् + ङस् क्रम + अम्
तद् + ङस् पूर्व + अम्
तद् + ङस् उत्तर + अम् च
ग्रह् + क्त्वा
पूर्व + अम् उत्तर + अम् च मुद्र् + णिच् + लोट् + सिप् ।
```

```text
त्रि एक
अष्टन् षष्
```

- **Singular neighbours.** `पूर्व + अम्` and `उत्तर + अम्` are the adjacent member,
  so members without one are skipped (with both requested, only interior members
  run).
- **Plural neighbours.** `पूर्व + शस्` and `उत्तर + शस्` are all members before or
  after the current one, possibly none, so no member is skipped:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम्
तद् + ङस् क्रम + अम् तद् + ङस् उत्तर + शस् च ग्रह् + क्त्वा
उत्तर + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
[अष्टन्, एक, षष्]
[एक, षष्]
[षष्]
[]
```

- **Feminine members.** State the agreement in full; rendering keeps it
  (`सूच्याः प्रत्येकां सङ्ख्यां तस्याः उत्तराः च गृहीत्वा …`):

```pvm
सूची + ङस् प्रत्येक + टाप् + अम्
सङ्ख्या + अम्
तद् + टाप् + ङस् उत्तर + टाप् + शस् च
ग्रह् + क्त्वा
...
```

**Seeing updates.** Ordinary iteration reads from the entry snapshot. Add
`क्रमशः` after `गृहीत्वा` to re-read the current member and neighbours from the
list as earlier iterations updated it:

```pvm
सूची + ङस् प्रत्येक + अम् सदस्य + अम्
तद् + ङस् क्रम + अम् तद् + ङस् उत्तर + अम् च
ग्रह् + क्त्वा क्रमशः
...
```

The entry length still fixes the visited positions, so assigning a list of
another length is an error.

When the only aim is one action per member and neighbour pair, the `तदुत्तर`
sentence of §7.13 is shorter. Use `गृहीत्वा` when later sentences need the names.

**Two lists together.** Lists of equal length are visited member by member (1.3.10), each with its own name:

```pvm
वामसूची + ङस् दक्षिणसूची + ङस् च वाम + अम् दक्षिण + अम् च यथासङ्ख्यम् प्रति
    वाम + ङस् दक्षिण + ङस् च घात + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
त्रीणि
अष्ट
```

(`वामसूच्याः दक्षिणसूच्याः च वामं दक्षिणं च यथासङ्ख्यं प्रति …`.) Unequal lengths fail with `UNEQUAL_CORRESPONDENCE` before the
first member.

### 17.1 First-member reduction

`प्रथमम् आरभ्य` folds a non-empty list without a seed:

```pvm
सूची + ङस् प्रथम + अम् आरभ्य सञ्चित + अम् सदस्य + अम् प्रति
सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ।
```

The first member becomes `सञ्चित`, the traversal starts at the second, and each
body result becomes the next `सञ्चित`; the last one is the result. A one-member
list returns that member, and an empty list fails. It works for any reducer: sum,
product or maximum. See [`reduction.pvm`](../../../examples/collections/reduction.pvm).

### 17.2 Pronouns: तद्

Underived `तद्` refers to a compatible procedure participant or loop member; its
own ending gives its role in the clause:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।
सूची + ङस् मान + अम् प्रति तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
एक
द्वि
त्रि
```

At top level, `तद्` refers to a participant of the preceding sentence. When nothing
there agrees, the sentences before it are considered together: one agreeing
participant is taken up, and several are an ambiguity error, however recent. `फल`
and literal numerals provide no antecedent, and a procedure definition ends the
search:

```pvm
पञ्चन् + शस् सङ्ख्या + ङि स्था + णिच् + लोट् + सिप् ।
तद् + अम् एक + अम् च युज् + णिच् + क्त्वा तद् + ङि स्था + णिच् + लोट् + सिप् ।
```

(`पञ्च सङ्ख्यायां स्थापय । ताम् एकं च योजयित्वा तस्यां स्थापय ।`)

- **Resolution.** It uses number and established lexical gender, or explicit
  feminine derivation, never value type or recency. A missing, incomplete or
  ambiguous antecedent is an error. A name without lexical gender, such as
  `अङ्क`, must be repeated.
- **Live references.** The referent stays live: `तद् + ङे` assigns to it. A loop
  member's scope ends with the body, a genitive `तद्` may name the loop's own
  collection, and a procedure's pronouns never reach its caller.
- **Other pronouns.** Interrogatives, relatives and quantifiers are not
  antecedent lookups.

See [local_pronouns.pvm](../../../examples/control_flow/local_pronouns.pvm).

### 17.3 Worked algorithms

Each example uses only the general constructions above; none has a
sorting-specific action.

| Example | How it works |
|---|---|
| [`bubble_sort.pvm`](../../../examples/algorithms/bubble_sort.pvm) | One outer pass per member. An inner `क्रमशः` traversal exchanges out-of-order neighbours with `वि + नि + मेङ्`. |
| [`selection_sort.pvm`](../../../examples/algorithms/selection_sort.pvm) | The superlative `उत्तरेषु न्यूनतमः` (§9) finds the least following member, which is exchanged into place. |
| [`insertion_sort.pvm`](../../../examples/algorithms/insertion_sort.pvm) | A `क्रमशः` traversal calls a procedure that finds each member's place among the earlier ones (two clauses joined by `च`, §9.3) and moves it with `निस् + हृ` and `नि + क्षिप्`. Its procedures take no parameters, so their names are program state (§11.4). |
| [`merge_sort.pvm`](../../../examples/algorithms/merge_sort.pvm) | Splits at `मध्य` (`वि + भज्`), slices each half (§7.9), sorts both recursively and merges recursively by inserting the smaller head at `प्रथम + ङि`. Each call keeps its own values (§11.4). |
| [`quick_sort.pvm`](../../../examples/algorithms/quick_sort.pvm) | Removes the first member as `आधार` and partitions the rest with its procedure `लघु` (§7.6), which reads `आधार` from the calling procedure. It sorts both parts and joins them with `सम् + युज् + णिच्`. |
| [`heap_sort.pvm`](../../../examples/algorithms/heap_sort.pvm) | Builds a heap in place, then repeatedly exchanges the root with the heap's last member and sinks the new root `यावत् स्थिरः न अस्ति`. Each step is an `अथ … इति` block (§9.1.1), and members are compared where they stand (§7.16). |
| [`binary_search.pvm`](../../../examples/algorithms/binary_search.pvm) | Narrows `आदि`..`अन्त` on a sorted list, halving with `वि + भज्` (whole quotient). It prints the member at `आदि` if it matches, else `शून्य`. |
| [`prime_check.pvm`](../../../examples/algorithms/prime_check.pvm) | Trial division: a procedure takes `लक्ष्य` modulo each `भाजक` below it and counts the zero remainders, so `सत्यम्` means prime. |
| [`list_reverse.pvm`](../../../examples/algorithms/list_reverse.pvm) | Reverses with `प्रतिवर्तय`, then again by placing each member at `प्रथम + ङि` of an empty typed list. |
| [`stack.pvm`](../../../examples/algorithms/stack.pvm) | Pushes with `नि + क्षिप्` and pops with `निस् + हृ`, reading the popped value and the rest from the result record (§7.10.1). |
| [`palindrome.pvm`](../../../examples/algorithms/palindrome.pvm) | Takes each word's varṇas (§7.12.1), turns them back with `प्रतिवर्तय` and compares the two lists. |
| [`word_reverse.pvm`](../../../examples/algorithms/word_reverse.pvm) | Takes each word's varṇas, turns them back and joins them with `सन्धेहि` (§7.12.1). |
| [`vowel_count.pvm`](../../../examples/algorithms/vowel_count.pvm) | Keeps the varṇas in `अच्` (§7.12.2) with a procedure filter and counts them. |
| [`gcd.pvm`](../../../examples/algorithms/gcd.pvm) | Euclid's algorithm: a `यावत्` loop replaces the pair by the divisor and the remainder. |
| [`count_matching.pvm`](../../../examples/algorithms/count_matching.pvm) | Filters by evenness (§7.6), then counts the result (§7.8). |
| [`two_sum.pvm`](../../../examples/algorithms/two_sum.pvm) | Adds every unordered pair through `तदुत्तर` (§7.13). On a match, `मुद्रयित्वा विरम` prints the addition's remembered operands and stops. |
| [`meru_prastara.pvm`](../../../examples/algorithms/meru_prastara.pvm) | Piṅgala's Meru-prastāra: each row is one, the sum of every member with the one after it (a member taken with `तस्य उत्तरम्`, §7.13), and one again, so six rows print [1] to [1, 5, 10, 10, 5, 1]. |
| [`tower_of_hanoi.pvm`](../../../examples/algorithms/tower_of_hanoi.pvm) | A procedure with four numeric parameters calls itself for one disc fewer on each side of the move it prints. Each call keeps its own `अवर` (§11.4). |
| [`anagram.pvm`](../../../examples/algorithms/anagram.pvm) | Sorts each word's varṇas (§7.12.1, §7.5) in a procedure returning a list and compares the two results. |
| [`sieve_of_eratosthenes.pvm`](../../../examples/algorithms/sieve_of_eratosthenes.pvm) | A number not yet in `भाज्यराशि` is prime; its multiples from its square are then added there by an inner `यावत्` loop. Membership (`सूच्याम् अस्ति`) does the crossing-off test. |
| [`max_subarray.pvm`](../../../examples/algorithms/max_subarray.pvm) | Kadane's method over a list with debts (§4.1): each member either starts a new run or extends the last, whichever sum is larger, and the best sum is kept. −2, 1, −3, 4, −1, 2, 1, −5, 4 gives 6. |
| [`breadth_first_search.pvm`](../../../examples/algorithms/breadth_first_search.pvm) | The roads are a kośa of neighbour lists (§7.10.2). A queue takes from the front (`प्रथम + ङि` read, then removed) and adds at the back (`नि + क्षिप्`); `दृष्ट` keeps any place from being queued twice. From ग्राम it visits ग्राम, आश्रम, वन, समुद्र, नदी. |
| [`magic_square.pvm`](../../../examples/algorithms/magic_square.pvm) | A grid is a list of row lists. It sums each row (§7.14), each column (one place from every row) and both diagonals, then checks that the eight sums have one distinct member (§7.4). The Lo Shu square 2 7 6 / 9 5 1 / 4 3 8 is magic. |
| [`balanced_brackets.pvm`](../../../examples/algorithms/balanced_brackets.pvm) | A stack of bracket kinds, looked up in two kośas by the word read (§7.10.2). A closer must pop its own kind; the popped value and the rest are read from the result record inside a procedure. |

## 18. Complete example

[number_guessing_game.pvm](../../../projects/number-guessing-game/number_guessing_game.pvm)
is a complete interactive program. It uses a scoped range, random choice,
validated input, assignment, nested conditionals, a reusable attempt kriyā,
pipelines, a bounded loop with an exhaustion branch, and the automatic loop
result.
