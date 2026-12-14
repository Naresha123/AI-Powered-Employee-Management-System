# 🤖 AI-Powered Employee Management System

An AI-powered Employee Management System developed using **Java, Spring Boot, Spring AI, and MySQL**. The application provides employee management through RESTful CRUD APIs and integrates AI capabilities to simplify HR tasks through intelligent employee profile summarization and automated email generation.

## 🚀 Features

### 1. Employee Management (CRUD Operations)
- Add new employees.
- Retrieve employee details.
- Update employee information.
- Delete employee records.
- Store and manage employee data using MySQL.

### 2. AI Employee Profile Summary
- Generate professional employee profile summaries using AI.
- Analyze employee details such as name, designation, skills, and experience.
- Convert employee information into clear, professional descriptions.
- Reduce manual effort in preparing employee profiles.

### 3. AI Email Generator
- Generate professional HR emails using AI.
- Create welcome emails for new employees.
- Generate promotion and appreciation emails.
- Generate leave approval emails.
- Produce personalized email content based on user inputs.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend application development |
| Spring AI | AI integration |
| OpenAI API | AI-powered content generation |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Database |
| REST APIs | Client-server communication |
| Maven | Dependency management |
| Postman | API testing |
| Git & GitHub | Version control |

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
AI-Powered-Employee-Management-System
│
├── controller
│   ├── EmployeeController
│   └── AIController
│
├── service
│   ├── EmployeeService
│   ├── EmployeeServiceImpl
│   └── AIService
│
├── repository
│   └── EmployeeRepository
│
├── entity
│   └── Employee
│
├── dto
│
├── exception
│
├── resources
│   └── application.properties
│
└── pom.xml
```

*Note: Adjust the package and class names above to match your actual implementation.*

## ⚙️ Installation and Setup

### Prerequisites

- Java 17 or above
- Maven
- MySQL
- IntelliJ IDEA / Eclipse
- OpenAI API Key

### Step 1: Clone the Repository

```bash
git clone https://github.com/Naresha123/AI-Powered-Employee-Management-System.git
```

### Step 2: Navigate to the Project

```bash
cd AI-Powered-Employee-Management-System
```

### Step 3: Create MySQL Database

```sql
CREATE DATABASE employee_management;
```

### Step 4: Configure Application Properties

Update your `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.ai.openai.api-key=${OPENAI_API_KEY}
```

Configure any additional Spring AI model properties required by your Spring AI version.

Set your API key as an environment variable. Never commit API keys or database passwords to GitHub.

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## 🔌 API Testing

Use Postman to test the REST APIs.

| HTTP Method | Operation |
|---|---|
| POST | Create Employee |
| GET | Get All Employees |
| GET | Get Employee By ID |
| PUT | Update Employee |
| DELETE | Delete Employee |

AI endpoints (employee summary and email generation) are also available through the AI controller.

Refer to the actual controller mappings for endpoint URLs and request formats.

## 📸 Screenshots

Add screenshots of the following features:

- Employee CRUD operations.
- AI Employee Profile Summary.
- AI Email Generator.
- Postman API responses.

## 🔮 Future Enhancements

- AI-powered employee feedback analysis.
- AI-based resume analyzer.
- Employee attendance management.
- Role-based authentication and authorization.
- Employee performance analytics dashboard.

## 👨‍💻 Author

**Naresh**

- GitHub: [Naresha123](https://github.com/Naresha123)

---

⭐ If you find this project useful, consider giving it a star!
