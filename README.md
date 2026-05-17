# Magic Shop Inventory: Multi-Stage Stream Pipeline (JavaBasics_Task_487_V0.1)

## 📖 Description
Complex data processing often requires filtering out irrelevant records before transforming.
The remaining data into a completely different format. This project demonstrates a multi-stage **Java Stream API** pipeline. We process an inventory list of magical items by first filtering strings that start with the letter "a" using a predicate. Then, we transform the surviving text elements into their respective integer lengths via the `map()` operation. The final numeric values are securely collected into a new list, showcasing type transformation in functional streams.

## 📋 Requirements Compliance
- **Data Initialization**: Used an immutable baseline list of specific shop items.
- **Data Filtering**: Implemented a lambda predicate within `.filter()` to isolate items starting with "a".
- **Type Mapping**: Used `.map(String::length)` to transform `Stream<String>` into `Stream<Integer>`.
- **Collection Aggregation**: Collected final numerical results cleanly into a brand-new list using a collector.
- **Context-Rich Logging**: Standardized the output layout to make the archivist's dashboard intuitive.

## 🚀 Architectural Stack
- Java 17+ (Stream API, Collectors, Method References)

## 🏗️ Implementation Details
- **MagicInventoryApp**: The core archiving module managing the pipeline operations.

## 📋 Expected result
```text
=== Magic Shop Archivist Dashboard ===
Original Inventory: [apple, banana, apricot, cherry, avocado]
Calculated shelf space (lengths) for 'A' items: [5, 7, 7]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_487/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── MagicInventoryApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

public class MagicInventoryApp {

    public static void main(String[] args) {

        List<String> items = List.of("apple", "banana", "apricot", "cherry", "avocado");

        List<Integer> lengths = items.stream()
                .filter(item -> item.startsWith("a"))
                .map(String::length)
                .collect(Collectors.toList());

        System.out.println("=== Magic Shop Archivist Dashboard ===");
        System.out.println("Original Inventory: " + items);
        System.out.println("Calculated shelf space (lengths) for 'A' items: " + lengths);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
