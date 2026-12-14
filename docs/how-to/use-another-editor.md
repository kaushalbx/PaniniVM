# Use another editor

The IDEA plugin is the fullest editor support ([installing it](../../idea-plugin/README.md#install-the-plugin-from-disk)).
Any other editor with a Language Server Protocol client can use `cli --lsp`, which gives the same diagnostics, each
with its code and section, and completion of roots, upasargas and the file's procedures.

**VS Code**, with a generic LSP client extension, or **Neovim**:

```lua
vim.lsp.start({ name = "pvm", cmd = { "/path/to/cli/build/install/cli/bin/cli", "--lsp" },
  filetypes = { "pvm" }, root_dir = vim.fn.getcwd() })
```

**Helix**, in `languages.toml`:

```toml
[language-server.pvm]
command = "/path/to/cli/build/install/cli/bin/cli"
args = ["--lsp"]

[[language]]
name = "pvm"
scope = "source.pvm"
file-types = ["pvm"]
language-servers = ["pvm"]
```

Reference: [§15.1](../reference/language/13-projects-and-tools.md).
