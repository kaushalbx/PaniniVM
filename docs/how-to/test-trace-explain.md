# Test, trace and explain

**Test.** A sentence in the optative (लिङ्) says what should hold (`… समः भवेत्`). `cli --test` runs a program or
a folder of them, hides their output, and reports how many held, naming each that did not with its line; it exits with 1 if any did not, so it fits in CI:

```sh
cli --test examples/
```

**Trace.** `cli --trace program.pvm` shows each step as it runs:

```text
[1] panini.eval → सप्तन्
      1.4.49 कर्तुरीप्सिततमं कर्म: The participant is most desired to be reached by the agent's action.
      2.3.2 कर्मणि द्वितीया: द्वितीया realizes KARMAN in this construction.
      1.4.45 आधारोऽधिकरणम्: The participant is construed as the spatial or temporal locus of action.
      …
```

**Explain.** Every error names its code, and `cli --explain CODE` says what it means and where to read more:

```text
$ cli --explain PROHIBITED
PROHIBITED
A sentence made true what `मा` forbids.
  §19.14: docs/reference/language/19-further-forms.md
```

Reference: [§9.5](../reference/language/08-input-conditions-loops.md), [§14](../reference/language/13-projects-and-tools.md), [error codes](../reference/error-codes.md).
