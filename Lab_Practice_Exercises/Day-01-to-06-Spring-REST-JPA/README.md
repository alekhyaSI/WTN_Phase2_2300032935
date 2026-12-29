# Days 1–6: Spring REST, JPA, Advanced JPA, Validation, Testing, OpenAPI

## Run
1. Start MySQL 8 and create `studentdb` (or allow `createDatabaseIfNotExist=true`).
2. Set `DB_USERNAME` and `DB_PASSWORD` if they differ from root/root.
3. From this folder: `mvn clean test` then `mvn spring-boot:run`.
4. Swagger: http://localhost:8080/swagger-ui.html
5. Postman: import `../postman/WTN-Student-Management.postman_collection.json`.

## Included
CRUD endpoints, JPA repository derived methods, JPQL, paging/sorting, one-to-one
Student–Address, many-to-one Department–Student, many-to-many Student–Course,
Bean Validation, global exception mapping, JUnit/Mockito and MockMvc tests,
Springdoc OpenAPI documentation.
