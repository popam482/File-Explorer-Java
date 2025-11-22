# File Explorer with Archive Support

A Java-based file explorer application with built-in ZIP archive and extraction capabilities, built using AWT.

## Features

- 📁 **File System Navigation**: Browse through partitions, directories, and files
- 🔍 **File Properties**: View detailed information about selected files
- 📦 **Archive Files & Folders**: Create ZIP archives from individual files or entire directories
- 📂 **Extract Archives**: Unzip archives to restore files and folder structures
- 🖱️ **Intuitive UI**: Double-click to open directories, single-click to view properties
- 🔙 **Navigation Controls**: Back button and partition view for easy navigation

## Architecture
- **Model** (`FileModel.java`): Handles file system operations, archiving, and extraction logic
- **View** (`FileView.java`): Manages the GUI components and user interface
- **Controller** (`FileController.java`): Coordinates user interactions between Model and View
- **Main** (`Main.java`): Application entry point


## Installation & Running

### Compile

```bash
javac Main.java FileModel.java FileView.java FileController.java
```

### Run

```bash
java Main
```

## Usage

### Navigation

1. **View Partitions**: Click the "Partitions" button to see all available drives
2. **Open Directories**: Double-click on a folder or select it and click "Open"
3. **Go Back**: Use the "Back" button to navigate to the parent directory
4. **View Properties**: Single-click any file or folder to see its details in the right panel

### Archiving Files/Folders

1. Select a file or folder from the list
2. Click the **"Zip"** button
3. A `.zip` archive will be created in the same directory

### Extracting Archives

1. Select a `.zip` file from the list
2. Click the **"Unzip"** button
3. Contents will be extracted to the same directory

## Code Structure

```
├── Main.java              
├── FileModel.java         
├── FileView.java          
└── FileController.java   
```
