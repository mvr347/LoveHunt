# LoveHunt — заметки для Claude

## Грабли (аудит 2026-12-07)

- **`Bukkit.getOfflinePlayer(String)` на главном потоке** может зависнуть на запросе к Mojang для имени вне кэша и никогда не
  возвращает null (выдумывает оффлайн-UUID). Для имён из команд и GUI — только `util/PlayerLookup.knownPlayer` (игрок онлайн
  или профиль в кэше и он играл здесь). Вариант с UUID дешёвый, его можно звать свободно.
- **`softdepend` должен называть плагин так же, как `getPlugin(...)` в коде.** В `plugin.yml` стояло `Clans`, а плагин называется
  `LoveClans` (`ReflectionClansProvider`): порядок загрузки не гарантировался, `getPlugin("LoveClans")` в `onEnable` мог дать null.
- Ветка по умолчанию — `master`.
