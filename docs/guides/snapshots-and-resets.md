# Saved copies and resets

A saved copy of a city's blocks lets you rebuild it exactly as it was,
undoing griefing.

## Saved by itself

With **Save a copy of each city when it's found** on (`snapshot.auto-capture`,
the default), each city is saved the moment it is found, usually before any
player reaches it. That is the **snapshot saved** in `/betterend list`.

The copies are small files in `plugins/BetterEndCities/snapshots/`, one per
city (`city_1.dat`, `city_2.dat` and so on), usually well under a megabyte
each.

{% hint style="info" %}
**Found after it was wrecked?** Then the copy is of the wrecked city. Repair it
by hand, then run `/betterend snapshot <id>` to save a new copy.
{% endhint %}

## Reset a city

```
/betterend reset 1
```

<figure><img src="../.gitbook/assets/command-reset.png" alt="Chat: Resetting city #1. City #1 reset: 122746 blocks put back, 1 loot copies cleared, fresh loot for everyone."><figcaption></figcaption></figure>

This puts the city's blocks back from its saved copy and clears everyone's loot
copies, so the next player to open a chest gets fresh loot. Without a saved
copy it only clears the loot. A ship's dragon head a player took is never put
back.

## Save a new copy

```
/betterend snapshot 1
```

Replaces the city's saved copy with its blocks as they are now. Use it after
repairing a city, or if saving was off when the city was found.

## Put blocks back on every refresh

**Put blocks back on every loot refresh** (`snapshot.auto-reset-on-refresh`) is
off by default. When on, every [loot refresh](per-player-loot.md#when-loot-comes-back)
also puts the city's blocks back.

{% hint style="warning" %}
Putting blocks back rewrites the whole city at once. Players inside can be
suffocated or pushed out, and anything built inside the city is erased.
{% endhint %}

* **Turn it on** when cities are for farming, you want them like new every
  time, or you only protect the ship.
* **Leave it off** when players build bases in cities, or your refresh time is
  short.

| Loot comes back after | Put blocks back | Result |
|---|---|---|
| `12` hours | off | **Default.** Loot comes back, blocks stay as players left them |
| `12` hours | on | The whole city renews each time |
| never (`0`) | off | Each player loots once, ever |
| never (`0`) | on | Loot never comes back; blocks only return with `/betterend reset` |

## The settings

Open `/betterend` and click **Finding Cities & Resets**:

<figure><img src="../.gitbook/assets/menu-discovery.png" alt="The Finding Cities &#x26; Resets page: finding switches, the worlds box, saving copies, putting blocks back and the largest saved copy slider"><figcaption></figcaption></figure>

The bottom half is about copies:

* **Save a copy of each city when it's found** (`snapshot.auto-capture`).
* **Put blocks back on every loot refresh** (`snapshot.auto-reset-on-refresh`).
* **Largest saved copy** (`snapshot.max-cells`, 3 million blocks): a safety
  limit far above any real city. Leave it.

The top half is on the next page.

## Smaller resets

| Command | Puts blocks back | Clears loot for | Changes |
|---|---|---|---|
| `/betterend reset <id>` | yes, if a copy is saved | everyone | the whole city |
| `/betterend resetloot <id> <player>` | no | one player | that player's chests |
| `/betterend clearclaims <id>` | no | nobody | elytra claims only |

## Deleting a city

`/betterend delete <id>` stops looking after the city and deletes its saved
copy, loot and claims. The blocks in the world stay as they are, and the city
is found again the next time it loads unless its world is left alone.

{% hint style="info" %}
**Back up `plugins/BetterEndCities/` before updating.** A saved copy can't be
made again once the city has been looted or griefed.
{% endhint %}

Next: [Finding more cities](city-discovery.md).
