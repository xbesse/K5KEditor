# AGENTS.md

## 1. Project Overview

- **Project**: K5KEditor (Legacy V0.77.2).
- **Purpose**: Java Swing software editor for the Kawai K5000S synthesizer.
- **License**: GNU General Public License v2 (GPLv2).
- **Status**: Legacy codebase. Preserve existing behavior unless the task explicitly requests a behavioral change.

## 2. Repository Structure

The repository uses five flat Java source roots without standard Maven `src/main/java` directories:

- `K5KEditor/src`: Main application (`k5keditor.*`), organized in MVC (`model`, `view`, `controler`), `command`, `event`, `i18n`, `io`, `sysex`, and `utils`.
- `XCLogger/src`: Logging wrapper (`xc.utils.XcLogger`) using Apache Commons Logging.
- `XCMath/src`: Math utilities (complex numbers, matrices, genetic algorithm).
- `XCSound/src`: MIDI and SysEx engine (`xc.sound.midi.sysexmanager.SysexManager`, device scanner, virtual devices).
- `XCWidget/src`: Reusable Swing widgets (`Knob`, `Histogram`, `Spectrogram`).

Runtime files expected in the working directory (`user.dir`):

- `k5keditor.properties`: MIDI and default patch configuration.
- `data/init.KA1`: Default binary Tone patch (974 bytes for 1 additive source).
- `data/analogwaveform/`: Optional analog waveform directory.

## 3. Build and Run Commands

Use the root `pom.xml` with Maven:

- **Compile**: `mvn clean compile`
- **Package JAR**: `mvn clean package`
- **Run application**: `mvn exec:java`
- **Run tests**: `mvn test`
- **Run a single test class**: `mvn test -Dtest=VirtualMidiDeviceProviderTestCase`

Build rules:

- Run `mvn clean compile` after every code change.
- Run `mvn test` to execute the existing JUnit test classes (they run without physical MIDI hardware).
- Do not move source files into `src/main/java` unless explicitly requested.
- If compilation fails with `unmappable character`, set `<project.build.sourceEncoding>ISO-8859-1</project.build.sourceEncoding>` in `pom.xml`.

## 4. Architecture Conventions

- **Model (`k5keditor.model`)**: Uses Composite (`AbstractK5KObject`, `K5KObjectComposite`, `K5KObjectLeaf`), Visitor (`AbstractVisitor`, `Copier`, `Paster`), Decorator (`K5KObjectDecorator`), Null Object (`NullK5KObject`), and Singleton (`ModelManager`).
- **MIDI/SysEx (`XCSound` and `k5keditor.sysex`)**: `SysexManager` buffers `SysexMessage` instances in a `LinkedBlockingQueue` and sends them from a dedicated daemon thread (`Midi Sender`).
- **File I/O (`k5keditor.io`)**: Keep format-specific logic isolated in dedicated classes (`Ka1SyxLoader`, `Ka1Saver`, `K5kLoader`, `K5kSaver`, `WavLoader`).
- **Internationalization (`k5keditor.i18n`)**: Load UI strings through `Constant.getI18n(key)`. Do not hardcode user-facing strings.

## 5. Known Legacy Hazards

Account for these existing defects before modifying related code:

- **Hard JVM exit without MIDI hardware**: `SysexManager.initializeReceiver()` calls `System.exit(1)` if no external MIDI device exists. Headless or offline runs fail unless this is guarded or mocked.
- **CPU busy-waiting**: `SysexManager.waitForDeviceAvailability()` uses a `while` loop on `System.currentTimeMillis()` instead of `Thread.sleep()`.
- **Thread safety in `SysexManager`**: `receiver`, `packetSize`, and `packetDelay` are not `volatile`, and `sysexListeners` is an unsynchronized `ArrayList`.
- **Resource leaks in `Constant.java`**: `getProp()` and `setProp()` open `FileInputStream` and `FileOutputStream` without closing them. `getProp()` reloads `k5keditor.properties` on every call.
- **Unfinished Combi mode**: `ModelManager.constructCombiModel()` and `ModelManager.initializeCombiData()` are empty stubs (`// TODO`).
- **Startup bounds checks**: `K5KEditor.initializeMidiReceiver()` accesses `infos[0]` without checking `infos.length > 0`.

## 6. Agent Rules

- **Scope**: Modify only the files required by the task.
- **Verification**: Never report a task as complete until `mvn clean compile` succeeds with zero errors.
- **Dependencies**: Do not add new external libraries to `pom.xml` without stating the reason.
- **Testing**: Write unit tests so they execute without physical MIDI hardware.
- **Code style**: Keep `final` on method parameters and local variables to match existing codebase style. Preserve GPLv2 headers in existing files.
