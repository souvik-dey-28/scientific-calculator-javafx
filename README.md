<!-- NAV_START -->
> **Navigation:** [🏠 Code (`main`)](https://github.com/souvik-dey-28/scientific-calculator-javafx/tree/main) | [📥 `downloads` Branch](https://github.com/souvik-dey-28/scientific-calculator-javafx/tree/downloads) | [📦 Releases & Assets](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/tag/v1.0.1) | [🌐 Live Web / Download Center](https://souvik-dey-28.github.io/TCS-Scientific-Calculator/) | [📖 `DOWNLOAD.md`](https://github.com/souvik-dey-28/scientific-calculator-javafx/blob/main/DOWNLOAD.md) | [🚀 Unified Hub](https://github.com/souvik-dey-28/TCS-Scientific-Calculator)
>
> **Direct Assets (`v1.0.1`):** [⬇️ Setup (.EXE)](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/TCS-Scientific-Calculator-Setup-1.0.1-win-x64.exe) · [⬇️ Installer (.MSI)](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/TCS-Scientific-Calculator-1.0.1-win-x64.msi) · [⬇️ Portable (.EXE)](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/TCS-Scientific-Calculator-Portable-1.0.1-win-x64.exe) · [⬇️ Chrome Extension (.ZIP)](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/tcs-scientific-calculator-chrome-extension.zip) · [🌐 Open Web Calculator](https://souvik-dey-28.github.io/TCS-Scientific-Calculator/live-web/Calculator.html)
<!-- NAV_END -->

# Scientific Calculator (JavaFX Desktop)

A cross-platform JavaFX 23 desktop port of the TCS iON Scientific Calculator (`../ScientificCalculator`).

## Download & Prerequisites
- **Java JDK 24+** (e.g., Eclipse Temurin or Oracle JDK): https://adoptium.net/
- **Apache Maven**: https://maven.apache.org/download.cgi

Verify installation:
```bash
java -version
mvn -version
```

## How to Build & Run
```bash
cd F:\newfolder\scientific-calculator-javafx
mvn clean compile
mvn javafx:run
```

## Folder Structure
```text
scientific-calculator-javafx/
├── pom.xml                                             # Maven config (Java 24, JavaFX 23.0.1)
├── src/
│   └── main/
│       ├── java/com/calculator/
│       │   ├── App.java                                # JavaFX Application launcher
│       │   ├── Controller.java                         # FXML UI controller & event wiring
│       │   └── CalculatorEngine.java                   # Full oscZenoedited.js math & precedence engine
│       └── resources/com/calculator/
│           ├── layout.fxml                             # TCS layout, M indicator & Help view
│           ├── styles.css                              # JavaFX CSS theme & Sprite.png icons
│           └── Sprite.png                              # Header icon sprite sheet
├── target/                                             # Maven compiled output
├── README.md                                           # Markdown guide
└── DOWNLOAD_AND_GUIDE.txt                              # Plain-text download, structure & improvement guide
```

## Future Improvements
1. Add a Maven `jpackage` / `jlink` profile in `pom.xml` to export standalone `.exe`/`.msi`/`.deb` installers.
2. Add an Always-on-Top (`stage.setAlwaysOnTop(...)`) header pin toggle button to match the `.NET` and `Linux` Always-on-Top editions.
3. Add optional keyboard input toggle and JUnit 5 tests under `src/test/java`.



## Direct Downloads & Assets (`v1.0.1`)

- **All-in-One Download Portal**: [https://souvik-dey-28.github.io/TCS-Scientific-Calculator/](https://souvik-dey-28.github.io/TCS-Scientific-Calculator/)
- **Live TCS Web Calculator**: [https://souvik-dey-28.github.io/TCS-Scientific-Calculator/live-web/Calculator.html](https://souvik-dey-28.github.io/TCS-Scientific-Calculator/live-web/Calculator.html)
- **GitHub Releases (All Installers)**: [https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/tag/v1.0.1](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/tag/v1.0.1)

| Download | File Name | Direct Link |
| :--- | :--- | :--- |
| Unified Web & Download Center | Hosted via GitHub Pages | [Open Unified Site](https://souvik-dey-28.github.io/TCS-Scientific-Calculator/) |
| Windows Setup Wizard (`.EXE`) | `TCS-Scientific-Calculator-Setup-1.0.1-win-x64.exe` (`49.25 MB`) | [Download Setup .EXE](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/TCS-Scientific-Calculator-Setup-1.0.1-win-x64.exe) |
| Windows Installer (`.MSI`) | `TCS-Scientific-Calculator-1.0.1-win-x64.msi` (`48.46 MB`) | [Download .MSI](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/TCS-Scientific-Calculator-1.0.1-win-x64.msi) |
| Windows Portable Always-on-Top (`.EXE`) | `TCS-Scientific-Calculator-Portable-1.0.1-win-x64.exe` (`133.29 MB`) | [Download Portable .EXE](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/TCS-Scientific-Calculator-Portable-1.0.1-win-x64.exe) |
| Chrome Extension (`.ZIP`) | `tcs-scientific-calculator-chrome-extension.zip` (`30 KB`) | [Download Extension .ZIP](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/tcs-scientific-calculator-chrome-extension.zip) |
| Local Download Card (`.HTML`) | `download.html` | [Download HTML](https://github.com/souvik-dey-28/TCS-Scientific-Calculator/releases/download/v1.0.1/download.html) |

> **Why installers are in Releases & `downloads` branch:** GitHub rejects commits containing files over `100 MB` (Portable `.EXE` is `133.29 MB`), so binaries are served directly through **GitHub Releases** and linked from [`downloads`](https://github.com/souvik-dey-28/scientific-calculator-javafx/tree/downloads) & [`DOWNLOAD.md`](./DOWNLOAD.md).