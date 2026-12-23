# Changelog

All notable changes to this project will be documented in this file.

The format is based on Keep a Changelog, and this project adheres to Semantic Versioning.

## [0.6.1] - 2026-12-23
### Fixed
- **City loot could be handed out twice.** Clicking a chest again while it was still loading, closing and reopening one very quickly, or a database that was away for a moment could each show a full chest that was already emptied. A chest that can't be read now says so and stays closed.
- **Loot shared by staff is no longer rolled again** when the database is away for a moment.
- **A chest left open while the city's loot came back** no longer puts your old, emptied copy in place of the fresh one.
- **The ship's elytra can be taken in worlds the plugin leaves alone.** In a world under `excluded-worlds`, or with finding cities switched off, the frame refused every punch with "still registering".
- **A city that couldn't be saved is tried again** the next time a player goes near it, instead of after a restart.
- **`/betterend reload` updates the price note above elytra frames,** and the notes disappear everywhere when elytra frames are switched off.

### Changed
- **Update checks are lighter and calmer.** A restart reuses the last answer instead of asking again, a site that can't be reached is tried less and less often, and the "update available" line shows once per version.

### Added
- **Supports Minecraft 26.4.1.**

## [0.6.0] - 2026-12-13
### Changed
- **The connection to a MySQL database is now encrypted** whenever the MySQL server offers it, so the password and data no longer travel in plain text. A new `database.mysql.ssl` setting can require it (`always`) or switch it off (`off`, only for a MySQL server on the same machine). Without the setting, it works as `if-possible`.
- **Smaller download** (12.4 MB down to 2.1 MB): the plugin now uses the SQLite and MySQL database drivers your server already has.
- **One download for every version.** The same jar runs on Minecraft 26.1, 26.2, 26.3 and 26.4, and protects cushions on 26.3 and newer. The `-mc26` and `-mc263` jars update themselves to it.
- **The setup tour asks one question at a time.** Every answer works straight away. It can go back, pause and carry on later (even after a restart), or stop. The join reminder now shows at most once a week and three times in all, and `setup.reminder: false` turns it off.

### Added
- **Supports Minecraft 26.4:** brittle ice inside a protected city holds (nobody cracks it and a crack from outside stops at the edge), the new 26.4 blocks are saved and put back by resets, and menu text keeps its line breaks on the 26.4 client.

### Fixed
- **A dispenser outside a city can no longer build into it.** Water, lava and powder snow buckets, shulker boxes, pumpkins, skulls, flint and steel and the like are stopped when **Also stop players building inside** is on. Dispensers inside the city still work.
- **A price set without picking an item now charges it.** The menu and the tour showed a shulker shell as the cost item, but claims stayed free until an item was picked. If you set a Cost and never picked an item, claims now cost that many shulker shells.
- **Runs on Folia.** The plugin was never marked as Folia-ready, so Folia refused to load it.
- **The menu and the tour's last window name the whole price**, experience levels included. A levels-only price used to read "Claims are free".
- **The tour's last window no longer says "every 0h"** when loot never comes back.
- **The price note above the frame fits the ship's treasure room.** It wraps onto two lines instead of running into the walls.
- **Menu and tour text reads as whole paragraphs** instead of one short block per line, and long tour buttons such as "Again after each loot refresh" are no longer cut off.
- **The cost item warning names Better Anti-Dupe** instead of its old name. New installs only; an existing `messages.yml` keeps its text.

## [0.5.1] - 2026-10-12
### Fixed
- **Elytras bought from a frame no longer get flagged as dupes.** Better Anti-Dupe is now told about each one, so its records match what the player holds. Needs Better Anti-Dupe 4.5.3 or newer; older versions are left alone.

## [0.5.0] - 2026-09-25
### Added
- **`messages.yml`.** Every piece of text the plugin shows in game can be changed, colours included. `/betterend reload` applies your changes.
- **`messages.yml` updates itself.** New messages are added and retired ones removed when you update the plugin. Text you've changed is kept.

## [0.4.0] - 2026-09-23
### Added
- **Ship-only protection** (`protection.scope: ship-only`). Towers and bridges are left open; the ship and the city's loot chests stay protected.
- **Takeable dragon head** (`protection.dragon-head-takeable`). A player can take the ship's head once, and resets never put it back.
- **XP level price** (`elytra.cost.levels`), optionally **doubling with each elytra bought** (`elytra.cost.double-each-claim`). Right-click the frame to see your next price.
- **Frame shimmer** (`elytra.frame-aura`), a faint particle effect around the frame when a player is near.
- **The ship's brewing stand is per-player.** Every player finds its two healing potions.

### Changed
- **Every setting is now in the `/betterend` menu.** The old End Cities page is split into Per-player Loot, Protection and Finding Cities & Resets, plus new Storage and Updates & Stats pages.

### Fixed
- **Better Anti-Dupe was never detected.** The plugin looked for its old name, so claimed elytras weren't marked as the claimer's own.
- **MySQL storage never started.** The plugin now starts on MySQL, and large loot copies (full shulker boxes, written books) save.
- **Loot could be taken twice** when a chest was open during a shutdown or reload, or reopened straight after closing.
- **A player's own filled chest inside a city was copied to everyone.** It now stays an ordinary shared chest.
- **Cities looted before the plugin was installed gave out empty chests.** They now roll fresh End City loot for each player, including chests already saved empty by an older version.
- **City bounds were one block short** on their east, top and south edges. Existing cities are corrected on the first start.
- **Finding a ship's elytra frame could freeze the server** by loading up to 25 chunks at once.
- **Saving a city's copy no longer freezes the server** while its chunks load.
- **Protection now stops** buckets, pistons, withers and falling blocks.
- **Folia:** `/betterend tp` and saving from the menu work.
- **`/betterend tp`** lands on top of the city's base tower instead of possibly over the void.
- **`/betterend delete`** clears the city's elytra claims at once and lets it be found again without a restart.
- **`/betterend resetloot`** no longer stalls the server on a name that never joined.

## [0.3.0] - 2026-09-19
### Added
- **Minecraft 26.3 support, as its own download.** This is the `-mc263` jar; keep using `-mc26` on 26.1 and 26.2. Each download follows its own updates, so a 26.3 server is never offered a jar built for an older Minecraft. The `-mc26` jar still loads and works on 26.3, it just can't protect cushions.
- **Cushions in a city are protected like anything else in it** (`-mc263` only). 26.3 added cushions, and a cushion is an entity rather than a block, so the protection that covers every block in a city didn't see them at all. A cushion can no longer be placed inside a protected city, or taken, blown up or knocked out of one, and `betterend.bypass.protection` still lets staff move one.
- **Automatic error reporting, on by default** (`metrics.error-reporting`, set it to `false` to turn off). When something in the plugin goes wrong it's now reported on its own, so bugs get fixed without a server owner having to notice one and write it up. That matters most for the quiet failures that never become a ticket: a saved copy that wouldn't load, a loot copy that wouldn't save, an elytra claim that didn't persist. Only this plugin's own errors are captured, never another plugin's. IP addresses, file paths containing the OS username, database credentials and player UUIDs are stripped out before anything leaves the server. Each report carries the plugin and Minecraft version, storage type, whether the server runs Folia, a rough city-count band, and which operation was running. `metrics.enabled: false` continues to disable everything at once, and `submitErrors=false` in `plugins/faststats/config.properties` is the server-wide off switch.

### Changed
- **The plugin is now called Better End Cities.** A data pack of the same name has been on Modrinth far longer, and its author asked for the name back. The new name also says what the plugin actually does.
  - The jar is now `BetterEndCities-<version>-mc26.jar` (or `-mc263` on Minecraft 26.3), and the plugin folder is `plugins/BetterEndCities/`.
  - **Updating from 0.2.3 or earlier: rename your `plugins/BetterEnd/` folder to `plugins/BetterEndCities/` before starting the server.** It holds your city registrations, per-player loot state and snapshots. If you skip this, the plugin starts with an empty database and rediscovers cities from scratch, and your saved copies of looted cities are gone.
  - Commands and permissions are unchanged. `/betterend` and `betterend.*` still work exactly as before.
- **The documentation, store pages and `config.yml` comments are rewritten in plain English.** Same information, written for a server owner rather than a developer, with the jargon taken out.

## [0.2.3] - 2026-07-20
### Fixed
- **Every "close" button in the dialogs did nothing.** These screens stay open while you navigate between them, which means a button carries no implicit close - it has to close the dialog itself, and five of them had no action at all: **Close** on the main menu and on each settings screen, and **Close**, **Finish later** and **Done** in the setup tour. All five now close as labelled. "Finish later" still resumes on the step you left.

### Changed
- Dialogs now declare escape-to-close explicitly instead of inheriting the server default, so a screen can always be dismissed with Escape even if one of its buttons fails.

## [0.2.2] - 2026-07-20
### Fixed
- **`/betterend` and `/betterend setup` threw instead of opening.** Both build dialogs that stay open while you navigate between screens, but left the dialog's `pause` flag at its default of `true`. The server rejects a pausing dialog whose after-action leaves it paused, so every screen failed with `Dialogs that pause the game must use after_action values that unpause it after user action`. All five dialogs now declare `pause(false)` - a dedicated server never pauses regardless.

## [0.2.1] - 2026-07-20
### Fixed
- **Better End Cities did nothing on 0.1.0 and 0.2.0.** `/betterend` was registered from a scheduled task rather than during plugin enable. Paper only accepts command registration while a plugin is enabling, so it always threw `Cannot register lifecycle event handlers` - which aborted the rest of startup, leaving the ready flag unset. Every listener checks that flag, so elytra claims, per-player loot, protection and city discovery were all silently inactive, and update checking and metrics never started. The command is now registered inside `onEnable` where Paper expects it. **Updating from 0.1.0 or 0.2.0 requires no config changes - the plugin simply starts working.**
- Startup no longer depends on optional integrations: the ready flag is set before update checking and metrics initialise, and a failure in either is logged instead of disabling the plugin.

## [0.2.0] - 2026-07-19
### Changed
- **Usage metrics moved from bStats to FastStats.** No player data is collected, and the opt-out in `config.yml` (`metrics.enabled`) is unchanged. The server-wide opt-out file is now `plugins/faststats/config.properties` (`enabled=false`) instead of `plugins/bStats/config.yml`; nothing is submitted until the restart after that file is first written, so admins can always opt out before any data leaves the server.

## [0.1.0] - 2026-07-17
### Added
- **Renewable elytra item frames.** The elytra frame in an End Ship stays an item frame; punching it (vanilla pick-up) gives the player a fresh elytra while the frame stays for the next player. Frames are protected from breaking and non-player damage; player-placed frames are never touched.
- **Claim modes** - once per ship (default), re-claimable after each loot refresh, or once per player total.
- **Optional claim cost** - any item (custom/NBT items included), picked from your inventory in-game; the amount slider clamps to the item's max stack size. Free by default.
- **Floating hint** above the ship frame showing the cost (or "Punch to claim").
- **End City auto-discovery** via the server's structure data - exact piece bounds, ships included, active immediately (no approval step).
- **Per-player container loot** (Lootr-style) with a lazy per-city refresh window, shared op-editable loot templates, hopper protection, and player-placed-container detection.
- **Griefing protection**, bounds-based per structure piece - the void between towers stays buildable.
- **Structure snapshots** - gzip block snapshots captured automatically on discovery, restorable on demand (`/betterend reset`) or automatically on each loot refresh (opt-in).
- **Dialog config menu** (`/betterend`) - native MC26 dialogs with sliders, toggles and choice buttons; every change applies live.
- **Guided setup tour** (`/betterend setup`) - every setting explained in plain words, one screen at a time; ops get a one-time reminder on join until it's completed or skipped.
- **BetterAntiDupe compatibility** - claimed elytras are pre-stamped with the claimer's ownership tag when ADP is installed, and the cost picker warns when a tracked material is chosen.
- SQLite (default) or MySQL storage, Folia support, PluginPulse update checking.
