<!-- Part of the PVM language reference; sections keep the numbers they have everywhere (§3–4). -->
# Grammatical roles and values

[Language reference](README.md) · [Error codes](../error-codes.md)

## 3. Grammatical roles

A case ending is not a positional argument number. PaniniVM analyses each
nominal's possible **vibhakti** and **vacana**, then relates it to the action as
a **kāraka** or another relation, using the dhātu, prayoga, the action's
expected participants and the rest of the sentence.

```pvm
द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
```

`द्वि + औट्` (accusative dual) and `त्रि + शस्` (accusative plural) are both
कर्मन् of the addition. Their order does not make them "argument 1" and
"argument 2".

### 3.1 Vibhakti and vacana

The 21 सुप् slots accepted in source. Endings such as `भ्याम्`, `भ्यस्` and `ओस्`
belong to several cases; all candidates are kept until the grammar resolves them.

| Vibhakti | Sg. | Du. | Pl. | Typical use |
|---|---|---|---|---|
| prathamā | `सुँ` | `औ` | `जस्` | subject, declared name, predicate, result |
| dvitīyā | `अम्` | `औट्` | `शस्` | कर्मन् or other action input |
| tṛtīyā | `टा` | `भ्याम्` | `भिस्` | करण, agent in the relevant prayoga, procedure as means |
| caturthī | `ङे` | `भ्याम्` | `भ्यस्` | सम्प्रदान, recipient |
| pañcamī | `ङसिँ` | `भ्याम्` | `भ्यस्` | अपादान, source, lower bound |
| ṣaṣṭhī | `ङस्` | `ओस्` | `आम्` | सम्बन्ध: owner, domain, whole, qualifier |
| saptamī | `ङि` | `ओस्` | `सुप्` | अधिकरण, destination, position, named parameter slot |

These are common uses, not substitutions. Ṣaṣṭhī expresses सम्बन्ध, not a
kāraka, and a locative is not always an index; each construction narrows what
its participants may mean.

### 3.2 Kāraka relations

Actions distinguish कर्तृ, कर्मन्, करण, सम्प्रदान, अपादान and अधिकरण, assigned from
grammatical evidence and checked against the action's typed requirements.
Kriyā domains and collection wholes use सम्बन्ध; declarations and copular
sentences have their own nominal relations.

For an ambiguous ending, PaniniVM considers the whole participant assignment.
Exactly one satisfying assignment is used; several are an ambiguity error; an
unsupported participant is a source-located error. Surface forms come from the
Subanta engine, which is why source keeps the segmented upadeśa.

## 4. Values and types

A value's type never comes from its spelling.

| Category | Runtime values | Kriyā type noun |
|---|---|---|
| number | integers and rationals | `सङ्ख्या` |
| text | words | `शब्द` |
| collection | ordered lists and temporary coordinated groups | `सूची` |
| structured value | fields of a declared schema | the schema's own name |
| ordinal | positive one-based positions | `पूरण` (5.2.48 तस्य पूरणे डट्) |
| range | inclusive numeric interval | `सीमा` |
| truth | `सत्यम्`, `असत्यम्` | not declarable |
| absence | `लोप` | not declarable |

Integers and rationals both satisfy `सङ्ख्या`; a range does not, and an ordinal
never becomes a cardinal. Truth has no type noun: `परिणामः सत्यम् अस्ति` says the
result *is true*, not that it is a truth value. `सूची` is a persistent list; coordinated operands may
form a temporary `गण` group that collection operations accept. A literal word
does not become a reference because it matches a declared name.

### 4.1 Numerals

Use numeral stems directly:

```text
एक + अम्
द्वि + औट्
पञ्चन् + शस्
दशन् + शस्
```

- **Number agreement.** `एक` takes singular endings, `द्वि` dual, and three to
  nineteen plural. Higher quantities may be singular (`विंशति + अम्` →
  `विंशतिम्`, `त्रिंशत् + अम्` → `त्रिंशतम्`) or plural. A stored number is one
  value and is not checked this way.
- **Gender.** Before a counted noun of the same case and number, a numeral takes
  that noun's gender (`द्वौ` masculine, `द्वे` feminine or neuter). Standing alone
  it is neuter. Lexical genders are kept: विंशति and त्रिंशत् feminine, शत neuter.
- **Compounds.** Write units before their ten: `एक + दशन् + जस्` (11),
  `षष् + दशन् + शस्` (16), `पञ्चन् + विंशति + अम्` (25). The engine derives
  द्वादश and अष्टादश (6.3.47), त्रयोदश (6.3.48) and षोडश (vārttika on 6.3.109).
  A one-word compound such as `त्रयोदशन् + शस्` is refused, with `त्रि + दशन्` as
  the fix.
- **ऊन and अधिक.** `एक + ऊन + विंशति + अम्` is 19 (`एकोनविंशतिम्`);
  `द्वि + विंशति + अधिक + शत + अम्` is 122.
- **The written head rules.** The ending's number follows the grammatical head:
  `एक + दशन्` is plural, `एक + ऊन + विंशति` singular. A stored number keeps its
  written stem, so `एक + ऊन + विंशति` prints एकोनविंशति, not नवदशन्.
- **Negative numbers (ऋण).** A negative quantity is a debt, ऋण, as Brahmagupta
  names it beside धन. Write it as a compound before a cardinal:
  `ऋण-त्रि + जस्` is −3 (rendered ऋणत्रीणि), `ऋण-एक + सुँ` is −1 (ऋणैकम्). The
  compound takes its last member's number and gender, so `ऋण-द्वि` is dual.
  Results below zero print with the same prefix: `द्वि + औट् पञ्चन् + शस् च वि + युज् + णिच्`
  gives ऋण-त्रीणि. Debts add, subtract, compare and sort like any number in both
  backends. Multiplication and division follow Brahmagupta's rules: a debt times a
  debt is a credit (धन), and a debt times a credit is a debt. Division keeps the
  whole quotient toward zero, and a remainder (`शिष्`) takes the dividend's sign:
  ऋण-सप्तन् divided by द्वि gives ऋण-त्रीणि with remainder ऋण-एकम्. A debt is never a
  list position, because positions count from एक. See [`max_subarray.pvm`](../../../examples/algorithms/max_subarray.pvm).
