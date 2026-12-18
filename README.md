# МК-клієнт (Fabric, Minecraft 1.21.11)

Візуальний клієнт-мод. Меню відкривається на **Right Shift**, зум — утримувати **C** (змінюється в керуванні).

## Модулі
- **Відмальовка:** Zoom, Crosshair, BlockOutline, DarkStyle (темний стиль), Fullbright, BetterWorld (погода/колір неба), SwingAnimation
- **Інтерфейс:** Interface (ватермарка, FPS, пінг, час, координати, акцентний колір), PotionHud, ArmorHud
- **Утиліти:** HpAlert, FoodInfo, AutoSprint, AutoClicker (тільки там, де дозволено сервером)

ЛКМ по модулю — вмикає/вимикає, ПКМ — відкриває налаштування. Конфіг: `.minecraft/config/mkclient.json`.

## Збірка
Потрібна Java 21.

Найнадійніше: згенеруй шаблон на https://fabricmc.net/develop/template (Minecraft 1.21.11, Yarn, без Kotlin/datagen),
потім заміни в ньому папку `src/` на `src/` з цього проєкту і запусти `./gradlew build`.
Готовий `.jar` буде в `build/libs/` (без `-sources`). Поклади його в `mods/` разом із Fabric API.

Для FPS: постав разом Sodium, Lithium, Iris (є на Modrinth).

## Збірка jar без встановлення нічого (GitHub Actions)
1. Створи новий репозиторій на github.com і завантаж туди весь вміст цієї папки (разом з `.github`).
2. Відкрий вкладку **Actions**, дочекайся зеленої галочки (~3 хв).
3. Відкрий збірку, внизу в **Artifacts** скачай `mk-client`. Усередині `mk-client-1.0.0.jar` (файл `-sources` не потрібен).
