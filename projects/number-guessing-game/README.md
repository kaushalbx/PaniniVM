# सङ्ख्या-अनुमान-क्रीडा

A console number-guessing project written in Sanskrit as a PaniniVM `.pvm`
program. PaniniVM chooses a number from 1 through 10 and gives the player five
numeric guesses.

For a step-by-step introduction to the syntax used here, see the
[`PVM language guide`](../../docs/reference/language/README.md).

The example demonstrates:

- selection with the Dhātupāṭha upadeśa `चिञ्` and explicit Svādi vikaraṇa `श्नु`;
- one grammatical inclusive range, `एक + ङसिँ दशन् + शस् परि + अन्त + अम्`;
- numeric input with `ग्रह्` and the `सङ्ख्या` type marker;
- an explicit ablative lower bound and `परि + अन्त + अम्` upper-limit construction;
- grammatical `सङ्ख्याम् ऊहस्व इति मुद्रय` quotation without treating the quoted verb as `कर्मन्`;
- one persistent variable, `रहस्य`, assigned with `दा`;
- direct use of each action's latest `फल`, without a temporary guess variable;
- direct `ततः` result piping into a following action's missing `कर्मन्`;
- equality-style membership testing with the existing `अस्` operation;
- numeric ordering with `विद्` for greater-than and `नि + विद्` for less-than;
- nested conditionals with `यदि … तर्हि … अन्यथा यदि …`;
- branch values in `यदि … तर्हि लघु अन्यथा गुरु`, followed by the explicit
  result anaphor in `ततः फलम् मुद्रय`, with one print action;
- dynamic `लघु` and `गुरु` feedback for low and high guesses;
- a final equality test in the reusable attempt, whose truth value controls the loop;
- a reusable prakriyā declared by `प्रयत्न + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप्`;
- a bounded result-controlled loop using `पञ्चन् + कृत्वः यावत् फल + सुँ न तावत्`;
- natural loop termination from the comparison's typed truth value.
- an `अन्यथा` exhaustion clause that runs only when all five attempts are consumed.
- a structured `परिणाम` produced automatically by the loop, containing `अवस्था`
  (`विजय` or `समाप्ति`) and `प्रयत्न-सङ्ख्या`;
- normal ṣaṣṭhī access through `परिणाम + मतुप् + ङस् अवस्था + अम्`;
- no explicit variable assignment for the loop outcome.

## Reusable kriyā support

The game uses the reusable `प्रयत्न` prakriyā. PaniniVM also
supports explicit typed signatures for reusable operations, including named
parameters, named call-site arguments, and declared result schemas. A typed
definition can therefore be written as:

```pvm
परीक्षण + ल्युट् + सुँ ।
अनुमान + सुँ सङ्ख्या + सुँ इति मान + सुँ ।
रहस्य + सुँ सङ्ख्या + सुँ इति मान + सुँ ।
शब्द + सुँ इति परिणाम + सुँ ।
...
```

Callers may pass the values positionally or name them with ṣaṣṭhī/dvitīyā
pairs. This keeps larger game prakriyās reusable without introducing extra
temporary variables merely to preserve argument order.

## Run

From the PaniniVM repository root, build the direct CLI launcher once:

```sh
./gradlew :cli:installDist
```

Then run the game:

```sh
./cli/build/install/cli/bin/cli --eval projects/number-guessing-game/number_guessing_game.pvm
```

The direct launcher is used because it passes interactive terminal input to the
program reliably. Enter ASCII digits (`1` to `10`) or Devanagari digits
(`१` to `१०`). Enter `:cancel` to stop.

## Main source

All game steps are in
[`number_guessing_game.pvm`](number_guessing_game.pvm). Comments are written
in English, while executable sentences are Sanskrit.
