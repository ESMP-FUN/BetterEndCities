# Protection

Stops players breaking, building in or blowing up End Cities, while the empty
space between towers stays free to build in.

Each tower, bridge and the ship is protected on its own, by its exact shape,
instead of one big box around the city. Every block inside is protected,
whatever it is.

## The settings

Open `/betterend` and click **Protection**:

<figure><img src="../.gitbook/assets/menu-protection.png" alt="The Protection page: Grief protection, What is protected, the dragon head, Reach past each tower, building, explosions and the hotbar note"><figcaption></figcaption></figure>

| In the menu | In `config.yml` | Default | What it does |
|---|---|---|---|
| **Grief protection** | `protection.enabled` | on | The main switch |
| **What is protected** | `protection.scope` | The whole city | `whole-city`, or `ship-only` for only the ship and the city's loot chests |
| **Players may take the ship's dragon head** | `protection.dragon-head-takeable` | off | Players may take the ship's dragon head once |
| **Reach past each tower** | `protection.piece-padding` | 3 | How many blocks protection reaches past each tower's walls |
| **Also stop players building inside** | `protection.block-place` | on | Also stop building, including water and lava buckets, and dispensers outside the city placing or pouring things into it |
| **Also protect from explosions** | `protection.block-explosions` | on | Also stop creepers, TNT and other explosions |
| **Tell players why** | `protection.notify-denied` | on | The note just above the hotbar |

Pistons, withers and falling blocks such as sand and anvils can't change a
protected city either. The ship's elytra frame is always protected.

## Letting staff through

`betterend.bypass.protection` lets a player break and build freely in cities.
**Ops have it by default.** Give it to a builder rank rather than turning
protection off.

{% hint style="warning" %}
**Testing as an op looks like protection is broken.** Use a normal account, or
take the permission away from yourself, for example with LuckPerms:

```
/lp user <you> permission set betterend.bypass.protection false
```
{% endhint %}

## Only protect the ship

Set **What is protected** to **Only the ship and the city's chests** to leave
towers and bridges open. The ship stays protected, and so do the city's own
loot chests, so their loot can't be lost for good.

Pair it with **Put blocks back on every loot refresh** so the towers are rebuilt
each time the loot comes back. See
[Saved copies and resets](snapshots-and-resets.md#put-blocks-back-on-every-refresh).

## Takeable dragon head

With **Players may take the ship's dragon head** on, a player can break the
ship's dragon head and keep it. Once taken, resetting the city never puts that
head back.

## Reach past each tower

`protection.piece-padding` covers the trim that sits just outside a tower's
edges. `3` fits vanilla cities. Higher starts protecting empty space nearby;
lower leaves trim breakable.

## Cushions (Minecraft 26.3 and newer)

Cushions aren't blocks, so they get their own protection, switched on by itself
on 26.3 and newer. A cushion can't be placed in a protected city, taken, blown
up or knocked off by a mob. Placing follows **Also stop players building
inside**. Cushions the game removes itself, such as one whose support block is
gone, are left alone.

## Brittle ice (Minecraft 26.4)

Brittle ice cracks when someone stands on it and then breaks, and a crack
spreads to brittle ice next to it. End Cities have none of their own, but if
you add some, it holds inside a protected city: players and mobs don't crack
it, and a crack from outside stops at the city's edge. Staff with
`betterend.bypass.protection` still crack it.

## Turning it off

Untick **Grief protection**, or set `protection.enabled: false`. Cities can be
broken freely; finding cities, per-player loot, elytra claims and saved copies
keep working.

{% hint style="info" %}
**Protection off and putting blocks back on** lets players wreck a city and
have it rebuilt on the next refresh.
{% endhint %}

## What it doesn't do

* It doesn't read land-claim plugins (Residence, Lands, GriefPrevention).
* It doesn't read or create WorldGuard regions.
* It doesn't decide who can open chests; [per-player loot](per-player-loot.md)
  handles what's inside.

If your server needs one of these, ask on [Discord](https://discord.gg/aWMU2JNXex).

Next: [Saved copies and resets](snapshots-and-resets.md).
