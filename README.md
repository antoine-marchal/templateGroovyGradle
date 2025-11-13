# Gradle Template for Groovy Projects

A simple template for building Groovy applications using Gradle. This project demonstrates a basic CLI application with picocli, and includes tasks for creating executable JARs and Windows EXEs.

## Features

- Groovy compilation with Java 11 compatibility
- CLI interface using picocli
- Fat JAR creation (includes all dependencies)
- Windows EXE generation using Launch4j
- Local dependencies (no remote repositories required)

## Prerequisites

- Java 11 or higher
- Gradle (or use the included Gradle wrapper)

## Building

### Compile and build
```bash
gradle build
```

### Create executable JAR
```bash
gradle fatJar
```
This creates `dist/my-groovy-project-1.0.0.jar`

### Create Windows EXE
```bash
gradle fatExe
```
This creates `dist/my-groovy-project.exe` (requires Launch4j)

## Running

### Run directly
```bash
gradle run
```

### Run the JAR
```bash
java -jar dist/my-groovy-project-1.0.0.jar
```

## Usage

The demo CLI accepts a name option:

```bash
gradle run --args="-n Alice"
# or
java -jar dist/my-groovy-project-1.0.0.jar -n Alice
```

Options:
- `-n, --name`: Your name (default: world)
- `-h, --help`: Show help message

## Project Structure

- `src/`: Groovy source files
- `lib/`: Local JAR dependencies
- `l4j/`: Launch4j tools for EXE creation
- `build.gradle`: Gradle build configuration

