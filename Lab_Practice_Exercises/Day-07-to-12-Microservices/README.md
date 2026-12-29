# Days 7–12: Microservices, Eureka, Gateway, Resilience4j, Kafka

Start MySQL and create databases `student_service_db`, `course_service_db`,
`marks_service_db`. Run each application in its folder with `mvn spring-boot:run`.
Start Eureka first (8761), then Student (8081), Course (8082), Marks (8083),
and Gateway (8080). Eureka dashboard: http://localhost:8761.
Gateway routes: `/api/students/**`, `/api/courses/**`, `/api/marks/**`.

Kafka: `docker compose up -d` in this folder starts a single-node KRaft broker.
The Student service publishes registration events to `student-events`; Marks
service consumes them and logs the received event.

This set is intentionally split into independent Maven applications so each
service can be started and tested independently.
