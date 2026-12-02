# Unit Converter

A menu-driven converter for temperature, distance and weight.

## Features

- Celsius ↔ Fahrenheit, km ↔ miles, kg ↔ pounds
- One method per conversion
- Results shown with 2 decimals
- Input that isn't a number is caught and asked again
- The menu repeats until you choose Exit

## What I learned

- Writing methods with parameters and return values
- Formatting output with `printf`
- Input validation with `hasNextDouble()`

## How to run

Open this folder in IntelliJ IDEA (**File > Open**) and run `UnitConverter.java` in `src`.

Or from a terminal in this folder:

```bash
javac -d out src/*.java
java -cp out UnitConverter
```
