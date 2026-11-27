
# Cron Expression Parser

## Project Description

A command-line Cron Expression Parser built using Java 17 and Maven.

The application accepts a cron expression, expands its five time fields into individual values, and displays the results in a formatted table along with the associated command.

## Technologies Used

- Java 17
- Maven
- JUnit 5

## Supported Cron Syntax

| Syntax | Description | Example |
|---|---|---|
| `*` | All allowed values | `*` |
| `*/n` | Step values | `*/15` |
| `a,b` | Comma-separated values | `1,15` |
| `a-b` | Range | `1-5` |
| `a-b/n` | Range with step | `1-10/2` |
| `n` | Single numeric value | `5` |

Step values must be positive.

## Cron Field Boundaries

| Field | Allowed Values |
|---|---|
| Minute | 0–59 |
| Hour | 0–23 |
| Day of Month | 1–31 |
| Month | 1–12 |
| Day of Week | 0–7 |

## Project Structure

```text
cron-parser/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   └── java/
    │       └── com/goavega/cronparser/
    │           ├── Main.java
    │           ├── CronParser.java
    │           └── CronFieldParser.java
    └── test/
        └── java/
            └── com/goavega/cronparser/
                ├── CronParserTest.java
                └── CronFieldParserTest.java
```

## Prerequisites

- Java 17 or later
- Maven 3.6 or later

## Build the Project

```bash
mvn clean package
```

This command compiles the application, runs automated tests, and generates an executable JAR.

## Run the Application

```bash
java -jar target/cron-parser-1.0-SNAPSHOT.jar "*/15 0 1,15 * 1-5 /usr/bin/find"
```

## Example Input

```text
*/15 0 1,15 * 1-5 /usr/bin/find
```

## Expected Output

```text
minute        0 15 30 45
hour          0
day of month  1 15
month         1 2 3 4 5 6 7 8 9 10 11 12
day of week   1 2 3 4 5
command       /usr/bin/find
```

## Run Automated Tests

Execute all JUnit tests using:

```bash
mvn clean test
```

The test cases cover:

- Wildcard expressions
- Step values
- Comma-separated values
- Numeric ranges
- Ranges with steps
- Single numeric values
- Duplicate value removal
- Invalid expressions and out-of-range values
- Empty fields and commands
- Command preservation

## Assumptions and Limitations

- The cron expression contains exactly five time fields followed by a command.
- The command is preserved as provided after the five time fields.
- Numeric values are used for months and days of the week.
- Day-of-week values 0 and 7 are accepted as separate numeric values.
- Duplicate values are removed and expanded values are displayed in ascending order.
- Invalid expressions, unsupported syntax, and out-of-range values are rejected.
- Only the documented cron syntax is supported.
- This project does not execute the command or schedule cron jobs.

## Author

GOAVEGA Associate Software Engineer Assignment
