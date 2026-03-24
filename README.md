# RestoreBark

Плагин для **Purpur / Paper 1.21.10–1.21.11**.

## Что делает

Если игрок нажимает **ПКМ костной мукой** по:
- любому `STRIPPED_*_LOG`
- любому `STRIPPED_*_WOOD`
- `STRIPPED_CRIMSON_STEM`
- `STRIPPED_WARPED_STEM`
- `STRIPPED_CRIMSON_HYPHAE`
- `STRIPPED_WARPED_HYPHAE`
- `STRIPPED_BAMBOO_BLOCK`

то блок восстанавливается обратно в обычный вариант с корой.

## Особенности

- тратит **1 костную муку**
- работает и с **брёвнами**, и с **древесиной**, и с **бамбуковым блоком**
- сохраняет **направление блока (`axis`)**
- показывает эффект использования костной муки
- есть permission: `restorebark.use`

## Сборка

Нужен **Java 21**.

```bash
mvn clean package
```

Готовый jar появится в папке:

```bash
target/restorebark-1.0.0.jar
```

## Установка

1. Скопируй jar в папку `plugins`
2. Перезапусти сервер

## Совместимость

- Purpur 1.21.10
- Purpur 1.21.11
- Paper 1.21.10
- Paper 1.21.11
