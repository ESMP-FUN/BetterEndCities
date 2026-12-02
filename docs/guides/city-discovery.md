# Finding more cities

Every End City registers itself the first time a player gets close enough for
it to load, the same way your [first city](../getting-started/first-city.md)
did. There is nothing to select or approve.

The plugin reads each city's exact shape from the world: every tower, bridge
and the ship. A looted or damaged city still registers correctly, and it starts
working as soon as it's found.

## The settings

The top half of **Finding Cities & Resets** in `/betterend`:

| In the menu | In `config.yml` | Default | What it does |
|---|---|---|---|
| **Register new End Cities automatically** | `discovery.enabled` | on | Off: no new cities. Cities already found keep working |
| **Also check areas already loaded at startup** | `discovery.startup-sweep` | on | Also checks the areas loaded when the server starts, which would otherwise be missed until they load again |
| **Worlds to leave alone** | `discovery.excluded-worlds` | empty | Worlds whose cities behave exactly like vanilla |

## Leave a world alone

Type the world names in **Worlds to leave alone**, separated by commas, for
example `end_vanilla, resource_end`. In `config.yml`:

```yaml
discovery:
  excluded-worlds:
    - end_vanilla
    - resource_end
```

Capital letters don't matter. Cities there are never registered.

{% hint style="info" %}
Cities registered before you left a world alone keep working. Remove them:

```
/betterend list          # find the numbers
/betterend delete <id>   # remove each one
```
{% endhint %}

## Which cities can register

* **Naturally generated cities** always register.
* **Cities from a datapack or custom world generation** register if they
  generate as real structures.
* **Cities built by hand or pasted from a schematic** can't, because the world
  has no record of them as a structure.

## Commands

| Command | Shows or does |
|---|---|
| `/betterend list` | Every registered city and its number |
| `/betterend info <id>` | Size, number of pieces, ship, saved copy, loot countdown |
| `/betterend tp <id>` | Teleports you on top of the city's first tower |
| `/betterend delete <id>` | Stops looking after it |

Press Tab to fill in city numbers.

{% hint style="warning" %}
**`delete` doesn't demolish anything.** The blocks stay, and the city is found
again the next time it loads, unless you've left its world alone or turned off
**Register new End Cities automatically**.
{% endhint %}

Next: [Settings the tour doesn't ask about](../getting-started/basic-configuration.md).
