# Code Snippet Manager

A powerful Java application for managing, organizing, and quickly retrieving code snippets with advanced search and tagging capabilities.

## 🚀 Features

### Core Functionality

- **Save Code Snippets**: Store code with title, language, description, and tags
- **Smart Search**: Find snippets by keyword or tag-based filtering
- **Quick Retrieval**: View and copy snippets to clipboard instantly
- **Tag Organization**: Categorize snippets with multiple tags for easy organization
- **Persistent Storage**: Automatic saving to JSON format with data persistence

### Advanced Features

- **Multi-language Support**: Works with any programming language
- **Rich Metadata**: Track creation dates, line counts, and code sizes
- **Flexible Search**: Search across titles, descriptions, code content, and tags
- **Clipboard Integration**: One-click copying of code to system clipboard
- **Data Export**: JSON-based storage for easy backup and sharing

## 🛠️ Technical Stack

- **Java 8+**: Core application logic and data structures
- **Java Collections**: Extensive use of HashMaps, HashSets, and ArrayLists
- **File I/O**: NIO.2 for efficient file operations and JSON persistence
- **Regular Expressions**: Advanced pattern matching for JSON parsing
- **Object-Oriented Design**: Clean architecture with proper encapsulation

## 📁 Project Structure

```
Code_Snippet/
├── CodeSnippetManager.java    # Main application class
├── CodeSnippet.java          # Snippet data model
├── JsonUtils.java            # JSON utilities and parsing
├── README.md                 # This documentation
└── snippets.json             # Data storage file (auto-generated)
```

## 🚀 Getting Started

### Prerequisites

- Java 8 or higher
- Any Java IDE or command line

### Compilation

```bash
javac *.java
```

### Running the Application

```bash
java CodeSnippetManager
```

## 📖 Usage Guide

### Main Menu Options

1. **Add New Snippet**

   - Enter title, language, tags, and description
   - Type your code (end with 'END' on a new line)
   - Automatically saved and indexed

2. **Search Snippets**

   - Search by keyword across all fields
   - Search by specific tags
   - View search results with snippet details

3. **List All Snippets**

   - View all snippets in a formatted table
   - See titles, languages, tags, and descriptions

4. **Delete Snippet**

   - Remove unwanted snippets
   - Automatic cleanup of tag indexes

5. **View Snippet Details**

   - Full snippet information display
   - Option to copy code to clipboard

6. **List All Tags**
   - See all available tags
   - View snippet counts per tag

### Example Usage

#### Adding a Snippet

```
=== Add New Snippet ===
Enter snippet title: Quick Sort Algorithm
Enter programming language: Java
Enter tags (comma-separated): sorting, algorithm, java
Enter description: Efficient quicksort implementation with pivot selection
Enter your code (type 'END' on a new line to finish):
public static void quickSort(int[] arr, int low, int high) {
    if (low < high) {
        int pi = partition(arr, low, high);
        quickSort(arr, low, pi - 1);
        quickSort(arr, pi + 1, high);
    }
}
END
Snippet added successfully!
```

#### Searching Snippets

```
=== Search Snippets ===
1. Search by keyword
2. Search by tag
Enter your choice: 2
Enter tag to search: sorting

Search Results (1 found):
------------------------------------------------------------
1. Quick Sort Algorithm (Java) - Efficient quicksort implementation with pivot selection
```

## 🔧 Technical Implementation

### Data Structures

- **HashMap<String, CodeSnippet>**: O(1) snippet retrieval by title
- **HashMap<String, Set<String>>**: Efficient tag-based indexing
- **HashSet<String>**: Fast tag storage and lookup

### File I/O Operations

- **NIO.2 Files API**: Modern file handling with automatic resource management
- **JSON Persistence**: Custom JSON parser for data storage
- **Error Handling**: Robust exception handling for file operations

### Search Algorithms

- **Linear Search**: Efficient for small datasets
- **Tag Indexing**: Pre-built indexes for instant tag-based searches
- **Case-Insensitive Matching**: User-friendly search experience

### Memory Management

- **Efficient Collections**: Optimized data structures for performance
- **Lazy Loading**: Load snippets only when needed
- **Automatic Cleanup**: Remove orphaned tags when snippets are deleted

## 🎯 Key Design Patterns

### Singleton Pattern

- Single instance of the manager class
- Centralized state management

### Factory Pattern

- CodeSnippet object creation with validation
- Flexible constructor options

### Strategy Pattern

- Multiple search strategies (keyword vs tag)
- Extensible search framework

### Observer Pattern

- Automatic tag index updates
- Consistent data synchronization

## 📊 Performance Characteristics

- **Time Complexity**:

  - Add snippet: O(1)
  - Search by title: O(1)
  - Search by tag: O(1)
  - Search by keyword: O(n)
  - Delete snippet: O(1)

- **Space Complexity**:
  - Storage: O(n) where n is number of snippets
  - Tag indexing: O(t) where t is total number of tags

## 🔒 Data Persistence

### JSON Format

```json
[
  {
    "title": "Quick Sort Algorithm",
    "language": "Java",
    "code": "public static void quickSort...",
    "description": "Efficient quicksort implementation",
    "createdDate": "2024-01-15 14:30:25",
    "tags": ["sorting", "algorithm", "java"]
  }
]
```

### File Management

- Automatic creation of `snippets.json`
- Data persistence across application restarts
- Error handling for corrupted files

## 🚧 Future Enhancements

- **GUI Interface**: Swing or JavaFX-based user interface
- **Database Integration**: SQLite or PostgreSQL backend
- **Cloud Sync**: Multi-device synchronization
- **Version Control**: Track snippet changes over time
- **Import/Export**: Support for various formats (CSV, XML, etc.)
- **Syntax Highlighting**: Language-specific code formatting
- **Search Filters**: Advanced filtering options
- **Statistics Dashboard**: Usage analytics and insights

## 🐛 Troubleshooting

### Common Issues

1. **File Permission Errors**

   - Ensure write permissions in the application directory
   - Check if `snippets.json` is not read-only

2. **Clipboard Issues**

   - Some systems may require additional permissions
   - Fallback to manual copy if clipboard fails

3. **JSON Parsing Errors**
   - Corrupted storage file will be automatically recreated
   - Check console for error messages

### Performance Tips

- Keep snippet titles unique and descriptive
- Use meaningful tags for better organization
- Regular cleanup of unused tags
- Monitor file size for very large snippet collections

## 📝 License

This project is open source and available under the MIT License.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit pull requests or open issues for bugs and feature requests.

## 📞 Support

For questions or support, please open an issue in the project repository.

---

**Built with ❤️ using Java Collections, File I/O, and HashMaps**
