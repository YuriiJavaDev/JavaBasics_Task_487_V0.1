package com.yurii.pavlenko.app;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application for filtering specific inventory items and computing their character lengths using Streams.
 */
public class MagicInventoryApp {

    public static void main(String[] args) {
        // Initial list of item names
        List<String> items = List.of("apple", "banana", "apricot", "cherry", "avocado");

        // Building a multi-stage data stream pipeline
        List<Integer> lengths = items.stream()
                // Filter out items that do not start with the letter "a"
                .filter(item -> item.startsWith("a"))
                // Transform each remaining String element into its Integer length
                .map(String::length)
                // Collect the resulting numbers into a new list
                .collect(Collectors.toList());

        // Context-aware dashboard console output
        System.out.println("=== Magic Shop Archivist Dashboard ===");
        System.out.println("Original Inventory: " + items);
        System.out.println("Calculated shelf space (lengths) for 'A' items: " + lengths);
    }
}