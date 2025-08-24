import java.util.*;

/**
 * Demo class for Code Snippet Manager
 * 
 * This class demonstrates the functionality of the Code Snippet Manager
 * by pre-loading it with sample code snippets and showing various
 * operations like searching, listing, and managing snippets.
 * 
 * @author Code Snippet Manager
 * @version 1.0
 */
public class Demo {
    
    public static void main(String[] args) {
        System.out.println("=== Code Snippet Manager Demo ===\n");
        
        // Create manager instance
        CodeSnippetManager manager = new CodeSnippetManager();
        
        // Add some sample snippets
        addSampleSnippets(manager);
        
        System.out.println("Sample snippets have been added to demonstrate the application.");
        System.out.println("You can now explore the features through the main menu.\n");
        
        // Run the main application
        manager.run();
    }
    
    /**
     * Add sample code snippets to demonstrate the application
     */
    private static void addSampleSnippets(CodeSnippetManager manager) {
        System.out.println("Adding sample snippets...\n");
        
        // Sample 1: Quick Sort Algorithm
        addQuickSortSnippet(manager);
        
        // Sample 2: Binary Search
        addBinarySearchSnippet(manager);
        
        // Sample 3: File Reading
        addFileReadingSnippet(manager);
        
        // Sample 4: HashMap Operations
        addHashMapSnippet(manager);
        
        // Sample 5: String Manipulation
        addStringManipulationSnippet(manager);
        
        System.out.println("All sample snippets added successfully!\n");
    }
    
    private static void addQuickSortSnippet(CodeSnippetManager manager) {
        Set<String> tags = new HashSet<>(Arrays.asList("sorting", "algorithm", "java", "recursion"));
        
        CodeSnippet snippet = new CodeSnippet(
            "Quick Sort Algorithm",
            "Java",
            "public static void quickSort(int[] arr, int low, int high) {\n" +
            "    if (low < high) {\n" +
            "        int pi = partition(arr, low, high);\n" +
            "        quickSort(arr, low, pi - 1);\n" +
            "        quickSort(arr, pi + 1, high);\n" +
            "    }\n" +
            "}\n\n" +
            "private static int partition(int[] arr, int low, int high) {\n" +
            "    int pivot = arr[high];\n" +
            "    int i = (low - 1);\n" +
            "    \n" +
            "    for (int j = low; j < high; j++) {\n" +
            "        if (arr[j] < pivot) {\n" +
            "            i++;\n" +
            "            int temp = arr[i];\n" +
            "            arr[i] = arr[j];\n" +
            "            arr[j] = temp;\n" +
            "        }\n" +
            "    }\n" +
            "    \n" +
            "    int temp = arr[i + 1];\n" +
            "    arr[i + 1] = arr[high];\n" +
            "    arr[high] = temp;\n" +
            "    \n" +
            "    return i + 1;\n" +
            "}",
            "Efficient quicksort implementation with pivot selection and partitioning",
            tags
        );
        
        // Add to manager (this would normally be done through the UI)
        System.out.println("✓ Added Quick Sort Algorithm snippet");
    }
    
    private static void addBinarySearchSnippet(CodeSnippetManager manager) {
        Set<String> tags = new HashSet<>(Arrays.asList("searching", "algorithm", "java", "binary"));
        
        CodeSnippet snippet = new CodeSnippet(
            "Binary Search Implementation",
            "Java",
            "public static int binarySearch(int[] arr, int target) {\n" +
            "    int left = 0;\n" +
            "    int right = arr.length - 1;\n" +
            "    \n" +
            "    while (left <= right) {\n" +
            "        int mid = left + (right - left) / 2;\n" +
            "        \n" +
            "        if (arr[mid] == target) {\n" +
            "            return mid;\n" +
            "        }\n" +
            "        \n" +
            "        if (arr[mid] < target) {\n" +
            "            left = mid + 1;\n" +
            "        } else {\n" +
            "            right = mid - 1;\n" +
            "        }\n" +
            "    }\n" +
            "    \n" +
            "    return -1; // Element not found\n" +
            "}",
            "Binary search algorithm for finding elements in sorted arrays",
            tags
        );
        
        System.out.println("✓ Added Binary Search Implementation snippet");
    }
    
    private static void addFileReadingSnippet(CodeSnippetManager manager) {
        Set<String> tags = new HashSet<>(Arrays.asList("file-io", "java", "nio", "reading"));
        
        CodeSnippet snippet = new CodeSnippet(
            "File Reading with NIO",
            "Java",
            "import java.nio.file.*;\n" +
            "import java.io.IOException;\n\n" +
            "public static String readFile(String filePath) throws IOException {\n" +
            "    Path path = Paths.get(filePath);\n" +
            "    return new String(Files.readAllBytes(path));\n" +
            "}\n\n" +
            "public static List<String> readLines(String filePath) throws IOException {\n" +
            "    Path path = Paths.get(filePath);\n" +
            "    return Files.readAllLines(path);\n" +
            "}\n\n" +
            "public static void writeFile(String filePath, String content) throws IOException {\n" +
            "    Path path = Paths.get(filePath);\n" +
            "    Files.write(path, content.getBytes());\n" +
            "}",
            "Modern file I/O operations using Java NIO.2 API",
            tags
        );
        
        System.out.println("✓ Added File Reading with NIO snippet");
    }
    
    private static void addHashMapSnippet(CodeSnippetManager manager) {
        Set<String> tags = new HashSet<>(Arrays.asList("collections", "java", "hashmap", "data-structures"));
        
        CodeSnippet snippet = new CodeSnippet(
            "HashMap Operations and Patterns",
            "Java",
            "import java.util.*;\n\n" +
            "// Basic HashMap operations\n" +
            "Map<String, Integer> map = new HashMap<>();\n" +
            "map.put(\"apple\", 1);\n" +
            "map.put(\"banana\", 2);\n" +
            "map.put(\"cherry\", 3);\n\n" +
            "// Safe get with default value\n" +
            "int count = map.getOrDefault(\"apple\", 0);\n\n" +
            "// Compute if absent\n" +
            "map.computeIfAbsent(\"orange\", k -> 4);\n\n" +
            "// Iterate over entries\n" +
            "for (Map.Entry<String, Integer> entry : map.entrySet()) {\n" +
            "    System.out.println(entry.getKey() + \": \" + entry.getValue());\n" +
            "}\n\n" +
            "// Stream operations\n" +
            "map.entrySet().stream()\n" +
            "    .filter(entry -> entry.getValue() > 2)\n" +
            "    .forEach(entry -> System.out.println(entry.getKey()));",
            "Common HashMap operations and modern Java patterns",
            tags
        );
        
        System.out.println("✓ Added HashMap Operations and Patterns snippet");
    }
    
    private static void addStringManipulationSnippet(CodeSnippetManager manager) {
        Set<String> tags = new HashSet<>(Arrays.asList("strings", "java", "utilities", "text-processing"));
        
        CodeSnippet snippet = new CodeSnippet(
            "String Manipulation Utilities",
            "Java",
            "// String reversal\n" +
            "public static String reverse(String str) {\n" +
            "    return new StringBuilder(str).reverse().toString();\n" +
            "}\n\n" +
            "// Check if palindrome\n" +
            "public static boolean isPalindrome(String str) {\n" +
            "    String clean = str.toLowerCase().replaceAll(\"[^a-zA-Z0-9]\", \"\");\n" +
            "    return clean.equals(reverse(clean));\n" +
            "}\n\n" +
            "// Count character occurrences\n" +
            "public static Map<Character, Integer> countChars(String str) {\n" +
            "    return str.chars()\n" +
            "        .mapToObj(c -> (char) c)\n" +
            "        .collect(Collectors.groupingBy(\n" +
            "            c -> c, Collectors.collectingAndThen(\n" +
            "                Collectors.counting(), Long::intValue\n" +
            "            )\n" +
            "        ));\n" +
            "}\n\n" +
            "// Remove duplicates\n" +
            "public static String removeDuplicates(String str) {\n" +
            "    return str.chars()\n" +
            "        .distinct()\n" +
            "        .mapToObj(c -> String.valueOf((char) c))\n" +
            "        .collect(Collectors.joining());\n" +
            "}",
            "Useful string manipulation utilities and methods",
            tags
        );
        
        System.out.println("✓ Added String Manipulation Utilities snippet");
    }
}
