# UI-автотесты на Java

Selenium и Appium проверяют каталог [Books to Scrape](https://books.toscrape.com/) и официальное приложение Wikipedia для Android. Проект использует TestNG, Gradle Wrapper и Page Object.

Веб-тесты запускаются командой `./gradlew test` в headless Edge. Для Chrome укажите `-Dui.web.browser=chrome`. Мобильный набор запускается командой `./gradlew test -Psuite=mobile` на эмуляторе Android 11 с установленным Wikipedia 2.7.50506 и работающим Appium 2.19.0.

[Запуски и отчёты GitHub Actions](https://github.com/AndreyDikov/ui-autotests/actions)
