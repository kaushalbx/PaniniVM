<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§7). -->
# Assignment and collection operations

Examples on this page that use a name without declaring it assume these, and their shown output is checked with them:

```pvm setup
कोश + ङस् अर्घ + ङि दशन् + शस् स्था + णिच् + क्त्वा आम्र + ङि स्था + णिच् + लोट् + सिप् ।
कोश + ङस् अर्घ + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा पनस + ङि स्था + णिच् + लोट् + सिप् ।
कोश + ङस् राम + ङि आम्र + अम् स्था + णिच् + क्त्वा गृह-कोश + ङि स्था + णिच् + लोट् + सिप् ।
आम्र + सुँ पनस + सुँ इति वस्तु + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
एक + सुँ द्वि + औ इति पूर्वसूची + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
त्रि + जस् चतुर् + जस् इति उत्तरसूची + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
पूर्वसूची + सुँ उत्तरसूची + सुँ इति सारणी + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
द्वि + औ पञ्चन् + जस् इति दत्तसूची + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
चतुर् + जस् सप्तन् + जस् द्वि + औ इति क्रम + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
अष्टन् + शस् लक्ष्य + ङि स्था + णिच् + लोट् + सिप् ।
त्रि + जस् अष्टन् + जस् एक + सुँ षष् + जस् इति सूची + सुँ असँ + लट् + तिप् ।
```

[Language reference](README.md) · [Error codes](../error-codes.md)

## 7. Assignment and collection operations

Causative `स्था` with a locative stores a value. Later sentences read it by name:

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा रहस्य + ङि स्था + णिच् + लोट् + सिप् ।
रहस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्च
```

Name a value only when several sentences need it; otherwise use `फल`, `ततः` or a
prior action.

**Reserved words.** A cardinal such as `शत` cannot name a stored value
(`RESERVED_NUMERAL_NAME`). An operator word (`मूल`, `पद`, `परिधि`, `क्षेत्रफल`,
`वर्ग`, `घन`) is a number only with its operand; alone it is an ordinary name.

**Compound names.** Join the members with `-`: `पूर्व-सङ्ख्या + ङि` renders
पूर्वसङ्ख्यायाम्. The compound takes its last member's gender (2.4.26
परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः), as the Liṅgānuśāsana assigns it. A one-word name is
a single undeclared stem, whose ending never makes it feminine, so `पूर्व-सङ्ख्या`
and `पूर्वसङ्ख्या` are different names.

#### 7.0.1 Letting a name be a value

`स्थापय` says a thing is put somewhere. Where nothing is being put anywhere, say what the name is, or how it changes:

| Write | Read |
|---|---|
| `अङ्क + सुँ पञ्चन् + जस् भू + लोट् + तिप्` | अङ्कः पञ्च भवतु (also `असँ + लोट् + तिप्`, अस्तु) |
| `अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप्` | अङ्कम् एकेन वर्धय |
| `अङ्क + ङसिँ एक + अम् अप + णीञ् + लोट् + सिप्` | अङ्कात् एकम् अपनय |

`भवतु` sets and `भवेत्` tests (§9.5). The name comes first, unless the other word is a numeral. Where
both words are names already set, only the order tells which one changes (`क + सुँ ख + सुँ भू + लोट् + तिप्` changes क); `ख + अम् क + ङि स्था + णिच् + लोट् + सिप्`
(खं के स्थापय) says it by the cases, and the editor offers that. Often no name is needed:
`फल` is the last result, `ततः` hands it on, and a value phrase (§7.16) is worked out where it stands.

### 7.1 Membership

The member is nominative and the collection locative ("two is in the list"):

```pvm
यदि द्वि + औ सूची + ङि असँ + लट् + तस्
    तर्हि सत्य + अम् सदस्यता + ङि स्था + णिच् + लोट् + सिप्
    अन्यथा असत्य + अम् सदस्यता + ङि स्था + णिच् + लोट् + सिप् ।
```

A standalone existential is an assertion; put it under `यदि` or `यावत्` to branch
on it. `सूची + ङि एक + सुँ भू + लिङ् + तिप्` (सूच्याम् एकं भवेत्) tests it (§9.5), and with `न` before
the verb tests that it is not there.

### 7.2 Quantified predicates

A genitive collection, a quantifier and a nominative member name test every
member. The member name is local to the predicate.

```pvm
# any: some member is greater than two
सूची + ङस् कश्चित् सदस्य + सुँ द्वि + भ्याम् अधिक + सुँ असँ + लट् + तिप् ।

# all: every member is greater than zero
सूची + ङस् एकैकः सदस्य + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् ।
```

Both short-circuit. On an empty collection `कश्चित्` is `असत्यम्` and `एकैकः`
is `सत्यम्`. Like every form that visits members (§7.6.1, §7.13, §17), this one takes a
list, a `गण` group, or a kośa, whose members are its keys; the predicate must yield typed
`सत्य`. Use locative membership for one known value, a quantifier for a
condition, and distributive `प्रति` (§17) when each member needs an action. See
`examples/collections/quantified_predicates.pvm`.

### 7.3 Grouping by key

`वि + भजँ` with an accusative source and a unary key operation in the instrumental:

```pvm
सूची + अम् यु + टा वि + भजँ + लोट् + सिप् ।
```

With evenness `यु`, `[1, 2, 3, 4, 2]` gives `[1, 3]` then `[2, 4, 2]`: classes
in first-seen key order, members in source order. The result is a list of `वर्ग`
records with `कुञ्जी` (the typed key) and `सदस्यसूची` (its members, keeping the
source constraint). The key must be unary and succeed for every member; the
first failure reports its position. See `examples/collections/group_by.pvm`.

When the members are kośas or records (§7.10.2) and no operation has the name, the instrumental is a key they
all hold, as in sorting (§7.5): `वस्तु + अम् मूल्य + टा वि + भजँ + लोट् + सिप्` (`वस्तूनि मूल्येन विभज`) makes one
class for each price. A key some member lacks is an error naming that member.

### 7.4 Distinct members

`वि + शिषॢँ` keeps the first member of each typed-equality class:

```pvm
सूची + अम् वि + शिषॢँ + लोट् + सिप् ।
```

`[1, 2, 1, 3, 2]` gives `[1, 2, 3]`. The number `2` and the word `"2"` are
different. See `examples/collections/distinct.pvm`.

### 7.5 Sorting

`अनु + क्रमुँ + णिच्` sorts ascending and `प्रति + क्रमुँ + णिच्` descending:

```pvm
सूची + अम् अनु + क्रमुँ + णिच् + लोट् + सिप् ।
सूची + अम् प्रति + क्रमुँ + णिच् + लोट् + सिप् ।
```

The sort is stable and keeps duplicates and the member type. Members must all be
of one comparable kind: cardinals, ordinals, rationals, words or truth values.
Mixed or structured members are rejected. Rationals compare exactly.

To sort by another rule, name the means in the instrumental (1.4.42 साधकतमं
करणम्): `सूची + अम् बृहत्तर + टा अनु + क्रमुँ + णिच् + लोट् + सिप्`
(`सूचीं बृहत्तरेण अनुक्रमय`). The means is an operation or procedure taking two
members and answering, as a truth value, whether the first comes first. The sort
is a stable merge sort over members of any kind; a non-truth answer is an error
naming both members. See `examples/collections/order_by_procedure.pvm`.

When the members are kośas or records (§7.10.2), the instrumental may instead name
a key they all hold: `वस्तु + अम् मूल्य + टा अनु + क्रमुँ + णिच् + लोट् + सिप्`
(`वस्तूनि मूल्येन अनुक्रमय`, "arrange the things by price") orders them by their
values under मूल्य, ascending and stably, as a plain sort orders those values. A
registered procedure of that name takes precedence; a key some member lacks is
an error. Coordinated instrumentals are keys in order, each later one breaking
the ties of those before it: `वस्तु + अम् मूल्य + टा भार + टा च अनु + क्रमुँ + णिच्
+ लोट् + सिप्` (`वस्तूनि मूल्येन भारेण च अनुक्रमय`, by price, then by weight).

With `प्रति` in place of `अनु`, the order by a procedure or by keys is reversed
(`वस्तूनि मूल्येन प्रतिक्रमय`, dearest first). The reverse order is stable too:
members the procedure or keys do not separate keep their written order. See
`examples/collections/kosha_collection.pvm`.

**Reversal.** `प्रति + वृताँ + णिच्` ("turn back") returns the members in reverse
order and keeps the member type: `सूची + अम् प्रति + वृताँ + णिच् + लोट् + सिप्`
(`सूचीं प्रतिवर्तय`).

### 7.6 Map, filter, partition, fold

```pvm
# map: double every member
सूची + अम् एधँ + टा सम् + यु + लोट् + सिप् ।

# filter: keep members for which यु (evenness) is true
सूची + अम् यु + टा वि + वृजीँ + लोट् + थास् ।

# partition: both sides
सूची + अम् यु + टा प्रति + वि + भजँ + लोट् + सिप् ।
```

Partition returns one `द्विविभाग` record with `सत्यसूची` and `असत्यसूची`. Partition, too, may name a key the
members hold instead of an operation; its values must be truth values. Filter
and partition keep the source constraint; map infers a numeric or text
constraint when every result fits it. All accept lists and groups, reject a lone
scalar, and report the position where the callback failed. The loop names
`loop_element`, `loop_index` and `loop_result` do not leak.

**Procedure callbacks.** The callback may be a declared procedure, named in the
instrumental (`सूची + अम् लघु + टा वि + वृजीँ + लोट् + थास्`). Each member is
its parameter, and each call follows §11.5: it reads its caller's values, such as
a bound set before the action, and keeps what it assigns. A Dhātupāṭha operation
of the same name is preferred.

A fold (`सम् + क्षिपँ`) takes a two-parameter procedure. What it begins from is in
the ablative with `आङ् + रभँ + ल्यप्` (शून्याद् आरभ्य, "beginning from zero"). Each step passes the accumulator and then the member:

```pvm
योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
सञ्चित + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ॥
शून्य + ङसिँ आङ् + रभँ + ल्यप् सूची + अम् योग + टा सम् + क्षिपँ + लोट् + सिप् ।
```

The older dative for the first value still runs, with a warning (§16.1).

A procedure with the wrong parameter count is an error naming both counts. Map,
filter, partition and grouping pass one member; a fold passes two.

Reading a field of the result (`विभाग + मतुप् + ङस् सत्यसूची + अम् ग्रहँ + श्ना +
लोट् + सिप्`) is itself a ग्रहण, so a later `ग्रहँ + ल्युट् + ङस् फल` is that
field's value. See `examples/collections/sort_and_partition.pvm`.

### 7.6.1 Selecting with यद् … तद्

A `यद्` clause says which members of a list are meant, and `तद्` in the main
clause takes them up:

```pvm
# print those in the list that are greater than five
सूची + ङि यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
[अष्टन्, षष्]
```

(`सूच्यां ये पञ्चभ्यः अधिकाः सन्ति तान् मुद्रय`.)

- **The list** stands in the locative or genitive singular, before or after `यद्`
  (2.3.41 यतश्च निर्धारणम्). A kośa may stand there too: the clause then selects the keys whose
  values fit (`मूल्यकोशे ये पञ्चभ्यः अधिकाः सन्ति तान् मुद्रय` prints the keys priced above five). A clause that
  names no collection has nothing to select from and is an error.
- **Plural** `यद् + जस् … असँ + लट् + झि … तद्` gives a list, empty if no member fits.
- **Singular** `यद् + सुँ … असँ + लट् + तिप् … तद्` gives the one member that fits; none
  or several is an error.
- **Agreement.** `तद्` takes the number and gender of its `यद्`, and whatever case its
  own clause needs.
- **Dual** `यद् + औ … असँ + लट् + तस् … तद् + औट्` gives the list of the two that fit.
- **Doubled** `यद् + सुँ यद् + सुँ … असँ + लट् + तिप् … तद् + अम् तद् + अम्` (यः यः … तं तम्) runs the main
  clause once for each member that fits, in turn (8.1.4 नित्यवीप्सयोः). Both pronouns are doubled, in the
  singular. It is a loop: `तिष्ठ` leaves it, and if no member fits nothing runs.
- **By a key.** A genitive `यद्` owns the subject of its clause, and the test is said of the value each member holds
  under that key: `वस्तु + ङि यद् + ङस् मूल्य + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।`
  (`वस्तुषु यस्य मूल्यं त्रिभिः समम् अस्ति तं मुद्रय`) prints the thing priced three. The verb agrees with the key word;
  a member without the key is an error.
- **Several tests** are joined by `च` after the first verb: `… असँ + लट् + झि च … असँ + लट् + झि तद् …`.
- The clause is made of comparisons of the §9 kind, and may stand in a branch. See
  [`relative_clause.pvm`](../../../examples/collections/relative_clause.pvm).

### 7.7 Concatenation

Coordinate the collections as accusatives of causative `सम् + युज्`:

```pvm
पूर्वसूची + अम् उत्तरसूची + अम् च सम् + युज् + णिच् + लोट् + सिप् ।
```

`सम्` gives the sense "join together", and the values decide what is joined:
lists are concatenated and numbers added (`द्वे त्रीन् च संयोजय` is 5), in both
backends. A list with a number is neither and fails with `NO_MATCHING_OPERATION`;
bare `युज्` only adds. At least two collections are required, and a scalar is not
wrapped. Member constraints are checked even for
empty lists. Every reference must resolve; an empty list is valid, a missing
name is not.

### 7.8 Counting

```pvm
सूची + अम् गण् + णिच् + लोट् + सिप् ।
```

(`सूचीं गणय`, "count the list".)

### 7.9 Slicing

A genitive whole, an ablative start and a `पर्यन्तम्` end, all inclusive and
one-based:

```pvm
सूची + ङस् द्वि + तीय + ङसिँ त्रि + तीय + शस् परि + अन्त + अम्
    अंश + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

(`सूच्याः द्वितीयात् तृतीयपर्यन्तम् अंशं गृहाण`.)

- **Bounds** may be named numbers (`आरम्भ + ङसिँ अन्तक्रम + शस् परि + अन्त +
  अम्`) or compound names (`उत्तर-आरम्भ + ङसिँ`, rendered उत्तरारम्भात् and, as an
  end, उत्तरारम्भपर्यन्तम्).
- **Bad bounds.** Unjoined non-numeral stems (`वाम + दक्षिण + ङसिँ`) fail with
  `UNKNOWN_RANGE_BOUNDARY`, and the offered fix joins them. Each bound must
  resolve to exactly one number.
- **Clipping.** A start below one or an end past the length is clipped, and an
  empty or reversed result is an empty list. Bounds outside the signed 32-bit
  range are an error.
- **Source.** It must be one collection; a scalar is an error.

### 7.10 Indexed retrieval

An ablative source and a locative position:

```pvm
सूची + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

Positions start at one. A named number (`क्रमाङ्क + ङि`) may replace the ordinal.
Unlike slicing, an out-of-range position is an error, not clipped. See
[`ordinal_index.pvm`](../../../examples/collections/ordinal_index.pvm).

#### 7.10.1 Indexed updates

These return a new list and never change the source. The list is genitive, the
position locative and any value accusative:

```pvm
# Replace position two.
क्रम + ङस् द्वि + तीय + ङि नवन् + शस्
स्था + णिच् + लोट् + सिप् ।

# Insert before position two.
क्रम + ङस् द्वि + तीय + ङि नवन् + शस्
नि + क्षिप् + लोट् + सिप् ।

# Remove position two.
क्रम + ङस् द्वि + तीय + ङि सदस्य + अम्
निस् + हृ + लोट् + सिप् ।

# Exchange positions one and three.
क्रम + ङस् प्रथम + ङि त्रि + तीय + ङि च
वि + नि + मे + लोट् + थास् ।
```

Replacement, removal and exchange accept `1..length`. Insertion accepts
`1..length + 1`, so it works on an empty list. Cardinal and ordinal positions are
both accepted, and member constraints are enforced. Exchange (`विनिमय`) takes
exactly two positions; equal positions return a copy. Store the new list under a
name to keep it.

`निस् + हृ` with an accusative list removes the last member. It returns a
`सूचीनिष्कासपरिणाम` record with `शेषसूची` and `निष्कासितमूल्य`; keep it under a name to read them:

```pvm
क्रम + अम् निस् + हृ + लोट् + सिप्
    ततः निष्कासन + ङि स्था + णिच् + लोट् + सिप् ।
निष्कासन + मतुप् + ङस् शेषसूची + अम् ग्रहँ + श्ना + लोट् + सिप् ।
निष्कासन + मतुप् + ङस् निष्कासितमूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

To take out chosen members, say what they are taken from in the ablative (1.4.24), as with a kośa's key (§7.10.3):
`क्रम + ङसिँ त्रि + शस् निस् + हृ + लोट् + सिप्` (क्रमात् त्रीणि निर्हर) gives the list without any member equal to 3;
several are joined with `च`, and one that is not there is `ITEM_NOT_FOUND`. The source stays.

An empty list fails. See
[`persistent_updates.pvm`](../../../examples/collections/persistent_updates.pvm).

#### 7.10.2 Kośas: values under word keys

A kośa keeps values under word keys, in the order the keys were first placed. The
bare noun `कोश` is an empty kośa, so it cannot name a stored value. A key stands
where a position stands in a list, so the frames of §7.10 and §7.10.1 serve:

```pvm
# Place values: the kośa genitive, the key locative, the value accusative.
कोश + ङस् राम + ङि दशन् + शस् स्था + णिच् + लोट् + सिप्
    ततः फल + ङस् लता + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा मूल्य-कोश + ङि स्था + णिच् + लोट् + सिप् ।

# Take a value: the kośa ablative, the key locative.
मूल्य-कोश + ङसिँ लता + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।
```

(`कोशस्य रामे दश स्थापय …`, `मूल्यकोशात् लतायां मूल्यं गृहाण`.) A key that names a
stored value is looked up by that value; any other word is the key itself. Placing
under an existing key replaces its value and returns a new kośa. A missing key is
an error that lists the keys present. A record held as a value, such as a
`वर्ग` class from grouping (§7.3), is read the same way, and so is a `मतुप्` record (§12.1): `गुण + मतुप् + ङसिँ परिमाण + ङि मूल्य + अम् ग्रहँ …` takes its परिमाण field, and the field may be named by a value. See [`kosha.pvm`](../../../examples/collections/kosha.pvm).

A kośa holds its keys, so the collection forms read it by key:

```pvm
मूल्यकोश + अम् गण् + णिच् + लोट् + सिप् ।                              # its number of entries (§7.8)
यदि लता + सुँ मूल्यकोश + ङि असँ + लट् + तिप् तर्हि …                       # is लता a key? (§7.1)
मूल्यकोश + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।        # each key, in placing order (§17)
```

Inside the loop a value is read by its key: `मूल्यकोश + ङसिँ पद + ङि मूल्य + अम् ग्रहँ …`.

#### 7.10.3 Values inside values

A key in the genitive's company needs no verb of taking: `आम्र + ङस् अर्घ` (आम्रस्य अर्घः) is what the kośa or record आम्र holds
under अर्घ. Each genitive owns the next (षष्ठी शेषे, 2.3.50), so a chain goes to any depth, in any case of any sentence:

```pvm
आम्र + ङस् अर्घ + अम् मुद्र् + णिच् + लोट् + सिप् ।
गृह-कोश + ङस् राम + ङस् अर्घ + अम् मुद्र् + णिच् + लोट् + सिप् ।                 # गृहकोशस्य रामस्य अर्घम्
यदि आम्र + ङस् अर्घ + सुँ दशन् + भिस् सम + सुँ असँ + लट् + तिप् तर्हि …
वस्तु + ङस् द्वि + तीय + ङस् सदस्य + ङस् अर्घ + अम् मुद्र् + णिच् + लोट् + सिप् ।   # of the second member
```

Placing follows the same chain and returns the whole outer value, changed at that one place; the source stays:

```pvm
गृह-कोश + ङस् राम + ङस् अर्घ + ङि नवन् + शस् स्था + णिच् + क्त्वा गृह-कोश + ङि स्था + णिच् + लोट् + सिप् ।
सारणी + ङस् द्वि + तीय + ङस् सदस्य + ङस् प्रथम + ङि नवन् + शस् स्था + णिच् + लोट् + सिप् ।      # a cell of a list of lists
```

The verbs that change a name change a place inside it, and the name keeps the new value:

```pvm
आम्र + ङस् अर्घ + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।
आम्र + ङस् अर्घ + सुँ नवन् + जस् भू + लोट् + तिप् ।
```

- **A list of kośas or records.** The plural takes one value from each: `वस्तु + ङस् अर्घ + शस्` is their list, and
  `वस्तु + ङस् अर्घ + आम् योग + अम्` its sum. As a group (2.3.41) it gives the largest or smallest:
  `वस्तु + ङस् अर्घ + सुप् अधिक + तमप् + अम्`, `… न्यून + तमप् + अम्` (§9). The singular does not say whose, so it fails with `MEMBER_NOT_CHOSEN`.
- **Several places at once.** After one owner, each place stands beside what goes in it, with a closing `च`; the sentence
  gives the owner with all of them placed: `कोश + ङस् लाभ + ङि त्रि + शस् व्यय + ङि एक + अम् च स्था + णिच् + लोट् + सिप्`
  (कोशस्य लाभे त्रीणि व्यये एकं च स्थापय).
- **Taking a key out.** The kośa is what the key is taken from (1.4.24 ध्रुवमपायेऽपादानम्), and the sentence gives the kośa
  without it; the source stays. Several keys are joined with `च`, and a key that is not there is `KEY_NOT_FOUND`:
  `आम्र + ङसिँ अर्घ + अम् निस् + हृ + लोट् + सिप्` (आम्रात् अर्घं निर्हर). With owners before it the sentence gives the whole outer
  value, as placing does: `गृह-कोश + ङस् राम + ङसिँ अर्घ + अम् निस् + हृ + लोट् + सिप्` (गृहकोशस्य रामात् अर्घं निर्हर).
- **Errors.** A key missing on the way is `KEY_NOT_FOUND`. See [`nested_data.pvm`](../../../examples/collections/nested_data.pvm).
- **Which nouns are keys.** The reading applies only where the genitive holds a kośa or record as the program runs. Numerals,
  ordinals and the words of §7.16 (`योग`, `सदस्य`, …) keep their own meaning; a key with such a name is read with
  `X + ङसिँ K + ङि मूल्य + अम् ग्रहँ …`. In free word order the sentence may hold only the owner, the key and the verb.

### 7.11 Taking out a member

```pvm
सूची + ङस् अन्तिम + अम् उद् + हृ + लोट् + सिप् ।
सूची + ङस् द्वि + तीय + अम् उद् + हृ + लोट् + सिप् ।
```

`अन्तिमम्` reads the last member and an ordinal the member at that place, without
changing the list. One selector is allowed, and an empty list or missing place is
an error. It renders `सूच्याः अन्तिमम् उद्धर`, with
the ह् → ध् assimilation of
[8.4.62](https://sanskritlibrary.org/grammatical/data/A.8.4.62.html), while the
source stays `उद् + हृ`.

### 7.12 Position of an item

The collection is the locative search domain, the item genitive and `स्थान` the
accusative result:

```pvm
सूची + ङि लक्ष्य + ङस् स्थान + अम् अनु + इष् + लोट् + सिप् ।
```

(`सूच्यां लक्ष्यस्य स्थानमन्विच्छ`.) The result is the first one-based position,
by typed equality. A missing item is an error.

### 7.12.1 Varṇas of a word

The word is the apādāna the varṇas are taken from (1.4.24 ध्रुवमपायेऽपादानम्),
and `वर्ण` is the karman:

```pvm
सीता + ङसिँ वर्ण + शस् ग्रहँ + श्ना + लोट् + सिप् ।
```

(`सीतायाः वर्णान् गृहाण`.) It returns a list of words, one per varṇa in order, with each consonant written
alone: `[स्, ई, त्, आ]`. A named word gives the varṇas of its value. Count,
reverse or compare the list with the list operations; anything but a word is an
error. See [`palindrome.pvm`](../../../examples/algorithms/palindrome.pvm).

`सम् + डुधाञ्` with one list joins its varṇas back into a word:

```pvm
पङ्क्ति + अम् सम् + डुधाञ् + लोट् + सिप् ।
```

(`पङ्क्तिं सन्धेहि`.) Saṃhitā is the varṇas' closest contiguity (1.4.109 परः
सन्निकर्षः संहिता), so no sandhi acts between them: `[आ, त्, ई, स्]` is आतीस्.
Every member must be one varṇa. With coordinated words (`रामम् अवतारं च
सन्धेहि`), the same verb joins whole words with sandhi, and so does a list whose members are words (`पदानि सन्धेहि`): each word is joined to the next by sandhi,
so `[राम, अवतार]` is रामावतार. A list of single varṇas is still joined without sandhi. See
[`word_reverse.pvm`](../../../examples/algorithms/word_reverse.pvm).

`वि + भज्` divides a word at the varṇas named in the locative, the place of the
division (1.4.45 आधारोऽधिकरणम्):

```pvm
रामायण + अम् य् + ङि वि + भजँ + लोट् + सिप् ।
```

(`रामायणं य्-वर्णे विभज`.) It returns the parts as a list of words, `[रामा, अण]`. The
place is compared as varṇas, like `आदि`/`अन्त` (§7.12.3), and may be several varṇas.
An empty part, at either end or between adjacent occurrences, is left out, and a
word without the place is one part.

The place may instead be an ordinal, the varṇa where the second part begins:
`रामायण + अम् त्रि + तीय + ङि वि + भजँ + लोट् + सिप्` (`रामायणं तृतीये विभज`)
gives `[रा, मायण]`, so the first part is the word's first two varṇas. No varṇa is
consumed. The ordinal may be a procedure's `पूरण` parameter; a place at the first
varṇa or beyond the word is an error.

The place may also be `पद`, a saṃjñā (1.4.14 सुप्तिङन्तं पदम्), so it names the padas
and not its own varṇas (1.1.68): `पङ्क्ति + अम् पद + सुप् वि + भजँ + लोट् + सिप्`
(`पङ्क्तिं पदेषु विभज`) divides a line into the words written in it, at the spaces.
This is how the fields of a line read from a document (§8.2) are taken apart.

### 7.12.2 Pratyāhāras

A pratyāhāra is a saṃjñā (1.1.71 आदिरन्त्येन सहेता), so its name denotes the
varṇas it covers, not its own form (1.1.68 स्वं रूपं शब्दस्याशब्दसंज्ञा). Each short
vowel brings its long savarṇa (1.1.69 अणुदित्सवर्णस्य चाप्रत्ययः): `अच्` is the group
`अ आ इ ई उ ऊ ऋ ॠ ऌ ए ओ ऐ औ`. Any attested name works (`अच्`, `हल्`, `इक्`, `यण्`,
`झल्`, …). `अम्` is read as the pratyāhāra when it is a stem (`अम् + ङि`) and as the accusative ending after `+`. It cannot name a stored value (`RESERVED_PRATYAHARA_NAME`). Test a varṇa with locative
membership (§7.1):

```pvm
यदि सदस्य + सुँ अच् + ङि असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

(`यदि सदस्यः अचि अस्ति …`.) See
[`vowel_count.pvm`](../../../examples/algorithms/vowel_count.pvm).

### 7.12.3 Beginning and end of a word

`आदि` (beginning) and `अन्त` (end) are copular predicates beside a genitive word,
with the part as the nominative subject:

```pvm
यदि राम् + सुँ रामायण + ङस् आदि + सुँ असँ + लट् + तिप् तर्हि …
यदि यण + सुँ रामायण + ङस् अन्त + सुँ असँ + लट् + तिप् तर्हि …
```

(`यदि राम् रामायणस्य आदिः अस्ति …`.) Both words are compared as varṇas (§7.12.1),
so `राम्` begins रामायण but `राम` does not: रामायण continues with आ, not अ. The
predicate may also come first (`यदि रामायण + ङस् आदि + सुँ राम् + सुँ असँ …`): the
word itself, `आदि` or `अन्त` beside a genitive, makes it the predicate wherever it
stands. `आदि` or `अन्त` with no
genitive, or beside `सम`/`न्यून`/`अधिक`, is
an ordinary name. See [`word_boundary.pvm`](../../../examples/linguistic/word_boundary.pvm).

### 7.12.4 A part inside a word, and substitution

Locative membership (§7.1) with a word as the place asks whether the part occurs
anywhere in it (1.4.45 आधारोऽधिकरणम्):

```pvm
यदि यण + सुँ रामायण + ङि असँ + लट् + तिप् तर्हि …
```

(`यदि यणः रामायणे अस्ति …`.) Both are compared as varṇas, as in §7.12.3.

`आङ् + दिश्` enjoins an ādeśa the way the sūtras do: the word is the locative,
the part replaced (sthānin) is genitive (1.1.49 षष्ठी स्थानेयोगा), and the
substitute is the accusative karman:

```pvm
रामायण + ङि य् + ङस् व् + अम् आङ् + दिशँ + लोट् + सिप् ।
```

(`रामायणे यस्य वम् आदिश`.) It returns the new word, `रामावण`. Every occurrence is
replaced, left to right without overlap; the varṇas stay in saṃhitā, so no sandhi
acts at the seams. A word without the sthānin is returned unchanged.

### 7.13 Each member with its neighbours

To apply an action between every member and those after it (or before it, with
`पूर्व`), use the `तदुत्तर` compound:

```pvm
सूची + ङस् प्रत्येक + टाप् + अम्
सङ्ख्या + अम्
तद् + ङस् + लुक् - उत्तर + टाप् + भिस्
सङ्ख्या + भिस्
युज् + णिच् + लोट् + सिप् ।
```

(`सूच्याः प्रत्येकां सङ्ख्यां तदुत्तराभिः सङ्ख्याभिः योजय`.) `तदुत्तर` is the
written `तद् + ङस् + लुक् - उत्तर` compound, not a keyword. Plural `भिस्` takes
every following member and singular `टा` only the next one, which skips the last
member:

```pvm
दत्तसूची + ङस् प्रत्येक + टाप् + अम्
सङ्ख्या + अम्
तद् + ङस् + लुक् - उत्तर + टाप् + टा
सङ्ख्या + टा
युज् + णिच् + लोट् + सिप् ।
```

The selector and its noun agree in case, number and known gender, and both nouns
name the same member type. When the type is clear, the repeated noun may be
omitted:

```pvm
दत्तसूची + ङस् प्रत्येक + टाप् + अम् सङ्ख्या + अम्
तद् + ङस् + लुक् - उत्तर + टाप् + भिस्
युज् + णिच् + लोट् + सिप् ।
```

Any compatible action may replace `युज्`, and a `ततः` may continue each result.
See [`adjacent_addition.pvm`](../../../examples/collections/adjacent_addition.pvm) and
[`two_sum.pvm`](../../../examples/algorithms/two_sum.pvm).

### 7.14 Summing members

A genitive list and plural accusative `सङ्ख्या` sum its number members:

```text
सूची + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप् ।
सूची + ङस् सङ्ख्या + शस् युज् + णिच् + क्त्वा मुद्र् + णिच् + लोट् + सिप् ।
```

Dual `सङ्ख्या + औट्` selects the two members of a pair. Members must be numbers,
the list is unchanged, and a derived member noun is not read as `सङ्ख्या`. See
`examples/collections/member_sum.pvm`.

### 7.15 When something is not there

Reading never invents a member. These fail with a code, in both backends, and
`अन्यथा` (§9.4) can catch them:

| Code | When |
|---|---|
| `NOT_A_COLLECTION` | a member-visiting form (§7.2, §7.6.1, §7.13, §17) over a value with no members |
| `EMPTY_LIST` | taking a member of an empty list, or reducing one from `प्रथमम्` |
| `POSITION_OUT_OF_RANGE` | the place is not in the list |
| `ITEM_NOT_FOUND` | the place of an item the list does not hold (§7.12) |
| `KEY_NOT_FOUND` | a kośa without that key |
| `MEMBER_TYPE` | a member the list's type does not allow |
| `MIXED_MEMBERS` | sorting members of different kinds |
| `SELECTION_COUNT` | a singular or dual `यद्` that fits another number |

Whole-list forms accept an empty list: sorting, reversing, mapping, filtering,
grouping and slicing give an empty list, and counting and summing give `शून्यम्`.
A word that names no stored value is itself the member (1.1.68).

### 7.16 Values inside a sentence

A noun phrase may name a value to be worked out, in any case of a sentence, so it need not be stored first:

| Phrase | Value |
|---|---|
| `सूची + ङस् प्रथम + सुँ सदस्य + सुँ` (सूच्याः प्रथमः सदस्यः) | the member at that place; `अन्तिम` is the last |
| `सूची + ङस् क्रम + ङि सदस्य + सुँ` (सूच्याः क्रमे सदस्यः) | the member at the place held by `क्रम`, or a kośa's value under that key |
| `आम्र + ङस् अर्घ + अम्` (आम्रस्य अर्घम्) | what a kośa or record holds under that key; genitives may nest (§7.10.3) |
| `द्वि + ओस् त्रि + आम् च योग + अम्` (द्वयोः त्रयाणां च योगम्) | the sum; `घात` is the product |
| `अङ्क + ङस् द्वि-गुण + अम्` (अङ्कस्य द्विगुणम्) | that many times the genitive |
| `सीमा + ङस् योग + अम्` (सीमायाः योगम्) | the sum of every member of one list, group or range; `घात` is their product |
| `सप्तन् + दशन् + आम् पञ्चन् + आम् च शेष + अम्` (सप्तदशानां पञ्चानां च शेषम्) | the remainder of the first divided by the second; `लब्धि` is the whole quotient |

```pvm
यदि सूची + ङस् प्रथम + सुँ सदस्य + सुँ सूची + ङस् अन्तिम + ङसिँ सदस्य + ङसिँ अधिक + सुँ असँ + लट् + तिप्
    तर्हि सूची + ङस् प्रथम + अम् सदस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

- **When.** Phrases are worked out in the order written, just before their sentence; a loop's condition works them
  out again each time. They are not actions, so `फल` is unchanged.
- **Word order** is free when the sentence has one genitive; with more, keep the phrase together: genitive,
  selector, `सदस्य`. The genitive is singular unless it is a numeral.
- **Procedures.** With `कृ` the genitives are a procedure's objects, even for one named `योग` or `घात` (§11.3).

**Several placings.** One verb may place several objects, each beside its own place, with a closing `च`:

```pvm
एक + अम् वाम + ङि द्वि + औट् दक्षिण + ङि च स्था + णिच् + लोट् + सिप् ।
```

They are made in order, so an object that an earlier pair has just changed is an error (`PLACEMENT_ORDER`).

**In order: यथासङ्ख्यम्** (1.3.10 यथासङ्ख्यमनुदेशः समानाम्). The first object goes to the first place, the second to the second.
One object for several places is taken apart: a list or group into its members, a record into its values.

```pvm
एक + अम् द्वि + औट् च वाम + ङि दक्षिण + ङि च यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।
दत्तसूची + अम् वाम + ङि दक्षिण + ङि च यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।
```

Only equal numbers correspond (समानाम्), so anything else is `UNEQUAL_CORRESPONDENCE`.

**How large a number may be.** A whole number may have a thousand digits: sums, products, quotients, remainders, powers,
comparison and sorting are exact at any size up to that, and past it they fail with a reason `अन्यथा` can catch. The two
parts of a fraction may be as large, and so may a numeral written as one word (`दशन् + शत + कोटि + कोटि + कोटि + अम्`); a longer
one is `NUMERAL_TOO_LARGE`. A place in a list and a count of times reach 9,223,372,036,854,775,807.

### 7.17 Fractions: भिन्न

Fractions are written as two words, the way the kośa states them (Amarakośa: कला तु षोडशो भागः, पादस्तुरीयो भागः): an
ordinal names the part, agreeing with `भाग` or `अंश`, and a count before them is the number of parts. No compound is needed.
The mathematicians (Brahmagupta, Śrīdhara, Mahāvīra, Bhāskara's *Līlāvatī*) call the counted parts अंश and the part's
number हर.

| Write | Read | Value |
|---|---|---|
| `त्रि + तीय + सुँ भाग + सुँ`, `त्रि + तीय + सुँ अंश + सुँ` | तृतीयः भागः, तृतीयः अंशः | ⅓ |
| `चतुर् + थ + सुँ भाग + सुँ` | चतुर्थः भागः | ¼ |
| `त्रि + जस् चतुर् + थ + जस् भाग + जस्` | त्रयः चतुर्थाः भागाः | ¾ |
| `द्वि + औ त्रि + तीय + औ भाग + औ` | द्वौ तृतीयौ भागौ | ⅔ |
| `अर्ध + सुँ`, `पाद + सुँ` | अर्धम्, पादः | ½, ¼ |
| `सार्ध + द्वि + शस्`, `सपाद + एक + अम्`, `पादोन + त्रि + शस्` | सार्धद्वयम्, … | 2½, 1¼, 2¾ |
| `अङ्क + ङस् त्रि + तीय + अम् भाग + अम्` | अङ्कस्य तृतीयं भागम् | a third of अङ्क |
| `पञ्चन् + आम् चतुर् + आम् च भिन्न + अम्` | पञ्चानां चतुर्णां च भिन्नम् | 5 ÷ 4 exactly, एकम् पादः च |

- **Arithmetic.** With a fraction among them, `युज्`, `गुण`, `वि + युज्` and `वि + भज्` are exact. Between whole numbers `वि + भज्`
  still gives the whole quotient (§7.16 `लब्धि`); `भिन्न` keeps the rest as a fraction. A remainder (`शेष`, `शिष्`) is of whole
  numbers only.
- **Printing.** A result is said in the same words: अर्धम्, पादः, तृतीयः भागः, त्रयः चतुर्थाः भागाः. A whole number before it is
  joined with च: त्रीणि अर्धम् च (3½). A हर above ten is said as `अंशाः … हरः …`. A whole result is a plain number again.
- **Lists and order.** Fractions are numbers like any other: they may be list members, are summed, sorted (with whole
  numbers, exactly), compared, selected with यद् … तद्, and tested with भवेत्. एकम् अर्धम् is two members; a count before a
  part counts parts only from two (द्वौ तृतीयौ भागौ).
- **Names.** Only an ordinal makes भाग or अंश a part, so `पूर्व-भाग` and a bare `अंश` remain names; `अर्ध` and `पाद` are always
  ½ and ¼.
- **Gender.** भाग, अंश and पाद are masculine by the same Amarakośa verse (पादस्तुरीयो भागः स्यादंशभागौ तु वण्टके).

### 7.18 Dividing a list: धा and शस्

Two taddhitas after a number say how a whole is divided, and `वि + भज्` divides a list by them. The result is a list of
lists, with the members in their order.

**Into so many parts: धा** (5.3.42 संख्याया विधार्थे धा). `त्रि + धा` (त्रिधा, "in three") makes three parts as equal as
they can be, the longer ones first:

```pvm
सूची + अम् त्रि + धा वि + भज् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
```

```text
[[त्रि, अष्टन्], [एक], [षष्]]
```

(`सूचीं त्रिधा विभज ततः मुद्रय`.) More parts than members is an error, never an empty part.

**So many at a time: शस्** (5.4.43 संख्यैकवचनाच्च वीप्सायाम्). `द्वि + शस् + सुँ` (द्विशः, "two at a time") makes groups of
two; the last group holds what is left:

```pvm
सूची + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ।
```

```text
[[त्रि, अष्टन्], [एक, षष्]]
```

(`सूचीं द्विशः विभज ततः मुद्रय`.) This शस् is a taddhita, not the accusative plural of the same name, so it is written
with the सुँ it takes as an avyaya (1.1.38; 2.4.82 then drops it): `द्वि + शस्` alone is still द्वीन्. `धा` has no such
twin and is written alone, as `कृत्वसुच्` is.

- **Not a count of times.** `त्रि + धा` divides; it does not run the action three times. That is `त्रि + कृत्वसुच्` (§10.1).
- **A list of lists** is used like any list: counted (§7.8), a member taken out (§7.10), or visited member by member.
- Saying the division twice in one sentence is `DIVISION_STATED_TWICE`.

### 7.19 A list of a stated size: तयप्

A number with `तयप्` is a whole of that many parts (5.2.42 सङ्ख्याया अवयवे तयप्; त्रितय, "threefold"). As a predicate it
tests a list's size, in a condition or with `भवेत्` (§9.5); in a list's declaration it is checked there, with `WHOLE_SIZE`:

```pvm
एक + सुँ द्वि + औ त्रि + जस् इति राशि + सुँ नाम त्रि + तयप् + ङीप् + सुँ सूची + सुँ असँ + लट् + तिप् ।
राशि + सुँ त्रि + तयप् + सुँ भू + लिङ् + तिप् ।
```

(`एकः द्वौ त्रयः इति राशिः नाम त्रितयी सूची अस्ति। राशिः त्रितयः भवेत्।`) The declaration speaks of the list as it is made; a
later change of size is not checked.
