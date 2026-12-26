# FluxB13-remap

Ремапнутая версия старого клиента Flux B13 (Minecraft 1.8.8) под имена из исходников Flux B39.11 (единое дерево `today/flux`).

<img width="1919" height="1029" alt="image" src="https://github.com/user-attachments/assets/dbd65bd2-2cc0-40a9-85fa-8d1c76e29219" />

## Состав

<img width="1919" height="1025" alt="image" src="https://github.com/user-attachments/assets/b826501e-fdaa-4713-a10e-9987f13ee618" />


- `flux-b13-b39named.jar` — переименованный клиент: классы приведены к именам B39.11/MCP, 3105 классов.
- `src/` — декомпиляция CFR (3105 `.java`).
- `mapping-b39.tsv` — 153 класса, сопоставленных с B39.11.
- `mapping-leftover.tsv` — 242 класса, перенесённых в `today/flux/*` без переименования.
- `src/summary.txt` — сводка по классам.

## Структура

- `today/flux/module/implement/{Combat,Ghost,Misc,Movement,Player,Render,World,Command}` — модули, режимы и команды.
- `today/flux/module/value` — Value/BooleanValue/FloatValue/ModeValue.
- `today/flux/event` — события и EventTarget.
- `today/flux/gui` — ClickGUI, altMgr, hud, экраны.
- `today/flux/utility`, `today/flux/misc`, `today/flux/misc` — утилиты и неклассифицированные классы (`ClassNNN`).
- Пакета `flux/*` больше нет.

## Технический статус JAR

- Устранены `ClassFormatError` (`<init>`/`<clinit>` в constant pool) и `VerifyError` (конфликты final-переопределений): 1000 исправленных объявлений методов, 0 некорректных `<init>/<clinit>`, 0 дублей сигнатур, 0 битых MethodHandle.
- Остаётся ограничение: маппинг членов ванильных классов (методы и поля) выполнялся эвристически по дескрипторам и порядку, поэтому семантически неверен в части классов (например, `BlockStone` использует `Material.sponge` вместо `rock`, `getLocalizedName` рекурсивно вызывает себя). JAR не предназначен для запуска игры в текущем виде — для игры нужен оригинальный Flux B13; для полноценного запуска требуется семантический ремап членов ванильных классов.
