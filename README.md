# Countries
Display a list of countries with flag and information for each country.

### Approach :

Load Countries offline from Room database.

If there are no entries, then fetch from:  https://jsonmock.hackerrank.com/api/countries

Fetch country images from https://flagsapi.com/

For example, for Netherlands:   https://flagsapi.com/NL/flat/64.png

Save data to Room database.

### Tech stack :

UI:              Kotlin, Jetpack Compose

Network & Data:  Retrofit, REST, Room, SQLite, Gson, JSON, Coil3

Architecture:    MVVM, Repository pattern, Hilt

Asynchronicity: Kotlin Coroutines, Kotlin Flows


### Versioning :

Min SDK: 29

Target SDK: 36

Compile SDK: 37

Kotlin Version: 2.2.10

Gradle Version: 9.2.1

## Screenshot (upon launching the app, the list is scrollable):

<img width="660" height="1418" alt="2026_1101_Countries" src="https://github.com/user-attachments/assets/fc83c713-6634-4e6d-9ff0-0b174872fffb" />
