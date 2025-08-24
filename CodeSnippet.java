import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;

/**
 * Represents a code snippet with metadata and functionality
 * 
 * This class encapsulates all the information about a code snippet:
 * - Title, language, and actual code content
 * - Description and tags for organization
 * - Creation timestamp
 * - JSON serialization capabilities
 * 
 * @author Code Snippet Manager
 * @version 1.0
 */
public class CodeSnippet {
    private String title;
    private String language;
    private String code;
    private String description;
    private Set<String> tags;
    private LocalDateTime createdDate;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Constructor for creating a new code snippet
     * 
     * @param title The title of the snippet
     * @param language The programming language
     * @param code The actual code content
     * @param description A description of what the code does
     * @param tags A set of tags for categorization
     */
    public CodeSnippet(String title, String language, String code, String description, Set<String> tags) {
        this.title = title;
        this.language = language;
        this.code = code;
        this.description = description;
        this.tags = tags;
        this.createdDate = LocalDateTime.now();
    }
    
    /**
     * Constructor for loading existing snippets from storage
     * 
     * @param title The title of the snippet
     * @param language The programming language
     * @param code The actual code content
     * @param description A description of what the code does
     * @param tags A set of tags for categorization
     * @param createdDate The creation timestamp
     */
    public CodeSnippet(String title, String language, String code, String description, 
                       Set<String> tags, LocalDateTime createdDate) {
        this.title = title;
        this.language = language;
        this.code = code;
        this.description = description;
        this.tags = tags;
        this.createdDate = createdDate;
    }
    
    // Getters
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public String getCode() { return code; }
    public String getDescription() { return description; }
    public Set<String> getTags() { return tags; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    
    /**
     * Get formatted creation date string
     * 
     * @return Formatted date string
     */
    public String getCreatedDateString() {
        return createdDate.format(DATE_FORMATTER);
    }
    
    /**
     * Add a tag to the snippet
     * 
     * @param tag The tag to add
     */
    public void addTag(String tag) {
        if (tag != null && !tag.trim().isEmpty()) {
            tags.add(tag.trim().toLowerCase());
        }
    }
    
    /**
     * Remove a tag from the snippet
     * 
     * @param tag The tag to remove
     * @return true if the tag was removed, false if it wasn't present
     */
    public boolean removeTag(String tag) {
        return tags.remove(tag.toLowerCase());
    }
    
    /**
     * Check if the snippet has a specific tag
     * 
     * @param tag The tag to check for
     * @return true if the snippet has the tag, false otherwise
     */
    public boolean hasTag(String tag) {
        return tags.contains(tag.toLowerCase());
    }
    
    /**
     * Update the snippet's code content
     * 
     * @param newCode The new code content
     */
    public void updateCode(String newCode) {
        this.code = newCode;
    }
    
    /**
     * Update the snippet's description
     * 
     * @param newDescription The new description
     */
    public void updateDescription(String newDescription) {
        this.description = newDescription;
    }
    
    /**
     * Convert the snippet to JSON format for storage
     * 
     * @return JSON string representation of the snippet
     */
    public String toJson() {
        StringBuilder json = new StringBuilder();
        json.append("  {\n");
        json.append("    \"title\": \"").append(escapeJson(title)).append("\",\n");
        json.append("    \"language\": \"").append(escapeJson(language)).append("\",\n");
        json.append("    \"code\": \"").append(escapeJson(code)).append("\",\n");
        json.append("    \"description\": \"").append(escapeJson(description)).append("\",\n");
        json.append("    \"createdDate\": \"").append(createdDate.format(DATE_FORMATTER)).append("\",\n");
        json.append("    \"tags\": [");
        
        boolean first = true;
        for (String tag : tags) {
            if (!first) json.append(", ");
            json.append("\"").append(escapeJson(tag)).append("\"");
            first = false;
        }
        
        json.append("]\n");
        json.append("  }");
        
        return json.toString();
    }
    
    /**
     * Escape special characters for JSON formatting
     * 
     * @param text The text to escape
     * @return Escaped text safe for JSON
     */
    private String escapeJson(String text) {
        if (text == null) return "";
        
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
    
    /**
     * Get a summary of the snippet for display purposes
     * 
     * @return A formatted summary string
     */
    public String getSummary() {
        return String.format("%s (%s) - %s", title, language, description);
    }
    
    /**
     * Get the number of lines in the code
     * 
     * @return The line count
     */
    public int getLineCount() {
        if (code == null || code.isEmpty()) return 0;
        return code.split("\n").length;
    }
    
    /**
     * Get the size of the code in characters
     * 
     * @return The character count
     */
    public int getCodeSize() {
        return code != null ? code.length() : 0;
    }
    
    /**
     * Check if the snippet matches a search query
     * 
     * @param query The search query
     * @return true if the snippet matches the query, false otherwise
     */
    public boolean matchesSearch(String query) {
        if (query == null || query.trim().isEmpty()) return false;
        
        String lowerQuery = query.toLowerCase();
        return title.toLowerCase().contains(lowerQuery) ||
               language.toLowerCase().contains(lowerQuery) ||
               description.toLowerCase().contains(lowerQuery) ||
               code.toLowerCase().contains(lowerQuery) ||
               tags.stream().anyMatch(tag -> tag.contains(lowerQuery));
    }
    
    @Override
    public String toString() {
        return String.format("CodeSnippet{title='%s', language='%s', tags=%s, created=%s}", 
                           title, language, tags, getCreatedDateString());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        CodeSnippet that = (CodeSnippet) obj;
        return title.equals(that.title);
    }
    
    @Override
    public int hashCode() {
        return title.hashCode();
    }
}
