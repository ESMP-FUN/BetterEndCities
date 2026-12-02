# The settings menu

Every setting can be changed in game, with sliders, switches and buttons.
Changes are saved to `config.yml` for you, and most work straight away.

## Step 1 - Open it

As an operator, or anyone with `betterend.admin`, run:

```
/betterend
```

<figure><img src="../.gitbook/assets/menu-main.png" alt="The Better End Cities menu: 1 End City registered, Elytra once per ship, a claim costs 4 x Shulker Shell, and eight buttons"><figcaption></figcaption></figure>

The top shows how many cities are registered, the claim rule and the price.
The buttons open one page each:

| Button | What it covers |
|---|---|
| **Elytra Frames** | Who can claim, what it costs, the floating note and the shimmer |
| **Choose Cost Item** | Pick what an elytra costs, straight from your inventory |
| **Per-player Loot** | Everyone's own chest copies, and how often they refresh |
| **Protection** | What players can and can't break or build in a city |
| **Finding Cities & Resets** | Finding cities, worlds to leave alone, saved copies |
| **Storage** | SQLite or MySQL, and the MySQL login |
| **Updates & Stats** | Update checks, anonymous stats, error reports, extra logging |
| **Setup Tour** | Run the tour again |

{% hint style="info" %}
**In game only.** From the console, use the [commands](../reference/commands.md).
{% endhint %}

## Step 2 - Change a setting

Click **Elytra Frames**. A settings page has a short explanation at the top,
then one line per setting. Scroll down to see them all:

<figure><img src="../.gitbook/assets/menu-elytra.png" alt="The Elytra Frames page: switches, a claim-rule button, cost and XP level sliders, and Back, Save, Save &#x26; Close and Close"><figcaption></figcaption></figure>

* **A tick box** switches a setting on or off.
* **A button with a value** cycles through the choices each time you click it.
* **A slider** sets a number. Drag it, or click along it.
* **A text box** takes typed text, such as world names.

Nothing changes until you save:

* **Save** saves, applies and goes back to the main menu.
* **Save & Close** saves, applies and closes.
* **Back** goes back to the main menu without saving.
* **Close** closes without saving.

{% hint style="warning" %}
**Choose Cost Item on this page throws away unsaved changes.** Save first,
then pick the item.
{% endhint %}

## The other pages

Each page is explained with the feature it belongs to:

* **Elytra Frames** and **Choose Cost Item**: [Elytra frames and prices](../guides/elytra-claims.md)
* **Per-player Loot**: [Per-player loot](../guides/per-player-loot.md)
* **Protection**: [Protection](../guides/protection.md)
* **Finding Cities & Resets**: [Saved copies and resets](../guides/snapshots-and-resets.md) and [Finding more cities](../guides/city-discovery.md)
* **Storage**: [Storage](../configuration/storage.md). These take effect after a restart.
* **Updates & Stats**: [Metrics and privacy](../configuration/metrics.md) and [`/betterend update`](../reference/commands.md#betterend-update). These take effect after a restart, except extra logging.

## The menu and the settings file

The menu writes straight to `config.yml`. If you edit the file by hand instead,
run `/betterend reload` afterwards.

{% hint style="warning" %}
**Close `config.yml` in your editor before using the menu,** or saving the
file later overwrites the menu's changes.
{% endhint %}

Next: [Elytra frames and prices](../guides/elytra-claims.md).
