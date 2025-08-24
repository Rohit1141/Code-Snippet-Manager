import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * Code Snippet Manager - A tool for saving, searching, and managing code snippets
 * 
 * Features:
 * - Save code snippets with tags and descriptions
 * - Search snippets by keyword or tag
 * - Quick retrieval and copying of snippets
 * - Persistent storage using JSON format
 * - Tag-based organization and filtering
 * 
 * @author Code Snippet Manager
 * @version 1.0
 */
public class CodeSnippetManager {
    private Map<String, CodeSnippet> snippets;
    private Map<String, Set<String>> tagIndex;
    private final String STORAGE_FILE = "snippets.json";
    private final Scanner scanner;
    
    public CodeSnippetManager() {
        this.snippets = new HashMap<>();
        this.tagIndex = new HashMap<>();
        this.scanner = new Scanner(System.in);
        loadSnippets();
    }
    
    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        CodeSnippetManager manager = new CodeSnippetManager();
        manager.run();
    }
    
    /**
     * Main application loop
     */
    public void run() {
        System.out.println("=== Code Snippet Manager ===");
        System.out.println("A powerful tool for managing your code snippets!");
        
        while (true) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice.toLowerCase()) {
                case "1":
                    addSnippet();
                    break;
                case "2":
                    searchSnippets();
                    break;
                case "3":
                    listAllSnippets();
                    break;
                case "4":
                    deleteSnippet();
                    break;
                case "5":
                    viewSnippet();
                    break;
                case "6":
                    listTags();
                    break;
                case "0":
                    System.out.println("Saving snippets and exiting...");
                    saveSnippets();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    /**
     * Display the main menu options
     */
    private void displayMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("1. Add new snippet");
        System.out.println("2. Search snippets");
        System.out.println("3. List all snippets");
        System.out.println("4. Delete snippet");
        System.out.println("5. View snippet details");
        System.out.println("6. List all tags");
        System.out.println("0. Exit");
        System.out.println("=".repeat(40));
        System.out.print("Enter your choice: ");
    }
    
    /**
     * Add a new code snippet
     */
    private void addSnippet() {
        System.out.println("\n=== Add New Snippet ===");
        
        System.out.print("Enter snippet title: ");
        String title = scanner.nextLine().trim();
        
        if (snippets.containsKey(title)) {
            System.out.println("A snippet with this title already exists!");
            return;
        }
        
        System.out.print("Enter programming language: ");
        String language = scanner.nextLine().trim();
        
        System.out.print("Enter tags (comma-separated): ");
        String tagsInput = scanner.nextLine().trim();
        Set<String> tags = new HashSet<>();
        if (!tagsInput.isEmpty()) {
            for (String tag : tagsInput.split(",")) {
                tags.add(tag.trim().toLowerCase());
            }
        }
        
        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();
        
        System.out.println("Enter your code (type 'END' on a new line to finish):");
        StringBuilder code = new StringBuilder();
        String line;
        while (!(line = scanner.nextLine()).equals("END")) {
            code.append(line).append("\n");
        }
        
        CodeSnippet snippet = new CodeSnippet(title, language, code.toString().trim(), 
                                            description, tags);
        
        snippets.put(title, snippet);
        updateTagIndex(snippet);
        
        System.out.println("Snippet added successfully!");
        saveSnippets();
    }
    
    /**
     * Search snippets by keyword or tag
     */
    private void searchSnippets() {
        System.out.println("\n=== Search Snippets ===");
        System.out.println("1. Search by keyword");
        System.out.println("2. Search by tag");
        System.out.print("Enter your choice: ");
        
        String choice = scanner.nextLine().trim();
        List<CodeSnippet> results = new ArrayList<>();
        
        switch (choice) {
            case "1":
                System.out.print("Enter keyword to search: ");
                String keyword = scanner.nextLine().trim().toLowerCase();
                results = searchByKeyword(keyword);
                break;
            case "2":
                System.out.print("Enter tag to search: ");
                String tag = scanner.nextLine().trim().toLowerCase();
                results = searchByTag(tag);
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        if (results.isEmpty()) {
            System.out.println("No snippets found.");
        } else {
            System.out.println("\nSearch Results (" + results.size() + " found):");
            System.out.println("-".repeat(60));
            for (int i = 0; i < results.size(); i++) {
                CodeSnippet snippet = results.get(i);
                System.out.printf("%d. %s (%s) - %s%n", 
                    i + 1, snippet.getTitle(), snippet.getLanguage(), 
                    snippet.getDescription());
            }
            
            System.out.print("\nEnter snippet number to view (or 0 to go back): ");
            try {
                int selection = Integer.parseInt(scanner.nextLine().trim());
                if (selection > 0 && selection <= results.size()) {
                    displaySnippetDetails(results.get(selection - 1));
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        }
    }
    
    /**
     * Search snippets by keyword in title, description, or code
     */
    private List<CodeSnippet> searchByKeyword(String keyword) {
        List<CodeSnippet> results = new ArrayList<>();
        for (CodeSnippet snippet : snippets.values()) {
            if (snippet.getTitle().toLowerCase().contains(keyword) ||
                snippet.getDescription().toLowerCase().contains(keyword) ||
                snippet.getCode().toLowerCase().contains(keyword)) {
                results.add(snippet);
            }
        }
        return results;
    }
    
    /**
     * Search snippets by tag
     */
    private List<CodeSnippet> searchByTag(String tag) {
        List<CodeSnippet> results = new ArrayList<>();
        Set<String> snippetTitles = tagIndex.get(tag);
        if (snippetTitles != null) {
            for (String title : snippetTitles) {
                CodeSnippet snippet = snippets.get(title);
                if (snippet != null) {
                    results.add(snippet);
                }
            }
        }
        return results;
    }
    
    /**
     * List all snippets
     */
    private void listAllSnippets() {
        if (snippets.isEmpty()) {
            System.out.println("No snippets found.");
            return;
        }
        
        System.out.println("\n=== All Snippets ===");
        System.out.println("-".repeat(80));
        System.out.printf("%-30s %-15s %-20s %s%n", "Title", "Language", "Tags", "Description");
        System.out.println("-".repeat(80));
        
        for (CodeSnippet snippet : snippets.values()) {
            String tagsStr = String.join(", ", snippet.getTags());
            System.out.printf("%-30s %-15s %-20s %s%n", 
                snippet.getTitle(), snippet.getLanguage(), tagsStr, 
                snippet.getDescription());
        }
    }
    
    /**
     * Delete a snippet
     */
    private void deleteSnippet() {
        if (snippets.isEmpty()) {
            System.out.println("No snippets to delete.");
            return;
        }
        
        System.out.println("\n=== Delete Snippet ===");
        listAllSnippets();
        
        System.out.print("\nEnter snippet title to delete: ");
        String title = scanner.nextLine().trim();
        
        CodeSnippet snippet = snippets.remove(title);
        if (snippet != null) {
            removeFromTagIndex(snippet);
            saveSnippets();
            System.out.println("Snippet deleted successfully!");
        } else {
            System.out.println("Snippet not found!");
        }
    }
    
    /**
     * View snippet details
     */
    private void viewSnippet() {
        if (snippets.isEmpty()) {
            System.out.println("No snippets to view.");
            return;
        }
        
        System.out.println("\n=== View Snippet ===");
        listAllSnippets();
        
        System.out.print("\nEnter snippet title to view: ");
        String title = scanner.nextLine().trim();
        
        CodeSnippet snippet = snippets.get(title);
        if (snippet != null) {
            displaySnippetDetails(snippet);
        } else {
            System.out.println("Snippet not found!");
        }
    }
    
    /**
     * Display detailed snippet information
     */
    private void displaySnippetDetails(CodeSnippet snippet) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SNIPPET DETAILS");
        System.out.println("=".repeat(60));
        System.out.println("Title: " + snippet.getTitle());
        System.out.println("Language: " + snippet.getLanguage());
        System.out.println("Tags: " + String.join(", ", snippet.getTags()));
        System.out.println("Description: " + snippet.getDescription());
        System.out.println("Created: " + snippet.getCreatedDate());
        System.out.println("Code:");
        System.out.println("-".repeat(60));
        System.out.println(snippet.getCode());
        System.out.println("-".repeat(60));
        
        System.out.print("\nCopy to clipboard? (y/n): ");
        String choice = scanner.nextLine().trim().toLowerCase();
        if (choice.equals("y") || choice.equals("yes")) {
            copyToClipboard(snippet.getCode());
        }
    }
    
    /**
     * List all available tags
     */
    private void listTags() {
        if (tagIndex.isEmpty()) {
            System.out.println("No tags found.");
            return;
        }
        
        System.out.println("\n=== All Tags ===");
        System.out.println("-".repeat(40));
        for (Map.Entry<String, Set<String>> entry : tagIndex.entrySet()) {
            System.out.printf("%-20s (%d snippets)%n", entry.getKey(), entry.getValue().size());
        }
    }
    
    /**
     * Update the tag index when adding a snippet
     */
    private void updateTagIndex(CodeSnippet snippet) {
        for (String tag : snippet.getTags()) {
            tagIndex.computeIfAbsent(tag, k -> new HashSet<>()).add(snippet.getTitle());
        }
    }
    
    /**
     * Remove snippet from tag index when deleting
     */
    private void removeFromTagIndex(CodeSnippet snippet) {
        for (String tag : snippet.getTags()) {
            Set<String> snippetTitles = tagIndex.get(tag);
            if (snippetTitles != null) {
                snippetTitles.remove(snippet.getTitle());
                if (snippetTitles.isEmpty()) {
                    tagIndex.remove(tag);
                }
            }
        }
    }
    
    /**
     * Copy text to system clipboard
     */
    private void copyToClipboard(String text) {
        try {
            java.awt.Toolkit toolkit = java.awt.Toolkit.getDefaultToolkit();
            java.awt.datatransfer.Clipboard clipboard = toolkit.getSystemClipboard();
            java.awt.datatransfer.StringSelection selection = new java.awt.datatransfer.StringSelection(text);
            clipboard.setContents(selection, selection);
            System.out.println("Code copied to clipboard!");
        } catch (Exception e) {
            System.out.println("Failed to copy to clipboard: " + e.getMessage());
        }
    }
    
    /**
     * Save snippets to JSON file
     */
    private void saveSnippets() {
        try {
            StringBuilder json = new StringBuilder();
            json.append("[\n");
            
            boolean first = true;
            for (CodeSnippet snippet : snippets.values()) {
                if (!first) json.append(",\n");
                json.append(snippet.toJson());
                first = false;
            }
            
            json.append("\n]");
            
            Files.write(Paths.get(STORAGE_FILE), json.toString().getBytes());
        } catch (IOException e) {
            System.err.println("Error saving snippets: " + e.getMessage());
        }
    }
    
    /**
     * Load snippets from JSON file
     */
    private void loadSnippets() {
        try {
            if (Files.exists(Paths.get(STORAGE_FILE))) {
                String content = new String(Files.readAllBytes(Paths.get(STORAGE_FILE)));
                List<CodeSnippet> loadedSnippets = JsonUtils.parseSnippetsFromJson(content);
                
                // Clear existing data and load from file
                snippets.clear();
                tagIndex.clear();
                
                for (CodeSnippet snippet : loadedSnippets) {
                    snippets.put(snippet.getTitle(), snippet);
                    updateTagIndex(snippet);
                }
                
                System.out.println("Loaded " + loadedSnippets.size() + " snippets from storage.");
            }
        } catch (IOException e) {
            System.err.println("Error loading snippets: " + e.getMessage());
        }
    }
}
