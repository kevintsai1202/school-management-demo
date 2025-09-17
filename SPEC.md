# Spring Boot Backend Specification

## Project Overview
School management system backend with announcement management, department management, category settings, and level settings functionality.

## Technology Stack
- **Framework**: Spring Boot 3.x
- **Language**: Java 17+
- **Database**: H2 (File-based)
- **ORM**: Spring Data JPA
- **Security**: Spring Security
- **Documentation**: Swagger/OpenAPI 3
- **Build Tool**: Maven
- **Testing**: JUnit 5, TestContainers

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   └── com/schoolsoft/demo/
│   │       ├── DemoApplication.java
│   │       ├── config/
│   │       ├── controller/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── entity/
│   │       ├── dto/
│   │       └── exception/
│   └── resources/
│       ├── application.yml
│       └── db/migration/
└── test/
```

## Database Design

### Tables
1. **TEXT** - Configuration and announcement content
2. **SCHDEPT** - School departments
3. **CATEGORY** - Content categories
4. **LEVEL** - User/content levels

### Entity Models

#### TextEntity
```java
@Entity
@Table(name = "TEXT", schema = "SCHOOL")
public class TextEntity {
    @Id
    @Column(name = "TEXT_TITLE")
    private String textTitle;

    @Column(name = "TEXT_CONTENT")
    private String textContent;
}
```

#### SchoolDepartmentEntity
```java
@Entity
@Table(name = "SCHDEPT", schema = "SCHOOL")
public class SchoolDepartmentEntity {
    @Id
    @Column(name = "DEPT_ID")
    private String deptId;

    @Column(name = "DEPT_NAME")
    private String deptName;

    @Column(name = "STATUS")
    private String status;
}
```

#### CategoryEntity
```java
@Entity
@Table(name = "CATEGORY", schema = "SCHOOL")
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CHINESE_NAME")
    private String chineseName;

    @Column(name = "ENGLISH_NAME")
    private String englishName;

    @Column(name = "GROUP_CODE")
    private String groupCode;
}
```

#### LevelEntity
```java
@Entity
@Table(name = "LEVEL", schema = "SCHOOL")
public class LevelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "LEVEL_NAME")
    private String levelName;

    @Column(name = "LEVEL_CODE")
    private String levelCode;

    @Column(name = "DESCRIPTION")
    private String description;
}
```

## API Endpoints

### Announcement Management APIs

#### 1. Get Announcement Configuration
- **Code**: announce2002#004
- **Method**: GET
- **Path**: `/api/v4/announce2/u/4/announce2002/r/form2`
- **Response**:
```json
{
    "tempOpen": "1",
    "tempShowName": "1",
    "tempShowTitle": "1",
    "tempPage": "1"
}
```

#### 2. Get Departments
- **Code**: announce2002#005
- **Method**: GET
- **Path**: `/api/v4/announce2/u/4/announce2002/r/form2_body18_u1dept`
- **Response**:
```json
[
    {
        "deptId": "001",
        "deptName": "資訊部"
    }
]
```

#### 3. Save Department Settings
- **Code**: announce2002#017
- **Method**: POST
- **Path**: `/api/v4/announce2/u/4/announce2002/r/form2_body2_radioTempopen`
- **Request Body**:
```json
{
    "setting": "tempopn_open",
    "value": "1"
}
```
- **Response**:
```json
{
    "success": "1"
}
```

#### 4. Save User Name Settings
- **Code**: announce2002#018
- **Method**: POST
- **Path**: `/api/v4/announce2/u/4/announce2002/r/form2_body2_radioTempopen`
- **Request Body**:
```json
{
    "setting": "tempopn_showName",
    "value": "1"
}
```
- **Response**:
```json
{
    "success": "1"
}
```

### Category Management APIs

#### 1. Get All Categories
- **Method**: GET
- **Path**: `/api/v4/categories`
- **Response**:
```json
[
    {
        "id": 1,
        "chineseName": "教學資源",
        "englishName": "Teaching Resources",
        "groupCode": "TR001"
    }
]
```

#### 2. Create Category
- **Method**: POST
- **Path**: `/api/v4/categories`
- **Request Body**:
```json
{
    "chineseName": "教學資源",
    "englishName": "Teaching Resources",
    "groupCode": "TR001"
}
```

#### 3. Update Category
- **Method**: PUT
- **Path**: `/api/v4/categories/{id}`
- **Request Body**:
```json
{
    "chineseName": "教學資源",
    "englishName": "Teaching Resources",
    "groupCode": "TR001"
}
```

#### 4. Delete Category
- **Method**: DELETE
- **Path**: `/api/v4/categories/{id}`

### Level Management APIs

#### 1. Get All Levels
- **Method**: GET
- **Path**: `/api/v4/levels`
- **Response**:
```json
[
    {
        "id": 1,
        "levelName": "初級",
        "levelCode": "L001",
        "description": "初級用戶"
    }
]
```

#### 2. Create Level
- **Method**: POST
- **Path**: `/api/v4/levels`
- **Request Body**:
```json
{
    "levelName": "初級",
    "levelCode": "L001",
    "description": "初級用戶"
}
```

#### 3. Update Level
- **Method**: PUT
- **Path**: `/api/v4/levels/{id}`

#### 4. Delete Level
- **Method**: DELETE
- **Path**: `/api/v4/levels/{id}`

## DTO Classes

### AnnouncementConfigDto
```java
public class AnnouncementConfigDto {
    private String tempOpen;
    private String tempShowName;
    private String tempShowTitle;
    private String tempPage;
}
```

### DepartmentDto
```java
public class DepartmentDto {
    private String deptId;
    private String deptName;
}
```

### CategoryDto
```java
public class CategoryDto {
    private Long id;
    private String chineseName;
    private String englishName;
    private String groupCode;
}
```

### LevelDto
```java
public class LevelDto {
    private Long id;
    private String levelName;
    private String levelCode;
    private String description;
}
```

## Service Layer Specifications

### AnnouncementService
- `getAnnouncementConfig()`: Retrieve announcement configuration
- `getDepartments()`: Get active departments
- `saveSetting(String setting, String value)`: Save configuration settings

### CategoryService
- `getAllCategories()`: Get all categories
- `createCategory(CategoryDto)`: Create new category
- `updateCategory(Long id, CategoryDto)`: Update existing category
- `deleteCategory(Long id)`: Delete category

### LevelService
- `getAllLevels()`: Get all levels
- `createLevel(LevelDto)`: Create new level
- `updateLevel(Long id, LevelDto)`: Update existing level
- `deleteLevel(Long id)`: Delete level

## Configuration Requirements

### Database Configuration
```yaml
spring:
  datasource:
    url: jdbc:h2:file:./data/schoolsoft
    username: sa
    password:
    driver-class-name: org.h2.Driver
  h2:
    console:
      enabled: true
      path: /h2-console
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
    database-platform: org.hibernate.dialect.H2Dialect
```

### Security Configuration
- JWT-based authentication
- Role-based authorization
- CORS configuration for frontend integration

### Error Handling
- Global exception handler
- Standardized error response format
- Logging configuration

## Testing Strategy
- Unit tests for services
- Integration tests for repositories
- API tests for controllers
- Test data management with TestContainers

## Dependencies (pom.xml)
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>org.springdoc</groupId>
        <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    </dependency>
</dependencies>
```

## Development Guidelines
1. Follow REST API naming conventions
2. Use proper HTTP status codes
3. Implement proper exception handling
4. Add comprehensive logging
5. Write meaningful unit and integration tests
6. Document APIs with Swagger annotations
7. Follow Spring Boot best practices
8. Use DTOs for API communication
9. Implement proper validation
10. Follow security best practices