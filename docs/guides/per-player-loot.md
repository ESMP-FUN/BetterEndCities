# Per-player loot

Each player who opens an End City chest gets their own copy of what's inside,
so the first player through doesn't empty the city for everyone.

The first time a city chest is opened, its loot is rolled once. Every player
then gets their own copy of that roll, in a window titled **End City Loot**.
What a player takes from or leaves in their copy only changes their copy.

## The settings

Open `/betterend` and click **Per-player Loot**:

<figure><img src="../.gitbook/assets/menu-loot.png" alt="The Per-player Loot page: Per-player chest loot ticked, Refresh window slider at 12"><figcaption></figcaption></figure>

* **Per-player chest loot** (`loot.enabled`): the main switch. Off, city chests
  go back to vanilla: shared, first come first served. Elytra frames keep
  working.
* **Refresh window** (`loot.refresh-hours`): how many hours before a city's loot
  comes back, from 0 to 168 (a week). `0` means never.

## When loot comes back

Each city runs its own countdown:

1. The first player to loot the city starts its countdown.
2. Until it runs out, every player keeps their own copy.
3. After it runs out, the next player to open a chest clears everyone's copies
   and starts a new countdown.

Loot comes back on the first visit after the time is up, not at that exact
moment. Cities don't all refresh at once, and a city nobody visits does no
work.

| Hours | How it feels |
|---|---|
| `6` to `12` | Cities are a regular activity |
| `24` to `72` | Every few days |
| `168` | Once a week |
| `0` | Never. Each player loots each chest once |

With **Again after each loot refresh** as the claim rule, elytra claims come
back together with the loot.

## What counts as city loot

* **The city's own chests** get copies.
* **The ship's brewing stand** does too, so every player finds its two healing
  potions.
* **Chests players place** stay normal and shared, even inside a tower.
* **A chest holding items but no unopened loot** stays normal too. On worlds
  played before the plugin was installed, that's a player's own storage.
* **City chests looted before the plugin was installed** get fresh End City
  loot for each player.

{% hint style="info" %}
**Hoppers can't reach city chests,** so nobody can drain the loot everyone else
is about to get. Hoppers on a chest a player placed work as normal.
{% endhint %}

## Change what a chest gives

Staff with `betterend.admin` can change what a chest starts with for everyone:

1. Sneak and right-click the city chest. The **Loot Template (shared)** window
   opens, with a note in chat:

   <figure><img src="../.gitbook/assets/loot-template.png" alt="The Loot Template (shared) window full of gold and other loot, and the chat note: Editing the shared loot template"><figcaption></figcaption></figure>

2. Add, take out or change items.
3. Close the window. Every player's next fresh copy starts like this, and the
   change stays through resets.

Copies players already have aren't changed. `/betterend reset <id>` or the next
refresh gives everyone the new contents.

## Commands

| Command | What it does |
|---|---|
| `/betterend reset <id>` | Clear everyone's copies, and put the blocks back if a copy of the city is saved |
| `/betterend resetloot <id> <player>` | Clear one player's copies in that city, so they can loot it fresh |
| `/betterend info <id>` | Shows how long ago the city's countdown started |

Next: [Protection](protection.md).
