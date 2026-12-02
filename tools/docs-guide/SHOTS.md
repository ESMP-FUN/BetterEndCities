# Docs pictures: shot list

Every picture in `docs/.gitbook/assets/`, in the order they are taken. Each
one depends only on the shots above it. `install.sh` builds the server,
`crops.py` cuts the full grabs into the pictures the pages use.

## The setup

* **Server.** `test-servers/profiles/betterend-docs-26.3`, made by `install.sh`:
  Paper 26.3-258, offline mode, port 25599, only the Better End Cities jar from
  `build/libs`, seed `emerald-smp`, peaceful, console commands not echoed to
  ops (`broadcast-console-to-ops=false`). Gamerules set once from the console:
  `advance_time false`, `advance_weather false`, `log_admin_commands false`,
  `show_advancement_messages false`, then `time set noon`. FastStats switched
  off in `plugins/faststats/config.properties`.
* **The city.** `execute in minecraft:the_end positioned 1200 60 0 run locate
  structure minecraft:end_city` gives the city at 1360, 32. It has a ship and
  101 pieces. The ship's elytra frame is at 1448 124.5 61.5 facing west, the
  two chests at 1447 123 60 and 1447 123 62. Before the first shot, delete
  `plugins/BetterEndCities/` so the city is found as #1 with the player there.
* **Plugin settings.** All defaults. The tour in the pictures sets the price to
  4 shulker shells and leaves the rest as it is.
* **Player.** The hidden test client as `BSTester` (offline account): an
  operator in creative for the admin shots, deopped and in survival for the
  player shots.
* **Client.** Minecraft 26.3 on Xephyr `:5` at 1280x800, GUI scale 2, FOV 70,
  render distance 2, max FPS 15, sound off. Chat cleared before each chat shot
  (F3+D). Driven with `drive.py` here (`attack` punches, `use` right clicks,
  `sneakuse` sneaks and right clicks, none of them move the camera).
* **The tour hint** only shows to an operator who never opened the tour. To
  retake shot 1, stop the server and delete
  `plugins/BetterEndCities/setup-state.yml` first.

## Positions

| What | Console command |
| --- | --- |
| Facing the frame from the room | `execute in minecraft:the_end run tp BSTester 1443.5 123 61.5 facing 1448 122.9 61.5` |
| On the step in front of the frame | `execute in minecraft:the_end run tp BSTester 1446.5 123 61.5 facing 1448 122.9 61.5` |
| Facing the left chest | `... tp BSTester 1446.5 123 61.5 facing 1447.5 121.9 60.5` |
| Facing the right chest | `... tp BSTester 1446.5 123 61.5 facing 1447.5 121.9 62.5` |
| Facing the wall left of the frame | `... tp BSTester 1446.5 123 61.5 facing 1448 122.9 59.8` |
| Outside the ship (spectator, F1) | `... tp BSTester 1418 132 88 facing 1440 118 61` |

`tp ... facing` aims from the feet, so the target's height is given 1.62
blocks lower than the point to look at.

## Shots

| # | Grab | Picture | Page | What it shows | Needs |
| --- | --- | --- | --- | --- | --- |
| 1 | 01-join | setup-reminder.png | installation | The chat hint with [setup tour] | First join, operator, tour never opened |
| 2 | 02-welcome | tour-welcome.png | quick-start | Tour welcome window | `/betterend setup start`, wait for the chat toast to go |
| 3 | 03-step1 | tour-elytra.png | quick-start | Question 1 of 12 | Start the tour |
| 4 | 04-step2 | tour-claim-mode.png | quick-start, store page | Question 2, three choices | Turn on |
| 5 | 05-step3 | tour-cost.png | quick-start | Question 3, Free to 16 | Once per ship |
| 6 | 08-step7 | tour-refresh.png | quick-start | Question 7, Never to After a week | 4, None, Turn on, Turn on |
| 7 | 09-step9 | tour-scope.png | quick-start | Question 9, whole city or ship only | After 12 hours, Turn on |
| 8 | 10-step12 | tour-auto-reset.png | quick-start | Question 12, Currently: Off | The whole city, Turn on, Turn on |
| 9 | 11-finish | tour-finish.png | quick-start | Setup complete, 4 x Shulker Shell | Turn off |
| 10 | 12-discovered | discovery-message.png | first-city | Discovered End City #1 | Done, F3+D, teleport to the frame room, grab as the console logs it |
| 11 | 13-frame | player-frame.png | what-players-see, README, store page | Frame, chests and the price note | Kill the shulkers, facing the frame from the room |
| 12 | 14-price | player-price.png | what-players-see | This elytra costs 4 x Shulker Shell | Deop, survival, on the step, `use` |
| 13 | 15-claimed | player-claimed.png | what-players-see, store page | Elytra claimed. Happy flying! | Kill dropped items, `clear`, give 4 shulker shells, `attack` |
| 14 | 16-already | player-already-claimed.png | what-players-see | You've already claimed this ship's elytra. | `attack` again |
| 15 | 17-loot | player-loot.png | what-players-see | End City Loot window | Facing the left chest, `use` |
| 16 | 18-protected | player-protected.png | what-players-see | This End City is protected. | Diamond pickaxe, facing the wall, `attack 1.5` |
| 17 | 19-menu | menu-main.png | config-menu | Main menu | Op, creative, `/betterend` |
| 18 | 21-elytra-bottom | menu-elytra.png | config-menu | Elytra Frames page scrolled to the bottom | Elytra Frames, scroll down |
| 19 | 22-loot | menu-loot.png | per-player-loot | Per-player Loot page | Back, Per-player Loot |
| 20 | 23-protection | menu-protection.png | protection | Protection page scrolled down | Back, Protection, scroll |
| 21 | 24-discovery | menu-discovery.png | snapshots-and-resets | Finding Cities & Resets scrolled down | Back, Finding Cities & Resets, scroll |
| 22 | 25-picker | cost-picker.png | elytra-claims | Cost item window, shell tooltip | Give pearls, diamonds, membranes; Back, Choose Cost Item, hover the shell |
| 23 | 26-template | loot-template.png | per-player-loot | Loot Template (shared) and the chat note | Escape, `clear`, facing the right chest, `sneakuse` |
| 24 | 27-list | command-list.png | first-city | `/betterend list` | Escape, F3+D |
| 25 | 28-info | command-info.png | first-city | `/betterend info 1` | F3+D |
| 26 | 29-reset | command-reset.png | snapshots-and-resets | `/betterend reset 1` | F3+D, wait 4 seconds |
| 27 | 30-hero | hero-ship.png | docs README | The ship from outside | Spectator, outside the ship, F1 |

Afterwards: `python3 tools/docs-guide/crops.py <grab folder>`, then
`oxipng -o 4 --strip safe docs/.gitbook/assets/*.png`.
