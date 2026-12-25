# Changelog

All notable changes to Better End Cities are documented in this file.
The format follows [Common Changelog](https://common-changelog.org/) (with an Unreleased section) and [Semantic Versioning](https://semver.org/).

## [Unreleased]

## [0.6.1] - 2026-12-23

### Changed
- Check for updates less often, reuse the last answer after a restart, and announce each new version once.

### Added
- Support Minecraft 26.4.1.

### Fixed
- Stop city loot from being handed out twice through quick clicks, fast reopening, or a database that is briefly away.
- Keep loot shared by staff when the database is away, and fresh loot when a chest was left open during a refresh.
- Let players take the ship's elytra in worlds the plugin leaves alone.
- Retry a city that couldn't be saved when a player next goes near it.
- Update or remove the price notes above elytra frames on `/betterend reload`.

## [0.6.0] - 2026-12-13

### Changed
- Encrypt the MySQL connection whenever the MySQL server offers it, with a new `database.mysql.ssl` setting.
- Cut the download from 12.4 MB to 2.1 MB by using the database drivers your server already has.
- Ship one jar for Minecraft 26.1 through 26.4, which the `-mc26` and `-mc263` jars update to by themselves.
- Ask one question at a time in the setup tour, apply each answer at once, and let staff go back, pause, or stop.

### Added
- Support Minecraft 26.4, protecting brittle ice in cities and restoring the new blocks in resets.

### Fixed
- Stop dispensers outside a city from building, pouring, or lighting anything inside it.
- Charge a shulker shell when a price was set without picking an item, as the menu already showed.
- Run on Folia, which refused to load the plugin before.
- Name the whole price in the menu and tour, including experience levels.
- Fit price notes, tour text, and long buttons inside their windows and the ship's treasure room.

## [0.5.1] - 2026-10-12

### Fixed
- Stop Better Anti-Dupe 4.5.3 and newer from flagging elytras bought from a frame as dupes.

## [0.5.0] - 2026-09-25

### Added
- Change every in-game text and its colours in `messages.yml`, which adds new messages by itself and keeps your changes.

## [0.4.0] - 2026-09-23

### Changed
- Put every setting in the `/betterend` menu, with new pages for loot, protection, resets, storage, and updates.

### Added
- Add ship-only protection (`protection.scope: ship-only`) that leaves towers and bridges open.
- Let a player take the ship's dragon head once (`protection.dragon-head-takeable`).
- Charge experience levels for an elytra, with an optional price that doubles for each one bought.
- Show a faint particle shimmer around the elytra frame when a player is near (`elytra.frame-aura`).
- Give every player their own two healing potions from the ship's brewing stand.

### Fixed
- Detect Better Anti-Dupe under its current name so claimed elytras are marked as the claimer's own.
- Start on MySQL storage and save large loot copies there.
- Stop loot from being taken twice around shutdowns, reloads, and quick reopening.
- Keep a player's own filled chest in a city as an ordinary shared chest.
- Roll fresh loot in cities that were looted before the plugin was installed.
- Cover the last block on the east, top, and south edges of cities.
- Stop the server from freezing while finding elytra frames, saving cities, or running `/betterend resetloot`.
- Protect cities against buckets, pistons, withers, and falling blocks.
- Make `/betterend tp` land on the base tower and work on Folia, and let deleted cities be found again.

## [0.3.0] - 2026-09-19

*Updating from 0.2.3 or earlier: rename `plugins/BetterEnd/` to `plugins/BetterEndCities/` before starting the server, or your saved cities are lost.*

### Changed
- **Breaking:** Rename the plugin to Better End Cities, with a new jar name and plugin folder but the same commands and permissions.
- Rewrite the documentation, store pages, and `config.yml` comments in plain English.

### Added
- Add a separate `-mc263` download for Minecraft 26.3, with its own updates.
- Protect cushions in a city from being placed, taken, blown up, or knocked out.
- Send error reports about this plugin only, with personal details removed, which `metrics.error-reporting: false` turns off.

## [0.2.3] - 2026-07-20

### Fixed
- Make the Close, Finish later, and Done buttons close their windows, and let Escape always close a window.

## [0.2.2] - 2026-07-20

### Fixed
- Open `/betterend` and `/betterend setup` instead of showing an error.

## [0.2.1] - 2026-07-20

### Fixed
- Make the plugin start fully, because elytra claims, loot, protection, and city finding did nothing on 0.1.0 and 0.2.0.
- Keep the plugin running when update checks or metrics fail to start.

## [0.2.0] - 2026-07-19

### Changed
- Move usage metrics from bStats to FastStats, still without player data, with the server-wide opt-out in `plugins/faststats/config.properties`.

## [0.1.0] - 2026-07-17

*First release.*

### Added
- Give each player a fresh elytra from the End Ship's item frame while the frame stays for the next player.
- Choose whether an elytra can be claimed once per ship, after each loot refresh, or once per player.
- Set an optional price in any item, and show it above the frame.
- Find End Cities and their ships by themselves as players explore.
- Give every player their own copy of each chest's loot, and bring it back after a set time.
- Protect towers and ships from griefing while the space between towers stays buildable.
- Save a copy of each city and restore it on demand or with each loot refresh.
- Change every setting in the `/betterend` menu or the `/betterend setup` tour.
- Mark claimed elytras as the claimer's own when Better Anti-Dupe is installed.
- Store data in SQLite or MySQL, support Folia, and check for updates.
