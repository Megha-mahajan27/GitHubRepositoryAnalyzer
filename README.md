 GitHub Repository Analyzer

=>Overview
GitHub Repository Analyzer is a Java Spring Boot application that integrates with the GitHub REST API to retrieve and analyze public GitHub repository information.

It helps developers explore repository details, programming languages, and contributor information through RESTful APIs.

=> Features

- Fetch GitHub repository details.
- Analyze repository programming languages.
- Retrieve contributor information.
- Fetch repository statistics.
- Integrate with GitHub REST API.
- Handle external API responses.
- Provide structured JSON responses.

=>Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Security
- Maven
- REST API
- Git
- GitHub
- Postman

 API Endpoints

1. Repository Analysis

GET
```http
/api/repositories/analyze?owner=spring-projects&repository=spring-boot
```

 2. Repository Languages

GET
```http
/api/repositories/languages?owner=spring-projects&repository=spring-boot
```

 3. Repository Contributors

**GET**
```http
/api/repositories/contributors?owner=spring-projects&repository=spring-boot
```

 Installation and Setup

 Prerequisites
- Java 21 or later
- Maven
- Postman

 Clone Repository

```bash
git clone https://github.com/Megha-mahajan27/GitHubRepositoryAnalyzer.git
```

Navigate to Project

```bash
cd GitHubRepositoryAnalyzer
```

Run Application

For Windows:

```cmd
mvnw.cmd spring-boot:run
```

Application URL

```text
http://localhost:8092
```

 Testing

REST API endpoints can be tested using Postman.

Expected successful HTTP response:

```text
200 OK
```

Learning Outcomes

- Spring Boot REST API development.
- Third-party API integration.
- JSON response processing.
- Controller and service layer implementation.
- Exception handling.
- API testing using Postman.
- Git and GitHub version control.

--------author--------

Megha Mahajan



=>GitHub Repository

https://github.com/Megha-mahajan27/GitHubRepositoryAnalyzer
