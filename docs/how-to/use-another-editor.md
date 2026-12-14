# Use another editor

The IDEA plugin is the fullest editor support ([installing it](../../idea-plugin/README.md#install-the-plugin-from-disk)).
Any other editor with a Language Server Protocol client can use `cli --lsp`, which gives the same diagnostics, each
with its code and section, and completion of roots, upasargas and the file's procedures.

On Windows the command is `cli.bat` in the same folder. Below, `/path/to` is where this repository is.

**Neovim** (0.10 or later), in `init.lua`:

```lua
vim.filetype.add({ extension = { pvm = "pvm" } })
vim.api.nvim_create_autocmd("FileType", {
  pattern = "pvm",
  callback = function(args)
    vim.lsp.start({
      name = "pvm",
      cmd = { "/path/to/cli/build/install/cli/bin/cli", "--lsp" },
      root_dir = vim.fs.dirname(args.file),
    })
  end,
})
```

**VS Code**: install a generic LSP client extension and give it the same command, `cli --lsp`, for `*.pvm` files.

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

The server was checked over the protocol (diagnostics with their codes, and completion); these two setups follow
each editor's documented configuration. Reference: [§15.1](../reference/language/13-projects-and-tools.md).
