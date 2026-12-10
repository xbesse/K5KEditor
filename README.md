# K5KEditor

Software editor for the Kawai K5000S synthesizer.

## Maintenance status

This software is no longer maintained. The author no longer owns a Kawai K5000S, so the software is provided to the community as is, in the hope that it will be useful to someone.

## Repository structure

The main software is located in the [K5KEditor](K5KEditor) directory. The other directories contain libraries required for the editor to work:

- [K5KEditor](K5KEditor) — the main software (a Java editor for the Kawai K5000S synthesizer).
- [XCLogger](XCLogger) — logging library (`xc.utils.XcLogger`).
- [XCMath](XCMath) — mathematics library (complex numbers, matrix operations, genetic algorithm).
- [XCSound](XCSound) — MIDI/SysEx support (SysEx manager, virtual MIDI devices, MIDI device scanner).
- [XCWidget](XCWidget) — reusable UI widgets (Knob, Histogram, Spectrogram) and model/view framework.

The K5KEditor software depends on the libraries in XCLogger, XCMath, XCSound and XCWidget to work.

## Requirements

- Java 11 or later
- Maven

## Building and running

Run the following commands from the repository root:

```
mvn clean compile
mvn clean package
mvn test
mvn exec:java
```

- `mvn clean compile` compiles the whole project.
- `mvn clean package` builds the JAR.
- `mvn test` runs the existing JUnit test classes (no physical MIDI hardware required).
- `mvn exec:java` runs the editor.

Running the tests requires JUnit 4.13.2 and the maven-surefire-plugin, both already configured in the root `pom.xml`.

## License

This project is licensed under the GNU General Public License v2. See [LICENSE](LICENSE) for details.
