# Install it

Put one file on your server and restart. Every End City on the server works
from then on, with nothing to set up for each city.

## Step 1 - Download

Get `BetterEndCities-<version>.jar` from
[GitHub Releases](https://github.com/ESMP-FUN/BetterEndCities/releases) or
Modrinth. The same jar runs on Minecraft 26.1, 26.2, 26.3, 26.4 and newer; on
26.3 and newer it also protects cushions, and on 26.4 brittle ice.

{% hint style="info" %}
**Had a `-mc26` or `-mc263` jar before?** Up to 0.5.1 there were two downloads.
Either one updates itself to the single jar, or swap it by hand as in
[Updating](#updating) below.
{% endhint %}

## Step 2 - Install

1. Stop the server with `/stop`.
2. Put the jar in your server's `plugins/` folder.
3. Start the server and watch the console:

```
[BetterEndCities] Better End Cities starting on Paper...
[BetterEndCities] Using the support for Minecraft 26.4.
[BetterEndCities] Database pool initialized (SQLITE)
[BetterEndCities] Loaded 0 End Cities into cache
[BetterEndCities] Better End Cities ready.
```

The second line names the Minecraft version the plugin set itself up for.
`Loaded 0 End Cities` is normal on a first start: cities are added as players
travel to them.

{% hint style="warning" %}
**Errors instead?** See [Troubleshooting](../troubleshooting.md#the-plugin-wont-load).
{% endhint %}

The plugin makes a folder for itself:

```
plugins/BetterEndCities/
├── config.yml        settings (all changeable in game)
├── messages.yml      every text the plugin shows
├── database.db       cities, elytra claims and loot
├── setup-state.yml   how far the setup tour got
└── snapshots/        a saved copy of each city
```

## Step 3 - Join as an operator

Join the server as an operator. A few seconds later the plugin offers you the
setup tour in chat:

<figure><img src="../.gitbook/assets/setup-reminder.png" alt="Chat line: First time? Take the 2-minute [setup tour], or ignore this; the defaults already work."><figcaption></figcaption></figure>

This hint shows at most once a week and three times in all, and never again
once you have opened the tour. `setup.reminder: false` in `config.yml` turns it
off.

{% hint style="success" %}
**In a hurry?** Every feature is already on. You can skip the tour and go
straight to [Your first End City](first-city.md).
{% endhint %}

## Updating

1. Copy `plugins/BetterEndCities/` somewhere safe.
2. Stop the server.
3. Replace the old jar with the new one.
4. Start the server.

Your `config.yml` is kept as it is. Settings added in a newer version run on
their defaults until you change them in the menu, and new texts are added to
`messages.yml` by themselves.

`/betterend update` can also check for a new version and download it for the
next restart. See [Commands](../reference/commands.md#betterend-update).

## Tips

{% hint style="info" %}
**Folia** works with nothing to switch on. The console says `starting on Folia...`.
{% endhint %}

{% hint style="info" %}
**MySQL** is only needed when several servers share one End. See [Storage](../configuration/storage.md).
{% endhint %}

{% hint style="info" %}
**Existing worlds are fine.** Cities that were already looted still register
and get protection, saved copies and fresh per-player loot. Players who took
an elytra before you installed this can claim one again.
{% endhint %}

{% hint style="info" %}
**Better Anti-Dupe** is picked up by itself if it is installed. Claimed
elytras are marked as the claimer's own, so they never look like copies.
{% endhint %}

Next: [Run the setup tour](quick-start.md).
