# VulcanAPI

VulcanAPI is the shared integration layer for Vulcan plugins. It gives other plugins one stable place to check which Vulcan modules are available, read supported data, and listen to public events.

## Current Release Focus

- Cleaner public APIs across VulcanEvents, VulcanStaff, VulcanTools, VulcanCrates, VulcanEnchants, VulcanGenBlocks, VulcanStats, VulcanVoting, and Fortress.
- Expanded Fortress reporting access for logs, punishments, player sessions, session snapshots, and alt-match results.
- Safer optional integration patterns so servers can run with only the Vulcan modules they use.
- Updated documentation for the current event systems and module support.
- Added Opaque conceal/reveal events and synchronous nametag-retention claims.

For the client-facing audit summary, see [CHANGELOG.txt](CHANGELOG.txt).

For Fortress anticheat integration details, see the Fortress module in the
[API reference](https://vulcandev.net/docs/api).

## Supported Modules

| Module | What VulcanAPI Exposes |
| --- | --- |
| VulcanEvents | Active event state, participants, spectators, event bans, and event status checks. |
| VulcanStaff | Vanish, staff mode, freeze state, and cancellable staff action events. |
| VulcanTools | Currency, booster, tool event managers, and tool event hooks. |
| VulcanCrates | Crate event hooks through the global Vulcan event bus. |
| VulcanEnchants | Enchant lookup, enchant lists, potion enchant metadata, item checks, and Bukkit enchant events. |
| VulcanGenBlocks | GenBlocks availability, plugin access, and gen bucket events. |
| VulcanStats | Player stats access when VulcanStats is loaded. |
| VulcanVoting | Voting availability and plugin access. |
| VulcanReplay | Rolling-buffer inspection, replay saves, markers, structured evidence, clip queries, and replay lifecycle events. |
| Fortress | Anticheat monitoring state, flag events, punish events, logs, punishments, sessions, and alt-match data. |
| Opaque | Per-viewer player conceal and reveal events with nametag ownership handoff, who is hidden from whom, which blocks a player is being shown a replacement for, whether a player is inside a sealed base, visibility rules that keep allies visible, per-player exemptions, and statistics. |
| Vulcan Factions | Faction lookups by id, tag, player and chunk, members, roles, claims, grace state, base boxes (read, detect, clear), base regions (read, set with any centre and radius, refresh, clear), shield state, `/f` subcommands, and Bukkit events for base box and base region changes, claims, unclaims, disbands and grace. |
| Vulcan Raid Timers | Raids and counter raids as live and finished raid nodes with their stats, starting and ending raids, and started, ended, breached, detected and phase changed events. |
| VulcanClicker | Armed and clicking state for the left, right and inventory clickers, arming control, per-player CPS overrides, whitelist checks, global enable switches, per-player blocks, and arm and hold events. |
| VulcanBosses | Loaded boss ids and names, live boss snapshots (health, phase, location, top damagers), boss and minion checks, spawning and spawn items, and boss spawn, death and despawn events. |
| VulcanNPC | Creating, finding, changing, moving and deleting NPCs, their skins, holograms, click commands and metadata, who sees them, and NPC create, delete and click events. |
| VulcanConquest | Conquest start, end, kill and zone capture events. |

## Event Systems

VulcanAPI uses two event systems depending on the module.

Use Bukkit listeners for Bukkit events from VulcanEvents, VulcanStaff, VulcanEnchants, VulcanGenBlocks, VulcanVoting, and Vulcan Factions.

Use `VulcanListener` with `net.vulcandev.vulcanapi.event.EventHandler` for `VulcanEvent` based events from Fortress, VulcanTools, VulcanCrates, Opaque, VulcanClicker, and Vulcan Raid Timers.

```java
public final class ToolListener implements net.vulcandev.vulcanapi.event.VulcanListener {
    @net.vulcandev.vulcanapi.event.EventHandler(
            priority = net.vulcandev.vulcanapi.event.EventPriority.MONITOR,
            ignoreCancelled = true)
    public void onToolUpgrade(net.vulcandev.vulcanapi.vulcantools.events.ToolUpgradeEvent event) {
    }
}
```

Vulcan events run from `LOWEST` through `MONITOR`. Cancelled events continue through the bus, but
handlers with `ignoreCancelled = true` are skipped. `MONITOR` is observation-only.

`OpaquePlayerVisibilityEvent` is synchronous and may run on a player's network event loop. It uses
UUIDs rather than Bukkit players. A nametag renderer that owns an independently tracked marker may
call `retainNametag()` during `CONCEALED`; `VISIBLE` is notification-only.

## Opaque

`OpaqueAPI` is static and safe from any thread. While Opaque is not running, queries answer with
nothing hidden and the statistics are all zero.

```java
// Party members always see each other, the way faction members do. Called off the server thread
// for every pair Opaque checks, so it reads only state the plugin keeps itself.
OpaqueAPI.registerVisibilityRule(plugin, (viewer, target) -> parties.sameParty(viewer, target));
OpaqueAPI.reevaluate(player.getUniqueId()); // after the player joins or leaves a party

// A staff member reviewing an x-ray report sees ores as they really are.
OpaqueAPI.setExempt(plugin, staff.getUniqueId(), OpaqueFeature.ANTI_XRAY, true);

// Was the player being sent stone where this diamond is when they started digging towards it?
boolean hidden = OpaqueAPI.getBlockConcealment(player, block) == OpaqueBlockConcealment.ANTI_XRAY;

// Is the player tracking someone Opaque is hiding from them? Done repeatedly, that points to ESP.
boolean watchingHidden = OpaqueAPI.isConcealed(player, target);
```

Rules and exemptions are dropped when the plugin that registered them disables. A rule never shows a
player that Bukkit or a vanish plugin hides.

## Factions and raids

Compile against `VulcanAPI.jar` with `provided` scope and add `softdepend: [VulcanLoader]`. The
classes are in `net.vulcandev.vulcanapi.factions` and `net.vulcandev.vulcanapi.raid`. Vulcan
Factions and Vulcan Raid Timers load through the Vulcan Loader after your plugin enables, so look
the APIs up when you need them, not in `onEnable`. Until they are running, `isAvailable()` and
`isEnabled()` are false and queries answer with nothing.

```java
FactionsAPI factions = FactionsAPI.getInstance();
if (factions.isAvailable()) {
    FactionInfo faction = factions.getPlayerFaction(player.getUniqueId());
    Set<FactionChunk> inBox = factions.getBaseBoxChunks(faction.getId());
    Set<FactionChunk> claimedInBox = factions.getBaseBoxChunks(faction.getId(), true);
    factions.setBaseRegion(faction.getId(), FactionChunk.of(player.getLocation()), 3);
    factions.registerSubCommand(plugin, new MySubCommand());
}

RaidAPI.getInstance().registerListener(new VulcanListener() {
    @EventHandler
    public void onBreach(RaidBreachedEvent event) {
        String defender = event.getNode().getDefendingFactionId();
    }
});
```

- The base box covers every chunk inside the detected box, claimed or not. Pass `true` to keep
  only the faction's own claims.
- The base region is the faction's claims around its centre when it was set. Call
  `refreshBaseRegion` to rebuild it from the same centre and radius after the claims change.
  Regions set before the centre was recorded cannot be refreshed until they are set again.
- `detectBaseBox` runs on the server thread and saves the box when it is found.
- `FactionBaseRegionChangeEvent` can be cancelled. Cancelling a `COMMAND` cause turns off the
  player `/f` base region command; staff commands report `STAFF_COMMAND`.
- `FactionDisbandAttemptEvent` is only fired for player disbands and can be cancelled.
  `FactionDisbandedEvent` fires once for every disband, including automatic ones.
- `FactionsGraceChangeEvent` fires within a second of grace starting, ending or moving.
- A raid's attacking faction never changes. Counter raids are nodes of type `COUNTER` (buffer)
  or `SIDE_COUNTER`, with the raid they counter as their parent, and can breach as well.
- A raid breaches the first time an explosion that breaks at least one block lands within one
  block of the defender's base box.
- Raid events are delivered on the server thread.

## VulcanBosses

`VulcanBossesAPI` reads live bosses and spawns them with the same region and enabled checks as
`/vulcanbosses spawnboss`. Boss ids are upper case (`KRAKEN`, or a custom boss's id). Snapshots
(`ActiveBoss`) are immutable copies taken when requested.

```java
if (net.vulcandev.vulcanapi.vulcanbosses.VulcanBossesAPI.isAvailable()) {
    VulcanBossesAPI bosses = VulcanBossesAPI.getInstance();
    SpawnResult result = bosses.spawnBoss("KRAKEN", location, null);
    for (ActiveBoss boss : bosses.getActiveBosses("KRAKEN")) {
        double percent = boss.getHealth() / boss.getMaxHealth();
    }
}
```

The events are Bukkit events: `BossSpawnEvent`, `BossDeathEvent` (fired before the death
announcement and rewards; carries the damage ranking) and `BossDespawnEvent` (inactivity, command,
clear or shutdown). None are cancellable.

## VulcanNPC

`VulcanNPCAPI` creates and changes NPCs. VulcanNPC loads through the Vulcan Loader, so get the
API when you need it, not in `onEnable`. While VulcanNPC is not running, `isAvailable()` is false,
lookups return null and changes do nothing.

```java
VulcanNPCAPI npcs = VulcanNPCAPI.getInstance();
if (npcs.isAvailable()) {
    NPCData npc = npcs.createNPC("Guard", location);
    npcs.setSkin(npc.getUuid(), "Notch");
    npcs.setMetadata(npc.getUuid(), "owner", "myplugin");
}
```

The events are in `net.vulcandev.vulcanapi.vulcannpc.event`: `NPCCreateEvent`,
`NPCDeleteEvent` (cancellable) and `NPCInteractEvent` (cancellable; it carries the click type).
NPCs are packet-only, so there is no Bukkit entity: use `getNPC(entity)` or `getEntityId()`.

## VulcanConquest

The conquest events are in `net.vulcandev.vulcanapi.vulcanconquest.event`:
`ConquestStartEvent`, `ConquestEndEvent` (the winner, its points and the faction leaderboard),
`ConquestKillEvent` and `ConquestZoneCaptureEvent` (the zone, the previous and new faction, and
the capturing players). None are cancellable.

## Safe Integration

Use `softdepend: [VulcanLoader]` in `plugin.yml` and check availability before calling a module API.

Avoid importing optional Vulcan module API classes at the top of your main plugin class if your plugin must still load without VulcanAPI installed. Use fully qualified class names during startup checks.

```java
private void initializeVulcanApis() {
    org.bukkit.plugin.Plugin apiPlugin = getServer().getPluginManager().getPlugin("VulcanAPI");
    if (apiPlugin == null || !apiPlugin.isEnabled()) {
        getLogger().warning("VulcanAPI not found - optional Vulcan integrations disabled");
        return;
    }

    if (net.vulcandev.vulcanapi.vulcantools.VulcanToolsAPI.isAvailable()) {
        getLogger().info("VulcanTools integration enabled");
    }

    if (net.vulcandev.vulcanapi.fortress.FortressAPI.getInstance() != null) {
        getLogger().info("Fortress integration enabled");
    }
}
```

## Installation

VulcanAPI is compiled and distributed through the Vulcan Loader in the client panel at https://vulcandev.net/.

## Optional Dependencies

- VulcanEvents
- VulcanStaff
- VulcanTools
- VulcanCrates
- VulcanEnchants
- VulcanGenBlocks
- VulcanStats
- VulcanVoting
- Opaque
- Fortress
- VulcanClicker
- VulcanBosses
- VulcanNPC
- VulcanConquest

## Support

For support and questions, contact the development team.

Authors: Xanthard, OfficialGaming

Minecraft Version: 1.7 - Latest

## License

This project is proprietary software developed by VulcanDev.
