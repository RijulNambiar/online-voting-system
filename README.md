# Online Voting System

A secure web application for conducting online elections, built with **Java (Spring Boot + Spring Security)**, **MySQL**, and **JSP**.

## Features

- **Voter registration** — self-service sign-up with unique Voter ID and email, BCrypt-hashed passwords.
- **Authentication & authorization** — Spring Security with two roles: `ROLE_VOTER` and `ROLE_ADMIN`.
- **Candidate management** — admins can create, edit, and delete candidates.
- **Vote casting** — each voter may cast exactly one vote, enforced both in application logic and with a database unique constraint (`votes.voter_id`) to prevent double voting even under race conditions.
- **Vote counting / live results** — aggregated results page with vote counts and percentages, viewable by any logged-in user.
- **CSRF protection** — enabled by default on all state-changing forms.

## Tech Stack

| Layer          | Technology                          |
|----------------|--------------------------------------|
| Language       | Java 11                              |
| Framework      | Spring Boot 2.7 (Spring MVC, Spring Security, Spring Data JPA) |
| View layer     | JSP + JSTL                           |
| Database       | MySQL 8                              |
| Build tool     | Maven                                |

## Project Structure

```
online-voting-system/
├── pom.xml
├── src/main/java/com/onlinevoting/
│   ├── OnlineVotingApplication.java
│   ├── config/          # Spring Security config, UserDetailsService, data seeder
│   ├── controller/      # MVC controllers (auth, voting, admin)
│   ├── model/           # JPA entities: Voter, Candidate, Vote, Role
│   ├── repository/      # Spring Data JPA repositories
│   └── service/         # Business logic (registration, voting, tallying)
├── src/main/resources/
│   └── application.properties
└── src/main/webapp/
    ├── WEB-INF/views/   # JSP pages
    └── resources/css/   # Stylesheet
```

## Setup Instructions

### 1. Prerequisites
- JDK 11+
- Maven 3.6+
- MySQL 8 running locally (or update the connection URL for a remote instance)

### 2. Create the database
```sql
CREATE DATABASE online_voting_db;
```
(The app is also configured with `createDatabaseIfNotExist=true`, but creating it explicitly is recommended for production use.)

### 3. Configure credentials
Edit `src/main/resources/application.properties` and set your MySQL username/password:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### 4. Build and run
```bash
mvn clean install
mvn spring-boot:run
```
The app will start on **http://localhost:8080**.

On first startup, a default administrator account is seeded automatically:
- **Email:** `admin@voting.system`
- **Password:** `Admin@123`

> ⚠️ Change this password (or remove `DataInitializer`) before any real deployment.

### 5. Using the app
1. Log in as admin and go to **Admin → Manage Candidates** to add election candidates.
2. Register a voter account at `/register`.
3. Log in as that voter and go to **Vote** to cast a ballot (one vote per voter).
4. View live tallies at **Results**, visible to any authenticated user.

## Deploying as a WAR
The project is packaged as a WAR (`<packaging>war</packaging>` in `pom.xml`) and extends
`SpringBootServletInitializer`, so it can also be deployed to an external servlet container
(e.g., Apache Tomcat) in addition to running via the embedded server.

```bash
mvn clean package
# deploy target/online-voting-system.war to Tomcat's webapps/ directory
```

## Security Notes
- Passwords are hashed with BCrypt — never stored in plaintext.
- CSRF tokens are required on every POST form.
- Role-based access control restricts `/admin/**` to administrators and `/vote`, `/results` to authenticated users.
- One-vote-per-voter is enforced at both the application layer (`hasVoted` flag) and the database layer (unique constraint on `votes.voter_id`).
- For a production deployment, also consider: HTTPS/TLS termination, rate limiting on login/registration, audit logging, and a formal identity-verification step during voter registration (this demo trusts the submitted Voter ID as-is).

## License
This project is provided as a learning/demo scaffold — adapt it to your institution's security and compliance requirements before using it for a real election.
