# UI-автотесты на Java

[![UI tests](https://github.com/AndreyDikov/ui-autotests/actions/workflows/ui.yml/badge.svg)](https://github.com/AndreyDikov/ui-autotests/actions/workflows/ui.yml)

Проект проверяет два пользовательских интерфейса. В каталоге [Books to Scrape](https://books.toscrape.com/) читатель выбирает книгу и сверяет её данные. В приложении [Wikipedia для Android](https://github.com/wikimedia/apps-android-wikipedia) он знакомится с приложением, меняет языки и пользуется поиском.

| Набор | Инструменты | Запуск в PowerShell |
|---|---|---|
| Каталог | Selenium WebDriver 4.28.1, Edge или Chrome | `.\gradlew.bat test` |
| Wikipedia | Appium Java Client 9.4.0, UiAutomator2 | `.\gradlew.bat test -Psuite=mobile` |
| Оба | TestNG 7.11.0, Gradle Wrapper 9.5.1 | `.\gradlew.bat test -Psuite=all` |

## Результаты проверки

[Запуск GitHub Actions для версии 16463d6](https://github.com/AndreyDikov/ui-autotests/actions/runs/52106919503) завершился успешно. Те же тесты прошли локально на Windows с Amazon Corretto 21.0.11. Эмуляторы использовали Android 11 (API 30, x86_64), English (US) и Wikipedia 2.7.50506.

| Набор | Локально на Windows | GitHub Actions на Ubuntu |
|---|---|---|
| Каталог | Edge 159.0.4402.78 · 7 из 7 | [Chrome · 7 из 7](https://github.com/AndreyDikov/ui-autotests/actions/runs/52106919503/job/161120735600) |
| Wikipedia | Android Emulator · 5 из 5 | [Pixel 2 AVD · 5 из 5](https://github.com/AndreyDikov/ui-autotests/actions/runs/52106919503/job/161120735813) |

В общем локальном отчёте Gradle за 27 декабря 2026 года зафиксировано 12 тестов, 0 ошибок и 0 пропусков. Длительность прогона составила 1 мин 48 с.

## Что проверяют тесты

### Веб-каталог

| Сценарий | Проверяемый результат |
|---|---|
| Открытие главной страницы | Заголовок All products, всего 1000 книг, на первой странице 20 разных названий |
| Фильтр по категории | Для Travel доступны 11 книг, для Mystery — 32. Проверяются заголовок, размер страницы и первая книга каждой категории |
| Переход вперёд и назад | На второй странице другие книги. При возврате восстанавливается исходный порядок |
| Открытие карточки | Название и цена совпадают с каталогом, проверяются цена £51.77 и код UPC книги A Light in the Attic |
| Категория из карточки | Ссылка Poetry ведёт к подборке, в которой есть открытая книга |
| Возврат на главную | Ссылка Home из карточки книги в Travel возвращает на первую страницу полного каталога |

TestNG запускает метод фильтрации дважды через `@DataProvider`. Шесть методов дают семь отдельных проверок. Ожидаемые значения относятся к учебному набору данных сайта.

### Wikipedia

| Сценарий | Проверяемый результат |
|---|---|
| Знакомство с приложением | После приветствия последовательно открываются экраны Explore и Reading lists |
| Пропуск знакомства | Появляются нижняя панель навигации и поле Search Wikipedia |
| Очистка запроса | Введённый запрос Mars удаляется, поле остаётся доступным |
| Добавление языка | Запрос `francais` находит Français. После выбора в списке остаётся EN и добавляется FR |
| Открытие статьи | Из результатов поиска выбирается точное совпадение Mars, проверяется заголовок открытой статьи |

## Подготовка

Потребуются JDK 17 или 21 и доступ в интернет. Укажите путь к JDK в `JAVA_HOME`. Gradle Wrapper скачивает Gradle, а зависимости из Maven Central перечислены в [build.gradle](build.gradle).

```powershell
git clone https://github.com/AndreyDikov/ui-autotests.git
cd ui-autotests
.\gradlew.bat --version
```

При работе из ZIP распакуйте архив и откройте терминал в папке с `build.gradle`. В Linux и macOS замените `.\gradlew.bat` на `./gradlew`. Если ZIP не сохранил права на запуск, выполните `chmod +x gradlew`.

## Веб-тесты

Установите Edge или Chrome. Каждый тест открывает новый браузер в фоновом режиме с отдельным профилем. По умолчанию Selenium Manager подбирает драйвер автоматически.

```powershell
.\gradlew.bat test
.\gradlew.bat test "-Dui.web.browser=chrome"
.\gradlew.bat test --tests "*CatalogTest.bookDetailsMatchTheCatalog"
```

Если сеть ограничивает загрузку драйверов, укажите исполняемый файл подходящей версии вручную.

```powershell
.\gradlew.bat test "-Dui.web.driver=C:\tools\msedgedriver.exe"
```

## Android-тесты

Используйте отдельный тестовый эмулятор. **Перед каждым методом Appium сбрасывает данные Wikipedia**, чтобы воспроизвести первый запуск. Не выбирайте устройство с личными данными приложения.

1. Установите Android SDK через Android Studio. В SDK Manager выберите Platform-Tools, Build-Tools, Android Emulator, Android SDK Platform 30 и образ Android 11 (API 30) x86_64. Установите Node.js 22 с npm.
2. В Device Manager создайте виртуальное устройство Pixel 2 с этим образом. Запустите его с системным языком English (United States) и доступом в интернет. Дождитесь загрузки Android.
3. Укажите путь к SDK в `ANDROID_HOME`. Проверьте, что `adb devices` показывает эмулятор в состоянии `device`. В примере используется стандартный путь SDK на Windows и серийный номер `emulator-5554`.

```powershell
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
$env:Path = "$env:JAVA_HOME\bin;$env:ANDROID_HOME\platform-tools;$env:ANDROID_HOME\emulator;$env:Path"
adb devices
```

4. Установите [стабильный APK из архива Wikimedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50506-r-2024-10-08.apk). Локаторы рассчитаны на [релиз 2.7.50506](https://github.com/wikimedia/apps-android-wikipedia/tree/9fac4e66da3a8f9a6a5633ab13d8569dd3f049d4). Для воспроизводимости используйте чистый эмулятор без другой версии Wikipedia.

```powershell
curl.exe -fL --retry 3 -o wikipedia.apk https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50506-r-2024-10-08.apk
adb -s emulator-5554 install -g wikipedia.apk
adb -s emulator-5554 shell pm path org.wikipedia
```

5. В этом же терминале установите и запустите локальный сервер. Установка npm и драйвера нужна только один раз.

```powershell
npm.cmd install -g appium@2.19.0
appium.cmd driver install uiautomator2@4.2.9
appium.cmd driver list --installed
appium.cmd --address 127.0.0.1 --port 4723
```

6. Оставьте сервер запущенным. Во втором терминале в корне проекта проверьте его доступность и запустите тесты. Если серийный номер отличается, замените его значением из `adb devices`.

```powershell
curl.exe http://127.0.0.1:4723/status
.\gradlew.bat test -Psuite=mobile "-Dui.mobile.udid=emulator-5554"
```

После прогона остановите сервер сочетанием Ctrl+C. Для Linux команды установки и старта те же, используйте `npm`, `appium`, `curl` и путь к SDK вашей системы.

## Конфигурация и структура

Значения по умолчанию хранятся в [config.properties](src/test/resources/config.properties). Системное свойство `-Dui.<ключ>=<значение>` имеет приоритет. Например, `"-Dui.mobile.timeout=45"` увеличивает ожидание элементов до 45 секунд. Параметр Gradle `-Psuite` принимает `web`, `mobile` или `all`.

| Ключ | Назначение |
|---|---|
| `web.url`, `web.browser` | Адрес каталога и браузер (`edge` или `chrome`) |
| `web.timeout`, `mobile.timeout` | Максимальное время явного ожидания в секундах |
| `mobile.server`, `mobile.udid` | Адрес сервера Appium и идентификатор устройства |
| `mobile.package`, `mobile.activity` | Пакет и стартовая Activity приложения |

В [src/test/java/portfolio/qa](src/test/java/portfolio/qa) классы `pages/web` и `pages/mobile` содержат локаторы, действия и ожидания. В `tests/web` и `tests/mobile` находятся сценарии и проверки. В `support` вынесены чтение настроек, создание браузера и общие методы ожидания. TestNG создаёт и закрывает сессии через `@BeforeMethod` и `@AfterMethod(alwaysRun = true)`.

## Отчёты и CI

После выполнения откройте локальный HTML-отчёт `build/reports/tests/test/index.html` из папки проекта. XML-файлы для CI находятся в `build/test-results/test/`. Повторный запуск обновляет отчёт. Для общего отчёта запустите `-Psuite=all`.

В [GitHub Actions](https://github.com/AndreyDikov/ui-autotests/actions/workflows/ui.yml) выберите **Run workflow** или откройте существующий запуск. Две независимые задачи проверяют Chrome и Android на Ubuntu. В разделе Artifacts доступны архивы `web-report` и `android-report`. Распакуйте нужный архив и откройте `index.html`. Для диагностики сбоя в CI сохраняется XML иерархии элементов тестового эмулятора. Локально эта опция выключена.
