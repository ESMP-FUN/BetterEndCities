# Settings the tour doesn't ask about

The tour covers the main choices. These are the rest, and the defaults suit
most servers. Each one is in the [settings menu](config-menu.md) as well as in
`config.yml`.

## Elytra

* **Price doubles with each elytra bought** (`elytra.cost.double-each-claim`,
  off): see [Doubling price](../guides/elytra-claims.md#doubling-price).
* **Shimmer around the frame** (`elytra.frame-aura`, off): a faint shimmer of
  particles near the frame when a player is close.

## Protection

* **Players may take the ship's dragon head** (`protection.dragon-head-takeable`,
  off): a player can take it once, and resets never put it back.
* **Reach past each tower** (`protection.piece-padding`, `3`): how far
  protection reaches past each tower's walls, to cover the trim.
* **Also stop players building inside** (`protection.block-place`, on).
* **Also protect from explosions** (`protection.block-explosions`, on).

## Finding cities

* **Also check areas already loaded at startup** (`discovery.startup-sweep`, on):
  turn it off only if startup is noticeably slow.
* **Worlds to leave alone** (`discovery.excluded-worlds`): see
  [Leave a world alone](../guides/city-discovery.md#leave-a-world-alone).

## Storage, updates and stats

* **Storage** (`database.type`, `sqlite`): MySQL is only for several servers
  sharing one End. See [Storage](../configuration/storage.md).
* **When a new version comes out**: off, check quietly, tell staff, or download
  it by itself for the next restart. See [`/betterend update`](../reference/commands.md#betterend-update).
* **Send anonymous usage stats** and **Send automatic error reports**
  (`metrics.enabled`, `metrics.error-reporting`, on): see
  [Metrics and privacy](../configuration/metrics.md).

## Leave these alone

* **Largest saved copy** (`snapshot.max-cells`, 3 million blocks): a memory
  limit far above any real city.
* **Extra logging** (`debug.verbose-logging`, off): noisy, for a bug report
  only.
* **The join hint** (`setup.reminder`, on): the tour hint for staff. It stops
  by itself once the tour has been opened.

Every setting with its default is in the [config.yml reference](../configuration/config.yml.md).

Next: [Commands](../reference/commands.md).
