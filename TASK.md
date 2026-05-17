### Imagine you're the chief archivist at an ancient magic shop full of wondrous objects. Your task is to take inventory, but you're only interested in the names of items that begin with the letter "A." Furthermore, you need to quickly determine their lengths to understand how much shelf space they take up.

#### - Start with a full list of items: "apple," "banana," "apricot," "cherry," "avocado."

#### - Then, using the magic of data streams, filter out only those names that begin with "A," instantly convert each to its numeric length, and collect these lengths into a convenient list for further analysis.

#### - Finally, print the resulting list to organize your storage.

```java

import java.util.List;
import java.util.stream.Collectors;

public class MagicInventoryApp {
    public static void main(String[] args) {
        // Initial list of item names
        List<String> items = List.of("apple", "banana", "apricot", "cherry", "avocado");
        
        // Process the list using the Stream API:
        // 1) filter — retain strings that begin with 'a'
        // 2) map — replace the string with its length
        // 3) collect — collect the lengths into a new list
        
        // Print the resulting list of lengths
        System.out.println(lengths);
    }
}
```
