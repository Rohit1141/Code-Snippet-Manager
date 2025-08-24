#!/bin/bash

echo "========================================"
echo "   Code Snippet Manager - Build Script"
echo "========================================"
echo

echo "Compiling Java files..."
javac -encoding UTF-8 *.java

if [ $? -eq 0 ]; then
    echo
    echo "✓ Compilation successful!"
    echo
    echo "Choose an option:"
    echo "1. Run the main application"
    echo "2. Run the demo version"
    echo "3. Exit"
    echo
    read -p "Enter your choice (1-3): " choice
    
    case $choice in
        1)
            echo
            echo "Starting Code Snippet Manager..."
            java CodeSnippetManager
            ;;
        2)
            echo
            echo "Starting Demo version..."
            java Demo
            ;;
        3)
            echo "Exiting..."
            exit 0
            ;;
        *)
            echo "Invalid choice. Exiting..."
            exit 1
            ;;
    esac
else
    echo
    echo "✗ Compilation failed!"
    echo "Please check for syntax errors in your Java files."
    exit 1
fi
