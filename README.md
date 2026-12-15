# Countries
Select a region.  Display the list of countries with flag and information for that region.
Geographic regions of the world are: Asia, Europe, Africa, Americas, Oceania, and Polar.
The first 10 countries fetched from the backend are displayed.
Will later add pagination to fetch the rest from the backend as the list is scrolled.

## Screenshots (the list of countries for the selected region is scrollable):

### Select region: Asia (default)
<img width="687" height="1243" alt="Countries_Asia" src="https://github.com/user-attachments/assets/21376a01-7a57-4d7c-9e6d-fddafac9d961" />


### Select region: Europe
<img width="687" height="1243" alt="Countries_Europe" src="https://github.com/user-attachments/assets/0dbad142-eb91-4912-b482-6e2f792fed1a" />


### Select region: Africa
<img width="687" height="1243" alt="Countries_Africa" src="https://github.com/user-attachments/assets/552c2b2d-36ed-4011-8e5f-3e931f2dfbad" />


### Select region: Americas
<img width="687" height="1243" alt="Countries_Americas" src="https://github.com/user-attachments/assets/81b9bd86-1392-461f-81c9-d89598b90354" />


### Select region: Oceania
<img width="687" height="1243" alt="Countries_Oceania" src="https://github.com/user-attachments/assets/9d079b0e-3abb-4846-b740-b441087b1275" />


### Select region: Polar
<img width="687" height="1243" alt="Countries_Polar" src="https://github.com/user-attachments/assets/0028fdb0-f59c-46c2-85ff-708e728907cb" />



### Approach :

Load countries for the selected region offline from Room database first.

Fetch from backend:  https://jsonmock.hackerrank.com/api/countries

Fetch country images from backend: https://flagsapi.com/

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
