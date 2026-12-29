# Wipro TalentNext – Full-Stack Lab Practice

This repository is organized by the topics in `HANDS-ON LAB EXERCISES.docx`.
It contains runnable source projects (not README-only placeholders), sample data,
tests, SQL, Postman collection, and architecture notes.

## Prerequisites
- Java 17+, Maven 3.9+, MySQL 8+
- Node.js 20+ and npm
- Angular CLI 19+ (for the Angular project)
- Docker Desktop (optional, for Kafka)

## Recommended execution order
1. `Day-01-to-06-Spring-REST-JPA/` — REST CRUD, JPA, pagination, relationships,
   validation, exception handling, tests, Swagger.
2. `Day-07-to-12-Microservices/` — independent Student/Course/Marks services,
   Eureka, Gateway, Feign, Resilience4j, Kafka.
3. `Day-13-React/` — Vite React exercises and Spring API integration.
4. `Day-14-NodeJS/` — Node HTTP server and core Node examples.
5. `Day-15-TypeScript/` — TypeScript fundamentals and OOP.
6. `Day-16-Angular/` — Angular components, binding, directives, services,
   routing, forms, Material-style dashboard.

Each project has its own README with exact commands. Configure MySQL credentials
using environment variables or local `application.properties` before running.
Default local DB name is `studentdb`, user `root`, password `root` (change it).

## Important
- Run one Spring service per port as documented. Do not start two applications on
  the same port.
- Kafka exercises are optional until Docker is running.
- React and Angular use separate dev servers.
- The source includes local demo data where useful. Database-backed operations
  require MySQL to be running.
- Import `postman/WTN-Student-Management.postman_collection.json` into Postman.
\nSee `TASK-COVERAGE.md` for the mapping from each document section to its project folder.\n