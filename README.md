# Мод «Україна» (Fabric 1.20.1)

## Как получить .jar

### Вариант 1: через GitHub, без установки программ
1. Зарегистрируйтесь на github.com и создайте новый репозиторий.
2. Распакуйте архив. Нажмите "uploading an existing file" и перетащите всё СОДЕРЖИМОЕ папки ukraine-mod.
3. Папка .github скрытая и может не загрузиться. Тогда: Add file -> Create new file,
   имя `.github/workflows/build.yml`, вставьте содержимое этого файла из архива, Commit.
4. Вкладка Actions -> build -> дождитесь зелёной галочки -> внизу скачайте артефакт ukraine-mod.
5. Внутри будет ukraine-mod-1.0.0.jar (не тот, что с -sources).

### Вариант 2: на компьютере
Нужны JDK 17 и Gradle 8.8. В папке проекта: `gradle build`. Результат в build/libs.

## Установка
Fabric Loader для 1.20.1 + Fabric API. Оба .jar (мод и Fabric API) положить в папку mods.
