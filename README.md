# Project Osher

A comprehensive web application designed for role-based event organization and enrollment.

## Technology Stack
- **Backend:** Java 11, Jakarta Servlets 5.0+, JDBC
- **Frontend:** JSP, HTML5, Vanilla CSS, Vanilla JS
- **Database:** MySQL
- **Server:** Apache Tomcat 10+
- **Architecture:** Strict MVC Pattern (Servlet → Service → DAO)

## Architecture Diagram

```text
+-------------------+       +-----------------------+      +------------------+
|      Client       |       |                       |      |                  |
|  (Browser/HTML)   |<----->|   AuthFilter (Role)   |<---->|   error.jsp      |
|                   |       |                       |      |                  |
+-------------------+       +-----------+-----------+      +------------------+
                                        |
+-------------------+       +-----------v-----------+      +------------------+
|                   |       |                       |      |                  |
|       JSPs        |       |      Controllers      |      |   Util / Logic   |
|     (Views)       |<----->| (Jakarta Servlets)    |      | (Password Hash)  |
+-------------------+       +-----------+-----------+      +------------------+
                                        |
                            +-----------v-----------+
                            |                       |
                            |       Services        |
                            | (Transaction Mgmt)    |
                            +-----------+-----------+
                                        |
                            +-----------v-----------+      +------------------+
                            |                       |      |                  |
                            |         DAOs          |<---->|  MySQL Database  |
                            |   (Pure JDBC Logic)   |      |    (Constraints) |
                            +-----------------------+      +------------------+
```

## Setup Instructions
1. Install **XAMPP/MySQL** and create a database schema named `project_osher`.
2. Execute the `db_schema.sql` file located in the root directory to generate all constraints, tables, and indices.
3. Import the exact project structure into your IDE (Eclipse, IntelliJ, etc.).
4. Add the `mysql-connector-j` driver `.jar` to your Apache Tomcat's `/lib` directory or build path manually.
5. Setup the project deployment descriptor in Tomcat 10 (`Run on Server`).
6. Navigate to `http://localhost:8080/Project_Osher/`.

## Default Access Credentials
Running `db_schema.sql` creates a default SUPER ADMIN for testing.
- **Email:** `admin@osher.com`
- **Password:** `admin`
- **Role:** `ADMIN`

## Role Responsibilities
- **ADMIN:** Responsible for generating internal `DEPARTMENT` accounts and viewing global site insights.
- **DEPARTMENT (Organizer):** Generates active events, approves simulated payments, and dictates when attendance markers are applied (giving either an `E_CERT` or a `HARDCOPY` logic rule based on win status).
- **STUDENT:** Browses available events and enacts enrolled states. Overlap logic and database UNIQUE constraints explicitly block duplicates.