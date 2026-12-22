# Verb tables

Every form below was derived by the engine from its root, rule by rule. Choose a root, its own forms, its causative or its passive, and a lakāra, then a form to see the sūtras that shaped it.

<div id="vt" class="vt" markdown="0">
  <p class="vt-controls">
    <label>Root <select id="vt-root"></select></label>
    <label>Forms <select id="vt-voice">
      <option value="">कर्तरि (own forms)</option>
      <option value="-nic">णिजन्त (causative)</option>
      <option value="-karmani">कर्मणि / भावे (passive)</option>
    </select></label>
    <label>Lakāra <select id="vt-lakara"></select></label>
    <label><input type="checkbox" id="vt-accent" checked> Show accents</label>
  </p>
  <p id="vt-meaning"></p>
  <div id="vt-tables"></div>
  <div id="vt-steps" aria-live="polite"></div>
  <noscript>The tables need JavaScript. The command line prints the same: <code>cli --verb-table 01.0001 all</code>.</noscript>
</div>

<style>
  .vt-controls { display: flex; flex-wrap: wrap; gap: .75rem 1.25rem; align-items: center; }
  .vt select { font: inherit; padding: .25rem .5rem; border: 1px solid currentColor; border-radius: .25rem; background: transparent; color: inherit; max-width: 100%; }
  .vt select option { color: #111; background: #fff; }
  .vt-scroll { overflow-x: auto; }
  .vt table { border-collapse: collapse; width: 100%; }
  .vt th, .vt td { text-align: left; padding: .45rem .6rem; border: 1px solid rgba(128, 128, 128, .4); vertical-align: top; }
  .vt td button { font: inherit; font-size: 1.05em; line-height: 1.7; color: inherit; background: none; border: 0; border-bottom: 1px dotted; padding: 0; margin-right: .6rem; cursor: pointer; }
  .vt td button:hover, .vt td button[aria-pressed="true"] { border-bottom-style: solid; font-weight: 600; }
  .vt button:focus-visible, .vt select:focus-visible { outline: 2px solid; outline-offset: 2px; }
  #vt-steps ol { columns: 2 18rem; }
</style>

<script>
(() => {
  const $ = id => document.getElementById(id);
  const persons = ['प्रथम', 'मध्यम', 'उत्तम'], numbers = ['एकवचन', 'द्विवचन', 'बहुवचन'];
  const make = (tag, text) => { const el = document.createElement(tag); if (text != null) el.textContent = text; return el; };
  let data, pressed, wanted = 0;
  const loaded = {};
  const root = () => data.roots[$('vt-root').value];
  function steps(form) {
    const box = $('vt-steps'); box.replaceChildren(make('h3', form.f));
    const list = make('ol');
    form.s.forEach(n => list.append(make('li', n + ' ' + (data.sutras[n] || ''))));
    box.append(list);
  }
  function draw() {
    const r = root(), lakara = $('vt-lakara').value, accents = $('vt-accent').checked;
    $('vt-meaning').textContent = r.dhatu + ' ' + r.meaning + ' (' + r.english + ')';
    $('vt-tables').replaceChildren(); $('vt-steps').replaceChildren(); pressed = null;
    r.tables.filter(t => t.lakara === lakara).forEach(t => {
      const scroll = make('div'); scroll.className = 'vt-scroll';
      const table = make('table'), head = make('tr');
      table.append(make('caption', t.lakara + ', ' + t.pada)); head.append(make('th', ''));
      numbers.forEach(n => head.append(make('th', n))); table.append(head);
      persons.forEach((p, i) => {
        const row = make('tr'); row.append(make('th', p));
        numbers.forEach((_, j) => {
          const cell = make('td');
          t.cells[i * 3 + j].forEach(form => {
            const b = make('button', accents && form.a || form.f); b.type = 'button'; b.setAttribute('aria-pressed', 'false');
            b.onclick = () => { pressed && pressed.setAttribute('aria-pressed', 'false'); pressed = b; b.setAttribute('aria-pressed', 'true'); steps(form); };
            cell.append(b);
          });
          if (!t.cells[i * 3 + j].length) cell.textContent = '—';
          row.append(cell);
        });
        table.append(row);
      });
      scroll.append(table); $('vt-tables').append(scroll);
    });
  }
  function lakaras() {
    const old = $('vt-lakara').value, names = [...new Set(root().tables.map(t => t.lakara))];
    $('vt-lakara').replaceChildren(...names.map(n => new Option(n, n)));
    if (names.includes(old)) $('vt-lakara').value = old;
    draw();
  }
  const folder = location.pathname.endsWith('/verb-tables/') ? '../' : '';
  // Each kind of form has its own file, read when it is first asked for.
  async function load() {
    const voice = $('vt-voice').value, turn = ++wanted, chosen = data && root().dhatu + root().meaning;
    try {
      if (!loaded[voice]) {
        const r = await fetch(folder + 'verb-tables' + voice + '.json');
        if (!r.ok) throw new Error(r.status);
        loaded[voice] = await r.json();
      }
      if (turn !== wanted) return;
      data = loaded[voice];
      $('vt-root').replaceChildren(...data.roots.map((r, i) => new Option(r.dhatu + ' ' + r.meaning, i)));
      const at = data.roots.findIndex(r => r.dhatu + r.meaning === chosen);
      $('vt-root').value = Math.max(at, 0);
      lakaras();
    } catch (e) {
      if (turn !== wanted) return;
      data = undefined; $('vt-steps').replaceChildren(); $('vt-tables').textContent = 'The tables could not be loaded.';
    }
  }
  $('vt-root').onchange = () => data && lakaras(); $('vt-lakara').onchange = $('vt-accent').onchange = () => data && draw(); $('vt-voice').onchange = load;
  load();
})();
</script>

## Make your own

The command line derives the table of any root in the Dhātupāṭha. Give the root, or its number, which also works where the terminal cannot pass Devanagari:

```text
cli --verb-table 01.0001 LAT
cli --verb-table 02.0026,08.0010 all --json
cli --verb-table 01.0001 all --nic
cli --verb-table 01.0001 all --karmani
```

`--nic` gives the causative (भावयति, in both padas), `--karmani` the passive (भूयते). A table leaves out any form the engine does not
reach rather than show it wrong.

Where a rule is optional (वा, विभाषा, अन्यतरस्याम्), the form given first is the one the engine gives when it is asked for a single form. An accent is
shown as accented texts write it: ॒ under an unaccented vowel before the accent, ॑ over the vowel after it, and no mark on the accented vowel itself.
The accent of a word in आम् (एधाञ्चक्रे) is not shown, since it is two words.
