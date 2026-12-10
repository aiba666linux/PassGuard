# PassGuard — Password Strength Evaluator

PassGuard is a small Java 21+ desktop utility by Алдаонгаров Айбатыр. Its default interface is a Java Swing application; the original console menu remains available with `--cli`. Passwords are analyzed locally and are not persisted, logged, or sent over the network.

## Requirements

- JDK 21 or newer
- Internet access on the first Maven Wrapper run so it can download Maven 3.10.0; Maven does not need to be installed
- A graphical desktop environment for Swing. Use `--cli` in a headless environment.

## Run

In VS Code, open this folder, then choose **Terminal → New Terminal**. On Windows, run:

```bat
run.bat
mvnw.cmd test
mvnw.cmd package
java -jar target\passguard-1.0.0.jar
java -jar target\passguard-1.0.0.jar --cli
```

`run.bat` compiles through the Maven Wrapper and opens the desktop UI. The JAR has a `Main-Class` manifest entry and no runtime library dependencies, so it can be run with Java without Maven. The `--cli` option opens the retained console interface.

macOS/Linux can use `./mvnw test`, `./mvnw package`, and `java -jar target/passguard-1.0.0.jar [--cli]`.

## Desktop UI

The resizable window opens centered at 760 × 580 px with a 650 × 500 px minimum. It provides a hidden password field with show/hide toggle, Enter-to-analyze, strength rating and meter, estimated entropy, six criteria, recommendations, and clear/reset. Analysis uses the existing `PasswordAnalyzer` in a `SwingWorker`; the input character array is cleared after it is copied for analysis and the field is cleared when analysis finishes.

## Analysis

The existing service checks character classes, common passwords, repeated runs, and selected sequences. Entropy uses `L × log2(N)` as an educational estimate, not a security guarantee. Rating thresholds are heuristics centralized in `PasswordStrengthEvaluator`. See [architecture](docs/ARCHITECTURE.md), [testing](docs/TESTING.md), and the seven PlantUML sources in `docs/uml/`.
