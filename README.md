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
