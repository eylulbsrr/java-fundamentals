# Java Fundamentals

Console programs written for the Java Fundamentals course at Lodz University of Technology (Erasmus+, 2026).
Plain Java, no external libraries.

| Folder | What it does | Key topics |
| --- | --- | --- |
| [`shopping-list`](shopping-list) | Menu-driven shopping list: pick a category, pick a product, view, remove and save the list | File I/O with `java.nio`, CSV parsing, custom exception, `LinkedHashMap` |
| [`telephone-directory`](telephone-directory) | Phone book of people and companies, sorted by phone number | Abstract classes, inheritance, `Comparable`, `TreeMap`, `Iterator` |
| [`vector-exceptions`](vector-exceptions) | Adds vectors typed by the user, only if they all have the same length | Custom checked exception, input parsing, error handling |

## Shopping list

- Loads the product catalog from `products.csv` (format: `Category,Product`). The program never changes this file.
- Lets the user add a product (category → product), show the list, remove a product and save the list to `shopping_list.csv`.
- A custom `CatalogException` reports a missing file, an empty catalog or a broken line.

```
cd shopping-list
javac *.java
java Main
```

## Telephone directory

- `TelephoneEntry` is an abstract class with an abstract `description()` method; `Person` and `Company` extend it.
- `Address` is its own class, and `TelephoneNumber` (country code + local number) implements `Comparable`.
- Entries are stored in a `TreeMap<TelephoneNumber, TelephoneEntry>` and printed in order with an `Iterator`.

```
cd telephone-directory
javac *.java
java Main
```

## Vector exceptions

- The number of vectors comes from a command-line argument; each vector is typed as comma-separated values.
- Values that are not numbers are skipped (for example `A`, `10a`, `$%`).
- `VectorAdder` throws a custom `DifferentVectorsLengthsException` when the lengths differ. The exception stores every vector's length, so `Main` can build its message from the exception alone.

```
cd vector-exceptions
javac *.java
java Main 3
```
