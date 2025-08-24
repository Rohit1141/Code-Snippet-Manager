import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Utility class for JSON operations
 * 
 * This class provides methods for parsing and formatting JSON data,
 * specifically designed for the Code Snippet Manager application.
 * It handles the conversion between CodeSnippet objects and JSON format.
 * 
 * @author Code Snippet Manager
 * @version 1.0
 */
public class JsonUtils {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Parse a JSON string and convert it to a list of CodeSnippet objects
     * 
     * @param json The JSON string to parse
     * @return List of CodeSnippet objects
     */
    public static List<CodeSnippet> parseSnippetsFromJson(String json) {
        List<CodeSnippet> snippets = new ArrayList<>();
        
        if (json == null || json.trim().isEmpty()) {
            return snippets;
        }
        
        try {
            // Simple regex-based parsing for demonstration
            // In production, use a proper JSON library like Jackson or Gson
            Pattern snippetPattern = Pattern.compile(
                "\\{\\s*\"title\"\\s*:\\s*\"([^\"]*)\"\\s*," +
                "\\s*\"language\"\\s*:\\s*\"([^\"]*)\"\\s*," +
                "\\s*\"code\"\\s*:\\s*\"([^\"]*)\"\\s*," +
                "\\s*\"description\"\\s*:\\s*\"([^\"]*)\"\\s*," +
                "\\s*\"createdDate\"\\s*:\\s*\"([^\"]*)\"\\s*," +
                "\\s*\"tags\"\\s*:\\s*\\[([^\\]]*)\\]\\s*\\}"
            );
            
            Matcher matcher = snippetPattern.matcher(json);
            while (matcher.find()) {
                try {
                    String title = unescapeJson(matcher.group(1));
                    String language = unescapeJson(matcher.group(2));
                    String code = unescapeJson(matcher.group(3));
                    String description = unescapeJson(matcher.group(4));
                    String createdDateStr = matcher.group(5);
                    String tagsStr = matcher.group(6);
                    
                    // Parse tags
                    Set<String> tags = parseTagsFromJson(tagsStr);
                    
                    // Parse date
                    LocalDateTime createdDate = parseDate(createdDateStr);
                    
                    CodeSnippet snippet = new CodeSnippet(title, language, code, description, tags, createdDate);
                    snippets.add(snippet);
                } catch (Exception e) {
                    System.err.println("Error parsing snippet: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.err.println("Error parsing JSON: " + e.getMessage());
        }
        
        return snippets;
    }
    
    /**
     * Parse tags from JSON array string
     * 
     * @param tagsStr JSON array string for tags
     * @return Set of tag strings
     */
    private static Set<String> parseTagsFromJson(String tagsStr) {
        Set<String> tags = new HashSet<>();
        
        if (tagsStr == null || tagsStr.trim().isEmpty()) {
            return tags;
        }
        
        // Remove quotes and split by comma
        String cleanTags = tagsStr.replaceAll("\"", "").trim();
        if (!cleanTags.isEmpty()) {
            String[] tagArray = cleanTags.split(",");
            for (String tag : tagArray) {
                String cleanTag = tag.trim();
                if (!cleanTag.isEmpty()) {
                    tags.add(cleanTag);
                }
            }
        }
        
        return tags;
    }
    
    /**
     * Parse date string to LocalDateTime
     * 
     * @param dateStr Date string in format "yyyy-MM-dd HH:mm:ss"
     * @return LocalDateTime object
     */
    private static LocalDateTime parseDate(String dateStr) {
        try {
            return LocalDateTime.parse(dateStr, DATE_FORMATTER);
        } catch (Exception e) {
            System.err.println("Error parsing date: " + dateStr + " - " + e.getMessage());
            return LocalDateTime.now(); // Fallback to current time
        }
    }
    
    /**
     * Unescape JSON string (reverse of escapeJson)
     * 
     * @param jsonStr The escaped JSON string
     * @return Unescaped string
     */
    private static String unescapeJson(String jsonStr) {
        if (jsonStr == null) return "";
        
        return jsonStr.replace("\\n", "\n")
                     .replace("\\r", "\r")
                     .replace("\\t", "\t")
                     .replace("\\\"", "\"")
                     .replace("\\\\", "\\");
    }
    
    /**
     * Convert a list of CodeSnippet objects to JSON string
     * 
     * @param snippets List of CodeSnippet objects
     * @return JSON string representation
     */
    public static String snippetsToJson(List<CodeSnippet> snippets) {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        
        for (int i = 0; i < snippets.size(); i++) {
            if (i > 0) json.append(",\n");
            json.append(snippets.get(i).toJson());
        }
        
        json.append("\n]");
        return json.toString();
    }
    
    /**
     * Validate JSON string format
     * 
     * @param json The JSON string to validate
     * @return true if the JSON appears to be valid, false otherwise
     */
    public static boolean isValidJson(String json) {
        if (json == null || json.trim().isEmpty()) {
            return false;
        }
        
        String trimmed = json.trim();
        
        // Basic validation - check if it starts and ends with brackets/braces
        if (!trimmed.startsWith("[") || !trimmed.endsWith("]")) {
            return false;
        }
        
        // Check for balanced brackets
        int bracketCount = 0;
        int braceCount = 0;
        
        for (char c : trimmed.toCharArray()) {
            if (c == '[') bracketCount++;
            else if (c == ']') bracketCount--;
            else if (c == '{') braceCount++;
            else if (c == '}') braceCount--;
            
            if (bracketCount < 0 || braceCount < 0) {
                return false;
            }
        }
        
        return bracketCount == 0 && braceCount == 0;
    }
    
    /**
     * Pretty print JSON string with proper indentation
     * 
     * @param json The JSON string to format
     * @return Formatted JSON string
     */
    public static String prettyPrintJson(String json) {
        if (json == null || json.trim().isEmpty()) {
            return json;
        }
        
        StringBuilder formatted = new StringBuilder();
        int indentLevel = 0;
        boolean inString = false;
        boolean escapeNext = false;
        
        for (char c : json.toCharArray()) {
            if (escapeNext) {
                formatted.append(c);
                escapeNext = false;
                continue;
            }
            
            if (c == '\\') {
                escapeNext = true;
                formatted.append(c);
                continue;
            }
            
            if (c == '"' && !escapeNext) {
                inString = !inString;
            }
            
            if (!inString) {
                if (c == '{' || c == '[') {
                    formatted.append(c).append('\n');
                    indentLevel++;
                    appendIndent(formatted, indentLevel);
                } else if (c == '}' || c == ']') {
                    formatted.append('\n');
                    indentLevel--;
                    appendIndent(formatted, indentLevel);
                    formatted.append(c);
                } else if (c == ',') {
                    formatted.append(c).append('\n');
                    appendIndent(formatted, indentLevel);
                } else if (c == ':') {
                    formatted.append(c).append(' ');
                } else {
                    formatted.append(c);
                }
            } else {
                formatted.append(c);
            }
        }
        
        return formatted.toString();
    }
    
    /**
     * Append indentation spaces
     * 
     * @param sb StringBuilder to append to
     * @param level Indentation level
     */
    private static void appendIndent(StringBuilder sb, int level) {
        for (int i = 0; i < level * 2; i++) {
            sb.append(' ');
        }
    }
}
