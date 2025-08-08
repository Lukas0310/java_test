# Crawler System

## Overview
The Crawler System is a Java application designed to simulate the process of crawling, processing, and indexing information from various sources such as files, websites, and databases. It demonstrates the use of Object-Oriented Programming (OOP) principles, including interfaces, polymorphism, and separation of responsibilities.

## Project Structure
```
crawler-system
├── src
│   ├── main
│   │   └── java
│   │       ├── modelo
│   │       │   └── Documento.java
│   │       ├── interfaces
│   │       │   ├── FuenteDatos.java
│   │       │   └── Salida.java
│   │       ├── fuentes
│   │       │   ├── FuenteArchivo.java
│   │       │   ├── FuenteWeb.java
│   │       │   └── FuenteExcel.java
│   │       ├── salidas
│   │       │   ├── SalidaSearchUI.java
│   │       │   └── SalidaDashboard.java
│   │       ├── buscador
│   │       │   └── Buscador.java
│   │       └── App.java
├── pom.xml
└── README.md
```

## Features
- **Document Representation**: The `Documento` class represents a document with attributes such as title, content, and source.
- **Data Sources**: Implementations of the `FuenteDatos` interface simulate obtaining documents from various sources, including local files, the web, and Excel files.
- **Output Formats**: The system can display documents in different formats using the `Salida` interface, including a search UI and a dashboard summary.
- **Search Functionality**: The `Buscador` class simulates searching for documents based on a given term.

## Setup Instructions
1. Clone the repository:
   ```
   git clone <repository-url>
   ```
2. Navigate to the project directory:
   ```
   cd crawler-system
   ```
3. Build the project using Maven:
   ```
   mvn clean install
   ```
4. Run the application:
   ```
   mvn exec:java -Dexec.mainClass="App"
   ```

## Usage
- The application will simulate the retrieval of documents from various sources and display them using different output formats.
- You can modify the source classes to simulate different document retrieval scenarios.

## License
This project is licensed under the MIT License.