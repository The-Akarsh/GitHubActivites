# GitHub Activity CLI

A command-line interface (CLI) application built with Java to fetch and display recent activity for a specified GitHub user. This tool interacts with the GitHub API to retrieve event data and presents it in a structured, color-coded format.
Created as a sample solution for [GitHub User Activity](https://roadmap.sh/projects/github-user-activity) of [Roadmap.sh](https://roadmap.sh/)

## Features

- **Fetch Recent Activity**: Retrieves the latest public events for any GitHub user.
- **Dual Input Modes**: Supports passing the username as a command-line argument or entering it interactively.
- **Robust Error Handling**: Manages scenarios like "User not found" (404), API rate limits (403), and network connectivity issues.
- **Formatted Output**: Displays event timestamps, types, and repository links with ANSI color highlighting for better readability.

## Prerequisites

- **Java Development Kit (JDK)**: The project is configured for Java 25 (check `pom.xml` properties). Ensure you have a compatible JDK installed.
- **Maven**: Required for building the project and managing dependencies.

## Project Structure

The project follows a standard Maven directory structure:

```text
GitHub Activities/
├── src/main/java/
│   ├── Main.java           # Application entry point; handles user input and control flow.
│   ├── GitHubService.java  # Service layer for HTTP communication with the GitHub API.
│   ├── GitHubEvent.java    # Data model representing a GitHub event (JSON mapping).
│   └── Output.java         # Utility class for console output formatting and ANSI colors.
├── pom.xml                 # Maven project configuration and dependencies.
└── README.md               # Project documentation.
```

## Dependencies

- **[Gson](https://github.com/google/gson)** (2.10.1): A Java library that can be used to convert Java Objects into their JSON representation and vice versa.

```xml
    <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.10.1</version>
        </dependency>
```

## Installation & Build

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/The-Akarsh/GitHubActivites.git
    cd "GitHub Activities"
    ```

2.  **Build the project**:
    Use Maven to clean and package the application. The `maven-shade-plugin` is configured to create an executable JAR with dependencies included.
    ```bash
    mvn clean package
    ```

    After a successful build, the executable JAR will be located in the `target` directory (e.g., `GitHubActivities-v1.0.jar`).

## Usage

You can run the application using the generated JAR file.

### Option 1: Command Line Argument
Pass the GitHub username directly as an argument:

```bash
java -jar target/GitHubActivities-v1.0.jar <username>
```

**Example:**
```bash
java -jar target/GitHubActivities-v1.0.jar torvalds
```

### Option 2: Interactive Mode
Run the application without arguments to enter interactive mode:

```bash
java -jar target/GitHubActivities-v1.0.jar
```

The application will prompt you for input:
```text
--- GitHub Activity CLI ---
Enter GitHub username: 
```

## How It Works

1.  **User Input**: The app receives a username via args or standard input.
2.  **API Call**: `GitHubService` constructs a request to `https://api.github.com/users/<username>/events` using Java's `HttpClient`.
3.  **Data Parsing**: The JSON response is deserialized into an array of `GitHubEvent` objects using Gson.
4.  **Output Generation**: `Output` iterates through the events and prints formatted details (Time, Event Type, Repository Name/URL) to the console.

## License

This project is open source.
