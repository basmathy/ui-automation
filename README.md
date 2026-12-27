## ui-automation

Автотесты на Java и TestNG разделены на три группы.

- `api` проверяет получение публикации по ID и фильтрацию по `userId` в [JSONPlaceholder](https://jsonplaceholder.typicode.com/).
- `web` проверяет работу форм, динамическую загрузку контента и диалог `prompt` на сайте [The Internet](https://the-internet.herokuapp.com/).
- `mobile` проверяет поиск, открытие статей и навигацию по оглавлению в Wikipedia для Android.

## Запуск

Нужны JDK 17 или новее, переменная окружения `JAVA_HOME` с путём к JDK и доступ в интернет. Maven Wrapper скачает Maven и зависимости при первом запуске.

Примеры рассчитаны на запуск из корня проекта в Linux системе. Как запустить с Windows, смотри внизу документации.

Для запуска `api` браузер и эмулятор не нужны.

```sh
./mvnw -version
./mvnw test -Dgroups=api
```

По умолчанию группа `web` запускается в Chrome без окна. Для запуска с окном используется `-Dheadless=false`. Браузер должен быть установлен, драйвер подбирает WebDriverManager. Запуск в Firefox предусмотрен, но не проверялся.

```sh
./mvnw test -Dgroups=web
./mvnw test "-Dgroups=web,api"
```

Отдельный тест можно запустить по имени класса и метода.

```sh
./mvnw test "-Dtest=FormControlsTest#shouldSelectDropdownOption"
```

Без `-Dgroups` запускаются все три группы. Для `mobile` и полного прогона нужны отдельный [эмулятор с Wikipedia](#эмулятор-android) и запущенный [сервер Appium](#appium). В начале каждой сессии UiAutomator2 очищает данные Wikipedia и автоматически выдаёт приложению разрешения.

```sh
./mvnw test -Dgroups=mobile
./mvnw clean test
```

С учётом параметризованных тестов полный прогон включает 12 проверок. Maven сохраняет отчёты в `target/surefire-reports/`. Команда `clean` удаляет каталог `target` вместе с предыдущими отчётами.

- `index.html` содержит полный отчёт.
- `emailable-report.html` содержит краткую сводку.
- `testng-results.xml` содержит результаты по методам и параметрам.

## Настройки

Значения из [`config.properties`](src/test/resources/config.properties) можно переопределить через `-D`.

```sh
./mvnw test -Dgroups=web -Dheadless=false
./mvnw test -Dgroups=web -Dbrowser=firefox -Dheadless=false -DtimeoutSeconds=30
./mvnw test -Dgroups=api "-Dapi.baseUrl=https://jsonplaceholder.typicode.com"
```

Параметры `web.baseUrl` и `api.baseUrl` задают базовые адреса сайта и API. `timeoutSeconds` задаёт таймаут для явных ожиданий в UI, подключения к API и чтения ответа. По умолчанию он составляет 20 секунд.

В [`pom.xml`](pom.xml) версия Selenium зафиксирована через BOM с учётом [совместимости с Appium Java Client](https://github.com/appium/java-client/blob/v9.5.0/README.md#compatibility-matrix). Проверить дерево зависимостей можно командой `./mvnw dependency:tree`.

## Эмулятор Android

Перед запуском тестов нужно сверить `android.udid` с выводом `adb devices`. По умолчанию используется `emulator-5554`. Для другого эмулятора серийный номер указывается в командах `adb` и в параметре Maven, например `"-Dandroid.udid=emulator-5556"`.

Для Android SDK нужны Command-line Tools, Platform Tools, Emulator, Build Tools и образ Android 11 (`API 30`, `default`, `x86_64`). Переменная `ANDROID_HOME` должна указывать на SDK. В `PATH` нужно добавить каталоги `platform-tools`, `emulator` и `cmdline-tools/latest/bin` из SDK.

[Виртуальное устройство](https://developer.android.com/tools/avdmanager) можно создать в Android Studio или из командной строки. Команды ниже создают и запускают эмулятор Pixel 2 на компьютере с процессором x86_64 и аппаратной виртуализацией. Если имя `ui_automation` занято, в обеих командах нужно указать другое имя.

```sh
avdmanager create avd -n ui_automation -k "system-images;android-30;default;x86_64" -d pixel_2
emulator -avd ui_automation -port 5554 -no-snapshot
```

После загрузки Android нужно проверить доступ в интернет. В другом терминале можно скачать [Wikipedia 2.7.50495-r-2024-07-23](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50495-r-2024-07-23.apk) из [архива Wikimedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/).

```sh
adb devices
curl -fL "https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50495-r-2024-07-23.apk" -o wikipedia.apk
sha256sum wikipedia.apk
```

Перед установкой нужно сверить серийный номер эмулятора и контрольную сумму APK. Для этой версии SHA-256 равен `cadc460418dc46aa3987db42b802259b5eed42732327b082a9adc170d6a11fcd`.

```sh
adb -s emulator-5554 install -r wikipedia.apk
adb -s emulator-5554 shell am start -n org.wikipedia/.main.MainActivity
```

Для Android и Wikipedia нужен английский язык (США). Тест навигации ищет в статье Mars раздел «Habitability and habitation». Если заголовок изменился, нужно обновить [`ArticleDataProvider.MARS_SECTION`](src/test/java/me/basmathy/uiautomation/providers/ArticleDataProvider.java).

## Appium

Для мобильных тестов использовались Node.js 24.15.0, [Appium](https://appium.io/docs/en/latest/quickstart/requirements/) 3.1.2 и [UiAutomator2](https://appium.io/docs/en/latest/quickstart/uiauto2-driver/) 5.0.5. Для установки нужен npm 10 или новее.

```sh
npm install -g appium@3.1.2
appium driver install uiautomator2@5.0.5
appium driver doctor uiautomator2
appium --address 127.0.0.1 --port 4723
```

По умолчанию `appium.url` указывает на `http://127.0.0.1:4723`. Для установленной версии Wikipedia используются `android.appPackage=org.wikipedia` и `android.appActivity=org.wikipedia.main.MainActivity`.

Когда Appium начнёт принимать подключения, можно [запустить тесты](#запуск) в другом терминале. Сервер должен работать до конца прогона.

## Запуск примеров на Windows

В PowerShell вместо `./mvnw` используется `.\mvnw.cmd`. Аргументы Maven с точкой или запятой нужно заключать в кавычки.

```powershell
.\mvnw.cmd test "-Dgroups=web,api"
.\mvnw.cmd test -Dgroups=mobile "-Dandroid.udid=emulator-5554"
```

Скачать APK и вычислить его SHA-256 можно в PowerShell.

```powershell
curl.exe -fL "https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50495-r-2024-07-23.apk" -o wikipedia.apk
Get-FileHash -Algorithm SHA256 wikipedia.apk
```

В подготовленном окружении эмулятор и Appium можно запустить командой `.\.local\Start-Android.ps1` в отдельном окне PowerShell. Для остановки достаточно нажать `Ctrl+C`. Скрипт и инструменты из соседнего каталога `ui-checks\.local` в Git не входят.
