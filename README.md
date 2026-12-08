# University Management System

Java console mini-capstone demonstrating OOP, Java Collections, JDBC, PostgreSQL, DAO, CRUD, JOIN queries, exception handling, and Git readiness.

## Requirements
- JDK 21 (JDK 17+ should also work)
- PostgreSQL
- IntelliJ IDEA
- PostgreSQL JDBC driver JAR (42.7.x)

## Setup
1. In PostgreSQL, create a database named `university_db`.
2. Connect to `university_db` and run `sql/university_schema.sql`.
3. Open `src/main/java/com/university/database/DatabaseConnection.java`.
4. Set `DB_USER` and `DB_PASSWORD` to your PostgreSQL credentials.
5. Add the PostgreSQL JDBC JAR in IntelliJ: File > Project Structure > Modules > Dependencies > + > JARs or Directories.
6. Open `src/main/java/com/university/Main.java` and run `main`.

## Menu
Register/list/search/update/delete students; add/list/delete courses; enroll/remove enrollment; view a student's courses; add/list instructors; demonstrate collections.

## Design
`Person` is an abstract parent. `Student` extends `Person`; `UndergraduateStudent` and `GraduateStudent` override `calculateGPA()`. DAO classes isolate SQL operations from the console interface. All user-supplied SQL values use `PreparedStatement`.

## Important
The different GPA calculations are demonstration rules for polymorphism, not official university grading policies. Never publish your real database password to GitHub.
