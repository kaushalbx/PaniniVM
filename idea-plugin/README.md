# Module `:idea-plugin`

IntelliJ IDEA plugin integration for PaniniVM.

The plugin is compiled for Java 21 and therefore requires an IntelliJ Platform
2024.2-based IDE (build 242) or newer. Older 2024.1-based IDEs use Java 17 and
are intentionally rejected by the plugin descriptor.

## Overview

What it does is described in the [language reference, §15](../docs/reference/language/13-projects-and-tools.md#15-idea-plugin):
checks with explained errors, completion, navigation, running, testing and debugging, typing with Roman letters, and a tool
window that shows how each word is derived.

`<version>` below is the project's version, set in the root `build.gradle.kts`.

## Install the plugin from disk

### 1. Build the plugin artifact

From the PaniniVM repository root, build the standard IntelliJ plugin
distribution and its required runtime libraries:

```sh
./gradlew :idea-plugin:buildPlugin
```

On Windows:

```powershell
.\gradlew.bat :idea-plugin:buildPlugin
```

The installable artifact is generated at:

```text
idea-plugin/build/distributions/idea-plugin-<version>.zip
```

Use the ZIP from `build/distributions`, not a JAR from `build/libs`, an
individual module dependency, or the source directory. Do not extract the ZIP
before installing it. `buildPlugin` assembles the standard plugin layout with
the PaniniVM runtime libraries and patched plugin descriptor.

### 2. Open the plugin settings

In IntelliJ IDEA or Android Studio:

1. Open **Settings** on Windows/Linux or **Preferences** on macOS.
2. Select **Plugins**.
3. Open the gear menu at the top of the **Installed** tab.
4. Select **Install Plugin from Disk…**.

You do not need to search the JetBrains Marketplace when installing a locally
built PaniniVM plugin.

### 3. Select the built ZIP

Choose:

```text
<PaniniVM repository>/idea-plugin/build/distributions/idea-plugin-<version>.zip
```

Confirm the selection. The IDE should show **PaniniVM Language Support** in the
installed-plugin list. Accept the installation prompt and restart the IDE when
requested.

### 4. Verify the installation

After restart:

1. Open **Settings/Preferences → Plugins → Installed**.
2. Confirm that **PaniniVM Language Support** is present and enabled.
3. Open this repository or another project containing a `.pvm` file.
4. Confirm that the file has PaniniVM syntax highlighting and editor
   diagnostics.
5. Open a runnable `.pvm` file and use its gutter icon to select **Run**
   or **Run in a Separate Process**.

For an interactive verification, open
`projects/number-guessing-game/number_guessing_game.pvm`, choose **Run in a
Separate Process**, click inside the Run console, enter a number, and press Enter.

### Updating a local installation

After changing plugin or runtime code:

1. Rebuild with `./gradlew :idea-plugin:buildPlugin`.
2. Open **Settings/Preferences → Plugins → Installed**.
3. Use **Install Plugin from Disk…** again and select the newly built ZIP.
4. Confirm replacement of the existing plugin and restart the IDE.

Rebuilding the ZIP alone does not update an already running IDE; the plugin is
loaded from the IDE's plugin directory during startup.

### Troubleshooting

- **The ZIP cannot be selected:** verify that the build completed and that you
  selected `idea-plugin/build/distributions/idea-plugin-<version>.zip` without extracting it.
- **The plugin is installed but `.pvm` files remain plain text:** verify that
  the plugin is enabled, restart the IDE, and check that `.pvm` is not manually
  associated with **Text** under **Editor → File Types**.
- **The IDE reports an incompatible plugin:** use an IntelliJ Platform-based IDE
  compatible with the platform API used by this build, or update the plugin's
  IntelliJ Platform dependencies before rebuilding.
- **Old behavior remains after rebuilding:** reinstall the new ZIP from disk
  and restart. If necessary, uninstall the old PaniniVM plugin, restart, then
  install the rebuilt artifact.
- **Interactive input appears to wait forever:** select **Run in a Separate Process**
  and enter input in the Run tool window. Do not launch an interactive program
  through Gradle's `:cli:run` console proxy.

## Running interactive scripts

Run a `.pvm` file from its gutter icon and select **Run**. The Run tool
window uses the same interactive execution pipeline as the CLI. When a script
executes `ग्रह्`, click the console, enter the requested value, and press Enter.
Typed number, boolean, and choice validation, capability approvals, `:cancel`,
explicit-output filtering, rollback, and exit codes therefore match terminal
execution.

**Run in a Separate Process** starts `dev.panini.MainKt` in an isolated Java process and
forwards Run-console input directly, avoiding Gradle's Windows stdin buffering.
The Stop action closes pending input and terminates the child process.
