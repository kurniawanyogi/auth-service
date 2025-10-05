# AUTH Service

### Description
Auth Service is a RESTful API developed with Java Spring Boot for managing user authentication and role-based access control (RBAC), ensuring secure login and permission management.

## Features
- **User Authentication**  
  Securely authenticate users using credentials stored in the database.

- **Role-Based Access Control (RBAC)**  
  Manage user roles and assign permissions based on roles.

- **Authorization Middleware**  
  Verify user permissions against stored access rules in the database before allowing access to protected resources.

- **Redis Integration and Token Support** *(optional, if applicable)*  
  Store tokens in Redis for faster access and improved performance.

- **Scalable and Modular**  
  Designed to be easily integrated into other services.

- **Kafka Event Integration**  
  Support for publishing and consuming authentication-related events via Apache Kafka.
   - Publish events for downstream services like notification systems.
   - Consume events (e.g. user profile updates, role changes, account suspensions) from other services to keep user data in sync across the system.  
     Enables real-time communication and data consistency in distributed environments.

### Prerequisites

Before you begin, ensure that you have the following installed on your machine:

- java version 8 or later
- postgresql latest version
- redis
- kafka
---

### Installation

1. **Configure Postgresql Database**

    - Create a new Postgresql database named bulletin

    ```bash
   CREATE DATABASE auth_service;
    ```

    - Run the DDL to create the necessary tables in Postgresql on `src/main/resources/database/ddl`


2. **Configure Environment Variable**

   Update [env config](src/main/resources/application.yaml) based on your local machine


3. **Run Application**

   Once Everything is configured, Run `mvn clean install` and then you can run spring-boot project.
---

### Create a New SQL DDL File

Use the following script to generate a timestamped `.sql` file for writing migration or schema updates:

```bash
  ./create-ddl.sh
```

---

### Test

For run the unit test, Run `mvn test`


---

## Documentation

Interactive API documentation is available via Swagger UI.

You can explore and test the endpoints directly in your browser:

👉 [http://localhost:8880/swagger-ui/index.html#/auth-controller/login](http://localhost:8880/swagger-ui/index.html#/auth-controller/login)

The documentation includes:
- Available endpoints
- Request and response formats
- Authentication requirements
- Example responses