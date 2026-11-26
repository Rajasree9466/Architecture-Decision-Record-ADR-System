# Architecture Decision Record (ADR) System

A console-based Java application for creating, managing, and tracking Architecture Decision Records (ADRs) using MongoDB.

## About the Project

The Architecture Decision Record (ADR) System helps software teams document important architectural decisions. It stores information such as the decision title, context, decision details, status, and consequences in a MongoDB database.

The application provides a command-line interface to manage architectural records.

## Technologies Used

- **Programming Language:** Java (JDK 11 or above)
- **Database:** MongoDB
- **Database Connectivity:** MongoDB Java Driver
- **Interface:** Command-Line Interface (CLI)

## Features

- Create new architecture decision records
- View individual decision records
- Update existing records
- Delete records
- List all decision records
- Search records by title or keyword

## Project Structure

```text
ADRSystem/
└── src/
    ├── Adr.java
    ├── AdrRepository.java
    ├── AdrService.java
    ├── Cli.java
    └── Main.java
```

## Prerequisites

Before running the application, make sure you have:

- Java JDK 11 or above
- MongoDB installed and running
- MongoDB Java Driver configured in the project

## How to Run

1. Install and start MongoDB.
2. Open the project in a Java IDE or configure it using the command line.
3. Add the MongoDB Java Driver to the project.
4. Run `Main.java`.
5. Use the command-line interface to manage ADR records.

## Available Commands

| Command | Description |
|---|---|
| `create` | Create a new ADR |
| `list` | Display all ADRs |
| `view <id>` | View an ADR |
| `update <id>` | Update an ADR |
| `delete <id>` | Delete an ADR |
| `search <keyword>` | Search ADRs |
| `exit` | Exit the application |

## Screenshots

### Application Interface

![ADR System Screenshot 1](https://github.com/user-attachments/assets/ed5eaa70-c6d8-4924-8439-9a73ed9e7b1e)

![ADR System Screenshot 2](https://github.com/user-attachments/assets/7e9f78fe-2da7-4c64-ba7d-70a635ecb884)

## Learning Outcomes

- Practiced Java programming and object-oriented concepts.
- Worked with MongoDB for storing and managing records.
- Gained experience with CRUD operations.
- Organized application functionality across multiple Java classes.

---

**Note:** This is a college project developed to practice Java application development and database integration.
