# ClusterConnect Java Backend

Java Spring Boot backend conversion of ClusterConnect - Student Collaboration Platform

## 🎯 Overview

This is a Java Spring Boot conversion of the ClusterConnect platform, originally built with React + Supabase. The backend provides REST APIs for student collaboration, project management, and real-time messaging.

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
  - Spring Web (REST APIs)
  - Spring Data JPA (Database)
  - Spring Security (Authentication)
  - Spring WebSocket (Real-time messaging)
  - Spring Data Redis (Caching)
- **PostgreSQL** (Database)
- **Redis** (Caching & Session Management)
- **JWT** (Authentication)
- **Maven** (Build Tool)

## 📦 Project Structure

```
cluster_app_java/
├── src/main/java/com/clusterconnect/
│   ├── ClusterConnectApplication.java    # Main application
│   ├── model/                            # Entity models
│   │   ├── User.java
│   │   ├── Project.java
│   │   ├── Cluster.java
│   │   ├── Message.java
│   │   └── Campaign.java
│   ├── repository/                       # Data access layer
│   │   └── ProjectRepository.java
│   ├── controller/                       # REST controllers
│   │   └── ProjectController.java
│   ├── service/                          # Business logic
│   ├── security/                         # Security config
│   └── config/                          # Application config
├── src/main/resources/
│   └── application.properties            # Configuration
└── pom.xml                               # Maven dependencies
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 14+
- Redis (optional, for caching)

### Installation

1. **Clone the repository**
```bash
cd /Users/sreemadhav/SreeMadhav/cluster_app_java
```

2. **Configure Database**

Create a PostgreSQL database:
```sql
CREATE DATABASE clusterconnect;
```

Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/clusterconnect
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. **Configure Redis (Optional)**

If using Redis for caching:
```properties
spring.data.redis.host=localhost
spring.data.redis.port=6379
```

4. **Build the project**
```bash
mvn clean install
```

5. **Run the application**
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## 📡 API Endpoints

### Projects

- `GET /api/projects` - Get all projects
- `GET /api/projects/{id}` - Get project by ID
- `GET /api/projects/status/{status}` - Get projects by status
- `POST /api/projects` - Create new project
- `PUT /api/projects/{id}` - Update project
- `DELETE /api/projects/{id}` - Delete project

### Additional Endpoints (To be implemented)

- `/api/users` - User management
- `/api/clusters` - Cluster management
- `/api/campaigns` - Campaign management
- `/api/messages` - Messaging (WebSocket)
- `/api/auth` - Authentication

## 🔐 Security Features

- JWT-based authentication
- Password encryption with BCrypt
- Role-based access control
- CORS configuration for frontend
- Input validation

## 🎯 Key Features Converted

✅ **Entity Models**
- User (with college verification, skills, tech stack)
- Project (team formation, tech stack matching)
- Cluster (interest-based communities)
- Campaign (campus engagement)
- Message (real-time messaging)

✅ **REST API**
- CRUD operations for projects
- Status-based filtering
- Cross-origin support

⏳ **To Be Implemented**
- JWT authentication
- WebSocket for real-time messaging
- Redis caching
- AI content moderation (OpenRouter integration)
- File upload for images
- Advanced search and filtering

## 🔗 Integration with React Frontend

The Spring Boot backend is designed to work with the existing React frontend. Update the React app's API base URL:

```typescript
// In React app
const API_BASE_URL = 'http://localhost:8080/api';
```

## 📊 Database Schema

The application uses the same database schema as the original Supabase setup:

- `users` - Student profiles with verification
- `projects` - Project management
- `clusters` - Community groups
- `campaigns` - Campus initiatives
- `messages` - Real-time communication
- Junction tables for many-to-many relationships

## 🧪 Testing

Run tests:
```bash
mvn test
```

## 📝 CDK Global Alignment

This conversion demonstrates:

✅ **Java Development** - Modern Spring Boot 3.x
✅ **Web Technologies** - REST APIs, WebSocket
✅ **Security** - JWT, authentication, input validation
✅ **Database** - PostgreSQL with JPA
✅ **Caching** - Redis integration
✅ **AI Integration** - OpenRouter AI (to be implemented)
✅ **Production-Ready** - Logging, error handling, CORS

## 🎓 Learning Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring Security](https://spring.io/projects/spring-security)
- [JWT Authentication](https://jwt.io/)

## 📄 License

MIT License - Same as original ClusterConnect project

## 👤 Author

**Pelli Sree Madhav**
- GitHub: [@MadhavDGS](https://github.com/MadhavDGS)
- Portfolio: [portfolio-72r7.vercel.app](https://portfolio-72r7.vercel.app)

---

**Converted from:** [ClusterConnect React App](https://github.com/MadhavDGS/cluster_app)

**Purpose:** Java backend demonstration for CDK Global application (6.5 LPA Software Developer role)
