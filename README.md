# VoiceTab

Shows Simple Voice Chat status (🔊 speaking / 🔈 connected / 🔇 muted) in the TAB plugin.

## Requirements
Paper/Spigot 1.20+, Java 17+, [Simple Voice Chat](https://modrinth.com/plugin/simple-voice-chat),
[PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/), [TAB](https://github.com/NEZNAMY/TAB)

## Install
1. Drop `VoiceTab-1.0.0.jar` into `plugins/` and restart.
2. In TAB's `config.yml`, add a fast refresh for the placeholder:
   ```yaml
   placeholderapi-refresh-intervals:
     default-refresh-interval: 500
     "%voicetab_icon%": 200
     "%voicetab_status%": 200
   ```
3. In TAB's `groups.yml` (or `config.yml` for the whole server) put it in the tab name:
   ```yaml
   _DEFAULT_:
     tabprefix: "%voicetab_icon%"
   ```
4. `/tab reload`

## Placeholders
`%voicetab_icon%`, `%voicetab_status%`, `%voicetab_speaking%`, `%voicetab_connected%`

Edit icons and text in `plugins/VoiceTab/config.yml`, then run `/voicetab`.
