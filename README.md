# ExamenFinalPlats

Kotlin Android app (final exam project) that displays a list of assets and their details. The app uses modern Android components: Jetpack Compose for UI, ViewModel, Room for local storage, and a network layer under `network/` for API access.

**Key features**
- Lists assets and shows details.
- Local persistence with Room (`app/src/main/java/com/dmark123/examenplats/Data/db`).
- Network layer with a configurable `HttpsClientFactory` and `Api` interface.
- MVVM architecture with `ViewModel` and repository classes.

**Requirements**
- JDK 11 or newer
- Android SDK (matching project `compileSdk`/`targetSdk` in `app/build.gradle.kts`)
- Gradle wrapper (included)
- Android Studio (recommended) or command-line Gradle

**Build & run (PowerShell on Windows)**
Clone the repo, then from repository root run:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug   # installs to a connected device/emulator
```

You can also open the project in Android Studio and run it from there.

**Run unit tests**
```powershell
.\gradlew.bat test
```

**Project structure (important paths)**
- `app/src/main/java/com/dmark123/examenplats` — application package
- `Data/db` — Room `AppDatabase` and entities
- `Data/Dao` — DAO interfaces
- `Data/repository` — repository layer
- `network` — HTTP client and API definitions
- `Pages` — Compose screens and UI state files
- `ui/viewmodel` — ViewModel classes and factory

**Database schema**
Pre-generated Room schema JSON files are in `app/schemas/com.dmark123.examenplats.Data.Local.db.AppDatabase/` — useful for migrations and schema inspection.

**Configuration notes**
- API base URLs and any sensitive keys should be configured via build configs or a secure mechanism; avoid committing secrets.
- Preferences are handled with `PreferencesManager` in `Data/Local`.

**Contributing / Next steps**
- Open issues or PRs for bug fixes or feature changes.
- If you want, I can add a CONTRIBUTING.md or setup CI to run lint/tests automatically.

**License & Author**
- Project owner: `eldmark`
- Add a license file if you want this repository to be publicly licensed.

---
File created: `README.md` (project root)
